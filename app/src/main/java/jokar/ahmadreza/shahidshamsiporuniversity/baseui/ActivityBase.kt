package jokar.ahmadreza.shahidshamsiporuniversity.baseui

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewTreeObserver
import android.widget.PopupMenu
import androidx.activity.viewModels
import androidx.annotation.LayoutRes
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.databinding.DataBindingUtil
import androidx.drawerlayout.widget.DrawerLayout
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewbinding.ViewBinding
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.pranavpandey.android.dynamic.toasts.DynamicToast
import jokar.ahmadreza.shahidshamsiporuniversity.R
import jokar.ahmadreza.shahidshamsiporuniversity.adapterbase.AdapterBase
import jokar.ahmadreza.shahidshamsiporuniversity.databinding.ItemRecycleViewNavigationViewBinding
import jokar.ahmadreza.shahidshamsiporuniversity.model.ModelNavigation
import jokar.ahmadreza.shahidshamsiporuniversity.rv.ViewModelBD
import jokar.ahmadreza.shahidshamsiporuniversity.ui.activity.AccountActivity
import jokar.ahmadreza.shahidshamsiporuniversity.ui.activity.ChangePasswordActivity
import jokar.ahmadreza.shahidshamsiporuniversity.ui.activity.LoginActivity
import jokar.ahmadreza.shahidshamsiporuniversity.utils.SharedPref
import me.ibrahimsn.lib.SmoothBottomBar
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File
import java.io.FileOutputStream

//base Activity
abstract class ActivityBase<VB : ViewBinding>(
    @LayoutRes var layoutRes: Int,
) :
    AppCompatActivity() {
    lateinit var sharedPref: SharedPref
    val viewModel by viewModels<ViewModelBD>()
    private var _binding: VB? = null
    val binding: VB?
        get() = _binding
    private lateinit var navController: NavController
    private lateinit var navHostFragment: NavHostFragment
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = DataBindingUtil.setContentView(activityB(), layoutRes)
        sharedPref = SharedPref(activityB())
        init()
        event()
    }
    abstract fun activityB(): Activity
    abstract fun init()
    abstract fun event()
    fun setupNavFragment(idBottomBar: SmoothBottomBar?) {
        navHostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navHostFragment.navController
        setupSmoothBottomMenu(idBottomBar)
    }

    private fun setupSmoothBottomMenu(idBottomBar: SmoothBottomBar?) {
        val popupMenu = PopupMenu(this, null)
        popupMenu.inflate(R.menu.item_bottom_bar)
        val menu = popupMenu.menu
        idBottomBar?.setupWithNavController(menu, navController)
    }
    //create object in class
    fun <T : Any> initiate(obj: T) = obj
    //create adapter recycleView Without animation
    fun <M : Any, VB : ViewBinding> adapterFunBaseDefult(
        recyclerView: RecyclerView?,
        list: ArrayList<M>,
        manager: LinearLayoutManager,
    ): AdapterBase<M, VB> {
        val s = initiate(AdapterBase<M, VB>()).apply {
            list.let { it1 -> listOfItems?.addAll(it1) }
        }
        binding?.apply {
            recyclerView?.layoutManager = manager
            recyclerView?.adapter = s
        }
        return s
    }
    //create adapter recycleView by animation
    fun <M : Any, VB : ViewBinding> adapterFunBaseAnimation(
        recyclerView: RecyclerView?, list: ArrayList<M>, manager: LinearLayoutManager,
    ): AdapterBase<M, VB> {
        val s = initiate(AdapterBase<M, VB>()).apply {
            list.let { it1 -> listOfItems?.addAll(it1) }
        }
        binding?.apply {
            recyclerView?.layoutManager = manager
            recyclerView?.adapter = s
            // code animation
            recyclerView?.viewTreeObserver?.addOnPreDrawListener(object :
                ViewTreeObserver.OnPreDrawListener {
                override fun onPreDraw(): Boolean {
                    recyclerView.viewTreeObserver?.removeOnPreDrawListener(this)
                    for (i in 0 until recyclerView.childCount) {
                        val v: View? = recyclerView.getChildAt(i)
                        v?.alpha = 0.0f
                        v?.animate()?.alpha(1.0f)?.setDuration(500)
                            ?.setStartDelay((i * 100).toLong())?.start()
                    }
                    return true
                }
            })
        }
        return s
    }
    //base intent activity and activity
    fun intentBase(context: Context, class2: Class<*>): Intent {
        val intent = Intent(context, class2)
        startActivity(intent)
        return intent
    }
    // open drawer in start
    fun drawerLayoutOpenDrawer(drawerlayout: DrawerLayout) {
        drawerlayout.openDrawer(GravityCompat.START)
    }
    // bottom dialog navigation base code
    fun dialogBottomNavigation(context: Context, layoutRes: Int): BottomSheetDialog {
        val dialog = BottomSheetDialog(context)
        dialog.setContentView(layoutRes)
        dialog.show()
        return dialog
    }
    // check true and false internet phone device
    fun isNetworkConnected(): Boolean {
        //1
        val connectivityManager =
            activityB().getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        //2
        val activeNetwork = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            connectivityManager.activeNetwork
        } else {
            TODO("VERSION.SDK_INT < M")
        }
        //3
        val networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)
        //4
        return networkCapabilities != null && networkCapabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)

    }
    // base navigation menu recycleview adapter item
    fun initRecycleViewNavigationMenu(
        recyclerView: RecyclerView?,
        list: ArrayList<ModelNavigation>,
    ) {
        adapterFunBaseDefult<ModelNavigation, ItemRecycleViewNavigationViewBinding>(recyclerView = recyclerView,
            list,
            LinearLayoutManager(activityB(), LinearLayoutManager.VERTICAL, false)).apply {
            expressionViewHolderBinding = { eachItem, viewBinding ->
                viewBinding.icon.setBackgroundResource(eachItem.icon)
                viewBinding.txtName.text = eachItem.name
                viewBinding.root.setOnClickListener {
                    when (eachItem.name) {
                        "ویرایش حساب کاربری" -> {
                            startActivity(Intent(activityB(), AccountActivity::class.java))
                        }
                        "تغییر رمز ورود" -> {
                            startActivity(Intent(activityB(), ChangePasswordActivity::class.java))
                        }
                        "ثبت تیکت" -> {
                        }
                        "پیام ها" -> {
                            //   startActivity(Intent(activityB(), MessageActivity::class.java))
                        }
                        "پشتیبانی" -> {
                        }
                        "خروج از حساب کاربری" -> {
                            sharedPref.clearAllData()
                            DynamicToast.makeSuccess(activityB(), "باموفقت خارح شدین").show()
                            val _intent = Intent(activityB(), LoginActivity::class.java)
                            startActivity(_intent)
                            finish()
                        }
                    }
                }
            }
            expressionOnCreateViewHolder = { viewGroup ->
                ItemRecycleViewNavigationViewBinding.inflate(
                    LayoutInflater.from(viewGroup.context),
                    viewGroup,
                    false
                )
            }
        }
    }

    fun uploadFileImageToServer(url: Uri): MultipartBody.Part {
        val fileDir = applicationContext.filesDir
        val file = File(fileDir, "image.png")
        val inputStream = url.let { contentResolver.openInputStream(it) }
        val outputStream = FileOutputStream(file)
        inputStream!!.copyTo(outputStream)
        val requestBody = file.asRequestBody("image/*".toMediaTypeOrNull())
        val part =
            MultipartBody.Part.createFormData("profile_picture", file.name, requestBody)
        return part
    }

}