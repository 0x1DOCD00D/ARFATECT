package arfatect.mut.refprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0229_RefCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0229_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 8) * 4), 3] - 4) + 7) - 7)
  val refCheck0 = summon[Rtlo[LibRef, (-2)] =:= 50324]
