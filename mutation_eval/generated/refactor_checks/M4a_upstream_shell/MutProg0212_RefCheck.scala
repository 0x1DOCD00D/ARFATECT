package arfatect.mut.refprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0212_RefCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0212_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 5) * 4), 2] - 8) + 2) - 2)
  val refCheck0 = summon[Rtlo[LibRef, (-7)] =:= 2884]
