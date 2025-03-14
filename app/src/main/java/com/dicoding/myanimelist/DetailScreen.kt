import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.dicoding.myanimelist.Anime

@Composable
fun DetailScreen(
    anime: Anime,
    navigateBack: () -> Unit
) {
    Scaffold(
        topBar = {
            DetailScreenTopBar(anime = anime, navigateBack = { navigateBack() })
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            DetailImage(anime = anime)
            Spacer(modifier = Modifier.height(16.dp))
            DetailDescription(anime = anime)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreenTopBar(anime: Anime, navigateBack: () -> Unit, modifier: Modifier = Modifier) {
    TopAppBar(
        title = { Text(anime.name) },
        navigationIcon = {
            IconButton(onClick = navigateBack) {
                Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Back")
            }
        }
    )
}

@Composable
fun DetailImage(anime: Anime, modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(id = anime.photo),
        contentDescription = anime.name,
        modifier = modifier
            .size(240.dp)
            .fillMaxWidth(),
        contentScale = ContentScale.Crop,
        alignment = Alignment.Center

    )

}

@Composable
fun DetailDescription(anime: Anime, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = anime.name,
            style = MaterialTheme.typography.headlineMedium,
            textAlign = TextAlign.Start,
            modifier = Modifier.fillMaxWidth()
        )
        TextDetail(text = "Genre: ${anime.genre}",)
        TextDetail(text = "Year: ${anime.year}",)
        TextDetail(text = "Episodes: ${anime.episodes}")
        TextDetail(text = "Synopsis:\n${anime.synopsis}",)
    }
}

@Composable
fun TextDetail(text : String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        style =
            if (text.contains("Synopsis"))
            MaterialTheme.typography.bodyMedium
            else
            MaterialTheme.typography.bodyLarge,
        textAlign = TextAlign.Start,
        modifier = modifier
    )
    Spacer(modifier = Modifier.height(8.dp))

}