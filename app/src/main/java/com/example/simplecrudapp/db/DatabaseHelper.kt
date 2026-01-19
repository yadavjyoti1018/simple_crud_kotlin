package com.example.simplecrudapp.db


import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.util.Log
import com.example.simplecrudapp.model.Note

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "notes.db"
        private const val DATABASE_VERSION = 1

        private const val TABLE_NAME = "notes"
        private const val COL_ID = "id"
        private const val COL_TITLE = "title"
        private const val COL_DESC = "description"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createTable = """
            CREATE TABLE $TABLE_NAME (
                $COL_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_TITLE TEXT,
                $COL_DESC TEXT
            )
        """
        db.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }

    fun insertNote(note: Note): Long {
        val db = writableDatabase
        val values = ContentValues()
        values.put(COL_TITLE, note.title)
        values.put(COL_DESC, note.description)
        Log.d("DB_TEST", "Inserting note: $note")
        val result = db.insert(TABLE_NAME, null, values)
        Log.d("DB_TEST", "Insert result rowId = $result")
        return result

    }

    fun getAllNotes(): ArrayList<Note> {
        val notes = ArrayList<Note>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM notes", null)

        if (cursor.moveToFirst()) {
            do {
                val note = Note(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2)
                )
                notes.add(note)

                android.util.Log.d("DB_TEST", "Note loaded: ${note.title}")
            } while (cursor.moveToNext())
        }

        cursor.close()
        return notes
    }

    fun updateNote(note: Note): Int {
        val db = writableDatabase
        val values = ContentValues()
        values.put(COL_TITLE, note.title)
        values.put(COL_DESC, note.description)

        return db.update(
            TABLE_NAME,
            values,
            "$COL_ID=?",
            arrayOf(note.id.toString())
        )
    }

    fun deleteNote(id: Int): Int {
        val db = writableDatabase
        return db.delete(
            TABLE_NAME,
            "$COL_ID=?",
            arrayOf(id.toString())
        )
    }
}
