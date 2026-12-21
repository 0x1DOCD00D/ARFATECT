package arfatect.mut.mutprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0282_MutCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0282_OpenHolesRTLO.Rtlo
  type LibMutBase[U <: Int] <: Int = (U > 6) match { case true => ((U * 2) - 6); case false => ((U * 3) + 6) }
  type LibMut[U <: Int] = LibMutBase[U] + 3
  val mutCheck = summon[Rtlo[LibMut, (-8)] =:= 4560]
