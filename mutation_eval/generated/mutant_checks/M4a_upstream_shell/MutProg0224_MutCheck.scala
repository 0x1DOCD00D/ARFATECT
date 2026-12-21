package arfatect.mut.mutprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0224_MutCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0224_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 2) match { case true => (U + 4); case false => ((U < 9) match { case true => ((U * 3) - 7); case false => (SafeDiv[U, 3] + 7) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 4
  val mutCheck = summon[Rtlo[LibMut, (-6)] =:= (-81)]
