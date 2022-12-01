package jokar.ahmadreza.shahidshamsiporuniversity.adapterbase

import android.view.ViewGroup

import androidx.recyclerview.widget.ListAdapter
import androidx.viewbinding.ViewBinding


class AdapterBase<M : Any, VB : ViewBinding> : ListAdapter<M, ViewHolderBase<M, VB>>(
    DiffCallback<M>()
) {

    var listOfItems: MutableList<M>? = mutableListOf()
        set(value) {
            field = value
            notifyDataSetChanged()
        }
    var expressionViewHolderBinding: ((M, VB) -> Unit)? = null
    var expressionOnCreateViewHolder: ((ViewGroup) -> VB)? = null
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolderBase<M, VB> {
        return expressionOnCreateViewHolder?.let { it(parent) }
            ?.let { ViewHolderBase(it, expressionViewHolderBinding!!) }!!
    }

    override fun onBindViewHolder(holder: ViewHolderBase<M, VB>, position: Int) {
        holder.bind(listOfItems!![position])
    }

    override fun getItemCount(): Int {
        return listOfItems!!.size
    }

}

