package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
  entities = [GeomanticFigureEntity::class],
  version = 2,
  exportSchema = false,
)
abstract class FigureEncyclopediaDatabase : RoomDatabase() {
  abstract fun geomanticFigureDao(): GeomanticFigureDao

  companion object {
    @Volatile private var instance: FigureEncyclopediaDatabase? = null

    /**
     * Migration de la version 1 à la version 2 :
     * Ajoute les champs simpleExplanation, detailedDescription, visualRepresentation et isFavorite.
     */
    val MIGRATION_1_2 = object : Migration(1, 2) {
      override fun migrate(database: SupportSQLiteDatabase) {
        database.execSQL("ALTER TABLE geomantic_figures ADD COLUMN simpleExplanation TEXT NOT NULL DEFAULT ''")
        database.execSQL("ALTER TABLE geomantic_figures ADD COLUMN detailedDescription TEXT NOT NULL DEFAULT ''")
        database.execSQL("ALTER TABLE geomantic_figures ADD COLUMN visualRepresentation TEXT NOT NULL DEFAULT ''")
        database.execSQL("ALTER TABLE geomantic_figures ADD COLUMN isFavorite INTEGER NOT NULL DEFAULT 0")
      }
    }

    fun getInstance(context: Context): FigureEncyclopediaDatabase =
      instance
        ?: synchronized(this) {
          instance
            ?: Room.databaseBuilder(
                context.applicationContext,
                FigureEncyclopediaDatabase::class.java,
                "al_raml_figures_encyclopedia.db",
              )
              .addMigrations(MIGRATION_1_2)
              .build()
              .also { instance = it }
        }
  }
}

