package jokar.ahmadreza.shahidshamsiporuniversity.ui.activity

import android.app.Activity
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.pranavpandey.android.dynamic.toasts.DynamicToast
import dagger.hilt.android.AndroidEntryPoint
import jokar.ahmadreza.shahidshamsiporuniversity.R
import jokar.ahmadreza.shahidshamsiporuniversity.R.layout
import jokar.ahmadreza.shahidshamsiporuniversity.baseui.ActivityBase
import jokar.ahmadreza.shahidshamsiporuniversity.databinding.ActivityTaskModerLearningBinding
import jokar.ahmadreza.shahidshamsiporuniversity.databinding.ItemRecycleViewTaskModerLearningBinding
import jokar.ahmadreza.shahidshamsiporuniversity.model.DoneNoBatModel
import jokar.ahmadreza.shahidshamsiporuniversity.model.MessageModel
import jokar.ahmadreza.shahidshamsiporuniversity.model.ModelNavigation
import jokar.ahmadreza.shahidshamsiporuniversity.model.TaskModerModel
import jokar.ahmadreza.shahidshamsiporuniversity.network.DataUrl
import jokar.ahmadreza.shahidshamsiporuniversity.network.NetworkResult
import kotlinx.coroutines.launch
import mohsen.coder.PersianDate

@AndroidEntryPoint
class TaskModerLearning :
    ActivityBase<ActivityTaskModerLearningBinding>(layout.activity_task_moder_learning) {
    override fun activityB(): Activity = this@TaskModerLearning

    override fun init() {
        initConfigTxt()
        findNoBatReservedServer()
    }

    override fun event() {
        binding?.apply {
            imgMenu.setOnClickListener {
                drawerLayoutOpenDrawer(drawerlayout)
            }
        }
    }

    private fun initConfigTxt() {
        binding?.txtUserName?.text = sharedPref.findUserName()
    }

    private fun setupRecycleView(list: ArrayList<TaskModerModel>) {
        adapterFunBaseDefult<TaskModerModel, ItemRecycleViewTaskModerLearningBinding>(
            binding?.recycleViewTask,
            list = list,
            LinearLayoutManager(this@TaskModerLearning, LinearLayoutManager.VERTICAL, false)
        ).apply {
            expressionViewHolderBinding = { eachItem, viewBinding ->
//                Log.e("ahmadreza", "setupRecycleView: "+ eachItem.start_date_time )
//                Log.e("ahmadreza", "setupRecycleViewEnd: "+ eachItem.end_date_time )
//              2022-12-21T21:48:45+03:30
//             2022-12-21T21:58:45+03:30
                viewBinding.dataHistoryStudent.text =
                    splitData(eachItem.start_date_time.toString().trim())
                viewBinding.startTimeStudent.text =
                    splitTime(eachItem.start_date_time.toString().trim())
                if (!(eachItem.infoAccountModel.first_name.toString() == "null" || eachItem.infoAccountModel.last_name.toString() == "null")) {
                    viewBinding.nameStudent.text =
                        eachItem.infoAccountModel.first_name.toString() + eachItem.infoAccountModel.last_name.toString()
                } else {
                    viewBinding.nameStudent.text = "نام و نام خانوادگی دانشجو ثبت نشده است"
                }
                viewBinding.username.text = eachItem.infoAccountModel.username.toString()
                if (eachItem.infoAccountModel.national_number.toString().isNotEmpty()) {
                    viewBinding.nationalNumbar.text =
                        eachItem.infoAccountModel.national_number.toString()
                } else {
                    viewBinding.nationalNumbar.text = "کد ملی دانشجو ثبت نشده است"
                }
                if (eachItem.infoAccountModel.field_study.toString() != "null") {
                    viewBinding.fieldStudy.text =
                        eachItem.infoAccountModel.field_study.toString()
                } else {
                    viewBinding.fieldStudy.text = "رشته دانشجو ثبت نشده است"
                }
                viewBinding.btnDone.setOnClickListener {
                    findDoneNoBatReservedServer(eachItem.id)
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

    private fun splitData(startDateTime: String?): String {
        val history = startDateTime?.split("T")?.first().toString()
        val day = history.split("-").last().toString()
        val month = history.split("-").toTypedArray()
        val year = history.split("-").first().toString()
        return persianDate(year.toInt(), month[1].toInt(), day.toInt())
    }

    private fun splitTime(startDateTime: String?): String {
        val timeSplit = startDateTime?.split("T")?.last().toString()
        val time = timeSplit.split("+").first().toString()
        val split = time.split(":").toTypedArray()
        val hour = split[0]
        val minute = split[1]
//        val sec = split[2]
        return "$hour:$minute"
    }

    private fun persianDate(Year: Int, month: Int, day: Int): String {
        val jalaliDate = PersianDate(Year, month, day)
        return jalaliDate.toJalali().toString()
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
        if (sharedPref.findProfilePicture().toString() == DataUrl.BASE_URL + "null") {
            binding?.profileAvater?.setImageResource(R.drawable.profile_defa)
        } else {
            binding?.profileAvater?.let {
                Glide.with(applicationContext)
                    .load(sharedPref.findProfilePicture())
                    .centerCrop()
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
        findNoBatReservedServer()
    }

    override fun onBackPressed() {
        finish()
    }


    private fun findNoBatReservedServer() {
        viewModel.findNoBatReserved()
        viewModel.responseNoBatReserved.observe(this) { response ->
            when (response) {
                is NetworkResult.Success -> {
                    val list = ArrayList<TaskModerModel>()
                    response.data?.let { list.addAll(it) }
                    configInitEmptyList(list)
                    setupRecycleView(list)
                }
                is NetworkResult.Error -> {
                    DynamicToast.makeError(
                        this, " لطفا اینترنت خود را چک کنید"
                    ).show()
                }
                is NetworkResult.Loading -> {
                    DynamicToast.make(this, "Please Wait").show()
                }
                else -> {}
            }
        }
    }

    private fun findDoneNoBatReservedServer(id: Int?) {
        lifecycleScope.launch {
            try {
                if (viewModel.fetchDoneNoBatReserved(DoneNoBatModel(id = id.toString())).isSuccessful) {
                    DynamicToast.makeSuccess(this@TaskModerLearning, "با موفقیت انجام شد").show()
                    findNoBatReservedServer()
                } else {
                    DynamicToast.makeWarning(this@TaskModerLearning, "لطفا اینترنت خود را چک کنید")
                        .show()
                }
            } catch (e: Exception) {
                Log.e("ahmadreza", e.toString())
            }

        }
    }

    private fun configInitEmptyList(list: ArrayList<TaskModerModel>) {
        if (list.isEmpty()) {
            binding?.txtEmpty?.visibility = View.VISIBLE
        }
        if (list.isNotEmpty()) {
            binding?.txtEmpty?.visibility = View.GONE
        }
    }
}