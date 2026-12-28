package cn.xm1221.heximprove.api

enum class PacketType(val id: String) {
    PARTICLE("particle"),
    PATTERN("pattern"),
    BEEP("beep"),
    SOUND("sound"),
    UNKNOWN("unknown"),
}
