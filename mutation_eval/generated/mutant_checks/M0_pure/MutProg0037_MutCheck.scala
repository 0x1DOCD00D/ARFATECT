package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0037_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0037_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 5) match { case true => (U + 10); case false => ((U < 12) match { case true => ((U * 3) - 9); case false => (SafeDiv[U, 4] + 5) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 4
  val mutCheck = summon[Rtlo[LibMut, (-6)] =:= (-22)]
