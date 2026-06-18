package au.edu.jcu.cp3406_cp5307_utilityappstartertemplate

import android.app.Application
import au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.di.AppContainer
import au.edu.jcu.cp3406_cp5307_utilityappstartertemplate.di.DefaultAppContainer

class WeatherApplication : Application() {
    lateinit var container: AppContainer
    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer()
    }
}
