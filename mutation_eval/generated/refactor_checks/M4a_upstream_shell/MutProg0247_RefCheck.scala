package arfatect.mut.refprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0247_RefCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0247_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 5) + 3), 11] * 4) + 1) + 2) - 2)
  val refCheck0 = summon[Rtlo[LibRef, (-2)] =:= 99]
