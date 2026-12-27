package arfatect.mut.refprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0162_RefCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0162_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < 1) match { case true => (U + 7); case false => ((U < 8) match { case true => ((U * 2) - 7); case false => (SafeDiv[U, 4] + 11) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 5) - 5
  val refCheck0 = summon[Rtlo[LibRef, 7] =:= 87]
