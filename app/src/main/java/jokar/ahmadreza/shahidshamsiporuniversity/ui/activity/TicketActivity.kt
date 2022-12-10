package jokar.ahmadreza.shahidshamsiporuniversity.ui.activity

import android.app.Activity
import dagger.hilt.android.AndroidEntryPoint
import jokar.ahmadreza.shahidshamsiporuniversity.R
import jokar.ahmadreza.shahidshamsiporuniversity.baseui.ActivityBase
import jokar.ahmadreza.shahidshamsiporuniversity.databinding.ActivityTicketBinding


@AndroidEntryPoint
class TicketActivity : ActivityBase<ActivityTicketBinding>(R.layout.activity_ticket) {
    override fun activityB(): Activity = this@TicketActivity

    override fun init() {

    }

    override fun event() {

    }
}