package arfatect.mut.mutprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0240_MutCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0240_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 5) match { case true => (U + 4); case false => ((U < 13) match { case true => ((U * 3) - 7); case false => (SafeDiv[U, 2] + 8) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 4
  val mutCheck = summon[Rtlo[LibMut, (-7)] =:= 3274]
