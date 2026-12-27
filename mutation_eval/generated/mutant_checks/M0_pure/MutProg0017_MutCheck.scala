package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0017_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0017_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > (-3)) match { case true => ((U * 3) - 11); case false => ((U * 2) + 2) }
  type LibMut[U <: Int] = LibMutBase[U] + 3
  val mutCheck = summon[Rtlo[LibMut, 8] =:= (-268)]
