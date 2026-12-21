package arfatect.mut.refprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0282_RefCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0282_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 6) match { case true => ((U * 2) - 6); case false => ((U * 3) + 6) }
  type LibRef[U <: Int] = (LibRefBase[U] + 5) - 5
  val refCheck0 = summon[Rtlo[LibRef, (-8)] =:= 4560]
