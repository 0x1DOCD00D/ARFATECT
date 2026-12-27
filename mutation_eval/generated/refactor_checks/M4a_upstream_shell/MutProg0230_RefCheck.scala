package arfatect.mut.refprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0230_RefCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0230_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 17) match { case true => ((U * 2) - 7); case false => ((U * 3) + 2) }
  type LibRef[U <: Int] = (LibRefBase[U] + 9) - 9
  val refCheck0 = summon[Rtlo[LibRef, (-5)] =:= 10782]
