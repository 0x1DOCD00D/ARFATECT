package arfatect.mut.mutprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0218_MutCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0218_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < (-3)) match { case true => (U + 3); case false => ((U < 7) match { case true => ((U * 3) - 9); case false => (SafeDiv[U, 2] + 8) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 4
  val mutCheck = summon[Rtlo[LibMut, (-6)] =:= 1418]
