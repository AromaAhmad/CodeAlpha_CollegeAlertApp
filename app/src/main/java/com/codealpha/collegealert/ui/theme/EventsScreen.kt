package com.codealpha.collegealert.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.codealpha.collegealert.model.Event
import com.google.firebase.database.*

@Composable
fun EventsScreen() {

    val events = remember { mutableStateListOf<Event>() }
    val selectedCategory = remember { mutableStateOf("All") }
    val loading = remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {

        val db = FirebaseDatabase.getInstance(
            "https://collegealertapp-bb6a2-default-rtdb.firebaseio.com/"
        )

        db.getReference("events")
            .addListenerForSingleValueEvent(object : ValueEventListener {

                override fun onDataChange(snapshot: DataSnapshot) {

                    events.clear()

                    for (child in snapshot.children) {

                        val event = child.getValue(Event::class.java)

                        if (event != null) {
                            events.add(event)
                        }
                    }

                    loading.value = false
                }

                override fun onCancelled(error: DatabaseError) {
                    loading.value = false
                }
            })
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(
                start = 16.dp,
                end = 16.dp,
                top = 40.dp,
                bottom = 16.dp
            )
    ) {

        Text(
            text = "📢 College Alerts",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        // Categories
        val categories = listOf(
            "All",
            "Exam",
            "Seminar",
            "Fest",
            "Notice"
        )

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(bottom = 16.dp)
        ) {

            items(categories) { category ->

                val isSelected =
                    selectedCategory.value == category

                Button(
                    onClick = {
                        selectedCategory.value = category
                    },

                    colors = ButtonDefaults.buttonColors(
                        containerColor =
                            if (isSelected)
                                Color(0xFF1E88E5)
                            else
                                Color(0xFFE0E0E0),

                        contentColor =
                            if (isSelected)
                                Color.White
                            else
                                Color.Black
                    )
                ) {

                    Text(
                        text = category,
                        fontSize = 12.sp
                    )
                }
            }
        }

        if (loading.value) {

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {

                CircularProgressIndicator()
            }

        } else {

            val filteredEvents =
                if (selectedCategory.value == "All") {
                    events.toList()
                } else {
                    events.filter {
                        it.category == selectedCategory.value
                    }
                }

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                items(filteredEvents) { event ->

                    EventCard(event)
                }
            }
        }
    }
}

@Composable
fun EventCard(event: Event) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = event.title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(
                modifier = Modifier.height(4.dp)
            )

            val categoryColor =
                when (event.category) {

                    "Exam" ->
                        Color(0xFFE53935)

                    "Seminar" ->
                        Color(0xFF1E88E5)

                    "Fest" ->
                        Color(0xFF43A047)

                    "Notice" ->
                        Color(0xFFFB8C00)

                    else ->
                        Color(0xFF8E24AA)
                }

            Text(
                text = "📌 ${event.category}",
                fontSize = 13.sp,
                color = categoryColor
            )

            Spacer(
                modifier = Modifier.height(4.dp)
            )

            Text(
                text = event.description,
                fontSize = 14.sp
            )

            Spacer(
                modifier = Modifier.height(4.dp)
            )

            Text(
                text = "📅 ${event.date}  🕐 ${event.time}",
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.secondary
            )
        }
    }
}