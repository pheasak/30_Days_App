package com.example.a30days

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.mutableStateSetOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.a30days.data.Wellness
import com.example.a30days.model.WellnessData
import com.example.a30days.ui.theme._30DaysTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            _30DaysTheme {
                Scaffold(
                    topBar = {
                        TopAppBar(
                            title ={
                                Text(
                                    text = "30 Day Of Wellness"
                                )
                            }
                        )
                    },
                    modifier = Modifier.fillMaxSize()) { innerPadding ->
                    WellnessList(
                        listWellnessData = Wellness.wellnessData,
                        paddingValues = innerPadding
                    )
                }
            }
        }
    }
}
@Composable
fun  WellnessList(paddingValues: PaddingValues,listWellnessData: List<WellnessData>){
    LazyColumn(
        contentPadding = paddingValues
    ) {
        items(listWellnessData){
            wellnessData -> WellnessCard(wellnessData)
        }
    }
}
@Composable
fun WellnessCard(data: WellnessData, modifier: Modifier = Modifier) {
    var isExpanded by remember { mutableStateOf(false) }
    Card(
        onClick = {
            isExpanded= !isExpanded
        },
        elevation = CardDefaults.cardElevation(4.dp),
        modifier = Modifier.padding( start = 16.dp, end = 16.dp, top = 8.dp, bottom = 8.dp)
    ) {
        Column(
            modifier = Modifier.padding(10.dp).animateContentSize(animationSpec = spring(
                dampingRatio = Spring.DampingRatioNoBouncy,
                stiffness = Spring.StiffnessMedium
            ))
        ) {
            Text(
                text = "Day ${data.day}",
                style = MaterialTheme.typography.labelSmall
            )
            Text(
                text = stringResource(data.titleRes),
                style = MaterialTheme.typography.displaySmall
            )
            Spacer(modifier = Modifier.height(8.dp))
            Image(
                painter = painterResource(data.imageRes),
                contentScale = ContentScale.Crop,
                contentDescription = null,
                modifier = Modifier.fillMaxWidth().height(180.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            if(isExpanded){
                Text(
                    text = stringResource(data.descriptionRes),
                    style = MaterialTheme.typography.displayMedium
                )
            }

        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GreetingPreview() {
    _30DaysTheme {
        WellnessList(paddingValues = PaddingValues(0.dp), Wellness.wellnessData)
    }
}