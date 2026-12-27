package arfatect.mut.refprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0020_RefCheck:
  import arfatect.mut.oh.M0_pure.MutProg0020_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U < (-3)) match { case true => (U + 2); case false => ((U < 2) match { case true => ((U * 2) - 4); case false => (SafeDiv[U, 2] + 4) }) }
  type LibRef[U <: Int] = (LibRefBase[U] + 2) - 2
  val refCheck0 = summon[Rtlo[LibRef, (-6)] =:= (-64)]
