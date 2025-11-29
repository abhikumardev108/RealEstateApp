package com.example.realestateapp.feature.home

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.realestateapp.ui.components.CategoriesRow
import com.example.realestateapp.ui.components.HeaderSection
import com.example.realestateapp.ui.components.SearchRow


@Composable
@Preview
fun MainScreen() {

    val items = remember { sampleProperties() }


    Scaffold() { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {


            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(color = Color.LightGray)
                    .verticalScroll(state = rememberScrollState()),
                contentPadding = PaddingValues(bottom = 100.dp)
            ) {

                item { HeaderSection() }
                item { Spacer(modifier = Modifier.height(16.dp)) }
                item { SearchRow() }
                item { Spacer(modifier = Modifier.height(16.dp)) }
                item { CategoriesRow() }

            }

        }
    }
}
