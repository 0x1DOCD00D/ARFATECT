package arfatect.mut.refprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0201_RefCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0201_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < (-2)) match { case true => (U + 3); case false => ((U < 9) match { case true => ((U * 2) - 6); case false => (SafeDiv[U, 3] + 5) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 8) - 8
  val refCheck0 = summon[Rtlo[LibRef, (-1)] =:= 1352]
