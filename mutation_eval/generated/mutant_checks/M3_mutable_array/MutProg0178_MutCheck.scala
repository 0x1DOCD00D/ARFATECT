package arfatect.mut.mutprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0178_MutCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0178_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 10) match { case true => ((U * (-2)) - 10); case false => ((U * 2) + 4) }
  type LibMut[U <: Int] = LibMutBase[U] + 3
  val mutCheck = summon[Rtlo[LibMut, (-2)] =:= (-22)]
