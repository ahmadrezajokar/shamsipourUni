package jokar.ahmadreza.shahidshamsiporuniversity.ui.activity

import android.app.Activity
import androidx.lifecycle.lifecycleScope
import com.pranavpandey.android.dynamic.toasts.DynamicToast
import dagger.hilt.android.AndroidEntryPoint
import jokar.ahmadreza.shahidshamsiporuniversity.R
import jokar.ahmadreza.shahidshamsiporuniversity.baseui.ActivityBase
import jokar.ahmadreza.shahidshamsiporuniversity.databinding.ActivityTicketBinding
import jokar.ahmadreza.shahidshamsiporuniversity.model.MessageModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


@AndroidEntryPoint
class TicketActivity : ActivityBase<ActivityTicketBinding>(R.layout.activity_ticket) {
    override fun activityB(): Activity = this@TicketActivity

    override fun init() {

    }

    override fun event() {
        binding?.btnSuccess?.setOnClickListener {
            initConfigServerMessageTicket()
        }
    }

    private fun initConfigServerMessageTicket() {
        lifecycleScope.launch {
            binding?.btnSuccess?.startLoading()
            if (binding?.editCodeStudent?.text.toString()
                    .isNotEmpty() && binding?.editTitleMessage?.text.toString()
                    .isNotEmpty() && binding?.editDescription?.text.toString()
                    .isNotEmpty()
            ) {

                if (viewModel.fetchMessage(
                        MessageModel(
                            title = binding?.editTitleMessage?.text.toString().trim(),
                            description = binding?.editDescription?.text.toString()
                                .trim(),
                            user = binding?.editCodeStudent?.text.toString().toLong()
                        )
                    ).isSuccessful
                ) {
                    binding?.btnSuccess?.loadingSuccessful()
                    DynamicToast.makeSuccess(
                        this@TicketActivity,
                        "با موفقیت پیام ارسال شد"
                    ).show()
                    delay(1000)
                    finish()
                } else {
                    DynamicToast.makeError(
                        this@TicketActivity,
                        " متاسفانه مشکلی پیش آمده"
                    )
                        .show()
                    binding?.btnSuccess?.loadingFailed()
                }
            } else {
                binding?.btnSuccess?.loadingFailed()
                DynamicToast.makeWarning(
                    this@TicketActivity,
                    "لطفا فیلد های مورد نظر را پر کنید"
                ).show()
            }
        }
    }
}