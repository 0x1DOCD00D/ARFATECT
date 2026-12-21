package arfatect.mut.mutprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0204_MutCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0204_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 14) * 3), 3] - 1) + 3)
  val mutCheck = summon[Rtlo[LibMut, (-4)] =:= (-986)]
