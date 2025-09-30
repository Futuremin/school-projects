package com.james.jamesaniyom_comp304sec402_lab04

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.james.jamesaniyom_comp304sec402_lab04.ui.theme.JamesAniyom_COMP304Sec402_Lab04Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            JamesAniyom_COMP304Sec402_Lab04Theme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    CategoryList { category ->
                        val intent = Intent(this, JamesActivity::class.java)
                        intent.putExtra("category", category)
                        startActivity(intent)
                    }
                }
            }
        }
    }
}

@Composable
fun CategoryList(onCategoryClick: (String) -> Unit) {
    val categories = listOf(
        "Top Japanese Restaurants",
        "Top Korean Restaurants",
        "Toronto Nightlife Clubs"
    )

    LazyColumn(modifier = Modifier.padding(16.dp)) {
        items(categories) { category ->
            Text(
                text = category,
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .clickable { onCategoryClick(category) }
            )
        }
    }
}
