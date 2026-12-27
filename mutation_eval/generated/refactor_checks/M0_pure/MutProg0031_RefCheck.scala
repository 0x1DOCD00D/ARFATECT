package arfatect.mut.refprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0031_RefCheck:
  import arfatect.mut.oh.M0_pure.MutProg0031_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 2) + 10), 7] * 3) + 10) + 6) - 6)
  val refCheck0 = summon[Rtlo[LibRef, (-6)] =:= 62]
