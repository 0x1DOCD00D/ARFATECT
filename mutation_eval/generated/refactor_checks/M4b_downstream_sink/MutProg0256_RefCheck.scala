package arfatect.mut.refprobe.M4b_downstream_sink

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0256_RefCheck:
  import arfatect.mut.oh.M4b_downstream_sink.MutProg0256_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 2) + 6), 5] * 4) + 5) + 8) - 8)
  val refCheck0 = summon[Rtlo[LibRef, (-8)] =:= 2035]
