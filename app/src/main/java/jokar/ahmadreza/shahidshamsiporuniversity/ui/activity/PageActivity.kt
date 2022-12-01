package jokar.ahmadreza.shahidshamsiporuniversity.ui.activity

import android.app.Activity
import android.content.Intent
import android.view.LayoutInflater
import android.widget.TextView
import androidx.recyclerview.widget.GridLayoutManager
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
                intentBase(this@PageActivity, MessageActivity::class.java)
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
                        "اطلاعیه گروه های آموزشی" -> {
                            dialogBottomNavigation(
                                this@PageActivity,
                                R.layout.layout_page_no_bat
                            ).apply {
                                this.findViewById<TextView>(R.id.txt_no_bat)?.apply {
//                                    text = Context.TxtNoBat

                                }
                                this.findViewById<LoadingButton>(R.id.btn_loading_save_no_bat)
                                    ?.apply {
                                        setOnClickListener {
                                            DynamicToast.makeSuccess(
                                                this@PageActivity,
                                                "با موفقیت نوبت شما ثبت شد"
                                            ).show()
                                            dismiss()
                                        }
                                    }
                            }
                        }
                        "گروه کامپیوتر" -> {

                        }
                        "گروه حسابداری و مدیریت" -> {

                        }
                        "گروه برق و الکترونیک" -> {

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
                list.add(Grouping("ریاست دانشکده", R.drawable.boss))
                list.add(Grouping("دفتر ریاست و روابط عمومی", R.drawable.university))
                list.add(Grouping("حراست", R.drawable.university))
                list.add(Grouping("امور حقوقی و پاسخگویی به شکایات", R.drawable.university))
                list.add(Grouping("درباره دانشکده و روسای پیشین", R.drawable.university))
            }
            "نهاد رهبری" -> {
                list.add(Grouping("معرفی نهاد", R.drawable.boss))
                list.add(Grouping("اخبار نهاد", R.drawable.university))
                list.add(Grouping("مرکز آموزش مجازی دانشگاهیان", R.drawable.university))
                list.add(Grouping("ازدواج دانشجویی", R.drawable.university))
                list.add(Grouping("عمره و عتبات دانشگاهیان", R.drawable.university))
                list.add(Grouping("پرسمان", R.drawable.university))
                list.add(Grouping("حوزه علوم اسلامی دانشگاهیان", R.drawable.university))
            }
            "معاونت ها" -> {
                list.add(Grouping("اداری و مالی", R.drawable.boss))
                list.add(Grouping("آموزشی", R.drawable.university))
                list.add(Grouping("پژوهش و فناوری", R.drawable.university))
                list.add(Grouping("فرهنگی و دانشجویی", R.drawable.university))
            }
            "گروه های آموزشی" -> {
                list.add(Grouping("اطلاعیه گروه های آموزشی", R.drawable.boss))
                list.add(Grouping("گروه کامپیوتر", R.drawable.university))
                list.add(Grouping("گروه حسابداری و مدیریت", R.drawable.university))
                list.add(Grouping("گروه برق و الکترونیک", R.drawable.university))
                list.add(Grouping("گروه علوم پایه و عمومی", R.drawable.university))
            }
            "اعضای هیئت علمی" -> {
//                list.add(Grouping("فارغ التحصیلات", R.drawable.boss))
//                list.add(Grouping("معافیت تحصیلی", R.drawable.university))
            }
            "گروه های آموزشی" -> {
                list.add(Grouping("سامانه آموزشی بوستان", R.drawable.boss))
                list.add(Grouping("معافیت تحصیلی", R.drawable.university))
            }
            "خدمات الکترونیک" -> {
//                list.add(Grouping("فارغ التحصیلات", R.drawable.boss))
//                list.add(Grouping("معافیت تحصیلی", R.drawable.university))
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