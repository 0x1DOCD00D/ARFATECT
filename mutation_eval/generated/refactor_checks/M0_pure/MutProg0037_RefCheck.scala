package arfatect.mut.refprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0037_RefCheck:
  import arfatect.mut.oh.M0_pure.MutProg0037_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < 5) match { case true => (U + 10); case false => ((U < 12) match { case true => ((U * 3) - 9); case false => (SafeDiv[U, 4] + 5) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 2) - 2
  val refCheck0 = summon[Rtlo[LibRef, (-6)] =:= (-22)]
