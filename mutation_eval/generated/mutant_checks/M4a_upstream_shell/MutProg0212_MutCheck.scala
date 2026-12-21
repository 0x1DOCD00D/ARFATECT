package arfatect.mut.mutprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0212_MutCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0212_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 5) * 4), 2] - 8) + 1)
  val mutCheck = summon[Rtlo[LibMut, (-7)] =:= 2884]
