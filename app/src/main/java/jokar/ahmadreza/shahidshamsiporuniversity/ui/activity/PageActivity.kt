package jokar.ahmadreza.shahidshamsiporuniversity.ui.activity

import android.app.Activity
import android.content.Intent
import android.view.LayoutInflater
import android.widget.TextView
import androidx.recyclerview.widget.GridLayoutManager
import com.bumptech.glide.Glide
import com.dx.dxloadingbutton.lib.LoadingButton
import com.pranavpandey.android.dynamic.toasts.DynamicToast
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

    override fun init() {
        initToollbar()
        setupRecycleView()
        initNavigation()
    }

    override fun event() {
        binding?.apply {
            imgMenu.setOnClickListener {
                drawerLayoutOpenDrawer(drawerlayout)
            }
            imgNotif.setOnClickListener {
        //        intentBase(this@PageActivity, MessageActivity::class.java)
            }
        }
    }

    private fun initToollbar() {
        _intent = intent
        binding?.txtToollbar?.text = _intent?.getStringExtra("text_toollbar")

    }

    override fun activityB(): Activity = this@PageActivity


    private fun setupRecycleView() {
        adapterFunBaseDefult<Grouping, ItemRecycleviewGroupingBinding>(
            binding?.recycleView,
            setupRecycleViewList(),
            GridLayoutManager(this@PageActivity, 2)
        ).apply {
            expressionViewHolderBinding = { eachItem, viewBinding ->
                viewBinding.img.setBackgroundResource(eachItem.img)
                viewBinding.text.text = eachItem.name

                viewBinding.root.setOnClickListener {
                    when (eachItem.name) {
                        "ریاست دانشکده" -> {

                        }
                        "دفتر ریاست و روابط عمومی" -> {

                        }
                        "حراست" -> {

                        }
                        "امور حقوقی و پاسخگویی به شکایات" -> {

                        }
                        "درباره دانشکده و روسای پیشین" -> {

                        }
                        "معرفی نهاد" -> {

                        }
                        "اخبار نهاد" -> {

                        }
                        "مرکز آموزش مجازی دانشگاهیان" -> {

                        }
                        "ازدواج دانشجویی" -> {

                        }
                        "عمره و عتبات دانشگاهیان" -> {

                        }
                        "پرسمان" -> {

                        }
                        "حوزه علوم اسلامی دانشگاهیان" -> {

                        }
                        "اداری و مالی" -> {

                        }
                        "آموزشی" -> {

                        }
                        "پژوهش و فناوری" -> {

                        }
                        "فرهنگی و دانشجویی" -> {

                        }
                        "گروه کامپیوتر" -> {

                        }
                        "گروه حسابداری و مدیریت" -> {

                        }
                        "گروه برق و الکترونیک" -> {
                            val intrnt = Intent(this@PageActivity,NoBatActivity::class.java)
                            intrnt.putExtra("name_group",eachItem.name)
                            startActivity(intrnt)
                        }
                        "گروه علوم پایه و عمومی" -> {

                        }
                        "سامانه آموزشی بوستان" -> {

                        }
                        "معافیت تحصیلی" -> {

                        }

                    }
                }
            }
            expressionOnCreateViewHolder = { viewGroup ->
                ItemRecycleviewGroupingBinding.inflate(
                    LayoutInflater.from(viewGroup.context),
                    viewGroup,
                    false
                )
            }
        }
    }

    private fun setupRecycleViewList(): ArrayList<Grouping> {
        val list = ArrayList<Grouping>()
        when (_intent?.getStringExtra("text_toollbar")) {
            "حوزه ریاست" -> {

            }
            "نهاد رهبری" -> {

            }
            "معاونت ها" -> {

            }
            "گروه های آموزشی" -> {
                list.add(Grouping("گروه کامپیوتر", R.drawable.university))
                list.add(Grouping("گروه حسابداری و مدیریت", R.drawable.university))
                list.add(Grouping("گروه برق و الکترونیک", R.drawable.university))
                list.add(Grouping("گروه علوم پایه و عمومی", R.drawable.university))
            }
            "اعضای هیئت علمی" -> {

            }
            "خدمات الکترونیک" -> {

            }
        }
        return list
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
        list.add(ModelNavigation("ثبت تیکت", R.drawable.message_edit))
        list.add(ModelNavigation("پیام ها", R.drawable.message))
        list.add(ModelNavigation("پشتیبانی", R.drawable.message))
        list.add(ModelNavigation("خروج از حساب کاربری", R.drawable.logout))
        initRecycleViewNavigationMenu(binding?.recycleViewNavi, list)
    }
}