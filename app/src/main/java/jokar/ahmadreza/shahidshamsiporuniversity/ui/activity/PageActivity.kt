package jokar.ahmadreza.shahidshamsiporuniversity.ui.activity

import android.app.Activity
import android.content.Intent
import android.view.LayoutInflater
import androidx.recyclerview.widget.GridLayoutManager
import com.bumptech.glide.Glide
import dagger.hilt.android.AndroidEntryPoint
import jokar.ahmadreza.shahidshamsiporuniversity.R
import jokar.ahmadreza.shahidshamsiporuniversity.baseui.ActivityBase
import jokar.ahmadreza.shahidshamsiporuniversity.databinding.ActivityPageBinding
import jokar.ahmadreza.shahidshamsiporuniversity.databinding.ItemRecycleviewGroupingBinding
import jokar.ahmadreza.shahidshamsiporuniversity.model.Grouping
import jokar.ahmadreza.shahidshamsiporuniversity.model.ModelNavigation

@AndroidEntryPoint
class PageActivity : ActivityBase<ActivityPageBinding>(R.layout.activity_page) {

    var _intent: Intent? = null
    override fun activityB(): Activity = this@PageActivity
    override fun init() {
        initToollbar()
//        setupRecycleView()
        initNavigation()
    }

    override fun event() {
        binding?.apply {
            imgMenu.setOnClickListener {
                drawerLayoutOpenDrawer(drawerlayout)
            }
            imgNotif.setOnClickListener {
            intentBase(this@PageActivity, MessageActivity::class.java)
            }
        }
    }

    private fun initToollbar() {
        _intent = intent
        binding?.txtToollbar?.text = _intent?.getStringExtra("text_toollbar")
    }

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
        list.add(ModelNavigation("پیام ها", R.drawable.message))
        list.add(ModelNavigation("خروج از حساب کاربری", R.drawable.logout))
        initRecycleViewNavigationMenu(binding?.recycleViewNavi, list)
    }
}