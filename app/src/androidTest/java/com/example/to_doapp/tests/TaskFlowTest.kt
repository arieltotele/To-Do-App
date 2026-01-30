package com.example.to_doapp.tests

import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.to_doapp.utils.BaseTest
import com.example.to_doapp.pages.HomePage
import com.example.to_doapp.pages.TaskDetailPage
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TaskFlowTest : BaseTest() {

    private val homePage = HomePage()
    private val detailPage = TaskDetailPage()

    @Test
    fun createNewTask_andVerifyInList() {
        val taskTitle = "Test Task"
        val taskDescription = "This is a test task"

        homePage.clickAddTask()
        detailPage.verifyFieldsAreEmpty()
        detailPage.typeTitle(taskTitle)
        detailPage.typeDescription(taskDescription)
        detailPage.clickSave()

        homePage.verifyTaskInList(taskTitle)
    }

    @Test
    fun saveTaskWithEmptyTitle_showsErrorMessage() {
        homePage.clickAddTask()

        detailPage.verifyFieldsAreEmpty()
        detailPage.clickSave()

        detailPage.verifyErrorMessageIsDisplayed("You should enter a title")
    }

    @Test
    fun editExistingTask_andVerifyInList() {
        homePage.clickAddTask()
        detailPage.verifyFieldsAreEmpty()
        detailPage.typeTitle("Original Task")
        detailPage.clickSave()

        homePage.clickOnTask("Original Task")
        detailPage.typeTitle("Edited Task")
        detailPage.clickSave()

        homePage.verifyTaskInList("Edited Task")
    }

}