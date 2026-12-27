package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0035_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0035_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 25) match { case true => ((U * (-2)) - 4); case false => ((U * 1) + 10) }
  type LibMut[U <: Int] = LibMutBase[U] + 1
  val mutCheck = summon[Rtlo[LibMut, (-7)] =:= (-491)]
