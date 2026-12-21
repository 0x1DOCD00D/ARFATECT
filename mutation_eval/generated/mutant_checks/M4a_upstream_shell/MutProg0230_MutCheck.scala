package arfatect.mut.mutprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0230_MutCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0230_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 17) match { case true => ((U * 2) - 7); case false => ((U * 3) + 2) }
  type LibMut[U <: Int] = LibMutBase[U] + (-2)
  val mutCheck = summon[Rtlo[LibMut, (-5)] =:= 10782]
