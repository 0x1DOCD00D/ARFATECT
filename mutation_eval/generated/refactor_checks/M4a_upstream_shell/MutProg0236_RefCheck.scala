package arfatect.mut.refprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0236_RefCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0236_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 11) match { case true => ((U * 3) - 7); case false => ((U * 1) + 7) }
  type LibRef[U <: Int] = (LibRefBase[U] + 9) - 9
  val refCheck0 = summon[Rtlo[LibRef, 1] =:= 2908]
