import android.annotation.SuppressLint
import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class MyDatabase(context: Context) :
        SQLiteOpenHelper(context, MyDatabase.DATABASE_NAME, null, MyDatabase.DATABASE_VERSION) {

        override fun onCreate(p0: SQLiteDatabase?) {
            p0!!.execSQL(DATABASE_CREATE)

        }


        override fun onUpgrade(p0: SQLiteDatabase?, p1: Int, p2: Int) {
            p0!!.execSQL("DROP TABLE IF EXISTS $DATABASE_TABLE_NAME")
            onCreate(p0)
        }

        companion object {
            val KEY_ID="_ID"
            val P_NAME="NAME"
            val P_QUANTITY="QUANTITY"
            val DATABASE_TABLE_NAME="products"

            private val DATABASE_NAME="data.db"
            private val DATABASE_VERSION=1

            private val DATABASE_CREATE=
                "CREATE TABLE $DATABASE_TABLE_NAME ($KEY_ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "$P_NAME TEXT NOT NULL, " +
                        "$P_QUANTITY INTEGER);"
        }

        fun addProduct(p:Product) {
            val db=this.writableDatabase
            val values=ContentValues()
            values.put(P_NAME,p.name)
            values.put(P_QUANTITY,p.q )
            db.insert(DATABASE_TABLE_NAME, null, values)
            db.close()
        }

        fun deleteProduct(p: Product): Int {
            val db=writableDatabase

            db.execSQL("delete from $DATABASE_TABLE_NAME where $P_NAME=\"${p.name}\";")

            val cursor=db.rawQuery("SELECT changes()", null)
            var count=0
            if (cursor.moveToFirst()) {
                count=cursor.getInt(0)
            }
            cursor.close()

            return count
        }

        @SuppressLint("Range")
        fun findProduct(p: Product): MyDatabase<String> {
            var dbString: MyDatabase<String>
            val db=writableDatabase
            val query="select * from $DATABASE_TABLE_NAME where $P_NAME=\"${p.name}\";"

            val c=db.rawQuery(query, null)
            dbString=Array<String>(c.count) { "" }
            c.moveToFirst()

            while (!c.isAfterLast) {
                for (i in dbString.indices)
                    if (c.getString(c.getColumnIndex(KEY_ID)) != null && c.getString(c.getColumnIndex(
                            P_NAME)) != null && c.getString(c.getColumnIndex(
                            P_QUANTITY)) != null
                    ) {

                        dbString[i]+=c.getString(c.getColumnIndex(KEY_ID)) + "_ " + c.getString(c.getColumnIndex(
                            P_NAME)) + " , " + c.getString(c.getColumnIndex(P_QUANTITY))
                    }
                c.moveToNext()
            }

            c.close()
            return dbString


        }

        @SuppressLint("Range")
        fun databaseToString(): MyDatabase<String> {
            var dbString: MyDatabase<String>
            val db=writableDatabase
            val query="select * from $DATABASE_TABLE_NAME where 1"

            val c=db.rawQuery(query, null)
            dbString=Array<String>(c.count) { "" }
            c.moveToFirst()

            while (!c.isAfterLast) {
                for (i in dbString.indices) {
                    if (c.getString(c.getColumnIndex(KEY_ID)) != null && c.getString(c.getColumnIndex(
                            P_NAME)) != null && c.getString(c.getColumnIndex(
                            P_QUANTITY)) != null
                    ) {

                        dbString[i]+=c.getString(c.getColumnIndex(KEY_ID)) + "_ " + c.getString(c.getColumnIndex(
                            P_NAME)) + " , " + c.getString(c.getColumnIndex(P_QUANTITY))
                    }
                    c.moveToNext()
                }
            }
            c.close()
            return dbString
        }

    }
class Product(var name: String?, var q: Int?) {}