package jokar.ahmadreza.shahidshamsiporuniversity.network

import jokar.ahmadreza.shahidshamsiporuniversity.model.*
import okhttp3.MultipartBody
import javax.inject.Inject

class RemoteData @Inject constructor(private val api: Api) : BaseDataSource() {

    suspend fun findCheckLogin(loginModel:LoginModel) = api.fetchCheckLogin(loginModel)
    suspend fun fetchNoBat(noBatModel: NoBatModel) = api.fetchNoBat(noBatModel)
    suspend fun fetchUpdateInfo(uInfoAccountModel: UInfoAccountModel) = api.fetchUpdateInfo(uInfoAccountModel)
    suspend fun findInfoAccount() = api.findInfoAccount()
    suspend fun findNoBatReserved() = api.findNoBatReserved()
    suspend fun findMessage() = api.findMessage()
    suspend fun fetchMessage(messageModel: MessageModel) = api.fetchMessage(messageModel)
    suspend fun fetchChangePassword(changePasswordModel: ChangePasswordModel) = api.fetchChangePassword(changePasswordModel)
    suspend fun fetchDoneNoBatReserved(doneNoBatModel: DoneNoBatModel) = api.fetchDoneNoBatReserved(doneNoBatModel)
    suspend fun fetchPhotoUpdate(profileAvatar: MultipartBody.Part) = api.fetchPhotoUpdate(profileAvatar)
}