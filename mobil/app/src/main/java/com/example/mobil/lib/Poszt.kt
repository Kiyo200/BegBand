package com.example.mobil.lib

import kotlinx.serialization.Serializable

enum class MediaTipus {
    None, Audio, Video
}

@Serializable
data class Poszt(
    val id: Long,
    val cim: String,
    val szoveg: String,
    val felhasznaloID: Long,
    val felhasznaloNev: String,
    val bandaID: Long,
    val bandaNev: String,
    val banaAvatarURL: String,
    val kepURL: String,
    val mediaURL: String,
    val posztMediaTipus: MediaTipus,
    val status: String
)


class UjPoszt (
    val id: Number,
    var cim: String,
    /*
        felhasznaloID:number;  // lehet szerver
        felhasznaloNev:string;  // lehet szerver
        bandaID:number; // lehet szerver
        bandaNev:string;    // lehet szerver
        banaAvatarURL:string;   // lehet szerver
     */
    var kepURL: String,
    var mediaURL:String,
    var posztMediaTipus:MediaTipus,
    var status:String
)