package com.example.task6db_em.data.migrations

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.task6db_em.data.entities.Bouquet

val MIGRATION_3_4 = object: Migration(3,4){
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL("ALTER TABLE ${Bouquet.BOUQUET_TABLE_NAME} ADD COLUMN price INTEGER NOT NULL DEFAULT 0")
        db.execSQL("ALTER TABLE ${Bouquet.BOUQUET_TABLE_NAME} ADD COLUMN craftPaper INTEGER NOT NULL DEFAULT 0")
    }
}