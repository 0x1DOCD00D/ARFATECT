package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0025_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0025_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 6) match { case true => (U + 10); case false => ((U < 19) match { case true => ((U * 3) - 1); case false => (SafeDiv[U, 3] + 5) }) }
  type LibMut[U <: Int] = LibMutBase[U] + (-2)
  val mutCheck = summon[Rtlo[LibMut, (-7)] =:= 51]
