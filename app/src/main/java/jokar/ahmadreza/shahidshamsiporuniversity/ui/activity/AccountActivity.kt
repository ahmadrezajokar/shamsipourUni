package jokar.ahmadreza.shahidshamsiporuniversity.ui.activity

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.net.Uri
import android.os.Build
import android.provider.MediaStore
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.cardview.widget.CardView
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.pranavpandey.android.dynamic.toasts.DynamicToast
import dagger.hilt.android.AndroidEntryPoint
import jokar.ahmadreza.shahidshamsiporuniversity.R
import jokar.ahmadreza.shahidshamsiporuniversity.baseui.ActivityBase
import jokar.ahmadreza.shahidshamsiporuniversity.databinding.ActivityAccountBinding
import jokar.ahmadreza.shahidshamsiporuniversity.model.InfoAccountModel
import jokar.ahmadreza.shahidshamsiporuniversity.model.UInfoAccountModel
import jokar.ahmadreza.shahidshamsiporuniversity.network.DataUrl
import jokar.ahmadreza.shahidshamsiporuniversity.network.NetworkResult
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.*


@AndroidEntryPoint
class AccountActivity : ActivityBase<ActivityAccountBinding>(R.layout.activity_account) {

    var boolean = false
    var serverBoolean = true
    override fun activityB(): Activity = this@AccountActivity
    override fun init() {
        initConfigText()
    }

    private fun initConfigText() {
        binding?.apply {
            txtToolbarEdit.text = "حساب کاربری"
        }
    }

    override fun onResume() {
        super.onResume()
        updateInfo()
    }

    private fun updateInfo() {
        lifecycleScope.launch {
            if (serverBoolean == true){
                DynamicToast.make(this@AccountActivity, "در حال دریافت اطلاعات...").show()
            }
            delay(1000)
            if (binding?.editName?.text.toString().isEmpty() &&
                binding?.editLastName?.text.toString().isEmpty() &&
                binding?.editNumberPhone?.text.toString().isEmpty() &&
                binding?.editNationalNumber?.text.toString().isEmpty() &&
                binding?.editTypeFiled?.text.toString().isEmpty() &&
                binding?.editCodeStudent?.text.toString().isEmpty() &&
                binding?.editEmail?.text.toString().isEmpty()
            ) {
                findInformationAccountServer()
            }
        }
    }

    override fun event() {
        binding?.apply {
            btnEditInformation.setOnClickListener {
                configServer()
            }
            edit.setOnClickListener {
                fetchEditAccount()
            }
            profileAvater.setOnClickListener {
                checkClickProfile()
            }
        }
    }

    private fun checkClickProfile() {
        if (boolean == true) {
            dialog()
        } else {
            DynamicToast.makeWarning(this@AccountActivity, "شما باید دکمه ویرایش را بزنید")
                .show()
        }
    }

    private fun fetchEditAccount() {
        DynamicToast.makeSuccess(this@AccountActivity, "در حالت ویرایش هستید").show()
        boolean = true
        binding?.btnEditInformation?.visibility = View.VISIBLE
        binding?.editName?.isEnabled = true
        binding?.editLastName?.isEnabled = true
        binding?.editNumberPhone?.isEnabled = true
        binding?.editEmail?.isEnabled = true
        binding?.txtToolbarEdit?.text = "ویرایش حساب کاربری"
    }

    private fun initFVBInfo(response: NetworkResult.Success<InfoAccountModel>) {
        binding?.editName?.setText(response.data?.first_name.toString())
        binding?.editLastName?.setText(response.data?.last_name.toString())
        binding?.editNumberPhone?.setText(response.data?.phone_number.toString())
        binding?.editNationalNumber?.setText(response.data?.national_number.toString())
        binding?.editTypeFiled?.setText(response.data?.field_study)
        binding?.editCodeStudent?.setText(response.data?.username.toString())
        binding?.editEmail?.setText(response.data?.email.toString())
        binding?.profileAvater?.let {
            Glide.with(applicationContext)
                .load(sharedPref.findProfilePicture().toString())
                .circleCrop()
                .into(it)
            checkEmplyEditText()
        }
    }

    private fun checkEmplyEditText() {

        if (binding?.editName?.text.toString()
                .isEmpty() or (binding?.editName?.text.toString() == "null")
        ) {
            binding?.editName?.setText("نام ثبت نشده است")
        }
        if (binding?.editLastName?.toString()
                ?.isEmpty() == true or (binding?.editLastName?.text.toString() == "null")
        ) {
            binding?.editLastName?.setText("نام خانوادگی ثبت نشده است")
        }
        if (binding?.editNumberPhone?.text.toString()
                .isEmpty() or (binding?.editNumberPhone?.text.toString() == "null")
        ) {
            binding?.editNumberPhone?.setText("شماره همراه ثبت نشده است")
        }
        if (binding?.editNationalNumber?.text.toString()
                .isEmpty() or (binding?.editNationalNumber?.text.toString() == "null")
        ) {
            binding?.editNationalNumber?.setText("کد ملی ثبت نشده است")
        }
        if (binding?.editTypeFiled?.text.toString().trim()
                .isEmpty() or (binding?.editTypeFiled?.text.toString() == "null")
        ) {
            binding?.editTypeFiled?.setText("رشته تحصیلی دانشجو ثبت نشده است")
        }
        if (binding?.editCodeStudent?.text.toString()
                .isEmpty() or (binding?.editCodeStudent?.text.toString() == "null")
        ) {
            binding?.editCodeStudent?.setText("شماره دانشجویی ثبت نشده است")
        }
        if (binding?.editEmail?.text.toString()
                .isEmpty() or (binding?.editEmail?.text.toString() == "null")
        ) {
            binding?.editEmail?.setText("ایمیل ثبت نشده است")
        }
        if (binding?.editSide?.text.toString()
                .isEmpty() or (binding?.editSide?.text.toString() == "null")
        ) {
            binding?.editSide?.setText("نوع اکانت ثبت نشده است")
        }
        if (binding?.editSide?.text.toString().trim() == "admin"
        ) {
            binding?.editSide?.setText("کارمند")
        } else {
            binding?.editSide?.setText("دانشجو")
        }
    }

    private fun dialog() {
        dialogBottomNavigation(this@AccountActivity, R.layout.layout_dialog_camera_gallery).apply {
            findViewById<CardView>(R.id.btn_camera).apply {
                this?.setOnClickListener {
                    camera()
                    dismiss()
                }
            }
            findViewById<CardView>(R.id.btn_Gallery).apply {
                this?.setOnClickListener {
                    gallery()
                    dismiss()
                }
            }
        }
    }
    private fun camera() {
        if (allPermissionsGranted()) {
            val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
            resultCamera.launch(intent)
        } else {
            ActivityCompat.requestPermissions(
                this, Camera.REQUIRED_PERMISSIONS, Camera.REQUEST_CODE_PERMISSIONS)
        }
    }

    private fun gallery() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (checkSelfPermission(Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED) {
                val permissions = arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE)
                requestPermissions(permissions, PERMISSION_CODE)
            } else {
                chooseImageGallery();
            }
        } else {
            chooseImageGallery();
        }
    }

    private fun uploadFile(file: MultipartBody.Part) {
        try {
            viewModel.fetchPhotoUpdate(file)
            serverBoolean = false
            findInformationAccountServer()
        } catch (e: IOException) {
            Log.e("ahmadreza", "ERR: $e")
        }
    }

    companion object {
        private val PERMISSION_CODE = 1001
    }

    private fun chooseImageGallery() {
        val intent = Intent(Intent.ACTION_PICK)
        intent.type = "image/*"
        resultLauncher.launch(intent)

    }

    override fun onRequestPermissionsResult(
        requestCode: Int, permissions: Array<String>,
        grantResults:
        IntArray,
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == RESULT_OK) {
            when (requestCode) {
                PERMISSION_CODE -> {
                    if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                        chooseImageGallery()
                    } else {
                        Toast.makeText(this, "Permission denied", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }

    private var resultCamera =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                val bitmap: Bitmap = result.data?.extras?.get("data") as Bitmap
                binding?.profileAvater?.setImageBitmap(bitmap)
                uploadCameraPictureServer(bitmap)
            }
        }

    private fun uploadCameraPictureServer(bitmap: Bitmap) {
        //create a file to write bitmap data
        val fileDir = applicationContext.filesDir
        val file = File(fileDir, "image.png")
        //Convert bitmap to byte array
        val bos: ByteArrayOutputStream = ByteArrayOutputStream()
        bitmap.compress(Bitmap.CompressFormat.PNG, 0 /*ignored for PNG*/, bos);
        val bitmapData: ByteArray = bos.toByteArray()

//write the bytes in file
        var fos: FileOutputStream? = null
        try {
            fos = FileOutputStream(file)
        } catch (e: FileNotFoundException) {
            e.printStackTrace();
        }
        try {
            fos?.write(bitmapData);
            fos?.flush();
            fos?.close();
        } catch (e: IOException) {
            e.printStackTrace()
        }
        uploadCameraFile(file)
    }

    private fun uploadCameraFile(file: File) {
        val requestBody = file.asRequestBody("image/*".toMediaTypeOrNull())
        val body: MultipartBody.Part =
            MultipartBody.Part.createFormData("profile_picture", file.name, requestBody)
        uploadFile(body)
    }

    private var resultLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                result.data?.data?.let {
                    uploadFile(uploadFileImageToServer(it))
                }
            }
        }

    private fun uploadFileImageToServer(data: Uri): MultipartBody.Part {
        val fileDir = applicationContext.filesDir
        val file = File(fileDir, "image.png")
        val inputStream = data.let { contentResolver.openInputStream(it) }
        val outputStream = FileOutputStream(file)
        inputStream!!.copyTo(outputStream)
        val requestBody = file.asRequestBody("image/*".toMediaTypeOrNull())
        val part =
            MultipartBody.Part.createFormData("profile_picture", file.name, requestBody)
        return part
    }

    private fun findInformationAccountServer() {
        viewModel.findInfoAccount()
        viewModel.response.observe(this) { response ->
            when (response) {
                is NetworkResult.Success -> {
                    saveServerDataInfoSharePre(response)
                    initFVBInfo(response)
                    if (serverBoolean == true) {
                        DynamicToast.makeSuccess(this@AccountActivity,
                            "اطلاعات با موفقیت دریافت شد").show()
                    }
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
    private fun configServer() {
        lifecycleScope.launch {
            if (viewModel.fetchUpdateInfo(UInfoAccountModel(
                    first_name = binding?.editName?.text.toString()
                        .trim(),
                    last_name = binding?.editLastName?.text.toString().trim(),
                    phone_number = binding?.editNumberPhone?.text.toString().trim().toLong()
                )).isSuccessful
            ) {
                serverBoolean = false
                binding?.btnEditInformation?.loadingSuccessful()
                binding?.btnEditInformation?.cancelLoading()
                findInformationAccountServer()
                DynamicToast.makeSuccess(this@AccountActivity, "با موفقیت تغییرات اعمال شد")
                    .show()
                boolean = false
                binding?.btnEditInformation?.visibility = View.GONE
                binding?.editName?.isEnabled = false
                binding?.editLastName?.isEnabled = false
                binding?.editNumberPhone?.isEnabled = false
                binding?.editEmail?.isEnabled = false
            } else {
                DynamicToast.makeError(this@AccountActivity,
                    " متاسفانه مشکلی پیش آمده")
                    .show()
                binding?.btnEditInformation?.loadingFailed()
            }
        }
    }

    private fun saveServerDataInfoSharePre(response: NetworkResult.Success<InfoAccountModel>) {
        sharedPref.saveInformationAccount(
            first_name = response.data?.first_name.toString(),
            last_name = response.data?.last_name.toString(),
            phone_number = response.data?.phone_number.toString(),
            last_login = response.data?.last_login.toString(),
            username = response.data?.username.toString(),
            email = response.data?.email.toString(),
            user_type = response.data?.user_type.toString(),
            field_study = response.data?.field_study.toString(),
            national_number = response.data?.national_number.toString(),
            profile_picture = DataUrl.Base_photo + response.data?.profile_picture.toString()
        )
    }

    private fun allPermissionsGranted() = Camera.REQUIRED_PERMISSIONS.all {
        ContextCompat.checkSelfPermission(
            baseContext, it) == PackageManager.PERMISSION_GRANTED
    }
}
