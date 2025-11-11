package com.mozart.rulegamecompose.rule_screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mozart.rulegamecompose.R
import com.mozart.rulegamecompose.ui.theme.Reed

@Composable
fun RuleScreen() {
    Column(
        Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = "0",
            fontWeight = FontWeight.Bold,
            fontSize = 35.sp,
            color = Color.White,
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .wrapContentHeight()
                .wrapContentWidth()
        )
        Box(
            Modifier
                .weight(1f)
                .fillMaxSize()
        ) {
            Image(
                painter = painterResource(R.drawable.ruleta),
                contentDescription = "ruleta",
                modifier = Modifier.fillMaxSize()
            )
            Image(
                painter = painterResource(R.drawable.flecha),
                contentDescription = "flecha",
                modifier = Modifier.fillMaxSize()
            )
        }
        Button(
            onClick = {},
            colors = ButtonDefaults.buttonColors(backgroundColor = Reed),
            modifier = Modifier.fillMaxWidth().padding(10.dp)
        ) {
            Text(text = "Start", color = Color.White)
        }
    }
}