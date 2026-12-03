// v40: restore working v38 provider and remove broken home sections.
version = 40
cloudstream {
    description = "Anizium provider - stable v38 API and playback with simplified home page"
    authors = listOf("kerimmkirac", "ByAyzen", "anisector")
    status = 1
    tvTypes = listOf("Anime", "AnimeMovie")
    language = "tr"
    iconUrl = "https://anizium.co/assets/images/logo.png"
}

dependencies {
    add("testImplementation", "junit:junit:4.13.2")
}

// Rebuild published package after restoring the stable v38 provider.
