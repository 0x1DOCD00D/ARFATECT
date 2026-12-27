package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0028_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0028_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 24) match { case true => ((U * (-2)) - 10); case false => ((U * 3) + 9) }
  type LibMut[U <: Int] = LibMutBase[U] + 2
  val mutCheck = summon[Rtlo[LibMut, (-2)] =:= (-279)]
