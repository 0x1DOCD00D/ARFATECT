package arfatect.mut.mutprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0193_MutCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0193_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 25) match { case true => ((U * (-2)) - 5); case false => ((U * 1) + 6) }
  type LibMut[U <: Int] = LibMutBase[U] + 2
  val mutCheck = summon[Rtlo[LibMut, (-1)] =:= (-63)]
