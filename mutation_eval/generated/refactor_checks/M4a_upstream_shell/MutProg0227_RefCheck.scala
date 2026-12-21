package arfatect.mut.refprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0227_RefCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0227_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 25) match { case true => ((U * 2) - 12); case false => ((U * 3) + 6) }
  type LibRef[U <: Int] = (LibRefBase[U] + 6) - 6
  val refCheck0 = summon[Rtlo[LibRef, (-7)] =:= (-60146)]
