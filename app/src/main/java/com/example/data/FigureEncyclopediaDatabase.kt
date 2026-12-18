package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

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
     * Migration de la version 1 à la version 2 définie une seule fois dans
     * FigureEncyclopediaMigration.kt (elle ajoute simpleExplanation, detailedDescription,
     * visualRepresentation et isFavorite).
     */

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

