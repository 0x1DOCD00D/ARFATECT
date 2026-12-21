package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0004_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0004_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 24) match { case true => ((U * 2) - 8); case false => ((U * 3) + 3) }
  type LibMut[U <: Int] = LibMutBase[U] + 1
  val mutCheck = summon[Rtlo[LibMut, 6] =:= (-49)]
