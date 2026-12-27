package arfatect.mut.refprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0233_RefCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0233_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 3) + 9), 11] * 4) + 2) + 5) - 5)
  val refCheck0 = summon[Rtlo[LibRef, (-5)] =:= (-24)]
