package hu.raeraton.bm.data.users

data class UserInfo(
    val id: Int,
    val name: String,
    val passwordHash: String,
    val publicKey: String,
    val privateKey: String,
    val numberN: String,
)
