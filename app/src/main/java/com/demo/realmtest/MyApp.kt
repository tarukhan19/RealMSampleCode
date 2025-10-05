package com.demo.realmtest

import android.app.Application
import com.demo.realmtest.model.Address
import com.demo.realmtest.model.Course
import com.demo.realmtest.model.Student
import com.demo.realmtest.model.Teacher
import io.realm.kotlin.Realm
import io.realm.kotlin.RealmConfiguration

class MyApp : Application() {
    companion object {
        lateinit var realm: Realm
    }

    override fun onCreate() {
        super.onCreate()
        realm = Realm.open(
            configuration = RealmConfiguration.create(
                schema = setOf(
                    Address::class,
                    Teacher::class,
                    Course::class,
                    Student::class,
                )
            ),
        )
    }
}