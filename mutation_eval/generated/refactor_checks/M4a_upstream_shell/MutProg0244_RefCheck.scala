package arfatect.mut.refprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0244_RefCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0244_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 9) * 4), 3] - 0) + 3) - 3)
  val refCheck0 = summon[Rtlo[LibRef, 2] =:= (-676)]
