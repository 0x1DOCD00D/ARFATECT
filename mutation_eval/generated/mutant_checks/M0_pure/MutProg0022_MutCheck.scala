package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0022_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0022_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < (-2)) match { case true => (U + 8); case false => ((U < 3) match { case true => ((U * 2) - 2); case false => (SafeDiv[U, 4] + 9) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 2
  val mutCheck = summon[Rtlo[LibMut, (-6)] =:= (-53)]
