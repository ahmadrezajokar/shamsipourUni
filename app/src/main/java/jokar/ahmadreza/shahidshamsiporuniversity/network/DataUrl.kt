package jokar.ahmadreza.shahidshamsiporuniversity.network

class DataUrl   {
    companion object {
        const val BASE_URL = "http://185.231.59.187:8000"
        const val login = "/api/account-auth/login/"
        const val infoAccount = "/api/account/info/"
        const val noBat = "/api/turn/create/"
        const val noBatReserved = "/api/turn/"
        const val message = "/api/message/"
        const val change_password = "/api/account-auth/change-password/"
        const val photoUpdate = "/api/account/info/"
       // const val Base_photo = "http://185.231.59.187:8000"
    }
}