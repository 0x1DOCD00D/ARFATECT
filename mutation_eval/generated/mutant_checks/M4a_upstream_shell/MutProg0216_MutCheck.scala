package arfatect.mut.mutprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0216_MutCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0216_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 7) * 3), 2] - 8) + 3)
  val mutCheck = summon[Rtlo[LibMut, (-7)] =:= 47367]
