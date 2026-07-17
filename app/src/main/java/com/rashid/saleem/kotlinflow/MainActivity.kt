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
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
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


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        viewModel.test()

        enableEdgeToEdge()
        setContent {

            val searchQuery = viewModel.searchQuery.collectAsStateWithLifecycle()

            KotlinFlowAndroidTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->


                    MainView(
                        searchQuery = searchQuery.value,
                        button1OnClick = { },
                        button2OnClick = { },
                        button3OnClick = { },
                        searchOnValueChange = {
                            viewModel._searchQuery.value = it
                        },
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun MainView(
    searchQuery: String,
    button1OnClick: () -> Unit,
    button2OnClick: () -> Unit,
    button3OnClick: () -> Unit,
    searchOnValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        TextField(
            value = searchQuery,
            onValueChange = searchOnValueChange
        )
        Spacer(modifier = Modifier.height(6.dp))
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
            searchQuery = "",
            button1OnClick = { },
            button2OnClick = { },
            button3OnClick = { },
            searchOnValueChange = { }
        )
    }
}