package amidist.artgoods.reserve.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import amidist.artgoods.reserve.data.dao.CartItemDao
import amidist.artgoods.reserve.data.dao.OrderDao
import amidist.artgoods.reserve.data.database.converter.Converters
import amidist.artgoods.reserve.data.entity.CartItemEntity
import amidist.artgoods.reserve.data.entity.OrderEntity

@Database(
    entities = [CartItemEntity::class, OrderEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class SKQKTDatabase : RoomDatabase() {

    abstract fun cartItemDao(): CartItemDao

    abstract fun orderDao(): OrderDao
}