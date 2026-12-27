package arfatect.mut.refprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0216_RefCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0216_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 7) * 3), 2] - 8) + 8) - 8)
  val refCheck0 = summon[Rtlo[LibRef, (-7)] =:= 47367]
