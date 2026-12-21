package arfatect.mut.onh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0130_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U < 5) match { case true => (U + 2); case false => ((U < 15) match { case true => ((U * 3) - 5); case false => (SafeDiv[U, 3] + 11) }) }
  type StageA[X <: Int, G0 <: Int, G1 <: Int] <: St2[Int, Int, Int] = Tuple1[(G0 + X) * 3] match { case Tuple1[ng0] => ((ng0 > 1) match { case true => St2[(ng0 + (G1 + 4)) + 6, ng0, G1 + 4]; case false => St2[(ng0 + (G1 - 1)) + 6, ng0, G1 - 1] }) }
  type StageB[V1 <: Int, K <: Int, G0 <: Int, G1 <: Int] <: St2[Int, Int, Int] = (K <= 0) match { case true => St2[(V1 + G0) - G1, G0, G1]; case false => StageB[V1 + 1, K - 1, G0 + 1, (G1 * 1) - 1] }
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 3) + ((G0 + M) + 2)) + ((G1 * 1) + Y)) + (Y * 1)
  type MainOpen[X <: Int, Y <: Int] <: Int = StageA[X, 10, 10] match { case St2[v1, g0a, g1a] => StageB[v1, 10, g0a, g1a] match { case St2[u, g0b, g1b] => PostState[LibV1[u], Y, g0b, g1b] } }
  val check0 = summon[MainOpen[11, 0] =:= 339]
  val check1 = summon[MainOpen[11, 11] =:= 361]
  val check2 = summon[MainOpen[11, 12] =:= 363]
