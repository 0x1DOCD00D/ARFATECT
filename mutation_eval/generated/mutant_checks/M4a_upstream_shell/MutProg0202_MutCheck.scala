package arfatect.mut.mutprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0202_MutCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0202_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 15) match { case true => ((U * 2) - 12); case false => ((U * 2) + 9) }
  type LibMut[U <: Int] = LibMutBase[U] + (-2)
  val mutCheck = summon[Rtlo[LibMut, (-6)] =:= (-30016)]
