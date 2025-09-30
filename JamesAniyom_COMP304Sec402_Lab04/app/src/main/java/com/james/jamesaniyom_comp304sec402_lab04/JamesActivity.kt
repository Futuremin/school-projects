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

class JamesActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val category = intent.getStringExtra("category") ?: "Unknown"

        setContent {
            JamesAniyom_COMP304Sec402_Lab04Theme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    ItemList(category) { selectedItem ->
                        val intent = Intent(this, AniyomActivity::class.java)
                        intent.putExtra("item", selectedItem)
                        startActivity(intent)
                    }
                }
            }
        }
    }
}

@Composable
fun ItemList(category: String, onItemClick: (String) -> Unit) {
    val items = when (category) {
        "Top Japanese Restaurants" -> listOf("Sushi Kaji", "Yasu", "Guu Izakaya", "Gyubee Japanese BBQ")
        "Top Korean Restaurants" -> listOf("Buk Chang Dong Soon Tofu", "Korean Village Restaurant", "Daldongnae Korean BBQ", "Arisu Korean BBQ")
        "Toronto Nightlife Clubs" -> listOf("DEPARTMENT", "CODA", "REBEL", "FUTURE")
        else -> listOf("Unknown Category")
    }

    LazyColumn(modifier = Modifier.padding(16.dp)) {
        items(items) { item ->
            Text(
                text = item,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .clickable { onItemClick(item) }
            )
        }
    }
}
