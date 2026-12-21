package arfatect.mut.refprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0204_RefCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0204_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 14) * 3), 3] - 1) + 9) - 9)
  val refCheck0 = summon[Rtlo[LibRef, (-4)] =:= (-986)]
