package arfatect.mut.refprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0154_RefCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0154_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 12) match { case true => ((U * 3) - 8); case false => ((U * 1) + 6) }
  type LibRef[U <: Int] = (LibRefBase[U] + 4) - 4
  val refCheck0 = summon[Rtlo[LibRef, (-7)] =:= 309]
