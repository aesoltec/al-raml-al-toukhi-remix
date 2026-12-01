package com.example.data

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

/**
 * Migration de la base de données de l'encyclopédie géomantique de la version 1 à la version 2.
 *
 * Ajoute les champs suivants à la table GeomanticFigureEntity :
 * - simpleExplanation : Explication simplifiée pour les débutants
 * - detailedDescription : Description détaillée
 * - visualRepresentation : Représentation visuelle (points • et ••)
 * - isFavorite : Marque si la figure est un favori
 */
val MIGRATION_1_2 = object : Migration(1, 2) {
  override fun migrate(database: SupportSQLiteDatabase) {
    database.execSQL("ALTER TABLE geomantic_figures ADD COLUMN simpleExplanation TEXT NOT NULL DEFAULT ''")
    database.execSQL("ALTER TABLE geomantic_figures ADD COLUMN detailedDescription TEXT NOT NULL DEFAULT ''")
    database.execSQL("ALTER TABLE geomantic_figures ADD COLUMN visualRepresentation TEXT NOT NULL DEFAULT ''")
    database.execSQL("ALTER TABLE geomantic_figures ADD COLUMN isFavorite INTEGER NOT NULL DEFAULT 0")
  }
}
