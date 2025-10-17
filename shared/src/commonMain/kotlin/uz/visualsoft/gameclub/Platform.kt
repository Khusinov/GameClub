package uz.visualsoft.gameclub

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform