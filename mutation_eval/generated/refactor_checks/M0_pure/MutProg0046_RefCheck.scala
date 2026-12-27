package arfatect.mut.refprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0046_RefCheck:
  import arfatect.mut.oh.M0_pure.MutProg0046_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 5) + 5), 5] * 3) + 6) + 9) - 9)
  val refCheck0 = summon[Rtlo[LibRef, (-8)] =:= 10]
