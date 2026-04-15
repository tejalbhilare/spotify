package com.example.spotify.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.spotify.model.Song
import com.example.spotify.model.sampleSongs
import com.example.spotify.player.MusicPlayer
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

class MusicViewModel(application: Application) : AndroidViewModel(application) {
    private val musicPlayer = MusicPlayer(application)

    val currentSong: StateFlow<Song?> = musicPlayer.currentSong
    val isPlaying: StateFlow<Boolean> = musicPlayer.isPlaying

    private val _songs = MutableStateFlow(sampleSongs)
    val songs: StateFlow<List<Song>> = _songs

    private val _eventFlow = MutableSharedFlow<String>()
    val eventFlow: SharedFlow<String> = _eventFlow.asSharedFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    private val _filteredSongs = MutableStateFlow(sampleSongs)
    val filteredSongs: StateFlow<List<Song>> = _filteredSongs

    private val _currentPosition = MutableStateFlow(0L)
    val currentPosition: StateFlow<Long> = _currentPosition

    private val _duration = MutableStateFlow(0L)
    val duration: StateFlow<Long> = _duration

    init {
        viewModelScope.launch {
            while (true) {
                if (isPlaying.value) {
                    _currentPosition.value = musicPlayer.getCurrentPosition()
                    _duration.value = musicPlayer.getDuration()
                }
                delay(1000)
            }
        }
    }

    fun playSong(song: Song) {
        musicPlayer.playSong(song)
    }

    fun togglePlayPause() {
        if (isPlaying.value) {
            musicPlayer.pause()
        } else {
            musicPlayer.resume()
        }
    }

    fun seekTo(position: Long) {
        musicPlayer.seekTo(position)
        _currentPosition.value = position
    }

    fun skipNext() {
        val currentIndex = _songs.value.indexOfFirst { it.id == currentSong.value?.id }
        if (currentIndex != -1 && currentIndex < _songs.value.size - 1) {
            playSong(_songs.value[currentIndex + 1])
        }
    }

    fun skipPrevious() {
        val currentIndex = _songs.value.indexOfFirst { it.id == currentSong.value?.id }
        if (currentIndex > 0) {
            playSong(_songs.value[currentIndex - 1])
        }
    }

    fun toggleLike(song: Song) {
        val isNowLiked = !song.isLiked
        _songs.value = _songs.value.map {
            if (it.id == song.id) it.copy(isLiked = isNowLiked) else it
        }
        // Update filtered songs as well to reflect like state
        searchSongs(_searchQuery.value)
        
        viewModelScope.launch {
            _eventFlow.emit(if (isNowLiked) "Added to Liked Songs" else "Removed from Liked Songs")
        }
    }

    fun searchSongs(query: String) {
        _searchQuery.value = query
        if (query.isEmpty()) {
            _filteredSongs.value = _songs.value
        } else {
            _filteredSongs.value = _songs.value.filter {
                it.title.contains(query, ignoreCase = true) ||
                        it.artist.contains(query, ignoreCase = true)
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        musicPlayer.release()
    }
}
