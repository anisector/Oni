// v39: home and calendar artwork mapping with v38 playback preserved.
version = 39
cloudstream {
    description = "Anizium provider - home/calendar artwork parsing and multi-server playback sources"
    authors = listOf("kerimmkirac", "ByAyzen", "anisector")
    status = 1
    tvTypes = listOf("Anime", "AnimeMovie")
    language = "tr"
    iconUrl = "https://anizium.co/assets/images/logo.png"
}

dependencies {
    add("testImplementation", "junit:junit:4.13.2")
}
