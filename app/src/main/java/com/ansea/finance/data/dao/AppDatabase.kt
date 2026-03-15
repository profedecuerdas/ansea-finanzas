package com.ansea.finance.data.dao

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.ansea.finance.data.entity.*
import com.ansea.finance.data.DatabaseImporter
import kotlinx.coroutines.GlobalScope

@Database(
    entities = [
        Deudor::class,
        DeudaItem::class,
        Abono::class,
        MovimientoCaja::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    
    abstract fun deudorDao(): DeudorDao
    abstract fun deudaItemDao(): DeudaItemDao
    abstract fun abonoDao(): AbonoDao
    abstract fun movimientoCajaDao(): MovimientoCajaDao
    
    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null
        
        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "ansea_finance_database"
                )
                .fallbackToDestructiveMigration()
                .addCallback(DatabaseImporter(context.applicationContext, GlobalScope).prepopulateCallback)
                .build()
                
                INSTANCE = instance
                instance
            }
        }
    }
}
