package arfatect.mut.refprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0169_RefCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0169_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 21) match { case true => ((U * 3) - 12); case false => ((U * 3) + 10) }
  type LibRef[U <: Int] = (LibRefBase[U] + 9) - 9
  val refCheck0 = summon[Rtlo[LibRef, (-4)] =:= 64]
