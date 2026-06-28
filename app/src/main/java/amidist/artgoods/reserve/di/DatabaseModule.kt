package amidist.artgoods.reserve.di

import androidx.room.Room
import amidist.artgoods.reserve.data.database.SKQKTDatabase
import org.koin.dsl.module

private const val DB_NAME = "skqkt_db"

val databaseModule = module {
    single {
        Room.databaseBuilder(
            context = get(),
            klass = SKQKTDatabase::class.java,
            name = DB_NAME
        ).build()
    }

    single { get<SKQKTDatabase>().cartItemDao() }

    single { get<SKQKTDatabase>().orderDao() }
}