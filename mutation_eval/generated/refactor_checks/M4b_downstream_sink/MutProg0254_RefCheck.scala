package arfatect.mut.refprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0254_RefCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0254_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 1) match { case true => ((U * (-2)) - 4); case false => ((U * 3) + 5) }
  type LibRef[U <: Int] = (LibRefBase[U] + 9) - 9
  val refCheck0 = summon[Rtlo[LibRef, (-5)] =:= 86]
