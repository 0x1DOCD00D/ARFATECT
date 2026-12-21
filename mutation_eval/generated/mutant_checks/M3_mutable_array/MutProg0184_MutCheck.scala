package arfatect.mut.mutprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0184_MutCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0184_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > (-5)) match { case true => ((U * (-2)) - 7); case false => ((U * 2) + 8) }
  type LibMut[U <: Int] = LibMutBase[U] + 2
  val mutCheck = summon[Rtlo[LibMut, 2] =:= (-87)]
