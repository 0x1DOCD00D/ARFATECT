package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0043_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0043_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 5) match { case true => ((U * (-2)) - 8); case false => ((U * 2) + 9) }
  type LibMut[U <: Int] = LibMutBase[U] + 2
  val mutCheck = summon[Rtlo[LibMut, (-8)] =:= (-1129)]
