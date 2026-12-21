package arfatect.mut.refprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0155_RefCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0155_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < 6) match { case true => (U + 7); case false => ((U < 19) match { case true => ((U * 2) - 4); case false => (SafeDiv[U, 3] + 9) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 4) - 4
  val refCheck0 = summon[Rtlo[LibRef, (-2)] =:= 93]
