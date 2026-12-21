package arfatect.mut.refprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0173_RefCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0173_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < 1) match { case true => (U + 10); case false => ((U < 15) match { case true => ((U * 3) - 9); case false => (SafeDiv[U, 4] + 5) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 7) - 7
  val refCheck0 = summon[Rtlo[LibRef, (-8)] =:= 67]
