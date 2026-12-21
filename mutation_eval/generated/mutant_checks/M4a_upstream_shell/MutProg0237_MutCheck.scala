package arfatect.mut.mutprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0237_MutCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0237_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 4) match { case true => (U + 6); case false => ((U < 21) match { case true => ((U * 3) - 3); case false => (SafeDiv[U, 3] + 14) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 4
  val mutCheck = summon[Rtlo[LibMut, (-6)] =:= 120219]
