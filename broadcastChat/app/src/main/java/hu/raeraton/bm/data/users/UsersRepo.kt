package hu.raeraton.bm.data.users

import kotlinx.coroutines.flow.Flow

class UsersRepo(
    private val dao: UsersDao
) {

    suspend fun insert( user: UserEntity ){
        dao.insertUser(user)
    }

    fun getAll(): Flow<List<UserEntity>>{
        return dao.getAllUsers()
    }

    fun getById(id: Int): Flow<UserEntity>{
        return dao.getUserById(id)
    }

    suspend fun update(user: UserEntity){
        dao.updateUser(user)
    }

    suspend fun delete(id: Int){
        dao.deleteUser(id)
    }

}