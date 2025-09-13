package com.upn.movil3431.entities

data class Music(
    var id: String? = null,
    var name: String? = null,
    var artista: String? = null
) {
    // Constructor vacío necesario para Firebase
    constructor(): this(null, null, null)
}