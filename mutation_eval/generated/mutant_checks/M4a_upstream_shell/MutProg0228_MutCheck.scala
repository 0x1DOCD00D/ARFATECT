package arfatect.mut.mutprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0228_MutCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0228_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = ((SafeDiv[((U + 8) * 4), 2] - (-5)) + 1)
  val mutCheck = summon[Rtlo[LibMut, (-6)] =:= 22734]
