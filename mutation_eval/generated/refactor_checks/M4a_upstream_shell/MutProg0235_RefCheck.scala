package arfatect.mut.refprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0235_RefCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0235_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 2) * 5), 2] - 7) + 6) - 6)
  val refCheck0 = summon[Rtlo[LibRef, 0] =:= 2304]
