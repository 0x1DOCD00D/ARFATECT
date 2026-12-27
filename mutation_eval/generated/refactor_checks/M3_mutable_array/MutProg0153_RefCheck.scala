package arfatect.mut.refprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0153_RefCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0153_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 6) match { case true => ((U * 3) - 13); case false => ((U * 2) + 6) }
  type LibRef[U <: Int] = (LibRefBase[U] + 9) - 9
  val refCheck0 = summon[Rtlo[LibRef, (-3)] =:= 201]
