package arfatect.mut.refprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0178_RefCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0178_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 10) match { case true => ((U * (-2)) - 10); case false => ((U * 2) + 4) }
  type LibRef[U <: Int] = (LibRefBase[U] + 3) - 3
  val refCheck0 = summon[Rtlo[LibRef, (-2)] =:= (-22)]
