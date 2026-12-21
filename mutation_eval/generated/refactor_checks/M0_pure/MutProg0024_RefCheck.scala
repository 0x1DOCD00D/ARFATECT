package arfatect.mut.refprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0024_RefCheck:
  import arfatect.mut.oh.M0_pure.MutProg0024_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 2) match { case true => ((U * 2) - 2); case false => ((U * 3) + 2) }
  type LibRef[U <: Int] = (LibRefBase[U] + 5) - 5
  val refCheck0 = summon[Rtlo[LibRef, 5] =:= (-723)]
