package arfatect.mut.refprobe.M4a_upstream_shell

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0232_RefCheck:
  import arfatect.mut.oh.M4a_upstream_shell.MutProg0232_OpenHolesRTLO.Rtlo
  type LibRefBase[U <: Int] <: Int = (U > 24) match { case true => ((U * 3) - 12); case false => ((U * 2) + 1) }
  type LibRef[U <: Int] = (LibRefBase[U] + 2) - 2
  val refCheck0 = summon[Rtlo[LibRef, 6] =:= 35020]
