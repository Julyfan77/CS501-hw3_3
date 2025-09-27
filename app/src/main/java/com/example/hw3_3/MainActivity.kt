package com.example.hw3_3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Surface(color = MaterialTheme.colorScheme.background) {
                ContactListScreen()
            }
        }
    }
}

@Composable
fun ContactListScreen() {
    val contacts = remember { generateContacts() }
    val grouped = contacts.groupBy { it.first().uppercaseChar() }

    val listState = androidx.compose.foundation.lazy.rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(state = listState) {
            grouped.forEach { (letter, names) ->
                // 普通分组标题
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color.LightGray)
                            .padding(8.dp)
                    ) {
                        Text(text = letter.toString(), style = MaterialTheme.typography.titleMedium)
                    }
                }
                items(names) { name ->
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Text(text = name)
                    }
                }
            }
        }

        val showFab by remember {
            derivedStateOf { listState.firstVisibleItemIndex > 10 }
        }

        if (showFab) {
            FloatingActionButton(
                onClick = {
                    coroutineScope.launch {
                        listState.animateScrollToItem(0)
                    }
                },
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(16.dp)
            ) {
                Text("Top")
            }
        }
    }
}

fun generateContacts(): List<String> {
    val contacts = listOf(
        "Alice Anderson", "Bob Brown", "Charlie Clark", "David Davis", "Eve Evans",
        "Frank Foster", "Grace Green", "Helen Harris", "Ivy Irving", "Jack Johnson",
        "Kevin King", "Lily Lewis", "Mona Miller", "Nick Nelson", "Olivia Owens",
        "Paul Perez", "Quincy Quinn", "Rose Roberts", "Steve Smith", "Tom Taylor",
        "Uma Underwood", "Victor Vega", "Wendy White", "Xavier Xu", "Yara Young",
        "Zack Zimmerman", "Aaron Adams", "Bella Brooks", "Cindy Carter", "Derek Diaz",
        "Ella Edwards", "Felix Fisher", "Gina Gomez", "Harry Hall", "Isla Ingram",
        "Jason James", "Kara Kelly", "Leo Lopez", "Mia Moore", "Nina Norris",
        "Oscar Ortiz", "Penny Price", "Queen Quinlan", "Ryan Reed", "Sophia Scott",
        "Tony Turner", "Ursula Underhill", "Vera Vaughn", "Will Walker", "Zoe Zane"
    )
    return contacts.sorted()
}


@Preview(showBackground = true)
@Composable
fun PreviewContactListScreen() {
    ContactListScreen()
}
