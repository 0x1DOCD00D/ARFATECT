package arfatect.mut.refprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0177_RefCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0177_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < (-3)) match { case true => (U + 3); case false => ((U < 2) match { case true => ((U * 3) - 2); case false => (SafeDiv[U, 4] + 5) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 5) - 5
  val refCheck0 = summon[Rtlo[LibRef, (-6)] =:= 38]
