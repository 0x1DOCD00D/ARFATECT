package arfatect.mut.refprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0209_RefCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0209_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 19) match { case true => ((U * (-2)) - 14); case false => ((U * 2) + 9) }
  type LibRef[U <: Int] = (LibRefBase[U] + 3) - 3
  val refCheck0 = summon[Rtlo[LibRef, (-4)] =:= (-7671)]
