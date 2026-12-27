package arfatect.mut.refprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0027_RefCheck:
  import arfatect.mut.oh.M0_pure.MutProg0027_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < (-1)) match { case true => (U + 10); case false => ((U < 16) match { case true => ((U * 3) - 5); case false => (SafeDiv[U, 4] + 14) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 6) - 6
  val refCheck0 = summon[Rtlo[LibRef, (-4)] =:= 151]
