package com.dicoding.myanimelist

class MyAnimeRepository {
    fun getAnime() : List<Anime> {
        return AnimeData.animeList  }
    fun searchAnime(query: String) : List<Anime> {
        return AnimeData.animeList.filter {
            it.name.contains(query, ignoreCase = true)
        }
    }
}