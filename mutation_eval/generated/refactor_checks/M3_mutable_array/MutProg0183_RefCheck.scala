package arfatect.mut.refprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0183_RefCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0183_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 10) match { case true => ((U * (-2)) - 3); case false => ((U * 1) + 3) }
  type LibRef[U <: Int] = (LibRefBase[U] + 7) - 7
  val refCheck0 = summon[Rtlo[LibRef, (-6)] =:= (-72)]
