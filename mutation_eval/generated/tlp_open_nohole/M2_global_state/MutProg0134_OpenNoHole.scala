package arfatect.mut.onh.M2_global_state

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}
import arfatect.mut.common.*

object MutProg0134_OpenNoHole:
  type LibV1[U <: Int] <: Int = (U > 11) match { case true => ((U * 3) - 14); case false => ((U * 3) + 10) }
  type StageA[X <: Int, G0 <: Int, G1 <: Int] <: St2[Int, Int, Int] = Tuple1[(G0 + X) * 3] match { case Tuple1[ng0] => ((ng0 > 15) match { case true => St2[(ng0 + (G1 + 6)) + 1, ng0, G1 + 6]; case false => St2[(ng0 + (G1 - 1)) + 1, ng0, G1 - 1] }) }
  type StageB[V1 <: Int, K <: Int, G0 <: Int, G1 <: Int] <: St2[Int, Int, Int] = (K <= 0) match { case true => St2[(V1 + G0) - G1, G0, G1]; case false => StageB[V1 + 1, K - 1, G0 + 4, (G1 * 1) - 6] }
  type PostState[M <: Int, Y <: Int, G0 <: Int, G1 <: Int] = (((M * 3) + ((G0 + M) + 3)) + ((G1 * 1) + Y)) + (Y * 1)
  type MainOpen[X <: Int, Y <: Int] <: Int = StageA[X, 3, 6] match { case St2[v1, g0a, g1a] => StageB[v1, 6, g0a, g1a] match { case St2[u, g0b, g1b] => PostState[LibV1[u], Y, g0b, g1b] } }
  val check0 = summon[MainOpen[7, (-8)] =:= 1485]
  val check1 = summon[MainOpen[7, (-6)] =:= 1489]
  val check2 = summon[MainOpen[7, 12] =:= 1525]
