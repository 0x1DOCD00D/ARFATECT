package arfatect.mut.refprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0042_RefCheck:
  import arfatect.mut.oh.M0_pure.MutProg0042_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 5) * 4), 2] - (-1)) + 2) - 2)
  val refCheck0 = summon[Rtlo[LibRef, (-8)] =:= 781]
