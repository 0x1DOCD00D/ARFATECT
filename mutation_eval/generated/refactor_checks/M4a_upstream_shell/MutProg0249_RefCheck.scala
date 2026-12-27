package arfatect.mut.refprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0249_RefCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0249_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 3) + 4), 7] * 4) + (-4)) + 6) - 6)
  val refCheck0 = summon[Rtlo[LibRef, 5] =:= 7]
