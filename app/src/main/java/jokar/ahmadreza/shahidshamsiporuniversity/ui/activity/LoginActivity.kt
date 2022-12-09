package jokar.ahmadreza.shahidshamsiporuniversity.ui.activity

import android.app.Activity
import android.content.Intent
import android.util.Log
import androidx.lifecycle.lifecycleScope
import com.pranavpandey.android.dynamic.toasts.DynamicToast
import dagger.hilt.android.AndroidEntryPoint
import jokar.ahmadreza.shahidshamsiporuniversity.R
import jokar.ahmadreza.shahidshamsiporuniversity.baseui.ActivityBase
import jokar.ahmadreza.shahidshamsiporuniversity.databinding.ActivityLoginBinding
import jokar.ahmadreza.shahidshamsiporuniversity.model.LoginModel
import jokar.ahmadreza.shahidshamsiporuniversity.network.DataUrl
import jokar.ahmadreza.shahidshamsiporuniversity.network.NetworkResult
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@AndroidEntryPoint
class LoginActivity : ActivityBase<ActivityLoginBinding>(R.layout.activity_login) {
    override fun init() {
    }

    override fun event() {
        binding?.apply {
            btnLogin.setOnClickListener {
                btnLogin.startLoading()
                lifecycleScope.launch {
                    if (!binding?.editUserName?.text.toString().isEmpty() &&
                        !binding?.editPasswordLogin?.text.toString().isEmpty()
                    ) {
                        try {
                            val login = viewModel.findALLDataLogin(
                                LoginModel(
                                    binding?.editUserName?.text.toString().trim(),
                                    binding?.editPasswordLogin?.text.toString().trim()
                                )
                            )
                            if (login.isSuccessful) {
                                findInformationAccountServer()
                                sharedPref.apply {
                                    fetchLogin(true)
                                    val token = "token  " + login.body()?.token
                                    fetchHeader(token)
                                }
                            } else {
                                binding?.btnLogin?.loadingFailed()
                                DynamicToast.makeWarning(
                                    this@LoginActivity,
                                    "نام کاربری و رمز عبور اشتباه است"
                                ).show()
                            }
                        } catch (e: Exception) {
                            binding?.btnLogin?.loadingFailed()
                            DynamicToast.makeError(this@LoginActivity, "مشلکی از سمت سرور پیش آمده")
                                .show()
                        }

                    } else {
                        binding?.btnLogin?.loadingFailed()
                        DynamicToast.makeWarning(
                            this@LoginActivity,
                            "لطفا فیلد های مورد نیاز رو پرکنید"
                        ).show()
                    }
                }
            }
        }
    }

    override fun activityB(): Activity = this@LoginActivity

    private fun findInformationAccountServer() {
        viewModel.findInfoAccount()
        viewModel.response.observe(this) { response ->
            when (response) {
                is NetworkResult.Success -> {
                    sharedPref.saveInformationAccount(
                        first_name = response.data?.first_name.toString(),
                        last_name = response.data?.last_name.toString(),
                        phone_number=  response.data?.phone_number,
                        last_login = response.data?.last_login.toString(),
                        username=  response.data?.username.toString(),
                        email= response.data?.email.toString(),
                        user_type= response.data?.user_type.toString(),
                        field_study = response.data?.field_study.toString(),
                        national_number = response.data?.national_number.toString(),
                        profile_picture= DataUrl.Base_photo + response.data?.profile_picture.toString()
                    )
                    lifecycleScope.launch {
                        if (response.data?.user_type.toString() == "student") {
                            val intent = Intent(
                                this@LoginActivity,
                                jokar.ahmadreza.shahidshamsiporuniversity.ui.Activity::class.java
                            )
                            DynamicToast.makeSuccess(this@LoginActivity, "با موفقیت وارد شدین")
                                .show()
                            binding?.btnLogin?.loadingSuccessful()
                            delay(1500)
                            startActivity(intent)
                            finish()
                        } else {
                            val intent = Intent(
                                this@LoginActivity, TaskModerLearning::class.java
                            )
                            DynamicToast.makeSuccess(this@LoginActivity, "با موفقیت وارد شدین")
                                .show()
                            binding?.btnLogin?.loadingSuccessful()
                            delay(1500)
                            startActivity(intent)
                            finish()
                        }
                    }
                }
                is NetworkResult.Error -> {
                    binding?.btnLogin?.loadingFailed()
                    DynamicToast.makeError(
                        this, " لطفا اینترنت خود را چک کنید"
                    ).show()
                    Log.e(
                        "ahmadreza",
                        "getInformationAccountServer: " + response.message.toString()
                    )
                }
                is NetworkResult.Loading -> {
                    DynamicToast.make(this, "Please Wait").show()
                }
                else -> {}
            }
        }
    }
}