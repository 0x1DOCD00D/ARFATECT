package arfatect.mut.refprobe.M0_pure

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0002_RefCheck:
  import arfatect.mut.oh.M0_pure.MutProg0002_OpenHolesRTLO.Rtlo
  type LibRef[U <: Int] = (((SafeDiv[((U + 2) * 3), 3] - (-3)) + 7) - 7)
  val refCheck0 = summon[Rtlo[LibRef, 0] =:= (-230)]
