package jokar.ahmadreza.shahidshamsiporuniversity.rv

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import jokar.ahmadreza.shahidshamsiporuniversity.model.*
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


    suspend fun fetchNoBat(noBatModel: NoBatModel) = repositoryBD.fetchNoBat(noBatModel)

    suspend fun fetchUpdateInfo(uInfoAccountModel: UInfoAccountModel) =
        repositoryBD.fetchUpdateInfo(uInfoAccountModel)

    private val _response: MutableLiveData<NetworkResult<InfoAccountModel>?> = MutableLiveData()
    val response: MutableLiveData<NetworkResult<InfoAccountModel>?> = _response
    fun findInfoAccount() = viewModelScope.launch {
        repositoryBD.findInfoAccount().collect { values -> _response.value = values }
    }

    private val _responseNoBatReserved: MutableLiveData<NetworkResult<List<TaskModerModel>>?> =
        MutableLiveData()
    val responseNoBatReserved: MutableLiveData<NetworkResult<List<TaskModerModel>>?> =
        _responseNoBatReserved

    fun findNoBatReserved() = viewModelScope.launch {
        repositoryBD.findNoBatReserved().collect { values -> _responseNoBatReserved.value = values }
    }

    suspend fun fetchDoneNoBatReserved(doneNoBatModel: DoneNoBatModel) =
        repositoryBD.fetchDoneNoBatReserved(doneNoBatModel)


    private val _responseMessage: MutableLiveData<NetworkResult<List<MessageModel>>?> =
        MutableLiveData()
    val responseMessage: MutableLiveData<NetworkResult<List<MessageModel>>?> = _responseMessage
    fun findMessage() = viewModelScope.launch {
        repositoryBD.findMessage().collect { values -> _responseMessage.value = values }
    }

    suspend fun findChangePassword(changePasswordModel: ChangePasswordModel) =
        repositoryBD.fetchChangePassword(changePasswordModel)

    fun fetchPhotoUpdate(profileAvatar: MultipartBody.Part) =
        viewModelScope.launch(Dispatchers.IO) {
            repositoryBD.fetchPhotoUpdate(profileAvatar)
        }

    suspend fun fetchMessage(messageModel: MessageModel) =  repositoryBD.fetchMessage(messageModel)


}