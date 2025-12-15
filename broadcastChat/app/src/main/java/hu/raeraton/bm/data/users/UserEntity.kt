package hu.raeraton.bm.data.users

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity( tableName = "users_table" )
data class UserEntity(
    @PrimaryKey(autoGenerate = true) val id: Int?=null,
    val name: String,
    val passwordHash: String,
    val publicKey: String,
    val privateKey: String,
    val numberN: String,
)

fun UserEntity.asUserInfo(): UserInfo = UserInfo(
    id = id!!,
    name = name,
    passwordHash = passwordHash,
    publicKey = publicKey,
    privateKey = privateKey,
    numberN = numberN
)

fun UserInfo.asUserEntity(): UserEntity = UserEntity(
    name = name,
    passwordHash = passwordHash,
    publicKey = publicKey,
    privateKey = privateKey,
    numberN = numberN
)