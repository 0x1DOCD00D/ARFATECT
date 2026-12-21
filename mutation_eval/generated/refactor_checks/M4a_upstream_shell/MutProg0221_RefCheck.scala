package arfatect.mut.refprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0221_RefCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0221_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 2) match { case true => ((U * 2) - 3); case false => ((U * 2) + 12) }
  type LibRef[U <: Int] = (LibRefBase[U] + 6) - 6
  val refCheck0 = summon[Rtlo[LibRef, (-1)] =:= 10381]
