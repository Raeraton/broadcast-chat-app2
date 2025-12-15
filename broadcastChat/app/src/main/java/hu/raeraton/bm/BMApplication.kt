package hu.raeraton.bm

import android.app.Application
import androidx.room.Room
import hu.raeraton.bm.data.users.UsersDatabase
import hu.raeraton.bm.data.users.UsersRepo
import kotlin.jvm.java

class BMApplication: Application() {

    companion object{
        private lateinit var usersDatabase: UsersDatabase
        lateinit var usersRepo: UsersRepo
    }

    override fun onCreate() {
        super.onCreate()

        usersDatabase = Room.databaseBuilder(
            applicationContext,
            UsersDatabase::class.java,
            "users_database"
        ).fallbackToDestructiveMigrationOnDowngrade(false).build()
        usersRepo = UsersRepo( usersDatabase.dao )

    }

}