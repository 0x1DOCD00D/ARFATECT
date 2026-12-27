package arfatect.mut.refprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0187_RefCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0187_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < 2) match { case true => (U + 5); case false => ((U < 20) match { case true => ((U * 2) - 4); case false => (SafeDiv[U, 3] + 13) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 9) - 9
  val refCheck0 = summon[Rtlo[LibRef, 0] =:= 67]
