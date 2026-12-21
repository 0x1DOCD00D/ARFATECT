package arfatect.mut.refprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0245_RefCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0245_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 3) + 3), 9] * 2) + 1) + 7) - 7)
  val refCheck0 = summon[Rtlo[LibRef, 1] =:= 20]
