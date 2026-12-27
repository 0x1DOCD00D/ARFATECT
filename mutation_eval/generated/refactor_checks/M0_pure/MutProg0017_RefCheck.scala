package arfatect.mut.refprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0017_RefCheck:
  import arfatect.mut.oh.M0_pure.MutProg0017_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > (-3)) match { case true => ((U * 3) - 11); case false => ((U * 2) + 2) }
  type LibRef[U <: Int] = (LibRefBase[U] + 4) - 4
  val refCheck0 = summon[Rtlo[LibRef, 8] =:= (-268)]
