package com.rashid.saleem.kotlinflow

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.lifecycleScope
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.rashid.saleem.kotlinflow.screens.AppScreen
import com.rashid.saleem.kotlinflow.screens.postDetail.PostDetailScreen
import com.rashid.saleem.kotlinflow.screens.postList.PostListScreen
import com.rashid.saleem.kotlinflow.ui.theme.KotlinFlowAndroidTheme
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    private val TAG = "MainActivity"

    private val viewModel: MainViewModel by viewModels()

    fun getNumbers(): Flow<Int> {
        return flow {
            emit(1)
            emit(2)
            emit(3)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        viewModel.fetchMessages()


        lifecycleScope.launch {
            getNumbers().collect { value ->
                Log.d(TAG, "onCreate: $value")
            }
        }

        enableEdgeToEdge()
        setContent {

//            val scope = rememberCoroutineScope()
//            LaunchedEffect(true) {
//                viewModel.events.collect { event ->
//                    Log.d(TAG, "collect1: $event")
//                }
//            }

            KotlinFlowAndroidTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    val navController = rememberNavController()

                    Box(
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        NavHost(
                            navController = navController,
                            startDestination = AppScreen.PostList
                        ) {
                            composable<AppScreen.PostList> {
                                PostListScreen(
                                    navigateNext = {
                                        navController.navigate(AppScreen.PostDetail(3))
                                    }
                                )
                            }

                            composable<AppScreen.PostDetail> {
                                 PostDetailScreen()
                            }
                        }
                    }

                    /**
                    MainView(
                    button1OnClick = { viewModel.showToast() },
                    button2OnClick = {
                    viewModel.navigateNext()
                    },
                    button3OnClick = {
                    scope.launch {
                    viewModel.events.collect { event ->
                    Log.d(TAG, "collect2: $event")
                    }
                    }

                    },
                    modifier = Modifier.padding(innerPadding)
                    )
                     */
                }
            }
        }
    }
}

@Composable
fun MainView(
    button1OnClick: () -> Unit,
    button2OnClick: () -> Unit,
    button3OnClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(
            onClick = button1OnClick
        ) {
            Text("Button 1")
        }
        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = button2OnClick
        ) {
            Text("Button 2")
        }
        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = button3OnClick
        ) {
            Text("Button 3")
        }


    }
}

@Preview(showBackground = true)
@Composable
fun MainViewPreview() {
    KotlinFlowAndroidTheme {
        MainView(
            button1OnClick = { },
            button2OnClick = { },
            button3OnClick = { }
        )
    }
}