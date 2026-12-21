package arfatect.mut.refprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0166_RefCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0166_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < 4) match { case true => (U + 2); case false => ((U < 21) match { case true => ((U * 3) - 2); case false => (SafeDiv[U, 2] + 6) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 3) - 3
  val refCheck0 = summon[Rtlo[LibRef, (-5)] =:= 94]
