package arfatect.mut.refprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0213_RefCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0213_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 10) * 3), 2] - (-3)) + 9) - 9)
  val refCheck0 = summon[Rtlo[LibRef, 3] =:= (-11284)]
