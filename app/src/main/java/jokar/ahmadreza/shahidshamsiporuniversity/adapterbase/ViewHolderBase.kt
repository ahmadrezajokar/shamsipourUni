package jokar.ahmadreza.shahidshamsiporuniversity.adapterbase

import androidx.recyclerview.widget.RecyclerView
import androidx.viewbinding.ViewBinding


class ViewHolderBase<M : Any, VB : ViewBinding> internal constructor(
    var binding: VB, val experssion: (M, VB) -> Unit
) : RecyclerView.ViewHolder(binding.root) {
    fun bind(item: M) {
        experssion(item, binding)
    }
}
