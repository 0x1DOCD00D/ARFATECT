package arfatect.mut.refprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0018_RefCheck:
  import arfatect.mut.oh.M0_pure.MutProg0018_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < (-3)) match { case true => (U + 10); case false => ((U < 2) match { case true => ((U * 2) - 9); case false => (SafeDiv[U, 4] + 8) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 6) - 6
  val refCheck0 = summon[Rtlo[LibRef, 4] =:= 35]
