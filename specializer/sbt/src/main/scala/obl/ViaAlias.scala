package obl
object ViaAlias:
  // this file names only mid.Mid.NetV
  val viaAlias = summon[mid.Mid.NetV[1000] =:= 900]
