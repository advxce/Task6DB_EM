package com.example.task6db_em.data.migrations

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

val MIGRATION_4_5 = object : Migration(4,5){
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL("""
            CREATE TABLE IF NOT EXISTS bouquet_new(
            `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, 
            `bouquetName` TEXT NOT NULL, 
            `countBouquetInOrder` INTEGER NOT NULL DEFAULT 1, 
            `price` INTEGER ,
            `craftPaper` INTEGER NOT NULL DEFAULT 0)
        """.trimIndent())

        db.execSQL("""
            INSERT INTO bouquet_new(`id`,`bouquetName`,`countBouquetInOrder`,`price`,`craftPaper`)
            SELECT `id`,`bouquetName`,`countBouquetInOrder`,`price`,`craftPaper` FROM bouquet
        """.trimIndent())

        db.execSQL("DROP TABLE bouquet")

        db.execSQL("ALTER TABLE bouquet_new RENAME TO bouquet")
    }
}