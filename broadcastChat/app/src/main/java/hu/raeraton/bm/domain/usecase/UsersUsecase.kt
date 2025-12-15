package hu.raeraton.bm.domain.usecase

import hu.raeraton.bm.data.users.UserEntity
import hu.raeraton.bm.data.users.UserInfo
import hu.raeraton.bm.data.users.UsersRepo
import hu.raeraton.bm.data.users.asUserEntity
import hu.raeraton.bm.data.users.asUserInfo
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

class UsersUsecase(
    val repo: UsersRepo
) {


     suspend fun getAll(): Result<List<UserInfo>>{
         return try {
             Result.success(
                 repo.getAll().first().map { it.asUserInfo() }
             )
         }catch (e: Exception){
             Result.failure(e)
         }
    }

    suspend fun getById(id: Int): Result<UserInfo>{
        return try {
            Result.success(
                repo.getById(id).first().asUserInfo()
            )
        }catch (e: Exception){
            Result.failure(e)
        }
    }


    suspend fun insert( user: UserInfo){
        repo.insert(user.asUserEntity())
    }

    suspend fun update(user: UserInfo){
        repo.update(user.asUserEntity())
    }
    suspend fun delete(id: Int){
        repo.delete(id)
    }


}