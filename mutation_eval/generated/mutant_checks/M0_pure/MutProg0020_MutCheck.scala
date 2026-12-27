package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0020_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0020_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < (-3)) match { case true => (U + 2); case false => ((U < 2) match { case true => ((U * 2) - 4); case false => (SafeDiv[U, 2] + 4) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 2
  val mutCheck = summon[Rtlo[LibMut, (-6)] =:= (-64)]
