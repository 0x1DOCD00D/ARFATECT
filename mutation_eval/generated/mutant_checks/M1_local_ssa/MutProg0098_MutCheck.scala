package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0098_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0098_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < (-2)) match { case true => (U + 10); case false => ((U < 3) match { case true => ((U * 2) - 1); case false => (SafeDiv[U, 3] + 7) }) }
  type LibMut[U <: Int] = LibMutBase[U] + (-2)
  val mutCheck = summon[Rtlo[LibMut, (-3)] =:= 21]
