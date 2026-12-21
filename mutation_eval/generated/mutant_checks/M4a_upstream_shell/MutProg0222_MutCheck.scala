package arfatect.mut.mutprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0222_MutCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0222_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < (-1)) match { case true => (U + 3); case false => ((U < 15) match { case true => ((U * 3) - 1); case false => (SafeDiv[U, 2] + 7) }) }
  type LibMut[U <: Int] = LibMutBase[U] + (-2)
  val mutCheck = summon[Rtlo[LibMut, (-5)] =:= 1080]
