package arfatect.mut.mutprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0221_MutCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0221_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 2) match { case true => ((U * 2) - 3); case false => ((U * 2) + 12) }
  type LibMut[U <: Int] = LibMutBase[U] + (-2)
  val mutCheck = summon[Rtlo[LibMut, (-1)] =:= 10381]
