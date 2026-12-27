package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0032_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0032_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 2) match { case true => ((U * (-2)) - 5); case false => ((U * 1) + 4) }
  type LibMut[U <: Int] = LibMutBase[U] + 1
  val mutCheck = summon[Rtlo[LibMut, (-8)] =:= (-414)]
