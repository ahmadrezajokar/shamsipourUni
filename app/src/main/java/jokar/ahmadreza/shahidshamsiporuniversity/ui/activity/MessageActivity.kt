package jokar.ahmadreza.shahidshamsiporuniversity.ui.activity

import android.app.Activity
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import com.pranavpandey.android.dynamic.toasts.DynamicToast
import dagger.hilt.android.AndroidEntryPoint
import jokar.ahmadreza.shahidshamsiporuniversity.R
import jokar.ahmadreza.shahidshamsiporuniversity.baseui.ActivityBase
import jokar.ahmadreza.shahidshamsiporuniversity.databinding.ActivityMessageBinding
import jokar.ahmadreza.shahidshamsiporuniversity.databinding.ItemRecycleViewMessageBinding
import jokar.ahmadreza.shahidshamsiporuniversity.model.MessageModel
import jokar.ahmadreza.shahidshamsiporuniversity.network.NetworkResult
import mohsen.coder.PersianDate


@AndroidEntryPoint
class MessageActivity : ActivityBase<ActivityMessageBinding>(R.layout.activity_message) {


    override fun activityB(): Activity = this@MessageActivity
    override fun init() {
        findMessageServer()
        //   setupRecycleView()
    }

    override fun event() {

    }

    private fun configInitEmptyList(list: ArrayList<MessageModel>) {
        if (list.isEmpty()) {
            binding?.txtEmpty?.visibility = View.VISIBLE
        }
        if (list.isNotEmpty()) {
            binding?.txtEmpty?.visibility = View.GONE
        }
    }

    override fun onResume() {
        super.onResume()
        findMessageServer()
    }

    private fun findMessageServer() {
        viewModel.findMessage()
        viewModel.responseMessage.observe(this@MessageActivity) { response ->
            when (response) {
                is NetworkResult.Success -> {

                    Log.e("ahmadreza", "message: $response")
                    val list = ArrayList<MessageModel>()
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

    private fun setupRecycleView(list: ArrayList<MessageModel>) {
        adapterFunBaseDefult<MessageModel, ItemRecycleViewMessageBinding>(
            recyclerView = binding?.recycleView,
            list = list,
            manager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        ).apply {
            expressionViewHolderBinding = { eachItem, viewBinding ->
                    viewBinding.titleStudent.text = eachItem.title
                    viewBinding.disStudent.text = eachItem.description
                    viewBinding.nameAdmin.text = "پیام از کارشناس رشته"
            }
            expressionOnCreateViewHolder = { viewGroup ->
                ItemRecycleViewMessageBinding.inflate(
                    LayoutInflater.from(viewGroup.context),
                    viewGroup,
                    false
                )
            }
        }
    }
}