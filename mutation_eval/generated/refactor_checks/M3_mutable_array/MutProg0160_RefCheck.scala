package arfatect.mut.refprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0160_RefCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0160_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 20) match { case true => ((U * (-2)) - 7); case false => ((U * 3) + 3) }
  type LibRef[U <: Int] = (LibRefBase[U] + 3) - 3
  val refCheck0 = summon[Rtlo[LibRef, (-3)] =:= (-141)]
