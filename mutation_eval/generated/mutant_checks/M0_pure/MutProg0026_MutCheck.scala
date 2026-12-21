package arfatect.mut.mutprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0026_MutCheck:
  import arfatect.mut.oh.M0_pure.MutProg0026_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > (-4)) match { case true => ((U * 2) - 7); case false => ((U * 1) + 9) }
  type LibMut[U <: Int] = LibMutBase[U] + 2
  val mutCheck = summon[Rtlo[LibMut, 3] =:= (-54)]
