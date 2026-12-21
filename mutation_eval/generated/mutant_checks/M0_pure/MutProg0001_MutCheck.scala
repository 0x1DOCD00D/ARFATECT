package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0001_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0001_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 3) match { case true => (U + 5); case false => ((U < 9) match { case true => ((U * 2) - 3); case false => (SafeDiv[U, 3] + 3) }) }
  type LibMut[U <: Int] = LibMutBase[U] + (-2)
  val mutCheck = summon[Rtlo[LibMut, (-8)] =:= 9]
