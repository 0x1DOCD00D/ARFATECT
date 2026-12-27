package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0036_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0036_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 2) match { case true => (U + 4); case false => ((U < 17) match { case true => ((U * 3) - 2); case false => (SafeDiv[U, 2] + 14) }) }
  type LibMut[U <: Int] = LibMutBase[U] + 2
  val mutCheck = summon[Rtlo[LibMut, (-8)] =:= (-35)]
