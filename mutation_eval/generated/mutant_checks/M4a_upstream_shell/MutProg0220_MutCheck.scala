package arfatect.mut.mutprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0220_MutCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0220_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 5) + 5), 7] * 3) + 10) + 2)
  val mutCheck = summon[Rtlo[LibMut, 5] =:= (-35)]
