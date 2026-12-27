package arfatect.mut.refprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0214_RefCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0214_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 10) * 5), 2] - 8) + 6) - 6)
  val refCheck0 = summon[Rtlo[LibRef, 0] =:= 504972]
