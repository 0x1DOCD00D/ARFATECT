package arfatect.mut.mutprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0223_MutCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0223_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 10) match { case true => ((U * 3) - 11); case false => ((U * 1) + 11) }
  type LibMut[U <: Int] = LibMutBase[U] + (-2)
  val mutCheck = summon[Rtlo[LibMut, 7] =:= 492634]
