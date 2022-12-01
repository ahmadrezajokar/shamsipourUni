package jokar.ahmadreza.shahidshamsiporuniversity.ui.activity

import android.app.Activity
import dagger.hilt.android.AndroidEntryPoint
import jokar.ahmadreza.shahidshamsiporuniversity.R
import jokar.ahmadreza.shahidshamsiporuniversity.baseui.ActivityBase
import jokar.ahmadreza.shahidshamsiporuniversity.databinding.ActivityMessageBinding
import jokar.ahmadreza.shahidshamsiporuniversity.model.ModelNavigation

@AndroidEntryPoint
class MessageActivity : ActivityBase<ActivityMessageBinding>(R.layout.activity_message) {


    override fun init() {
        //initDrawer☻Layout(this, binding?.navigationView)
        initNavigation()
    }

    override fun event() {
        binding?.apply {
            imgMenuMessage.setOnClickListener {
                drawerLayoutOpenDrawer(drawerlayout)
            }
        }
    }

    override fun activityB(): Activity = this@MessageActivity


    private fun initNavigation() {
        if (sharedPref.findFirstName().toString() == "null" && sharedPref.findLastName()
                .toString() == "null"
        ) {
            binding?.txtNameAccount?.text = "نام و نام خانوادگی ثبت نشده است"
        } else {
            binding?.txtNameAccount?.text =
                sharedPref.findFirstName().toString() + sharedPref.findLastName().toString()
        }
        if (sharedPref.findPhoneNumber().toString() == "0") {
            binding?.txtNumberPhone?.text = "شماره همراه ثبت نشده است"
        } else {
            binding?.txtNumberPhone?.text = sharedPref.findPhoneNumber().toString()
        }
        val list = ArrayList<ModelNavigation>()
        list.add(ModelNavigation("ویرایش حساب کاربری", R.drawable.edit_profile))
        list.add(ModelNavigation("تغییر رمز ورود", R.drawable.change_password))
        list.add(ModelNavigation("ثبت تیکت", R.drawable.message_edit))
        list.add(ModelNavigation("پیام ها", R.drawable.message))
        list.add(ModelNavigation("پشتیبانی", R.drawable.message))
        list.add(ModelNavigation("خروج از حساب کاربری", R.drawable.logout))
        initRecycleViewNavigationMenu(binding?.recycleViewNav, list)
    }
}