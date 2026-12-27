package arfatect.mut.mutprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0225_MutCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0225_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 10) match { case true => ((U * (-2)) - 10); case false => ((U * 2) + 12) }
  type LibMut[U <: Int] = LibMutBase[U] + 1
  val mutCheck = summon[Rtlo[LibMut, (-3)] =:= (-207025)]
