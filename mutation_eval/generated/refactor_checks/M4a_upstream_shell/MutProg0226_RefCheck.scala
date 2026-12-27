package arfatect.mut.refprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0226_RefCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0226_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 2) + 3), 5] * 4) + 2) + 7) - 7)
  val refCheck0 = summon[Rtlo[LibRef, 1] =:= 16]
