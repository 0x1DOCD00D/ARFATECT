package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0059_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0059_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 3) match { case true => (U + 10); case false => ((U < 8) match { case true => ((U * 3) - 9); case false => (SafeDiv[U, 2] + 12) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 4
  val mutCheck = summon[Rtlo[LibMut, (-8)] =:= 42]
