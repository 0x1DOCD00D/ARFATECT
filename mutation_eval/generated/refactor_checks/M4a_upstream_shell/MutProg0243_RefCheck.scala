package arfatect.mut.refprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0243_RefCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0243_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 8) * 4), 3] - (-3)) + 3) - 3)
  val refCheck0 = summon[Rtlo[LibRef, (-7)] =:= (-4350)]
