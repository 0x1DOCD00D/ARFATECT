package arfatect.mut.refprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0239_RefCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0239_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < 0) match { case true => (U + 2); case false => ((U < 13) match { case true => ((U * 3) - 1); case false => (SafeDiv[U, 4] + 7) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 8) - 8
  val refCheck0 = summon[Rtlo[LibRef, (-1)] =:= 1757]
