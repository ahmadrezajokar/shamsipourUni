package jokar.ahmadreza.shahidshamsiporuniversity.ui.activity

import android.app.Activity
import android.content.res.Resources
import android.graphics.Color
import android.util.Log
import android.util.TypedValue
import androidx.lifecycle.lifecycleScope
import com.dx.dxloadingbutton.lib.LoadingButton
import com.pranavpandey.android.dynamic.toasts.DynamicToast
import com.sztorm.timepicker.PickedTime
import com.sztorm.timepicker.TimeChangedListener
import dagger.hilt.android.AndroidEntryPoint
import ir.hamsaa.persiandatepicker.PersianDatePickerDialog
import ir.hamsaa.persiandatepicker.api.PersianPickerDate
import ir.hamsaa.persiandatepicker.api.PersianPickerListener
import jokar.ahmadreza.shahidshamsiporuniversity.R
import jokar.ahmadreza.shahidshamsiporuniversity.baseui.ActivityBase
import jokar.ahmadreza.shahidshamsiporuniversity.databinding.ActivityNoBatBinding
import jokar.ahmadreza.shahidshamsiporuniversity.model.NoBatModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@AndroidEntryPoint
class NoBatActivity : ActivityBase<ActivityNoBatBinding>(R.layout.activity_no_bat) {

    override fun activityB(): Activity = this@NoBatActivity
    var timePass: String = ""
    var timeMinute: String = ""
    var timeHour: String = ""
    var tFCheckSelectTime: Boolean = false
    var modelTime: String = ""
    var modelTimePersian: String = ""
    var data: String = ""
    var dataDay: String = ""
    var dataMonth: String = ""
    private var AdminCode = 1
    override fun init() {
        initConfigTxt()
    }

    override fun event() {
        eventConfig()
    }

    private fun initConfigTxt() {
        binding?.txtNoBatLearning?.text =
            "رشته تحصیلی ${sharedPref.findFieldStudy().toString().trim()}"
    }

    private fun eventConfig() {
        binding?.apply {
            imgCalendar.setOnClickListener {
                dataPicker()
            }
            imgTime.setOnClickListener {
                timePicker()
            }
            editTime.setOnClickListener {
                DynamicToast.makeWarning(
                    this@NoBatActivity,
                    "لطفا بر روی ایکن مورد نظر کلید کنید"
                )
                    .show()
            }
            editDataTime.setOnClickListener {
                DynamicToast.makeWarning(
                    this@NoBatActivity,
                    "لطفا بر روی ایکن مورد نظر کلید کنید"
                )
                    .show()
            }
            btnNoBat.setOnClickListener {
                if (editTime.text.toString().isNotEmpty() && editDataTime.text.toString()
                        .isNotEmpty()
                ) {
                    initConfigDataServer(
                        day = dataDay,
                        month = dataMonth,
                        hour = timeHour,
                        minute = timeMinute
                    )
                    Log.e(
                        "ahmadreza",
                        dataDay + "///" + dataMonth + "////" + timeHour + "////" + timeMinute
                    )
                } else {
                    DynamicToast.makeError(this@NoBatActivity, "لطفا جاهای خالی را پرکنید").show()
                }
            }
        }
    }

    private fun initConfigDataServer(day: String, month: String, hour: String, minute: String) {
        lifecycleScope.launch {
            val bod = viewModel.fetchNoBat(
                NoBatModel(
                    day = day,
                    month = month,
                    hour = hour,
                    minute = minute
                )
            )
            if (bod.isSuccessful) {
                if (bod.body()?.status.toString() == "201") {
                    DynamicToast.makeSuccess(this@NoBatActivity, bod.body()?.msg).show()
                    delay(1000)
                    finish()
                } else {
                    DynamicToast.makeWarning(this@NoBatActivity, "این تایم قبلا رزرو شده است")
                        .show()
                }
            } else {
                DynamicToast.makeError(
                    this@NoBatActivity,
                    "لطفا زمان انتحابی در بازه ساعات کاری باشد (۷:۴۵ تا ۱۲ و ۱۳ تا ۱۵)"
                ).show()
                bod.body()?.msg?.let { Log.e("ahmadreza", it) }
            }
        }

    }


    private fun dataPicker() {
        val picker = PersianDatePickerDialog(this@NoBatActivity)
            .setPositiveButtonString("باشه")
            .setNegativeButton("بیخیال")
            .setTodayButton("امروز")
            .setTodayButtonVisible(true)
            .setMinYear(PersianDatePickerDialog.THIS_YEAR)
            .setMaxYear(PersianDatePickerDialog.THIS_YEAR)
            .setMaxMonth(12)
            .setMaxDay(PersianDatePickerDialog.THIS_DAY)
            .setInitDate(
                PersianDatePickerDialog.THIS_YEAR,
                PersianDatePickerDialog.THIS_MONTH,
                PersianDatePickerDialog.THIS_DAY
            )
            .setActionTextColor(Color.GRAY)
            .setTitleType(PersianDatePickerDialog.WEEKDAY_DAY_MONTH_YEAR)
            .setShowInBottomSheet(true)
            .setListener(object : PersianPickerListener {
                override fun onDateSelected(persianPickerDate: PersianPickerDate) {
                    binding?.editDataTime?.setText(persianPickerDate.persianLongDate)
                    dataDay = persianPickerDate.gregorianDay.toString()
                    dataMonth = persianPickerDate.gregorianMonth.toString()
                    data =
                        persianPickerDate.gregorianYear.toString() + "-" + persianPickerDate.gregorianMonth.toString() + "-" + persianPickerDate.gregorianDay.toString()
                }

                override fun onDismissed() {}
            })
        picker.setCancelable(false)
        picker.show()
    }

    private fun timePicker() {
        dialogBottomNavigation(this@NoBatActivity, R.layout.layout_time_picker_dialog).apply {
            fun dpToPx(dp: Float): Float = TypedValue
                .applyDimension(
                    TypedValue.COMPLEX_UNIT_DIP,
                    dp,
                    Resources.getSystem().displayMetrics
                )
            findViewById<com.sztorm.timepicker.TimePicker>(R.id.picker)?.apply {
                trackSize = dpToPx(40F)
                pointerRadius = dpToPx(25F)
                isTrackTouchable = true
                timeChangedListener = TimeChangedListener { time ->
                    checkCLock(time)
                    timeHour = time.hour.toString()
                    timeMinute = time.minute.toString()
                }
            }
            findViewById<LoadingButton>(R.id.btn_back)?.apply {
                setOnClickListener {
                    dismiss()
                }
            }
            findViewById<LoadingButton>(R.id.btn_suc)?.apply {
                setOnClickListener {
                    if (tFCheckSelectTime == true) {
                        binding?.editTime?.setText("ساعت : $timePass $modelTimePersian")
                        dismiss()
                        tFCheckSelectTime = false
                    } else {
                        DynamicToast.makeWarning(
                            this@NoBatActivity,
                            "لطغا اول تایم را انتخاب کنید"
                        )
                            .show()
                    }
                }
            }
            setCancelable(false)
        }
    }


    private fun checkCLock(time: PickedTime) {
        var tIfH = time.hour
        if (tIfH < 12) {
            timePass = time.toString()
            modelTime = "Am"
            modelTimePersian = "قبل از ظهر"
            tFCheckSelectTime = true
        } else if (tIfH > 11) {
            timePass = time.toString()
            modelTime = "Fm"
            modelTimePersian = "بعد از ظهر"
            tFCheckSelectTime = true
        }
    }

}


