package arfatect.mut.refprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0218_RefCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0218_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < (-3)) match { case true => (U + 3); case false => ((U < 7) match { case true => ((U * 3) - 9); case false => (SafeDiv[U, 2] + 8) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 7) - 7
  val refCheck0 = summon[Rtlo[LibRef, (-6)] =:= 1418]
