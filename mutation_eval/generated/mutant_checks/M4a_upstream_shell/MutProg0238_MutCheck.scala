package arfatect.mut.mutprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0238_MutCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0238_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 9) * 4), 2] - 2) + 1)
  val mutCheck = summon[Rtlo[LibMut, 6] =:= 63171]
