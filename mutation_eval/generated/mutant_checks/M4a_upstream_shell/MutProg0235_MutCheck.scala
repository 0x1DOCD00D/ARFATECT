package arfatect.mut.mutprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0235_MutCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0235_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 2) * 5), 2] - 7) + (-2))
  val mutCheck = summon[Rtlo[LibMut, 0] =:= 2304]
