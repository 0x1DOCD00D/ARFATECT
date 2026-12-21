package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0029_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0029_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 5) match { case true => (U + 6); case false => ((U < 10) match { case true => ((U * 3) - 9); case false => (SafeDiv[U, 2] + 3) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 2
  val mutCheck = summon[Rtlo[LibMut, (-6)] =:= 11]
