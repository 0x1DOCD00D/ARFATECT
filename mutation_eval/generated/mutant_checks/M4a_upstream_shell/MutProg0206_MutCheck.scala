package arfatect.mut.mutprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0206_MutCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0206_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < (-2)) match { case true => (U + 6); case false => ((U < 14) match { case true => ((U * 2) - 8); case false => (SafeDiv[U, 2] + 4) }) }
  type LibMut[U <: Int] = LibMutBase[U] + (-2)
  val mutCheck = summon[Rtlo[LibMut, (-5)] =:= 2567]
