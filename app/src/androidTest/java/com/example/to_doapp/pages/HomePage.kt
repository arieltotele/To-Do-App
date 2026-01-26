package com.example.to_doapp.pages

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import com.example.to_doapp.R

class HomePage {
    private val fabAddTask = onView(withId(R.id.fabAddTask))

    fun clickAddTask(){
        fabAddTask.perform(click())
    }

    fun verifyTaskInList(taskTitle: String){
        onView(withText(taskTitle)).check(matches(isDisplayed()))
    }

    fun clickOnTask(taskTitle: String){
        onView(withText(taskTitle)).perform(click())
    }

}