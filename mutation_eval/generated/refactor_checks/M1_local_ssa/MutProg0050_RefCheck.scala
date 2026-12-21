package arfatect.mut.refprobe.M1_local_ssa

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0050_RefCheck:
  import arfatect.mut.oh.M1_local_ssa.MutProg0050_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 3) + 4), 7] * 3) + 3) + 8) - 8)
  val refCheck0 = summon[Rtlo[LibRef, (-5)] =:= 17]
