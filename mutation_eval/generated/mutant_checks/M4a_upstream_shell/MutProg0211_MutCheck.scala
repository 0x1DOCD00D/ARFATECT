package arfatect.mut.mutprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0211_MutCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0211_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 0) match { case true => (U + 5); case false => ((U < 15) match { case true => ((U * 3) - 9); case false => (SafeDiv[U, 2] + 13) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 2
  val mutCheck = summon[Rtlo[LibMut, (-8)] =:= 2053]
