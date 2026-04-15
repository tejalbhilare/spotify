package com.example.spotify.model

data class Song(
    val id: String,
    val title: String,
    val artist: String,
    val albumArtUrl: String,
    val audioUrl: String,
    val duration: Long = 0L,
    var isLiked: Boolean = false
)

val sampleSongs = listOf(
    Song(
        id = "1",
        title = "Blinding Lights",
        artist = "The Weeknd",
        albumArtUrl = "https://upload.wikimedia.org/wikipedia/en/e/e6/The_Weeknd_-_Blinding_Lights.png",
        audioUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-1.mp3"
    ),
    Song(
        id = "2",
        title = "Starboy",
        artist = "The Weeknd",
        albumArtUrl = "https://upload.wikimedia.org/wikipedia/en/3/39/The_Weeknd_-_Starboy.png",
        audioUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-2.mp3"
    ),
    Song(
        id = "3",
        title = "Circles",
        artist = "Post Malone",
        albumArtUrl = "https://upload.wikimedia.org/wikipedia/en/1/1f/Post_Malone_-_Circles.png",
        audioUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-3.mp3"
    ),
    Song(
        id = "4",
        title = "Peaches",
        artist = "Justin Bieber",
        albumArtUrl = "https://upload.wikimedia.org/wikipedia/en/0/0a/Justin_Bieber_-_Peaches.png",
        audioUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-4.mp3"
    ),
    Song(
        id = "5",
        title = "Levitating",
        artist = "Dua Lipa",
        albumArtUrl = "https://upload.wikimedia.org/wikipedia/en/f/f5/Dua_Lipa_-_Levitating.png",
        audioUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-8.mp3"
    ),
    Song(
        id = "6",
        title = "Stay",
        artist = "The Kid LAROI & Justin Bieber",
        albumArtUrl = "https://upload.wikimedia.org/wikipedia/en/0/07/The_Kid_Laroi_and_Justin_Bieber_-_Stay.png",
        audioUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-10.mp3"
    ),
    Song(
        id = "7",
        title = "Save Your Tears",
        artist = "The Weeknd",
        albumArtUrl = "https://upload.wikimedia.org/wikipedia/en/b/b2/The_Weeknd_-_Save_Your_Tears.png",
        audioUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-12.mp3"
    ),
    Song(
        id = "8",
        title = "Bad Habits",
        artist = "Ed Sheeran",
        albumArtUrl = "https://upload.wikimedia.org/wikipedia/en/a/a3/Ed_Sheeran_-_Bad_Habits.png",
        audioUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-13.mp3"
    ),
    Song(
        id = "9",
        title = "Heat Waves",
        artist = "Glass Animals",
        albumArtUrl = "https://upload.wikimedia.org/wikipedia/en/b/b0/Glass_Animals_-_Heat_Waves.png",
        audioUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-14.mp3"
    ),
    Song(
        id = "10",
        title = "Industry Baby",
        artist = "Lil Nas X & Jack Harlow",
        albumArtUrl = "https://upload.wikimedia.org/wikipedia/en/3/30/Lil_Nas_X_and_Jack_Harlow_-_Industry_Baby.png",
        audioUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-15.mp3"
    ),
    Song(
        id = "11",
        title = "As It Was",
        artist = "Harry Styles",
        albumArtUrl = "https://upload.wikimedia.org/wikipedia/en/a/a2/Harry_Styles_-_As_It_Was.png",
        audioUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-1.mp3"
    ),
    Song(
        id = "12",
        title = "Shape of You",
        artist = "Ed Sheeran",
        albumArtUrl = "https://upload.wikimedia.org/wikipedia/en/4/45/Divide_cover.png",
        audioUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-2.mp3"
    ),
    Song(
        id = "13",
        title = "Shivers",
        artist = "Ed Sheeran",
        albumArtUrl = "https://upload.wikimedia.org/wikipedia/en/a/ab/Ed_Sheeran_-_Shivers.png",
        audioUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-3.mp3"
    ),
    Song(
        id = "14",
        title = "Good 4 U",
        artist = "Olivia Rodrigo",
        albumArtUrl = "https://upload.wikimedia.org/wikipedia/en/a/a7/Olivia_Rodrigo_-_Good_4_U.png",
        audioUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-4.mp3"
    ),
    Song(
        id = "15",
        title = "One Dance",
        artist = "Drake",
        albumArtUrl = "https://upload.wikimedia.org/wikipedia/en/a/af/Drake_-_Views_cover.jpg",
        audioUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-8.mp3"
    ),
    Song(
        id = "16",
        title = "Flowers",
        artist = "Miley Cyrus",
        albumArtUrl = "https://upload.wikimedia.org/wikipedia/en/a/a4/Miley_Cyrus_-_Flowers.png",
        audioUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-1.mp3"
    ),
    Song(
        id = "17",
        title = "Anti-Hero",
        artist = "Taylor Swift",
        albumArtUrl = "https://upload.wikimedia.org/wikipedia/en/9/9f/Taylor_Swift_-_Midnights.png",
        audioUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-2.mp3"
    ),
    Song(
        id = "18",
        title = "Calm Down",
        artist = "Rema & Selena Gomez",
        albumArtUrl = "https://upload.wikimedia.org/wikipedia/en/b/ba/Rema_-_Calm_Down_Remix.png",
        audioUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-3.mp3"
    ),
    Song(
        id = "19",
        title = "Die For You",
        artist = "The Weeknd",
        albumArtUrl = "https://upload.wikimedia.org/wikipedia/en/3/39/The_Weeknd_-_Starboy.png",
        audioUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-4.mp3"
    ),
    Song(
        id = "20",
        title = "Kill Bill",
        artist = "SZA",
        albumArtUrl = "https://upload.wikimedia.org/wikipedia/en/b/b1/SZA_-_SOS.png",
        audioUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-5.mp3"
    )
)
