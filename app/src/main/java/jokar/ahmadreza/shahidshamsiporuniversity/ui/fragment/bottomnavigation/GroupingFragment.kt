package jokar.ahmadreza.shahidshamsiporuniversity.ui.fragment.bottomnavigation

import android.content.Intent
import android.view.LayoutInflater
import androidx.recyclerview.widget.GridLayoutManager
import dagger.hilt.android.AndroidEntryPoint
import jokar.ahmadreza.shahidshamsiporuniversity.R
import jokar.ahmadreza.shahidshamsiporuniversity.baseui.FragmentBase
import jokar.ahmadreza.shahidshamsiporuniversity.databinding.FragmentGroupingBinding
import jokar.ahmadreza.shahidshamsiporuniversity.databinding.ItemRecycleviewGroupingBinding
import jokar.ahmadreza.shahidshamsiporuniversity.model.Grouping
import jokar.ahmadreza.shahidshamsiporuniversity.ui.activity.PageActivity

@AndroidEntryPoint
class GroupingFragment() : FragmentBase<FragmentGroupingBinding>(FragmentGroupingBinding::inflate) {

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
        list.add(Grouping("خدمات الکترونیک", R.drawable.graduation))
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
//                            val intent = Intent(context, PageActivity::class.java)
//                            intent.putExtra("text_toollbar", eachItem.name)
//                            startActivity(intent)
                        }
                        "نهاد رهبری" -> {
//                            val intent = Intent(context, PageActivity::class.java)
//                            intent.putExtra("text_toollbar", eachItem.name)
//                            startActivity(intent)
                        }
                        "معاونت ها" -> {
//                            val intent = Intent(context, PageActivity::class.java)
//                            intent.putExtra("text_toollbar", eachItem.name)
//                            startActivity(intent)
                        }
                        "هیئت علمی" -> {
//                            val intent = Intent(context, LearnActivity::class.java)
//                            intent.putExtra("text_toollbar", eachItem.name)
//                            startActivity(intent)
                        }
                        "گروه های آموزشی" -> {
                            val intent = Intent(context, PageActivity::class.java)
                            intent.putExtra("text_toollbar", eachItem.name)
                            startActivity(intent)
                        }
                        "خدمات الکترونیک" -> {
//                            val intent = Intent(context, LearnActivity::class.java)
//                            intent.putExtra("text_toollbar", eachItem.name)
//                            startActivity(intent)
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