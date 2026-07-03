package com.rashid.saleem.kotlinflow.screens.postList

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun PostListScreen(
    modifier: Modifier = Modifier,
    viewModel: PostListViewModel = viewModel(),
    navigateNext: () -> Unit,
) {

    // val postState by viewModel.postState.collectAsStateWithLifecycle()


    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Post Listing")
        /**
        Button(
            onClick = navigateNext
        ) {
            Text("Post 2 Detail")
        }
        Spacer(modifier = Modifier.height(6.dp))

        Button(
            onClick = {
                viewModel.startCollector()
            }
        ) {
            Text("Start Collector")
        }
        Spacer(modifier = Modifier.height(6.dp))

        Button(
            onClick = {
                viewModel.stopCollector()
            }
        ) {
            Text("Stop Collector")
        }
        Spacer(modifier = Modifier.height(6.dp))
        */


    }
}