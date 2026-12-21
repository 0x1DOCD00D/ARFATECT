package arfatect.mut.refprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0021_RefCheck:
  import arfatect.mut.oh.M0_pure.MutProg0021_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 5) + 3), 11] * 2) + 8) + 8) - 8)
  val refCheck0 = summon[Rtlo[LibRef, (-7)] =:= 29]
