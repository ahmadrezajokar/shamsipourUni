package jokar.ahmadreza.shahidshamsiporuniversity.baseui

import android.Manifest
import android.animation.ValueAnimator
import android.animation.ValueAnimator.INFINITE
import android.content.Context
import android.content.pm.PackageManager
import android.location.LocationManager
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Build
import android.os.Bundle
import android.transition.TransitionInflater
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.ViewTreeObserver
import android.view.animation.BounceInterpolator
import android.view.animation.DecelerateInterpolator
import android.widget.ArrayAdapter
import androidx.activity.OnBackPressedCallback
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresPermission
import androidx.appcompat.widget.AppCompatSpinner
import androidx.core.app.ActivityCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewbinding.ViewBinding
import com.aghajari.rlottie.AXrLottie
import com.aghajari.rlottie.AXrLottieDrawable
import com.aghajari.rlottie.AXrLottieImageView
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.tasks.CancellationTokenSource
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.journeyapps.barcodescanner.ScanContract
import com.journeyapps.barcodescanner.ScanIntentResult
import com.journeyapps.barcodescanner.ScanOptions
import jokar.ahmadreza.shahidshamsiporuniversity.R
import jokar.ahmadreza.shahidshamsiporuniversity.adapterbase.AdapterBase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import xyz.schwaab.avvylib.AvatarView
import xyz.schwaab.avvylib.animation.AvatarViewAnimationOrchestrator
import xyz.schwaab.avvylib.animation.AvatarViewAnimator


typealias Inflate<T> = (LayoutInflater, ViewGroup?, Boolean) -> T

abstract class FragmentBase<VB : ViewBinding>(private val inflate: Inflate<VB>) : Fragment() {
    private var _binding: VB? = null
    val binding get() = _binding
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        _binding = inflate.invoke(inflater, container, false)
        init()
        event()
        return binding?.root
    }

    fun transitionInflaterPageSlide() {
        val inf = TransitionInflater.from(requireContext())
        exitTransition = inf.inflateTransition(R.transition.slide)
    }

    fun transitionInflaterPageFade() {
        val inf = TransitionInflater.from(requireContext())
        exitTransition = inf.inflateTransition(R.transition.fade)
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }

    abstract fun init()
    abstract fun event()

    fun animationLottie(lottieViewProfile: AXrLottieImageView, fileNameJson: String) {
        lifecycleScope.launch(Dispatchers.IO) {
            AXrLottie.init(context)
            AXrLottie.init(context)
            lottieViewProfile.lottieDrawable =
                AXrLottieDrawable.fromAssets(requireContext(), fileNameJson).setSize(1000, 1000)
                    .setSpeed(2f).build()
            lottieViewProfile.playAnimation()
        }
    }

    fun initAnimationProfileAvatar(profileAvatarView: AvatarView) {
        val archesExpansion = object : AvatarViewAnimator {
            override val baseAnimator = ValueAnimator.ofFloat(3f, 10f).apply {
                duration = 500L
                interpolator = DecelerateInterpolator()
            }

            override fun onValueUpdate(animatorInterface: AvatarView.AnimatorInterface) {
                val animatedValue = baseAnimator.animatedValue as Float
                animatorInterface.updateAnimationState { currentState ->
                    currentState.copy(archesExpansionProgress = animatedValue)
                }
            }
        }
        val bouncingRotation = object : AvatarViewAnimator {
            override val baseAnimator = ValueAnimator.ofFloat(3f, 10f).apply {
                repeatCount = INFINITE
                duration = 3000L
                interpolator = BounceInterpolator()
            }

            override fun onValueUpdate(animatorInterface: AvatarView.AnimatorInterface) {
                val animatedValue = baseAnimator.animatedValue as Float
                animatorInterface.updateAnimationState { currentState ->
                    currentState.copy(rotationProgress = animatedValue)
                }
            }
        }
        profileAvatarView.animationOrchestrator =
            AvatarViewAnimationOrchestrator(archesExpansion, bouncingRotation)
        profileAvatarView.isAnimating = true

    }

    fun dialogBottomNavigation(context: Context, layoutRes: Int): BottomSheetDialog {
        val dialog = BottomSheetDialog(context)
        dialog.setContentView(layoutRes)
        dialog.show()
        return dialog
    }

    fun isNetworkConnected(): Boolean {
        //1
        val connectivityManager =
            requireActivity().getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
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


    fun isLocation(): Boolean {
        val lm = requireContext().getSystemService(Context.LOCATION_SERVICE) as LocationManager
        var gps_enabled = false
        try {
            gps_enabled = lm.isProviderEnabled(LocationManager.GPS_PROVIDER)
        } catch (ex: Exception) {
        }
        return gps_enabled
    }

    fun requestPermissionLauncherLocation(
        context: Context, onRequestReceived: (LatLng) -> Unit
    ) {
        try {
            registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted: Boolean ->
                if (isGranted) {
                    statusCheck(context) {
                        if (it) {
                            configLocation(context, onReceived = { id ->
                                onRequestReceived(LatLng(id.latitude, id.longitude))
                            })

                        }
                    }
                } else {
                    Log.i("Permission: ", "Denied")
                }
            }.launch(Manifest.permission.ACCESS_FINE_LOCATION)
        } catch (e: Exception) {
        }
    }

    private fun configLocation(context: Context, onReceived: (LatLng) -> Unit) {
        val fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(context)
        if (ActivityCompat.checkSelfPermission(
                context, Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED || ActivityCompat.checkSelfPermission(
                context, Manifest.permission.ACCESS_COARSE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            receiveLocation(fusedLocationProviderClient, onLocationReceived = {
                onReceived(LatLng(it.latitude, it.longitude))
            })
        } else {
            receiveLocation(fusedLocationProviderClient, onLocationReceived = {
                onReceived(LatLng(it.latitude, it.longitude))
            })
        }
    }

    @RequiresPermission(allOf = [Manifest.permission.ACCESS_COARSE_LOCATION, Manifest.permission.ACCESS_FINE_LOCATION])
    fun receiveLocation(
        fusedLocationProviderClient: FusedLocationProviderClient,
        onLocationReceived: (LatLng) -> Unit
    ) {
        fusedLocationProviderClient.getCurrentLocation(100, CancellationTokenSource().token)
            .addOnSuccessListener {
                kotlin.runCatching {
                    onLocationReceived(LatLng(it.latitude, it.longitude))
                }
            }
    }

    private fun statusCheck(context: Context, getLocationCheck: (Boolean) -> Unit) {
        val manager = context.getSystemService(Context.LOCATION_SERVICE) as LocationManager?
        if (!manager!!.isProviderEnabled(LocationManager.GPS_PROVIDER)) {
            getLocationCheck(false)
        } else {
            getLocationCheck(true)
        }
    }

    fun onBackPressFragment(enabled: Boolean, handleOnBackPressed: () -> Unit) {
        requireActivity().onBackPressedDispatcher.addCallback(viewLifecycleOwner,
            object : OnBackPressedCallback(enabled) {
                override fun handleOnBackPressed() {
                    handleOnBackPressed()
                }
            })
    }

    fun onBackPress() {
        activity?.onBackPressed()
    }


    fun <T> spinnerAppCompatConfig(
        layoutSpinnerDropdownItem: Int,
        spinner: AppCompatSpinner, list: ArrayList<T>
    ) {
        val arrayAdapter =
            ArrayAdapter(requireContext(), layoutSpinnerDropdownItem, list)
        spinner.adapter = arrayAdapter
    }


    private fun barcodeLauncher(onResult: (result: ScanIntentResult?) -> Unit) {
        registerForActivityResult(
            ScanContract()
        ) { result ->
            onResult(result)
        }.launch(ScanOptions())
    }

    fun <T : Any> initiate(obj: T) = obj


    fun <M : Any, VB : ViewBinding> adapterFunBaseDefult(
        recyclerView: RecyclerView?,
        list: ArrayList<M>,
        manager: LinearLayoutManager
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

    fun <M : Any, VB : ViewBinding> adapterFunBaseAnimation(
        recyclerView: RecyclerView?, list: ArrayList<M>, manager: LinearLayoutManager
    ): AdapterBase<M, VB> {
        val s = initiate(AdapterBase<M, VB>()).apply {
            list.let { it1 -> listOfItems?.addAll(it1) }
        }
        binding?.apply {
            recyclerView?.layoutManager = manager
            recyclerView?.adapter = s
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

}