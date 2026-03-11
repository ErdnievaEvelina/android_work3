package com.example.androidvk_3.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.androidvk_3.data.AppData
import com.example.androidvk_3.data.PreviewData

@Composable
fun MainScreen(
    onAppClick: (AppData) -> Unit
){
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(PreviewData.appList) { app ->
            AppItem(app = app, onItemClick = { onAppClick(app) })
        }
    }
}
@Composable
fun AppItem(
    app: AppData,
    onItemClick:()->Unit
){
    Card(onClick = {onItemClick()},
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors().copy(containerColor = Color.White),
        modifier=Modifier.padding(horizontal = 16.dp, vertical = 8.dp).fillMaxWidth()) {
        Row {
            Card(
                shape= CircleShape,
                modifier= Modifier.padding(all=4.dp).size(65.dp),
                colors = CardDefaults.cardColors().copy(containerColor = Color.White)
            ) {
                Box(
                    modifier=Modifier.fillMaxSize()
                ) {
                    Icon(painter = painterResource(id=app.iconRes),
                        contentDescription = null,
                        modifier = Modifier.size(65.dp),
                        tint = Color.Unspecified)
                }
            }
            Column(
                modifier=Modifier.weight(1f)
                    .padding(start=4.dp)
                    .align(Alignment.CenterVertically)
            ) {
                Text(
                    text= app.name,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2
                )
                Text(
                    text = app.description,
                    fontSize = 14.sp,
                    maxLines = 1,
                )
                Text(
                    text = app.category,
                    fontSize = 12.sp,
                    color = Color.LightGray
                )
            }
        }
    }
}