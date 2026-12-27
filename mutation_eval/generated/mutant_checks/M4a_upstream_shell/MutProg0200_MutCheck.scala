package arfatect.mut.mutprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0200_MutCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0200_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 24) match { case true => ((U * 3) - 8); case false => ((U * 1) + 10) }
  type LibMut[U <: Int] = LibMutBase[U] + 3
  val mutCheck = summon[Rtlo[LibMut, (-8)] =:= (-8143)]
