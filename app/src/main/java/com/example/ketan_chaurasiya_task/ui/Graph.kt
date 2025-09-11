package com.example.ketan_chaurasiya_task.ui

sealed class Graph(
    open val id:String,
    open val title:String,
    open val route: String
) {

    object Root: Graph("root","Root Screen","root_screen")

    object HoldingScreen: Graph("holdingScreen","Holdings","holding_screen")
}