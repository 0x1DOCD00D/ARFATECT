package arfatect.mut.mutprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0161_MutCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0161_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < (-4)) match { case true => (U + 2); case false => ((U < 8) match { case true => ((U * 3) - 9); case false => (SafeDiv[U, 2] + 14) }) }
  type LibMut[U <: Int] = LibMutBase[U] + (-2)
  val mutCheck = summon[Rtlo[LibMut, (-3)] =:= 83]
