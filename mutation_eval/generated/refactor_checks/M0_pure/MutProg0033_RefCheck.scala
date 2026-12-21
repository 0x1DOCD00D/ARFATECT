package arfatect.mut.refprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0033_RefCheck:
  import arfatect.mut.oh.M0_pure.MutProg0033_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 8) * 5), 3] - (-5)) + 6) - 6)
  val refCheck0 = summon[Rtlo[LibRef, (-3)] =:= (-240)]
