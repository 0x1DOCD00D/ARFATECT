package arfatect.mut.refprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0211_RefCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0211_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < 0) match { case true => (U + 5); case false => ((U < 15) match { case true => ((U * 3) - 9); case false => (SafeDiv[U, 2] + 13) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 9) - 9
  val refCheck0 = summon[Rtlo[LibRef, (-8)] =:= 2053]
