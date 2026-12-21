package arfatect.mut.mutprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0247_MutCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0247_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 5) + 3), 11] * 4) + 1) + (-3))
  val mutCheck = summon[Rtlo[LibMut, (-2)] =:= 99]
