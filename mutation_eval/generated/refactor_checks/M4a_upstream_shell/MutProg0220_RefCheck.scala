package arfatect.mut.refprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0220_RefCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0220_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 5) + 5), 7] * 3) + 10) + 4) - 4)
  val refCheck0 = summon[Rtlo[LibRef, 5] =:= (-35)]
