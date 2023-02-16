package jokar.ahmadreza.shahidshamsiporuniversity.ui.fragment

import android.content.Intent
import android.view.LayoutInflater
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.GridLayoutManager
import com.pranavpandey.android.dynamic.toasts.DynamicToast
import dagger.hilt.android.AndroidEntryPoint
import jokar.ahmadreza.shahidshamsiporuniversity.R
import jokar.ahmadreza.shahidshamsiporuniversity.baseui.FragmentBase
import jokar.ahmadreza.shahidshamsiporuniversity.databinding.FragmentGroupingBinding
import jokar.ahmadreza.shahidshamsiporuniversity.databinding.ItemRecycleviewGroupingBinding
import jokar.ahmadreza.shahidshamsiporuniversity.model.Grouping
import jokar.ahmadreza.shahidshamsiporuniversity.ui.activity.NoBatActivity
import jokar.ahmadreza.shahidshamsiporuniversity.ui.activity.NoBatListActivity
import org.w3c.dom.Text

@AndroidEntryPoint
class GroupingFragment : FragmentBase<FragmentGroupingBinding>(FragmentGroupingBinding::inflate) {


    override fun init() {
        setupRecycleView()
    }

    override fun event() {

    }

    private fun setupRecycleView() {
        val list = ArrayList<Grouping>()
        list.add(Grouping("حوزه ریاست", R.drawable.boss))
        list.add(Grouping("نهاد رهبری", R.drawable.university))
        list.add(Grouping("معاونت ها", R.drawable.school))
        list.add(Grouping("گروه های آموزشی", R.drawable.teacher))
        list.add(Grouping("هیئت علمی", R.drawable.graduation))
        adapterFunBaseDefult<Grouping, ItemRecycleviewGroupingBinding>(
            binding?.recycleView,
            list,
            GridLayoutManager(requireContext(), 2)
        ).apply {
            expressionViewHolderBinding = { eachItem, viewBinding ->
                viewBinding.img.setBackgroundResource(eachItem.img)
                viewBinding.text.text = eachItem.name

                viewBinding.root.setOnClickListener {
                    when (eachItem.name) {
                        "حوزه ریاست" -> {
                            DynamicToast.makeWarning(
                                requireContext(),
                                "این قسمت فعلا در دسترس نیست"
                            ).show()
                        }
                        "نهاد رهبری" -> {
                            DynamicToast.makeWarning(
                                requireContext(),
                                "این قسمت فعلا در دسترس نیست"
                            ).show()
                        }
                        "معاونت ها" -> {
                            DynamicToast.makeWarning(
                                requireContext(),
                                "این قسمت فعلا در دسترس نیست"
                            ).show()
                        }
                        "هیئت علمی" -> {
                            DynamicToast.makeWarning(
                                requireContext(),
                                "این قسمت فعلا در دسترس نیست"
                            ).show()
                        }
                        "گروه های آموزشی" -> {
                            if (sharedPref.findFieldStudy().toString().trim() == "null") {
                                DynamicToast.makeWarning(
                                    requireContext(),
                                    "نوع رشته تحصیلی شما مشخص نشده است لطفا با واحد آموزش تماس داشته باشید"
                                ).show()
                            } else {
                                dialogBottomNavigation(
                                    requireContext(),
                                    R.layout.item_dialog_bottom_no_bat
                                ).apply {
                                    findViewById<CardView>(R.id.btn_save_no_bat)?.setOnClickListener {
                                        val intrnt = Intent(context, NoBatActivity::class.java)
                                        startActivity(intrnt)
                                        dismiss()
                                    }

                                    findViewById<CardView>(R.id.btn_list_no_bat)?.setOnClickListener {
                                        val intrnt = Intent(context, NoBatListActivity::class.java)
                                        startActivity(intrnt)
                                        dismiss()
                                    }

                                }
                            }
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

}