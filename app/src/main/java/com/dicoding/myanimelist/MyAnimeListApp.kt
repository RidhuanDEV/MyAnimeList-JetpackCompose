package com.dicoding.myanimelist

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBar
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.dicoding.myanimelist.ui.theme.MyAnimeListTheme
import kotlinx.coroutines.launch

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun MyAnimeListApp(
    modifier: Modifier = Modifier,
    viewModel: MyAnimeViewModel = viewModel(factory = ViewModelFactory(MyAnimeRepository())),
    navigateToAbout: () -> Unit,
    navigateToDetail: (Anime) -> Unit
) {
    val animeList by viewModel.anime.collectAsState()
    val query by viewModel.query
    val coroutineScope = rememberCoroutineScope()
    val listState = rememberLazyListState()
    val showButton by remember { derivedStateOf { listState.firstVisibleItemIndex > 0 } }

    Scaffold(
        topBar = {
            MyAnimeTopBar(navigateToAbout)
        }
    ) { paddingValues ->
        Box(modifier = modifier.padding(paddingValues)) {
            LazyColumn(state = listState, contentPadding = PaddingValues(bottom = 80.dp)) {
                stickyHeader {
                    SearchAnime(
                        query = query,
                        onQueryChange = viewModel::search,
                        onSearch = {},
                        modifier = Modifier.background(MaterialTheme.colorScheme.primary)
                    )
                }
                animeList.forEach { (_, newAnimeList) ->
                    items(newAnimeList, key = { it.id }) { anime ->
                        AnimeItem(
                            anime = anime,
                            onClick = { navigateToDetail(anime) }
                        )
                    }
                }

            }
            AnimatedVisibility(
                visible = showButton,
                enter = fadeIn() + slideInVertically(),
                exit = fadeOut() + slideOutVertically(),
                modifier = Modifier
                    .padding(bottom = 30.dp)
                    .align(Alignment.BottomCenter)
            ) {
                ScrollToTopButton(onClick = {
                    coroutineScope.launch { listState.animateScrollToItem(index = 0) }
                })
            }
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyAnimeTopBar(navigateToAbout: () -> Unit, modifier: Modifier = Modifier) {
    var expanded by remember { mutableStateOf(false) }
    TopAppBar(
        title = { Text("My Anime List") },
        actions = {
            Box {
                IconButton(onClick = { expanded = true }) {
                    Icon(imageVector = Icons.Default.Info, contentDescription = "about_page")
                }
                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    DropdownMenuItem(
                        onClick = {
                            navigateToAbout()
                            expanded = false
                        },
                        text = { Text("About Page") }
                    )
                }
            }
        },
        modifier = modifier
    )
}
@Composable
fun AnimeItem(
    anime: Anime,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(16.dp)
    ) {
        Image(
            painter = painterResource(id = anime.photo),
            contentDescription = null,
            modifier = Modifier
                .size(70.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.align(Alignment.CenterVertically)) {
            Text(
                text = anime.name,
                style = MaterialTheme.typography.titleMedium,
                fontSize = 20.sp,
                textAlign = TextAlign.Start
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Genre: ${anime.genre}",
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Start
            )
        }
    }
}

@Composable
fun ScrollToTopButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    FilledIconButton(onClick = onClick, modifier = modifier) {
        Icon(Icons.Filled.KeyboardArrowUp, contentDescription = "Scroll to top")
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchAnime(
    query: String,
    onQueryChange: (String) -> Unit,
    onSearch : () -> Unit,
    modifier: Modifier = Modifier
) {
    SearchBar(
        query = query,
        onQueryChange = onQueryChange,
        active = false,
        onSearch = { onSearch() },
        onActiveChange = {},
        leadingIcon = {
            Icon(Icons.Default.Search, contentDescription = "Search Anime", tint = MaterialTheme.colorScheme.onSurfaceVariant)
        },
        placeholder = { Text(stringResource(R.string.search_anime)) },
        shape = MaterialTheme.shapes.large,
        modifier = modifier
            .padding(16.dp)
            .fillMaxWidth()
            .heightIn(min = 48.dp)
    ) {}
}

@Preview(showBackground = true)
@Composable
private fun PreviewMyAnimeList() {
    MyAnimeListTheme {
        MyAnimeListApp(navigateToAbout = {}, navigateToDetail = {})
    }
}
