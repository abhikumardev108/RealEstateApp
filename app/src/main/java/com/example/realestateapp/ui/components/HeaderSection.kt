package com.example.realestateapp.ui.components

import androidx.compose.foundation.BorderStroke
import com.example.realestateapp.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
@Preview
fun HeaderSection() {

    Row( modifier = Modifier
        .padding(horizontal = 16.dp, vertical = 24.dp)
        .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Image(painter = painterResource(R.drawable.profile),
            contentDescription = "profile",
            Modifier.size(45.dp)
                .clip(CircleShape)
                .border(
                    BorderStroke(width = 4.dp, Color.White),
                    CircleShape
                )
        )

        Column (modifier = Modifier
            .padding(start = 8.dp)
            .weight(1f)
        ) {
            Text(
                text = "Welcome!!",
                fontSize = 14.sp,
                fontWeight = FontWeight.Normal,
                color = Color.Gray
            )

            Text(
                text = "New User",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        }

        Image(painter = painterResource(R.drawable.bell_icon),
            contentDescription = null,
            Modifier.size(48.dp)
                .clickable {}
        )
    }
}