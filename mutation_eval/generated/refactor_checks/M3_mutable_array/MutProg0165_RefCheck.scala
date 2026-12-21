package arfatect.mut.refprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0165_RefCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0165_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 3) + 7), 5] * 2) + (-5)) + 9) - 9)
  val refCheck0 = summon[Rtlo[LibRef, (-8)] =:= 49]
