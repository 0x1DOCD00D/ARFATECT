package arfatect.mut.mutprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0198_MutCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0198_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U < 2) match { case true => (U + 7); case false => ((U < 17) match { case true => ((U * 2) - 3); case false => (SafeDiv[U, 2] + 13) }) }
  type LibMut[U <: Int] = LibMutBase[U] + (-2)
  val mutCheck = summon[Rtlo[LibMut, 3] =:= 81]
