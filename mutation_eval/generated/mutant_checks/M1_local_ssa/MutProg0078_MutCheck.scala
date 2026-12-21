package arfatect.mut.mutprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0078_MutCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0078_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 4) match { case true => (U + 8); case false => ((U < 17) match { case true => ((U * 2) - 2); case false => (SafeDiv[U, 2] + 5) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 4
  val mutCheck = summon[Rtlo[LibMut, (-4)] =:= (-59)]
