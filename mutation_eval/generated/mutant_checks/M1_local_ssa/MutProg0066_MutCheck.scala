package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0066_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0066_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < (-3)) match { case true => (U + 5); case false => ((U < 15) match { case true => ((U * 3) - 5); case false => (SafeDiv[U, 2] + 6) }) }
  type LibMut[U <: Int] = LibMutBase[U] + (-2)
  val mutCheck = summon[Rtlo[LibMut, (-8)] =:= 36]
