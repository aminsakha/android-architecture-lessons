package com.example.myapplication.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.AccentBlue
import com.example.myapplication.ui.theme.BorderColor
import com.example.myapplication.ui.theme.SoftCard

@Composable
fun ResultCard(result: String) {
    val resultScrollState = rememberScrollState()

    LaunchedEffect(result) {
        resultScrollState.scrollTo(resultScrollState.maxValue)
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 142.dp),
        shape = RoundedCornerShape(34.dp),
        color = SoftCard,
        border = BorderStroke(1.dp, BorderColor),
        shadowElevation = 2.dp
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 28.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.End,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Result",
                color = Color(0xFF4B4B56),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(resultScrollState),
                contentAlignment = Alignment.CenterEnd
            ) {
                Text(
                    text = result,
                    color = AccentBlue,
                    fontSize = 56.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    softWrap = false
                )
            }
        }
    }
}
