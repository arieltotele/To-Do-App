package com.example.to_doapp.utils

import androidx.test.ext.junit.rules.ActivityScenarioRule
import com.example.to_doapp.MainActivity
import org.junit.Rule

open class BaseTest {
    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)
}