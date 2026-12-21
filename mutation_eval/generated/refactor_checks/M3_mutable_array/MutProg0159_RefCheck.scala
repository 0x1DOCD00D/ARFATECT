package arfatect.mut.refprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0159_RefCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0159_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 3) + 2), 9] * 4) + 3) + 6) - 6)
  val refCheck0 = summon[Rtlo[LibRef, (-7)] =:= 45]
