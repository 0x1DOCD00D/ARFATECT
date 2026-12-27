package arfatect.mut.mutprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0239_MutCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0239_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 0) match { case true => (U + 2); case false => ((U < 13) match { case true => ((U * 3) - 1); case false => (SafeDiv[U, 4] + 7) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 4
  val mutCheck = summon[Rtlo[LibMut, (-1)] =:= 1757]
