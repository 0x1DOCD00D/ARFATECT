package arfatect.mut.refprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0208_RefCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0208_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < (-4)) match { case true => (U + 4); case false => ((U < 14) match { case true => ((U * 2) - 4); case false => (SafeDiv[U, 4] + 3) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 9) - 9
  val refCheck0 = summon[Rtlo[LibRef, 4] =:= (-135)]
