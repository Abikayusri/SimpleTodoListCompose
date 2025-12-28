package abika.sinau.mytodoapp.di

import abika.sinau.mytodoapp.database.TodoDatabase
import abika.sinau.mytodoapp.TodoViewModel
import androidx.room.Room
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    // Database instance
    single {
        Room.databaseBuilder(
            androidContext(),
            TodoDatabase::class.java,
            TodoDatabase.NAME
        ).build()
    }

    // DAO instance
    single { get<TodoDatabase>().getTodoDao() }

    // ViewModel instance
    viewModel { TodoViewModel(get()) }
}
