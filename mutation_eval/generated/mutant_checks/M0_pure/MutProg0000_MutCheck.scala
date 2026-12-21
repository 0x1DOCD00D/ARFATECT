package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0000_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0000_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 2) match { case true => (U + 6); case false => ((U < 15) match { case true => ((U * 2) - 6); case false => (SafeDiv[U, 4] + 3) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 4
  val mutCheck = summon[Rtlo[LibMut, (-6)] =:= (-1)]
