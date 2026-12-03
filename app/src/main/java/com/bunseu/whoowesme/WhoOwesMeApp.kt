package com.bunseu.whoowesme

import android.app.Application
import com.bunseu.whoowesme.data.AppDatabase
import com.bunseu.whoowesme.data.DebtRepository

class WhoOwesMeApp : Application() {

    val repository: DebtRepository by lazy {
        DebtRepository(AppDatabase.get(this).debtDao())
    }
}
