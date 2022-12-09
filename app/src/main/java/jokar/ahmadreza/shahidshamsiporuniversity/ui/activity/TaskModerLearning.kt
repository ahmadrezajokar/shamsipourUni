package jokar.ahmadreza.shahidshamsiporuniversity.ui.activity

import android.app.Activity
import android.view.LayoutInflater
import androidx.recyclerview.widget.GridLayoutManager
import com.bumptech.glide.Glide
import dagger.hilt.android.AndroidEntryPoint
import jokar.ahmadreza.shahidshamsiporuniversity.R
import jokar.ahmadreza.shahidshamsiporuniversity.R.layout
import jokar.ahmadreza.shahidshamsiporuniversity.baseui.ActivityBase
import jokar.ahmadreza.shahidshamsiporuniversity.databinding.ActivityTaskModerLearningBinding
import jokar.ahmadreza.shahidshamsiporuniversity.databinding.ItemRecycleViewTaskModerLearningBinding
import jokar.ahmadreza.shahidshamsiporuniversity.model.ModelNavigation
import jokar.ahmadreza.shahidshamsiporuniversity.model.TaskModerLearningModel

@AndroidEntryPoint
class TaskModerLearning :
    ActivityBase<ActivityTaskModerLearningBinding>(layout.activity_task_moder_learning) {
    override fun activityB(): Activity = this@TaskModerLearning

    override fun init() {
        initConfigTxt()
        setupRecycleView()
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

    private fun initConfigTxt() {
        binding?.txtUserName?.text = sharedPref.findUserName()
    }

    private fun setupRecycleView() {
        val list = ArrayList<TaskModerLearningModel>()
        list.add(TaskModerLearningModel("احمدرضا جوکار حصاری",
            "30 دقیقه",
            "13 دوشنبه 1401",
            "13:56",
            "فارغ تحصیلی"))
        adapterFunBaseDefult<TaskModerLearningModel, ItemRecycleViewTaskModerLearningBinding>(
            binding?.recycleViewTask,
            list,
            GridLayoutManager(this@TaskModerLearning, 1)
        ).apply {
            expressionViewHolderBinding = { eachItem, viewBinding ->
                viewBinding.nameStudent.text = eachItem.nameStudent
                viewBinding.timeStudent.text = eachItem.timeStudent
                viewBinding.startTimeStudent.text = eachItem.startTimeStudent
                viewBinding.dataHistoryStudent.text = eachItem.dataHistoryStudent
                viewBinding.titleStudent.text = eachItem.titleStudent
                viewBinding.root.setOnClickListener {

                }
            }
            expressionOnCreateViewHolder = { viewGroup ->
                ItemRecycleViewTaskModerLearningBinding.inflate(
                    LayoutInflater.from(viewGroup.context),
                    viewGroup,
                    false
                )
            }
        }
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
                .load(sharedPref.findProfilePicture())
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