package arfatect.mut.onh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0109_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U > 20) match { case true => ((U * 2) - 15); case false => ((U * 3) + 1) }
  type StageA[X <: Int, G0 <: Int, G1 <: Int] <: St2[Int, Int, Int] = Tuple1[(G0 + X) * 3] match { case Tuple1[ng0] => ((ng0 > 15) match { case true => St2[(ng0 + (G1 + 2)) + 7, ng0, G1 + 2]; case false => St2[(ng0 + (G1 - 1)) + 7, ng0, G1 - 1] }) }
  type StageB[V1 <: Int, K <: Int, G0 <: Int, G1 <: Int] <: St2[Int, Int, Int] = (K <= 0) match { case true => St2[(V1 + G0) - G1, G0, G1]; case false => StageB[V1 + 1, K - 1, G0 + 3, (G1 * 1) - 2] }
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 3) + ((G0 + M) + 5)) + ((G1 * 2) + Y)) + (Y * (-1))
  type MainOpen[X <: Int, Y <: Int] <: Int = StageA[X, 12, 4] match { case St2[v1, g0a, g1a] => StageB[v1, 5, g0a, g1a] match { case St2[u, g0b, g1b] => PostState[LibV1[u], Y, g0b, g1b] } }
  val check0 = summon[MainOpen[1, 4] =:= 911]
  val check1 = summon[MainOpen[1, 6] =:= 911]
  val check2 = summon[MainOpen[1, 12] =:= 911]
