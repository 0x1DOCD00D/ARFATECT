package arfatect.mut.mutprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0169_MutCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0169_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 21) match { case true => ((U * 3) - 12); case false => ((U * 3) + 10) }
  type LibMut[U <: Int] = LibMutBase[U] + (-2)
  val mutCheck = summon[Rtlo[LibMut, (-4)] =:= 64]
