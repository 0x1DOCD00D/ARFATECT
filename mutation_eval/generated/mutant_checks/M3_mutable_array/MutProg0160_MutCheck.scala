package arfatect.mut.mutprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0160_MutCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0160_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 20) match { case true => ((U * (-2)) - 7); case false => ((U * 3) + 3) }
  type LibMut[U <: Int] = LibMutBase[U] + 2
  val mutCheck = summon[Rtlo[LibMut, (-3)] =:= (-141)]
