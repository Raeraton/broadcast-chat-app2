package hu.raeraton.bm.data.users

import androidx.room.Database
import androidx.room.InvalidationTracker
import androidx.room.RoomDatabase

@Database( entities = [UserEntity::class], version = 1 )
abstract class UsersDatabase : RoomDatabase(){
    abstract val dao: UsersDao
}