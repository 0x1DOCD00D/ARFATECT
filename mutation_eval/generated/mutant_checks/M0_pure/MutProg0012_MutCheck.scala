package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0012_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0012_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 18) match { case true => ((U * (-2)) - 3); case false => ((U * 2) + 6) }
  type LibMut[U <: Int] = LibMutBase[U] + (-2)
  val mutCheck = summon[Rtlo[LibMut, (-1)] =:= (-24)]
