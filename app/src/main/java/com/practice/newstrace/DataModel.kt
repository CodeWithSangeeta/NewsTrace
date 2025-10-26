package com.practice.newstrace

data class Journalist(
    val name: String,
    val designation: String,
    val email: String?
)

data class ApiResponse(
    val status: String,
    val url: String,
    val scraped_at: String,
    val journalists: List<Journalist>
)

