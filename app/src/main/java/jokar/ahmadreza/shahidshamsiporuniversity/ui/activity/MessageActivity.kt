package jokar.ahmadreza.shahidshamsiporuniversity.ui.activity

import android.app.Activity
import android.view.View
import dagger.hilt.android.AndroidEntryPoint
import jokar.ahmadreza.shahidshamsiporuniversity.R
import jokar.ahmadreza.shahidshamsiporuniversity.baseui.ActivityBase
import jokar.ahmadreza.shahidshamsiporuniversity.databinding.ActivityMessageBinding
import jokar.ahmadreza.shahidshamsiporuniversity.model.MessageModel


@AndroidEntryPoint
class MessageActivity : ActivityBase<ActivityMessageBinding>(R.layout.activity_message) {

    val list = ArrayList<MessageModel>()
    override fun activityB(): Activity = this@MessageActivity
    override fun init() {
        configInitEmptyList()
    }

    override fun event() {

    }

    private fun configInitEmptyList(){
        if (list.isEmpty()){
            binding?.txtEmpty?.visibility = View.VISIBLE
        }
        if (list.isNotEmpty()){
            binding?.txtEmpty?.visibility = View.GONE
        }
    }
//    private fun setupRecycleView() {
//        val list = ArrayList<Grouping>()
//        list.add(Grouping("حوزه ریاست", R.drawable.boss))
//        list.add(Grouping("نهاد رهبری", R.drawable.university))
//        adapterFunBaseDefult<Grouping, ItemRecycleviewGroupingBinding>(
//            binding?.recycleView,
//            list,
//            GridLayoutManager(requireContext(), 2)
//        ).apply {
//            expressionViewHolderBinding = { eachItem, viewBinding ->
//                viewBinding.img.setBackgroundResource(eachItem.img)
//                viewBinding.text.text = eachItem.name
//
//                viewBinding.root.setOnClickListener {
//                    when (eachItem.name) {
//                        "حوزه ریاست" -> {
//
//                        }
//                        "نهاد رهبری" -> {
//
//                        }
//                        "معاونت ها" -> {
//
//                        }
//                        "هیئت علمی" -> {
//
//                        }
//                        "گروه های آموزشی" -> {
////                            val intent = Intent(context, PageActivity::class.java)
////                            intent.putExtra("text_toollbar", eachItem.name)
////                            startActivity(intent)
//                            val intrnt = Intent(context, NoBatActivity::class.java)
//                            startActivity(intrnt)
//                        }
//                    }
//                }
//            }
//            expressionOnCreateViewHolder = { viewGroup ->
//                ItemRecycleviewGroupingBinding.inflate(
//                    LayoutInflater.from(viewGroup.context),
//                    viewGroup,
//                    false
//                )
//            }
//        }
//    }
}