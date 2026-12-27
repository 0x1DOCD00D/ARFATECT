package arfatect.mut.refprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0215_RefCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0215_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 11) * 5), 2] - 3) + 8) - 8)
  val refCheck0 = summon[Rtlo[LibRef, (-1)] =:= 78987]
