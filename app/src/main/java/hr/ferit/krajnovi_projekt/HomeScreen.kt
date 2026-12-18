package hr.ferit.krajnovi_projekt


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.SportsSoccer
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ---------- Model ----------
data class Match(
    val id: Int,
    val homeTeam: String,
    val awayTeam: String,
    val league: String,
    val kickoff: String
)

// Privremeni podaci dok ne spojiš API / bazu
val sampleMatches = listOf(
    Match(1, "Dinamo", "Hajduk", "HNL", "Sub 18:00"),
    Match(2, "Osijek", "Rijeka", "HNL", "Ned 15:00"),
    Match(3, "Real Madrid", "Barcelona", "La Liga", "Ned 21:00")
)

// ---------- Home screen ----------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    userName: String = "Bruno",
    matches: List<Match> = sampleMatches
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.SportsSoccer, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("Score Predictor", fontWeight = FontWeight.Bold)
                    }
                },
                actions = {
                    IconButton(onClick = { /* TODO: profil */ }) {
                        Icon(Icons.Filled.AccountCircle, contentDescription = "Profil")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item { HeaderCard(userName = userName, points = 0) }
            item {
                Text(
                    "Nadolazeće utakmice",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            items(matches, key = { it.id }) { match ->
                MatchPredictionCard(match = match)
            }
        }
    }
}

// ---------- Naslovna kartica ----------
@Composable
fun HeaderCard(userName: String, points: Int) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.horizontalGradient(listOf(Color(0xFF1B5E20), Color(0xFF43A047))),
                RoundedCornerShape(16.dp)
            )
            .padding(20.dp)
    ) {
        Column {
            Text("Bok, $userName 👋", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(4.dp))
            Text("Pogodi rezultate i skupljaj bodove.", color = Color.White.copy(alpha = 0.85f))
            Spacer(Modifier.height(12.dp))
            Text("Tvoji bodovi: $points", color = Color.White, fontWeight = FontWeight.SemiBold)
        }
    }
}

// ---------- Kartica utakmice s unosom prognoze ----------
@Composable
fun MatchPredictionCard(match: Match) {
    var homeGoals by remember { mutableStateOf("") }
    var awayGoals by remember { mutableStateOf("") }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(
                "${match.league} • ${match.kickoff}",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(12.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(match.homeTeam, Modifier.weight(1f), fontWeight = FontWeight.Medium)
                ScoreInput(homeGoals) { homeGoals = it }
                Text(" : ", fontWeight = FontWeight.Bold)
                ScoreInput(awayGoals) { awayGoals = it }
                Text(match.awayTeam, Modifier.weight(1f), textAlign = TextAlign.End, fontWeight = FontWeight.Medium)
            }
            Spacer(Modifier.height(12.dp))
            Button(
                onClick = { /* TODO: spremi prognozu */ },
                enabled = homeGoals.isNotEmpty() && awayGoals.isNotEmpty(),
                modifier = Modifier.align(Alignment.End)
            ) {
                Text("Spremi prognozu")
            }
        }
    }
}

@Composable
fun ScoreInput(value: String, onValueChange: (String) -> Unit) {
    OutlinedTextField(
        value = value,
        onValueChange = { new ->
            // dopušta samo brojeve, max 2 znamenke
            if (new.length <= 2 && new.all { it.isDigit() }) onValueChange(new)
        },
        modifier = Modifier.width(56.dp),
        singleLine = true,
        textStyle = LocalTextStyle.current.copy(textAlign = TextAlign.Center),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
    )
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    MaterialTheme { HomeScreen() }
}