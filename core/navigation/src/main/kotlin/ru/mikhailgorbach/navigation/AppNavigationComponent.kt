package ru.mikhailgorbach.navigation

import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.value.Value

interface AppNavigationComponent {

    val stack: Value<ChildStack<*, Feature>>

    fun onBackClicked(toIndex: Int)
}