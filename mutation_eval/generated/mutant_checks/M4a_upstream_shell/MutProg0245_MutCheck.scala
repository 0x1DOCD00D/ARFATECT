package arfatect.mut.mutprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0245_MutCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0245_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 3) + 3), 9] * 2) + 1) + 3)
  val mutCheck = summon[Rtlo[LibMut, 1] =:= 20]
