package arfatect.mut.refprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0008_RefCheck:
  import arfatect.mut.oh.M0_pure.MutProg0008_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 5) + 8), 5] * 3) + (-1)) + 6) - 6)
  val refCheck0 = summon[Rtlo[LibRef, (-6)] =:= 13]
