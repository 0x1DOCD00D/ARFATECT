package arfatect.mut.mutprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0180_MutCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0180_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 22) match { case true => ((U * 3) - 12); case false => ((U * 2) + 1) }
  type LibMut[U <: Int] = LibMutBase[U] + 1
  val mutCheck = summon[Rtlo[LibMut, (-8)] =:= 214]
