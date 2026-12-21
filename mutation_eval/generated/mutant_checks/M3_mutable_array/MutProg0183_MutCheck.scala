package arfatect.mut.mutprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0183_MutCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0183_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 10) match { case true => ((U * (-2)) - 3); case false => ((U * 1) + 3) }
  type LibMut[U <: Int] = LibMutBase[U] + 3
  val mutCheck = summon[Rtlo[LibMut, (-6)] =:= (-72)]
