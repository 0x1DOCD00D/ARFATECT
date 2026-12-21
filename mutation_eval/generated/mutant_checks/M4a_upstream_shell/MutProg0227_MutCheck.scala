package arfatect.mut.mutprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0227_MutCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0227_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 25) match { case true => ((U * 2) - 12); case false => ((U * 3) + 6) }
  type LibMut[U <: Int] = LibMutBase[U] + 2
  val mutCheck = summon[Rtlo[LibMut, (-7)] =:= (-60146)]
