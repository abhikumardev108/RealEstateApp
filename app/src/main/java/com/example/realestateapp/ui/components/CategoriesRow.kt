package com.example.realestateapp.ui.components


import androidx.compose.foundation.layout.Arrangement
import com.example.realestateapp.R
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


@Composable
@Preview
fun CategoriesRow() {

    Row(modifier = Modifier
        .fillMaxWidth()
        .padding(top = 16.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        CategoryItem(icon = R.drawable.cat_1, title = "Home", Modifier.weight(1f))
        CategoryItem(icon = R.drawable.cat_2, title = "Apartment", Modifier.weight(1f))
        CategoryItem(icon = R.drawable.cat_3, title = "Villa", Modifier.weight(1f))
        CategoryItem(icon = R.drawable.cat_4, title = "Bungalow", Modifier.weight(1f))
        CategoryItem(icon = R.drawable.cat_5, title = "EmptyLand", Modifier.weight(1f))
    }

}