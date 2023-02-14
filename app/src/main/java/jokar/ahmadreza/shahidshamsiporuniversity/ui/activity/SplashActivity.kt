package jokar.ahmadreza.shahidshamsiporuniversity.ui.activity

import android.content.Intent
import android.util.Log
import android.view.View
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.pranavpandey.android.dynamic.toasts.DynamicToast
import dagger.hilt.android.AndroidEntryPoint
import jokar.ahmadreza.shahidshamsiporuniversity.R
import jokar.ahmadreza.shahidshamsiporuniversity.baseui.ActivityBase
import jokar.ahmadreza.shahidshamsiporuniversity.databinding.ActivitySplashBinding
import jokar.ahmadreza.shahidshamsiporuniversity.network.DataUrl
import jokar.ahmadreza.shahidshamsiporuniversity.network.NetworkResult
import jokar.ahmadreza.shahidshamsiporuniversity.ui.Activity
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SplashActivity : ActivityBase<ActivitySplashBinding>(R.layout.activity_splash) {

    override fun activityB(): android.app.Activity = this@SplashActivity

    override fun init() {
        initNextLayout()
    }



    private fun initStartLoading() {
        lifecycleScope.launch {
            binding?.btnTryAgainInternet?.startLoading()
            delay(500)
            binding?.btnTryAgainInternet?.visibility = View.VISIBLE
        }
    }

    override fun event() {
        binding?.apply {
            btnTryAgainInternet.setOnClickListener {
                binding?.btnTryAgainInternet?.startLoading()
                initNextLayout()
            }
        }
    }

    private fun initNextLayout() {
        lifecycleScope.launch {
            initStartLoading()
            delay(2000)
            checkInternet()
        }
    }

    private suspend fun checkInternet() {
        if (!isNetworkConnected()) {
            binding?.btnTryAgainInternet?.loadingFailed()
            DynamicToast.makeWarning(this@SplashActivity, "لطفا اینترنت خودرا چک کنید").show()
        } else {
            checkLogin()
        }
    }

    private suspend fun checkLogin() {
        if (sharedPref.findLogin() == true) {
            findInformationAccountServer()
            //       checkIfLoginSplash()
        } else {
            val intent = Intent(this@SplashActivity, LoginActivity::class.java)
            binding?.btnTryAgainInternet?.loadingSuccessful()
            delay(1000)
            startActivity(intent)
            finish()
        }
    }

    private suspend fun checkIfLoginSplash() {
        if (sharedPref.findUserType().toString().trim() == "Student") {
            val intent = Intent(this@SplashActivity, Activity::class.java)
            binding?.btnTryAgainInternet?.loadingSuccessful()
            delay(1000)
            startActivity(intent)
            finish()
        } else {
            val intent = Intent(this@SplashActivity, TaskModerLearning::class.java)
            binding?.btnTryAgainInternet?.loadingSuccessful()
            delay(1000)
            startActivity(intent)
            finish()
        }
    }


    private fun findInformationAccountServer() {
        viewModel.findInfoAccount()
        viewModel.response.observe(this) { response ->
            when (response) {
                is NetworkResult.Success -> {
                    sharedPref.saveInformationAccount(
                        id = response.data?.id,
                        first_name = response.data?.first_name.toString(),
                        last_name = response.data?.last_name.toString(),
                        phone_number = response.data?.phone_number,
                        last_login = response.data?.last_login.toString(),
                        username = response.data?.username.toString(),
                        email = response.data?.email.toString(),
                        user_type = response.data?.user_type.toString(),
                        field_study = response.data?.field_study.toString(),
                        national_number = response.data?.national_number.toString(),
                        profile_picture = DataUrl.BASE_URL + response.data?.profile_picture.toString()
                    )
                    lifecycleScope.launch {
                        checkIfLoginSplash()
                    }
                }
                is NetworkResult.Error -> {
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