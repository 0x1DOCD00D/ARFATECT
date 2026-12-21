package arfatect.mut.refprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0189_RefCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0189_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < 0) match { case true => (U + 2); case false => ((U < 14) match { case true => ((U * 3) - 2); case false => (SafeDiv[U, 4] + 10) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 2) - 2
  val refCheck0 = summon[Rtlo[LibRef, (-3)] =:= 48]
