package com.example.spotify.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.spotify.model.Song
import com.example.spotify.ui.components.SongItem
import com.example.spotify.ui.theme.SpotifyBlack
import com.example.spotify.ui.theme.SpotifyLightGray
import com.example.spotify.viewmodel.MusicViewModel

@Composable
fun HomeScreen(viewModel: MusicViewModel) {
    val songs by viewModel.songs.collectAsState()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(SpotifyBlack)
    ) {
        item {
            Text(
                text = "Good evening",
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(16.dp)
            )
        }

        item {
            RecentPlaylistSection(songs.take(4))
        }

        item {
            Text(
                text = "Recommended for you",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(16.dp)
            )
        }

        items(songs) { song ->
            SongItem(
                song = song,
                onClick = { viewModel.playSong(song) },
                onLikeClick = { viewModel.toggleLike(song) }
            )
        }
    }
}

@Composable
fun RecentPlaylistSection(songs: List<Song>) {
    Column(modifier = Modifier.padding(horizontal = 8.dp)) {
        val chunks = songs.chunked(2)
        chunks.forEach { rowSongs ->
            Row(modifier = Modifier.fillMaxWidth()) {
                rowSongs.forEach { song ->
                    RecentPlaylistItem(song, modifier = Modifier.weight(1f))
                }
                if (rowSongs.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
fun RecentPlaylistItem(song: Song, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
            .padding(8.dp)
            .height(56.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.1f)),
        shape = RoundedCornerShape(4.dp)
    ) {
        Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
            AsyncImage(
                model = song.albumArtUrl,
                contentDescription = null,
                modifier = Modifier.size(56.dp),
                contentScale = ContentScale.Crop
            )
            Text(
                text = song.title,
                color = Color.White,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 8.dp),
                maxLines = 2
            )
        }
    }
}
