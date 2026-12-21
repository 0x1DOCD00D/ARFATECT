package arfatect.mut.mutprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0214_MutCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0214_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 10) * 5), 2] - 8) + 1)
  val mutCheck = summon[Rtlo[LibMut, 0] =:= 504972]
