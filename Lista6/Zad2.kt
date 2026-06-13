package com.example.lista6

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument

data class Task(
    val id: Int,
    val description: String,
    val maxPoints: Int
)

data class AssignmentList(
    val id: String,
    val subject: String,
    val listNumber: Int,
    val grade: Double,
    val tasks: List<Task>
)

val sampleAssignmentLists = listOf(
    AssignmentList(
        "PUM1_L1",
        "PUM1",
        1,
        4.5,
        listOf(
            Task(1, "FizzBuzz", 3),
            Task(2, "Palindrom", 3),
            Task(3, "Pascal", 4)
        )
    ),
    AssignmentList(
        "PUM1_L2",
        "PUM1",
        2,
        5.0,
        listOf(
            Task(1, "Extension Functions", 4),
            Task(2, "Higher Order Functions", 6)
        )
    ),
    AssignmentList(
        "SO_L1",
        "SO",
        1,
        3.5,
        listOf(
            Task(1, "Semafor", 5),
            Task(2, "Producent-Konsument", 5)
        )
    )
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            App()
        }
    }
}

@Composable
fun App() {

    val navController = rememberNavController()

    Scaffold(
        bottomBar = {

            NavigationBar {

                NavigationBarItem(
                    selected = false,
                    onClick = {
                        navController.navigate("lists")
                    },
                    label = { Text("Listy") },
                    icon = {}
                )

                NavigationBarItem(
                    selected = false,
                    onClick = {
                        navController.navigate("grades")
                    },
                    label = { Text("Oceny") },
                    icon = {}
                )
            }
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = "lists",
            modifier = Modifier.padding(innerPadding)
        ) {

            composable("lists") {
                AssignmentListsScreen(navController)
            }

            composable("grades") {
                GradesSummaryScreen()
            }

            composable(
                "details/{id}",
                arguments = listOf(
                    navArgument("id") {
                        type = NavType.StringType
                    }
                )
            ) { backStackEntry ->

                val id =
                    backStackEntry.arguments?.getString("id") ?: ""

                ListDetailScreen(id)
            }
        }
    }
}

@Composable
fun AssignmentListsScreen(navController: NavHostController) {

    LazyColumn {

        items(sampleAssignmentLists) { item ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
                    .clickable {
                        navController.navigate("details/${item.id}")
                    }
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(item.subject)
                    Text("Ocena: ${item.grade}")
                    Text("Zadań: ${item.tasks.size}")
                }
            }
        }
    }
}

@Composable
fun GradesSummaryScreen() {

    val grades =
        sampleAssignmentLists.groupBy { it.subject }

    Column(
        modifier = Modifier.padding(16.dp)
    ) {

        grades.forEach { (subject, lists) ->

            val avg =
                lists.map { it.grade }.average()

            Text("$subject -> %.2f".format(avg))
        }
    }
}

@Composable
fun ListDetailScreen(id: String) {

    val list =
        sampleAssignmentLists.find { it.id == id }

    LazyColumn {

        list?.tasks?.let { tasks ->

            items(tasks) { task ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text("Zadanie ${task.id}")
                        Text(task.description)
                        Text("Pkt: ${task.maxPoints}")
                    }
                }
            }
        }
    }
}