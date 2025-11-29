package com.example.realestateapp.ui.components

import com.example.realestateapp.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.realestateapp.core.model.Property


@Composable
fun PropertyCard(item: Property) {


    Column(
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .height(320.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(30.dp))
            .background(color = Color.White)
    ) {

        Box() {
            Image(
                painter = painterResource(R.drawable.pic_1),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(color = Color.White)
                    .height(233.dp)
                    .padding(12.dp)
                    .clip(RoundedCornerShape(30.dp)),
                contentScale = ContentScale.Crop
            )

            Text(
                text = "$${item.price}",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier
                    .padding(start = 28.dp, bottom = 28.dp)
                    .align(Alignment.BottomStart)
                    .clip(RoundedCornerShape(10.dp))
                    .background(color = Color.Blue)
                    .padding(horizontal = 16.dp, vertical = 6.dp)
            )
        }

        Column(modifier = Modifier
            .clip(RoundedCornerShape(30.dp))
            .padding(horizontal = 16.dp)
        ) {
            Text(
                text = item.title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            Text(
                text = item.address,
                fontSize = 13.sp,
                fontWeight = FontWeight.Normal,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

            }
        }
    }
}


@Composable
@Preview
fun PropertyCardPreview() {

    val property = Property(
        type = "Apartment",
        title = "Luxury Apartment",
        address = "Patna",
        pickPath = "pic_1",
        price = 250000,
        bed = 2,
        bath = 2,
        size = 1200,
        isGarage = true,
        score = 4.8,
        description = "Beautiful villa.!!!"
    )

    PropertyCard(item = property)
}

