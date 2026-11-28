package com.example.myapplication

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
@Composable
fun EventSummary(title: String, venue: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text(text = title, style = MaterialTheme.typography.titleMedium)
        Text(text = venue, style = MaterialTheme.typography.bodyMedium)
    }
}
@Preview(showBackground = true)
@Composable
fun EventSummaryPreviewBookFair() {
    EventSummary(title = "Annual Book Fair", venue = "Central Library Hall")
}

@Preview(showBackground = true)
@Composable
fun EventSummaryPreviewWorkshop() {
    EventSummary(title = "Android Workshop", venue = "Lab 3, SE Department")
}

@Composable
fun CampusEventCard(
    title: String,
    date: String,
    venue: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceVariant,
        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.book_fair),
                contentDescription = "Photo of the annual book fair with stalls of books",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(96.dp)
                    .clip(RoundedCornerShape(12.dp))
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleMedium)
                Text(date, style = MaterialTheme.typography.bodyMedium)
                Text(venue, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}
@Preview(name = "Normal 360", widthDp = 360, showBackground = true)
@Composable
fun CardPreviewNormal() {
    MaterialTheme {
        CampusEventCard("Annual Book Fair", "12 Dec 2026", "Central Library Hall")
    }
}

@Preview(name = "Narrow 280", widthDp = 280, showBackground = true)
@Composable
fun CardPreviewNarrow() {
    MaterialTheme {
        CampusEventCard(
            "International Computer Science and Software Engineering Book Fair",
            "12 Dec 2026",
            "Main Auditorium, Block C, Third Floor, University Campus"
        )
    }
}

@Preview(name = "Dark", widthDp = 360, showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
fun CardPreviewDark() {
    MaterialTheme(colorScheme = androidx.compose.material3.darkColorScheme()) {
        CampusEventCard("Annual Book Fair", "12 Dec 2026", "Central Library Hall")
    }
}
@Preview(showBackground = true)
@Composable
fun OrderA_BackgroundThenPadding() {
    Text("Hello", modifier = Modifier.background(Color.Yellow).padding(16.dp))
}

@Preview(showBackground = true)
@Composable
fun OrderB_PaddingThenBackground() {
    Text("Hello", modifier = Modifier.padding(16.dp).background(Color.Yellow))
}
