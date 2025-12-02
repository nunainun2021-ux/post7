package com.ainun170.harrypotterbooks

import java.io.Serializable

data class Book(
    val title: String,
    val releaseDate: String,
    val description: String,
    val pages: Int,
    val cover: String
) : Serializable





