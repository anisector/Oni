// v38: official API host priority, home sections and multi-server source requests.
version = 38
cloudstream {
    description = "Anizium provider - official API host, home/catalog parsing and multi-server playback sources"
    authors = listOf("kerimmkirac", "ByAyzen", "anisector")
    status = 1
    tvTypes = listOf("Anime", "AnimeMovie")
    language = "tr"
    iconUrl = "https://anizium.co/assets/images/logo.png"
}

dependencies {
    add("testImplementation", "junit:junit:4.13.2")
}
