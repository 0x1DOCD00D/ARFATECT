package arfatect.mut.refprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0207_RefCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0207_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 3) + 10), 9] * 3) + 0) + 3) - 3)
  val refCheck0 = summon[Rtlo[LibRef, (-1)] =:= 32]
