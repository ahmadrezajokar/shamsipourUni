package jokar.ahmadreza.shahidshamsiporuniversity.ui

import android.app.Activity
import com.bumptech.glide.Glide
import dagger.hilt.android.AndroidEntryPoint
import jokar.ahmadreza.shahidshamsiporuniversity.R
import jokar.ahmadreza.shahidshamsiporuniversity.baseui.ActivityBase
import jokar.ahmadreza.shahidshamsiporuniversity.databinding.ActivityBinding
import jokar.ahmadreza.shahidshamsiporuniversity.model.ModelNavigation

@AndroidEntryPoint
class Activity : ActivityBase<ActivityBinding>(R.layout.activity) {

    var boolean = false
    override fun init() {
        binding?.txtUserName?.text = sharedPref.findUserName()
        initNavigation()
//        setupNavFragment(binding?.bottomBar)
    }

    override fun event() {
        binding?.apply {
            imgMenu.setOnClickListener {
                drawerLayoutOpenDrawer(drawerlayout)
            }
            imgNotif.setOnClickListener {
                //       intentBase(this@Activity, MessageActivity::class.java)
            }
        }
    }

    override fun activityB(): Activity = this@Activity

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
        binding?.profileAvater?.let {
            Glide.with(applicationContext)
                .load(sharedPref.findProfilePicture().toString())
                .centerCrop()
                .into(it)
        }
        val list = ArrayList<ModelNavigation>()
        list.add(ModelNavigation("ویرایش حساب کاربری", R.drawable.edit_profile))
        list.add(ModelNavigation("تغییر رمز ورود", R.drawable.change_password))
        list.add(ModelNavigation("ثبت تیکت", R.drawable.message_edit))
        list.add(ModelNavigation("پیام ها", R.drawable.message))
        list.add(ModelNavigation("پشتیبانی", R.drawable.message))
        list.add(ModelNavigation("خروج از حساب کاربری", R.drawable.logout))
        initRecycleViewNavigationMenu(binding?.recycleView, list)
    }

    override fun onResume() {
        super.onResume()
        initNavigation()
    }

}