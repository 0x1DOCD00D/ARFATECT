package arfatect.mut.mutprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0233_MutCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0233_OpenHolesRTLO.Rtlo
  type LibMut[U <: Int] = (((SafeMod[((U * 3) + 9), 11] * 4) + 2) + 3)
  val mutCheck = summon[Rtlo[LibMut, (-5)] =:= (-24)]
