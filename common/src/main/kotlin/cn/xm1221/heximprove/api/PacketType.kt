package cn.xm1221.heximprove.api

class PacketType(id:String){
   companion object{
       @JvmStatic
       val PARITCLE = PacketType("particle")
       @JvmStatic
       val PATTERN = PacketType("pattern")
       @JvmStatic
       val BEEP = PacketType("beep")
       @JvmStatic
       val UNKNOWN = PacketType("unknown")
   }
}