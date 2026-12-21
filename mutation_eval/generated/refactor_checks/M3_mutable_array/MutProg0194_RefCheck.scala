package arfatect.mut.refprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0194_RefCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0194_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 7) match { case true => ((U * 2) - 12); case false => ((U * 2) + 4) }
  type LibRef[U <: Int] = (LibRefBase[U] + 8) - 8
  val refCheck0 = summon[Rtlo[LibRef, (-5)] =:= 134]
