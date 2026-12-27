package arfatect.mut.mutprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0241_MutCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0241_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 2) match { case true => (U + 3); case false => ((U < 16) match { case true => ((U * 3) - 5); case false => (SafeDiv[U, 4] + 11) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 4
  val mutCheck = summon[Rtlo[LibMut, 0] =:= 36]
