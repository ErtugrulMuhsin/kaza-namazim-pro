package com.kazanamazim.pro.data

import android.content.Context
import androidx.room.*
import kotlinx.coroutines.flow.Flow
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Entity(tableName = "kaza_table")
data class KazaNamaz(
    @PrimaryKey val id: Int = 1,
    val sabah: Int = 0,
    val ogle: Int = 0,
    val ikindi: Int = 0,
    val aksam: Int = 0,
    val yatsi: Int = 0,
    val vitir: Int = 0,
    val sabah_k: Int = 0,
    val ogle_k: Int = 0,
    val ikindi_k: Int = 0,
    val aksam_k: Int = 0,
    val yatsi_k: Int = 0,
    val vitir_k: Int = 0
)

@Dao
interface KazaDao {
    @Query("SELECT * FROM kaza_table WHERE id = 1")
    fun getKaza(): Flow<KazaNamaz?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertKaza(kaza: KazaNamaz)

    @Update
    suspend fun updateKaza(kaza: KazaNamaz)
}

@Database(entities = [KazaNamaz::class], version = 2, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun kazaDao(): KazaDao

    companion object {
        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE kaza_table ADD COLUMN sabah_k INTEGER NOT NULL DEFAULT 0")
                db.execSQL("ALTER TABLE kaza_table ADD COLUMN ogle_k INTEGER NOT NULL DEFAULT 0")
                db.execSQL("ALTER TABLE kaza_table ADD COLUMN ikindi_k INTEGER NOT NULL DEFAULT 0")
                db.execSQL("ALTER TABLE kaza_table ADD COLUMN aksam_k INTEGER NOT NULL DEFAULT 0")
                db.execSQL("ALTER TABLE kaza_table ADD COLUMN yatsi_k INTEGER NOT NULL DEFAULT 0")
                db.execSQL("ALTER TABLE kaza_table ADD COLUMN vitir_k INTEGER NOT NULL DEFAULT 0")
            }
        }
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "kaza_database"
                )
                .addMigrations(MIGRATION_1_2)
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
