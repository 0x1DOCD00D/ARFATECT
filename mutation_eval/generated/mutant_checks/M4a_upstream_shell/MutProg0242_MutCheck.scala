package arfatect.mut.mutprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0242_MutCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0242_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 2) + 8), 9] * 4) + 9) + (-3))
  val mutCheck = summon[Rtlo[LibMut, 0] =:= (-32)]
