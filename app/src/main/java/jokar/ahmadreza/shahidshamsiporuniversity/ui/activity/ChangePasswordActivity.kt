package jokar.ahmadreza.shahidshamsiporuniversity.ui.activity

import android.app.Activity
import androidx.lifecycle.lifecycleScope
import com.pranavpandey.android.dynamic.toasts.DynamicToast
import dagger.hilt.android.AndroidEntryPoint
import jokar.ahmadreza.shahidshamsiporuniversity.R
import jokar.ahmadreza.shahidshamsiporuniversity.baseui.ActivityBase
import jokar.ahmadreza.shahidshamsiporuniversity.databinding.ActivityChangePasswordBinding
import jokar.ahmadreza.shahidshamsiporuniversity.model.ChangePasswordModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ChangePasswordActivity :
    ActivityBase<ActivityChangePasswordBinding>(R.layout.activity_change_password) {
    override fun init() {

    }

    override fun event() {
        binding?.btnChangePassword?.setOnClickListener {
            checkInternet()
        }
    }

    override fun activityB(): Activity = this@ChangePasswordActivity

    private fun initConfigSeverChangePassword() {
        lifecycleScope.launch {
            binding?.btnChangePassword?.startLoading()
            if (binding?.editPassword?.text.toString()
                    .isNotEmpty() && binding?.editNewPassword?.text.toString()
                    .isNotEmpty()
            ) {
                if (viewModel.findChangePassword(ChangePasswordModel(
                        oldPassword = binding?.editPassword?.text.toString().trim(),
                        newPassword = binding?.editNewPassword?.text.toString()
                            .trim())).isSuccessful
                ) {
                    binding?.btnChangePassword?.loadingSuccessful()
                    DynamicToast.makeSuccess(this@ChangePasswordActivity,
                        "رمز ورود با موفقیت تغییر کرد").show()
                    delay(1000)
                    finish()
                } else {
                    DynamicToast.makeError(this@ChangePasswordActivity,
                        " متاسفانه مشکلی پیش آمده")
                        .show()
                    binding?.btnChangePassword?.loadingFailed()
                }
            } else {
                binding?.btnChangePassword?.loadingFailed()
                DynamicToast.makeWarning(this@ChangePasswordActivity,
                    "لطفا فیلد های مورد نظر را پر کنید").show()
            }
        }
    }

    private fun checkInternet() {
        if (!isNetworkConnected()) {
            binding?.btnChangePassword?.loadingFailed()
            DynamicToast.makeWarning(this@ChangePasswordActivity, "لطفا اینترنت خودرا چک کنید")
                .show()
        } else {
            initConfigSeverChangePassword()
        }
    }

}