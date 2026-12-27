package arfatect.mut.refprobe.M3_mutable_array

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0151_RefCheck:
  import arfatect.mut.oh.M3_mutable_array.MutProg0151_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = ((((SafeMod[((U * 3) + 8), 11] * 2) + 0) + 2) - 2)
  val refCheck0 = summon[Rtlo[LibRef, (-7)] =:= 71]
