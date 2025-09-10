package xyz.emuci.omniassist

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform