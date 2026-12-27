package arfatect.mut.refprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0180_RefCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0180_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 22) match { case true => ((U * 3) - 12); case false => ((U * 2) + 1) }
  type LibRef[U <: Int] = (LibRefBase[U] + 5) - 5
  val refCheck0 = summon[Rtlo[LibRef, (-8)] =:= 214]
