package arfatect.mut.mutprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0217_MutCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0217_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 5) + 9), 9] * 2) + (-2)) + 2)
  val mutCheck = summon[Rtlo[LibMut, (-7)] =:= 31]
