package ru.mikhailgorbach.thread

import android.app.Application
import com.tracker.database.DateDao
import com.tracker.database.di.databaseModule
import dagger.hilt.android.HiltAndroidApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.koin.android.ext.android.inject
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import ru.mikhailgorbach.utils.utilsModule
import ru.tracker.daily.dailyModule
import timber.log.Timber
import java.time.LocalDate

// TODO Доработать создание года
@HiltAndroidApp
class App : Application() {

    private val dao: DateDao by inject()

    override fun onCreate() {
        super.onCreate()
        Timber.plant(Timber.DebugTree())
        startKoin {
            androidContext(this@App)
            modules(
                databaseModule,
                utilsModule,

                dailyModule
            )
        }
        CoroutineScope(Dispatchers.IO).launch {
            val currentYear = LocalDate.now().year
            val a = dao.getFullYear(currentYear)
            if (a == null) populateCurrentYearIfNeeded(currentYear)
            else {
                println("TEST - Year - ${a?.year?.year}")
                a?.months?.forEach {
                    println("TEST - Month - ${it.month.monthNum}")
                    it.days.forEach {
                        println("TEST - Days - ${it.day.date}")
                    }
                }
            }
        }
    }

    private suspend fun populateCurrentYearIfNeeded(year: Int) {
        dao.populateYearWithMonthsAndDays(year)
        val a = dao.getFullYear(year)
        println("TEST - Year - ${a?.year?.year}")
        a?.months?.forEach {
            println("TEST - Month - ${it.month.monthNum}")
            it.days.forEach {
                println("TEST - Days - ${it.day.date}")
            }
        }
    }
}