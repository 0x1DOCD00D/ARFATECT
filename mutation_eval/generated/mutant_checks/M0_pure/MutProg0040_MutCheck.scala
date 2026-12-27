package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0040_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0040_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 11) match { case true => ((U * (-2)) - 10); case false => ((U * 3) + 1) }
  type LibMut[U <: Int] = LibMutBase[U] + 2
  val mutCheck = summon[Rtlo[LibMut, (-4)] =:= (-152)]
