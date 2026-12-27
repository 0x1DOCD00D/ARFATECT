package arfatect.mut.mutprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0226_MutCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0226_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 2) + 3), 5] * 4) + 2) + (-3))
  val mutCheck = summon[Rtlo[LibMut, 1] =:= 16]
