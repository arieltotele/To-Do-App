package com.example.to_doapp.pages

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.action.ViewActions.replaceText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import com.example.to_doapp.R

class TaskDetailPage {
    private val etTitle = onView(withId(R.id.etTitle))
    private val etDescription = onView(withId(R.id.etDescription))
    private val btnSave = onView(withId(R.id.btnSave))

    fun typeTitle(taskTitle: String) {
        etTitle.perform(replaceText(taskTitle), closeSoftKeyboard())
    }

    fun typeDescription(taskDescription: String) {
        etDescription.perform(replaceText(taskDescription), closeSoftKeyboard())
    }

    fun clickSave(){
        btnSave.perform(click())
    }

    fun verifyFieldsAreEmpty(){
        etTitle.check(matches(withText("")))
        etDescription.check(matches(withText("")))
    }

    fun verifyErrorMessageIsDisplayed(expectedMessage: String) {
        onView(withText(expectedMessage)).check(matches(isDisplayed()))
    }
}