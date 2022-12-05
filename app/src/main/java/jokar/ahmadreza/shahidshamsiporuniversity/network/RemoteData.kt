package jokar.ahmadreza.shahidshamsiporuniversity.network

import jokar.ahmadreza.shahidshamsiporuniversity.model.ChangePasswordModel
import jokar.ahmadreza.shahidshamsiporuniversity.model.LoginModel
import jokar.ahmadreza.shahidshamsiporuniversity.model.NoBatModel
import jokar.ahmadreza.shahidshamsiporuniversity.model.UInfoAccountModel
import okhttp3.MultipartBody
import javax.inject.Inject

class RemoteData @Inject constructor(private val api: Api) : BaseDataSource() {

    suspend fun findCheckLogin(loginModel:LoginModel) = api.fetchCheckLogin(loginModel)
    suspend fun fetchNoBat(noBatModel: NoBatModel) = api.fetchNoBat(noBatModel)
    suspend fun fetchUpdateInfo(uInfoAccountModel: UInfoAccountModel) = api.fetchUpdateInfo(uInfoAccountModel)
    suspend fun findInfoAccount() = api.findInfoAccount()
    suspend fun fetchChangePassword(changePasswordModel: ChangePasswordModel) = api.fetchChangePassword(changePasswordModel)
    suspend fun fetchPhotoUpdate(profileAvatar: MultipartBody.Part) = api.fetchPhotoUpdate(profileAvatar)
}