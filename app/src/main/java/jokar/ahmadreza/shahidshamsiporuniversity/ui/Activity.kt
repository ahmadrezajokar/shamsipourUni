package jokar.ahmadreza.shahidshamsiporuniversity.ui

import android.annotation.SuppressLint
import android.app.Activity
import android.util.Log
import androidx.core.net.toUri
import com.bumptech.glide.Glide
import com.pranavpandey.android.dynamic.toasts.DynamicToast
import dagger.hilt.android.AndroidEntryPoint
import jokar.ahmadreza.shahidshamsiporuniversity.R
import jokar.ahmadreza.shahidshamsiporuniversity.baseui.ActivityBase
import jokar.ahmadreza.shahidshamsiporuniversity.databinding.ActivityBinding
import jokar.ahmadreza.shahidshamsiporuniversity.model.ModelNavigation
import jokar.ahmadreza.shahidshamsiporuniversity.network.NetworkResult
import jokar.ahmadreza.shahidshamsiporuniversity.ui.activity.MessageActivity
import okhttp3.HttpUrl.Companion.toHttpUrl

@AndroidEntryPoint
class Activity : ActivityBase<ActivityBinding>(R.layout.activity) {

    override fun init() {
        binding?.txtUserName?.text = sharedPref.findUserName()
        //initDrawerLayoutNavFragment(this, binding?.bottomBar, binding?.navigationView)
        initNavigation()
        findInformationAccountServer()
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
//        Glide.with(this@Activity)
//            .load(sharedPref.findSavePhoto())
//            .override(300, 200)
//            .into(binding!!.profileAvater)
        val list = ArrayList<ModelNavigation>()
        list.add(ModelNavigation("ویرایش حساب کاربری", R.drawable.edit_profile))
        list.add(ModelNavigation("تغییر رمز ورود", R.drawable.change_password))
        list.add(ModelNavigation("ثبت تیکت", R.drawable.message_edit))
        list.add(ModelNavigation("پیام ها", R.drawable.message))
        list.add(ModelNavigation("پشتیبانی", R.drawable.message))
        list.add(ModelNavigation("خروج از حساب کاربری", R.drawable.logout))
        initRecycleViewNavigationMenu(binding?.recycleView, list)
    }

    private fun findInformationAccountServer() {
        viewModel.findInfoAccount()
        viewModel.response.observe(this) { response ->
            when (response) {
                is NetworkResult.Success -> {
                    sharedPref.saveInformationAccount(
                        first_name = response.data?.first_name.toString(),
                        last_name = response.data?.last_name.toString(),
                        phone_number = response.data?.phone_number,
                        last_login = response.data?.last_login.toString(),
                        username = response.data?.username.toString(),
                        email = response.data?.email.toString(),
                        user_type = response.data?.user_type.toString(),
                        field_study = response.data?.field_study.toString(),
                        national_number = response.data?.national_number.toString(),
                        profile_picture = response.data?.profile_picture.toString()
                    )
                    binding?.txtNameAccount?.text =
                        response.data?.first_name.toString() + response.data?.last_name.toString()
                    binding?.txtNumberPhone?.setText(response.data?.phone_number.toString())
                    Glide.with(this@Activity)
                        .load(response.data?.profile_picture?.toUri())
                        .into(binding!!.profileAvater)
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