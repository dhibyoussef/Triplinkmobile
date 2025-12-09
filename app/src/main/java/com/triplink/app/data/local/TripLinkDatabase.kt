import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.triplink.app.data.local.DestinationDao
import com.triplink.app.data.local.ListTypeConverter
import com.triplink.app.data.local.TokenDao
import com.triplink.app.data.local.UserDao
import com.triplink.app.utils.Constants
import com.triplink.app.data.model.User
import com.triplink.app.data.model.Destination
import com.triplink.app.data.local.Token



@Database(
    entities = [User::class, Destination::class, Token::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(ListTypeConverter::class)
abstract class TripLinkDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun destinationDao(): DestinationDao
    abstract fun tokenDao(): TokenDao

    companion object {
        @Volatile
        private var instance: TripLinkDatabase? = null

        fun getInstance(context: Context): TripLinkDatabase {
            return instance ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    TripLinkDatabase::class.java,
                    Constants.DATABASE_NAME
                ).build().also { instance = it }
            }
        }
    }
}
