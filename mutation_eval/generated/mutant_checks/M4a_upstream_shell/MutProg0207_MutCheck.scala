package arfatect.mut.mutprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0207_MutCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0207_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 3) + 10), 9] * 3) + 0) + 2)
  val mutCheck = summon[Rtlo[LibMut, (-1)] =:= 32]
