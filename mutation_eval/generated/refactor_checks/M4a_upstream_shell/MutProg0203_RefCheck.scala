package arfatect.mut.refprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0203_RefCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0203_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 10) * 3), 2] - 2) + 7) - 7)
  val refCheck0 = summon[Rtlo[LibRef, (-8)] =:= 5948]
