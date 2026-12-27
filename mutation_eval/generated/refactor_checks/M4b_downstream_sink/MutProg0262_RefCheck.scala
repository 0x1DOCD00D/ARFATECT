package arfatect.mut.refprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0262_RefCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0262_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 1) match { case true => ((U * 3) - 10); case false => ((U * 1) + 10) }
  type LibRef[U <: Int] = (LibRefBase[U] + 4) - 4
  val refCheck0 = summon[Rtlo[LibRef, (-6)] =:= 17891]
