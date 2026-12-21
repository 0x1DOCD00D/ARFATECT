package arfatect.mut.refprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0188_RefCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0188_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 2) + 10), 11] * 4) + 6) + 5) - 5)
  val refCheck0 = summon[Rtlo[LibRef, (-8)] =:= 61]
