package arfatect.mut.refprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0011_RefCheck:
  import arfatect.mut.oh.M0_pure.MutProg0011_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 4) * 4), 2] - 5) + 5) - 5)
  val refCheck0 = summon[Rtlo[LibRef, 6] =:= 1038]
