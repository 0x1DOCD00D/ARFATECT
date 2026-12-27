package arfatect.mut.refprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0248_RefCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0248_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 2) match { case true => ((U * 3) - 1); case false => ((U * 1) + 6) }
  type LibRef[U <: Int] = (LibRefBase[U] + 4) - 4
  val refCheck0 = summon[Rtlo[LibRef, (-8)] =:= 24336]
