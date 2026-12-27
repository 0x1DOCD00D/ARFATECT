package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0010_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0010_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < (-3)) match { case true => (U + 7); case false => ((U < 7) match { case true => ((U * 3) - 3); case false => (SafeDiv[U, 4] + 8) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 2
  val mutCheck = summon[Rtlo[LibMut, (-4)] =:= 167]
