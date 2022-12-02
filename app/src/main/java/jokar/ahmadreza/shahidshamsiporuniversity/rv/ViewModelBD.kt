package jokar.ahmadreza.shahidshamsiporuniversity.rv

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import jokar.ahmadreza.shahidshamsiporuniversity.model.ChangePasswordModel
import jokar.ahmadreza.shahidshamsiporuniversity.model.InfoAccountModel
import jokar.ahmadreza.shahidshamsiporuniversity.model.LoginModel
import jokar.ahmadreza.shahidshamsiporuniversity.model.UInfoAccountModel
import jokar.ahmadreza.shahidshamsiporuniversity.network.NetworkResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import okhttp3.MultipartBody
import javax.inject.Inject


@HiltViewModel
class ViewModelBD @Inject constructor
    (
    private val repositoryBD: RepositoryBD,
) : ViewModel() {

    suspend fun findALLDataLogin(loginModel: LoginModel) = repositoryBD.fetchLogin(loginModel)

    suspend fun fetchUpdateInfo(uInfoAccountModel: UInfoAccountModel) =
        repositoryBD.fetchUpdateInfo(uInfoAccountModel)

    private val _response: MutableLiveData<NetworkResult<InfoAccountModel>?> = MutableLiveData()
    val response: MutableLiveData<NetworkResult<InfoAccountModel>?> = _response
    fun findInfoAccount() = viewModelScope.launch {
        repositoryBD.findInfoAccount().collect { values -> _response.value = values }
    }

    suspend fun findChangePassword(changePasswordModel: ChangePasswordModel) =
        repositoryBD.fetchChangePassword(changePasswordModel)

    fun fetchPhotoUpdate(profileAvatar: MultipartBody.Part) =
        viewModelScope.launch(Dispatchers.IO) {
            repositoryBD.fetchPhotoUpdate(profileAvatar)
        }


}