package hu.raeraton.bm.data.users

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface UsersDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser( user: UserEntity )

    @Query("SELECT * FROM users_table")
    fun getAllUsers(): Flow<List<UserEntity>>

    @Query("SELECT * FROM users_table WHERE id = :id")
    fun getUserById(id: Int): Flow<UserEntity>

    @Update
    suspend fun updateUser(user: UserEntity)

    @Query("DELETE FROM users_table WHERE id = :id")
    suspend fun deleteUser(id: Int)

}