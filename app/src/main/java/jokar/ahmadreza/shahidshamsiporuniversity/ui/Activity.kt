package jokar.ahmadreza.shahidshamsiporuniversity.ui

import android.app.Activity
import com.bumptech.glide.Glide
import dagger.hilt.android.AndroidEntryPoint
import jokar.ahmadreza.shahidshamsiporuniversity.R
import jokar.ahmadreza.shahidshamsiporuniversity.baseui.ActivityBase
import jokar.ahmadreza.shahidshamsiporuniversity.databinding.ActivityBinding
import jokar.ahmadreza.shahidshamsiporuniversity.model.ModelNavigation
import jokar.ahmadreza.shahidshamsiporuniversity.ui.activity.MessageActivity

@AndroidEntryPoint
class Activity : ActivityBase<ActivityBinding>(R.layout.activity) {

    var boolean = false
    override fun init() {
        initConfigTxt()
        initNavigation()
    }
    private fun initConfigTxt() {
        binding?.txtUserName?.text = sharedPref.findUserName()

    }

    override fun event() {
        binding?.apply {
            imgMenu.setOnClickListener {
                drawerLayoutOpenDrawer(drawerlayout)
            }
            imgNotif.setOnClickListener {
                intentBase(this@Activity, MessageActivity::class.java)
            }
        }
    }

    override fun activityB(): Activity = this@Activity


    private fun initNavigation() {
        if (binding?.txtNameAccount?.text.toString() == "null") {
            binding?.txtNameAccount?.text = "نام و نام خانوادگی ثبت نشده است"
        } else {
            binding?.txtNameAccount?.text =
                sharedPref.findFirstName().toString() + sharedPref.findLastName().toString()
        }
        if (binding?.txtNumberPhone?.text.toString()
                .isEmpty() or (binding?.txtNumberPhone?.text.toString() == "null")
        ) {
            binding?.txtNumberPhone?.text = "شماره همراه ثبت نشده است"
        }else {
            binding?.txtNumberPhone?.text = sharedPref.findPhoneNumber().toString()
        }
        if (sharedPref.findProfilePicture().toString().isEmpty()) {
            binding?.profileAvater?.setImageResource(R.drawable.profile_defa)
        } else {
            binding?.profileAvater?.let {
                Glide.with(applicationContext)
                    .load(sharedPref.findProfilePicture().toString())
                    .circleCrop()
                    .into(it)
            }
        }
        val list = ArrayList<ModelNavigation>()
        list.add(ModelNavigation("ویرایش حساب کاربری", R.drawable.edit_profile))
        list.add(ModelNavigation("تغییر رمز ورود", R.drawable.change_password))
        list.add(ModelNavigation("پیام ها", R.drawable.message))
        list.add(ModelNavigation("خروج از حساب کاربری", R.drawable.logout))
        initRecycleViewNavigationMenu(binding?.recycleView, list)
    }
    override fun onResume() {
        super.onResume()
        initNavigation()
    }
}