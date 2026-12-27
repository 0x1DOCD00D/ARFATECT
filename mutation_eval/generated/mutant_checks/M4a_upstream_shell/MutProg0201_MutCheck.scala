package arfatect.mut.mutprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0201_MutCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0201_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < (-2)) match { case true => (U + 3); case false => ((U < 9) match { case true => ((U * 2) - 6); case false => (SafeDiv[U, 3] + 5) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 4
  val mutCheck = summon[Rtlo[LibMut, (-1)] =:= 1352]
