package jokar.ahmadreza.shahidshamsiporuniversity.ui.activity

import android.content.Intent
import android.view.View
import androidx.lifecycle.lifecycleScope
import com.pranavpandey.android.dynamic.toasts.DynamicToast
import dagger.hilt.android.AndroidEntryPoint
import jokar.ahmadreza.shahidshamsiporuniversity.R
import jokar.ahmadreza.shahidshamsiporuniversity.baseui.ActivityBase
import jokar.ahmadreza.shahidshamsiporuniversity.databinding.ActivitySplashBinding
import jokar.ahmadreza.shahidshamsiporuniversity.ui.Activity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SplashActivity : ActivityBase<ActivitySplashBinding>(R.layout.activity_splash) {
    override fun init() {
        initStartLoading()
        initNextLayout()
    }

    private fun initStartLoading() {
        lifecycleScope.launch(Dispatchers.Main) {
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
        lifecycleScope.launch(Dispatchers.Main) {
            delay(2000)
            if (!isNetworkConnected()) {
                binding?.btnTryAgainInternet?.loadingFailed()
                DynamicToast.makeWarning(this@SplashActivity, "لطفا اینترنت خودرا چک کنید").show()
            } else {
                if (sharedPref.findLogin() == true) {
                    val intent = Intent(this@SplashActivity, Activity::class.java)
                    binding?.btnTryAgainInternet?.loadingSuccessful()
                    delay(1000)
                    startActivity(intent)
                    finish()
                } else {
                    val intent = Intent(this@SplashActivity, LoginActivity::class.java)
                    binding?.btnTryAgainInternet?.loadingSuccessful()
                    delay(1000)
                    startActivity(intent)
                    finish()
                }
            }
        }
    }

    override fun activityB(): android.app.Activity = this@SplashActivity

}