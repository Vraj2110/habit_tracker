package com.example.habit_tracker.presentation.data.roomdatabase

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.habit_tracker.presentation.data.entity.User

@Database(entities = [User::class], version = 1)
abstract class Appdatabase : RoomDatabase(){

    abstract fun userdao(): UserDao

    companion object{

        @Volatile
        private var INSTANCE: Appdatabase? = null

        fun getDatabase(context: Context): Appdatabase{
            return INSTANCE ?: synchronized(lock = this
            ){
                Room.databaseBuilder(
                    context.applicationContext,
                    klass = Appdatabase::class.java,
                    name = "app_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}