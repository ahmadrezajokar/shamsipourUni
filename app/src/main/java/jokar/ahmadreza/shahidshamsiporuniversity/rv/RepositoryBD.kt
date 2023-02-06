package jokar.ahmadreza.shahidshamsiporuniversity.rv

import jokar.ahmadreza.shahidshamsiporuniversity.model.*
import jokar.ahmadreza.shahidshamsiporuniversity.network.BaseDataSource
import jokar.ahmadreza.shahidshamsiporuniversity.network.NetworkResult
import jokar.ahmadreza.shahidshamsiporuniversity.network.RemoteData
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import okhttp3.MultipartBody
import javax.inject.Inject


class RepositoryBD @Inject constructor(
    private val remoteData: RemoteData
) : BaseDataSource() {


    suspend fun fetchLogin(loginModel: LoginModel) = remoteData.findCheckLogin(loginModel)

    suspend fun fetchNoBat(noBatModel: NoBatModel) = remoteData.fetchNoBat(noBatModel)

    suspend fun fetchUpdateInfo(uInfoAccountModel: UInfoAccountModel) =
        remoteData.fetchUpdateInfo(uInfoAccountModel)

    suspend fun findInfoAccount(): Flow<NetworkResult<InfoAccountModel>?> {
        return flow<NetworkResult<InfoAccountModel>> {
            safeApiCall { remoteData.findInfoAccount() }?.let { emit(it) }
        }.flowOn(Dispatchers.IO)
    }

    suspend fun findNoBatReserved(): Flow<NetworkResult<List<TaskModerModel>>?> {
        return flow<NetworkResult<List<TaskModerModel>>> {
            safeApiCall { remoteData.findNoBatReserved() }?.let { it -> emit(it) }
        }.flowOn(Dispatchers.IO)
    }

    suspend fun findMessage(): Flow<NetworkResult<List<MessageModel>>> {
        return flow<NetworkResult<List<MessageModel>>> {
            safeApiCall { remoteData.findMessage() }?.let { emit(it) }
        }.flowOn(Dispatchers.IO)
    }

    suspend fun fetchChangePassword(changePasswordModel: ChangePasswordModel) =
        remoteData.fetchChangePassword(changePasswordModel)

    suspend fun fetchDoneNoBatReserved(doneNoBatModel: DoneNoBatModel) =
        remoteData.fetchDoneNoBatReserved(doneNoBatModel)

    suspend fun fetchPhotoUpdate(profileAvatar: MultipartBody.Part) =
        remoteData.fetchPhotoUpdate(profileAvatar)

    suspend fun fetchMessage(messageModel: MessageModel) =
        remoteData.fetchMessage(messageModel)


}