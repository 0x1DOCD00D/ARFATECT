package arfatect.mut.vlp
object RunAllVLPs:
  def main(args: Array[String]): Unit =
    val sb = new StringBuilder("{")
    locally {
      val ys = List(-6, -5, 9)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0000_VLP.run(10, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0000_VLP.run(10, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0000_VLP.run(10, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append("\"0\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, -7, -4)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0001_VLP.run(4, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0001_VLP.run(4, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0001_VLP.run(4, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"1\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(0, 1, 6)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0002_VLP.run(3, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0002_VLP.run(3, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0002_VLP.run(3, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"2\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, -4, 3)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0003_VLP.run(12, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0003_VLP.run(12, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0003_VLP.run(12, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"3\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(6, 7, 9)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0004_VLP.run(5, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0004_VLP.run(5, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0004_VLP.run(5, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"4\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-1, 7, 14)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0005_VLP.run(11, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0005_VLP.run(11, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0005_VLP.run(11, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"5\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-6, -4, 5)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0006_VLP.run(10, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0006_VLP.run(10, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0006_VLP.run(10, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"6\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, 2, 7)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0007_VLP.run(5, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0007_VLP.run(5, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0007_VLP.run(5, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"7\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-6, -2, 3)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0008_VLP.run(3, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0008_VLP.run(3, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0008_VLP.run(3, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"8\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, -5, 15)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0009_VLP.run(10, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0009_VLP.run(10, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0009_VLP.run(10, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"9\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-4, 7, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0010_VLP.run(11, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0010_VLP.run(11, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0010_VLP.run(11, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"10\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(6, 8, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0011_VLP.run(3, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0011_VLP.run(3, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0011_VLP.run(3, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"11\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-1, 2, 14)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0012_VLP.run(2, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0012_VLP.run(2, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0012_VLP.run(2, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"12\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(7, 9, 15)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0013_VLP.run(11, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0013_VLP.run(11, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0013_VLP.run(11, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"13\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, 0, 7)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0014_VLP.run(6, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0014_VLP.run(6, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0014_VLP.run(6, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"14\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, 8, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0015_VLP.run(7, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0015_VLP.run(7, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0015_VLP.run(7, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"15\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-6, 8, 11)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0016_VLP.run(8, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0016_VLP.run(8, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0016_VLP.run(8, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"16\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(8, 12, 14)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0017_VLP.run(7, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0017_VLP.run(7, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0017_VLP.run(7, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"17\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(4, 7, 13)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0018_VLP.run(4, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0018_VLP.run(4, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0018_VLP.run(4, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"18\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(5, 8, 10)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0019_VLP.run(12, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0019_VLP.run(12, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0019_VLP.run(12, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"19\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-6, 7, 9)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0020_VLP.run(8, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0020_VLP.run(8, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0020_VLP.run(8, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"20\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, -4, 7)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0021_VLP.run(4, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0021_VLP.run(4, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0021_VLP.run(4, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"21\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-6, -3, -1)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0022_VLP.run(8, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0022_VLP.run(8, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0022_VLP.run(8, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"22\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(3, 8, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0023_VLP.run(5, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0023_VLP.run(5, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0023_VLP.run(5, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"23\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(5, 9, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0024_VLP.run(4, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0024_VLP.run(4, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0024_VLP.run(4, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"24\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, 6, 13)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0025_VLP.run(5, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0025_VLP.run(5, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0025_VLP.run(5, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"25\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(3, 5, 11)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0026_VLP.run(6, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0026_VLP.run(6, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0026_VLP.run(6, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"26\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-4, -2, 3)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0027_VLP.run(2, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0027_VLP.run(2, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0027_VLP.run(2, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"27\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-2, 4, 7)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0028_VLP.run(1, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0028_VLP.run(1, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0028_VLP.run(1, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"28\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-6, -5, 5)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0029_VLP.run(5, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0029_VLP.run(5, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0029_VLP.run(5, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"29\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, -4, 2)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0030_VLP.run(10, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0030_VLP.run(10, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0030_VLP.run(10, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"30\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-6, -4, 4)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0031_VLP.run(7, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0031_VLP.run(7, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0031_VLP.run(7, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"31\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, -4, 13)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0032_VLP.run(6, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0032_VLP.run(6, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0032_VLP.run(6, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"32\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-3, 5, 8)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0033_VLP.run(12, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0033_VLP.run(12, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0033_VLP.run(12, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"33\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-5, 8, 11)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0034_VLP.run(9, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0034_VLP.run(9, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0034_VLP.run(9, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"34\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, -2, 0)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0035_VLP.run(8, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0035_VLP.run(8, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0035_VLP.run(8, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"35\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, -5, 11)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0036_VLP.run(5, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0036_VLP.run(5, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0036_VLP.run(5, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"36\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-6, 7, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0037_VLP.run(10, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0037_VLP.run(10, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0037_VLP.run(10, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"37\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(0, 4, 6)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0038_VLP.run(5, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0038_VLP.run(5, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0038_VLP.run(5, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"38\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-6, -5, 0)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0039_VLP.run(4, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0039_VLP.run(4, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0039_VLP.run(4, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"39\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-4, 5, 9)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0040_VLP.run(10, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0040_VLP.run(10, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0040_VLP.run(10, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"40\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, 2, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0041_VLP.run(12, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0041_VLP.run(12, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0041_VLP.run(12, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"41\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, -6, 2)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0042_VLP.run(4, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0042_VLP.run(4, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0042_VLP.run(4, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"42\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, 4, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0043_VLP.run(5, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0043_VLP.run(5, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0043_VLP.run(5, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"43\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-1, 6, 13)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0044_VLP.run(4, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0044_VLP.run(4, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0044_VLP.run(4, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"44\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(7, 12, 14)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0045_VLP.run(6, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0045_VLP.run(6, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0045_VLP.run(6, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"45\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, 0, 5)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0046_VLP.run(2, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0046_VLP.run(2, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0046_VLP.run(2, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"46\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(0, 3, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0047_VLP.run(10, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0047_VLP.run(10, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0047_VLP.run(10, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"47\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-6, -2, 2)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0048_VLP.run(10, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0048_VLP.run(10, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0048_VLP.run(10, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"48\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-6, 10, 14)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0049_VLP.run(1, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0049_VLP.run(1, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M0_pure.MutProg0049_VLP.run(1, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"49\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-5, 4, 5)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0050_VLP.run(4, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0050_VLP.run(4, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0050_VLP.run(4, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"50\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(0, 1, 6)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0051_VLP.run(8, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0051_VLP.run(8, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0051_VLP.run(8, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"51\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(2, 7, 11)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0052_VLP.run(11, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0052_VLP.run(11, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0052_VLP.run(11, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"52\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(5, 11, 13)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0053_VLP.run(12, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0053_VLP.run(12, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0053_VLP.run(12, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"53\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-2, 2, 15)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0054_VLP.run(4, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0054_VLP.run(4, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0054_VLP.run(4, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"54\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(3, 6, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0055_VLP.run(5, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0055_VLP.run(5, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0055_VLP.run(5, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"55\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, -3, 3)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0056_VLP.run(11, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0056_VLP.run(11, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0056_VLP.run(11, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"56\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(10, 12, 13)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0057_VLP.run(3, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0057_VLP.run(3, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0057_VLP.run(3, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"57\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-6, -2, 3)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0058_VLP.run(3, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0058_VLP.run(3, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0058_VLP.run(3, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"58\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, 4, 15)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0059_VLP.run(10, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0059_VLP.run(10, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0059_VLP.run(10, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"59\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-6, -2, 6)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0060_VLP.run(12, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0060_VLP.run(12, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0060_VLP.run(12, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"60\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, 4, 11)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0061_VLP.run(7, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0061_VLP.run(7, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0061_VLP.run(7, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"61\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-6, -5, -2)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0062_VLP.run(8, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0062_VLP.run(8, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0062_VLP.run(8, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"62\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-1, 1, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0063_VLP.run(10, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0063_VLP.run(10, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0063_VLP.run(10, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"63\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-6, 11, 14)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0064_VLP.run(4, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0064_VLP.run(4, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0064_VLP.run(4, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"64\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(0, 6, 14)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0065_VLP.run(8, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0065_VLP.run(8, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0065_VLP.run(8, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"65\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, -7, 7)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0066_VLP.run(2, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0066_VLP.run(2, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0066_VLP.run(2, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"66\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-4, 1, 4)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0067_VLP.run(11, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0067_VLP.run(11, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0067_VLP.run(11, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"67\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, 3, 10)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0068_VLP.run(1, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0068_VLP.run(1, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0068_VLP.run(1, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"68\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(7, 11, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0069_VLP.run(10, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0069_VLP.run(10, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0069_VLP.run(10, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"69\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-4, 10, 11)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0070_VLP.run(3, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0070_VLP.run(3, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0070_VLP.run(3, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"70\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-5, -2, 14)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0071_VLP.run(8, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0071_VLP.run(8, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0071_VLP.run(8, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"71\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-1, 9, 15)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0072_VLP.run(11, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0072_VLP.run(11, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0072_VLP.run(11, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"72\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(7, 12, 13)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0073_VLP.run(9, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0073_VLP.run(9, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0073_VLP.run(9, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"73\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-2, 0, 5)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0074_VLP.run(3, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0074_VLP.run(3, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0074_VLP.run(3, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"74\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-5, -4, -2)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0075_VLP.run(1, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0075_VLP.run(1, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0075_VLP.run(1, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"75\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(5, 10, 14)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0076_VLP.run(8, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0076_VLP.run(8, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0076_VLP.run(8, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"76\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-5, 1, 3)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0077_VLP.run(6, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0077_VLP.run(6, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0077_VLP.run(6, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"77\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-4, 4, 15)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0078_VLP.run(8, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0078_VLP.run(8, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0078_VLP.run(8, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"78\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(2, 13, 14)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0079_VLP.run(9, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0079_VLP.run(9, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0079_VLP.run(9, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"79\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-2, 6, 7)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0080_VLP.run(5, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0080_VLP.run(5, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0080_VLP.run(5, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"80\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(5, 10, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0081_VLP.run(11, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0081_VLP.run(11, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0081_VLP.run(11, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"81\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-3, -1, 9)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0082_VLP.run(9, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0082_VLP.run(9, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0082_VLP.run(9, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"82\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-5, -1, 11)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0083_VLP.run(11, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0083_VLP.run(11, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0083_VLP.run(11, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"83\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-2, 6, 11)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0084_VLP.run(3, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0084_VLP.run(3, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0084_VLP.run(3, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"84\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-2, 5, 8)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0085_VLP.run(12, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0085_VLP.run(12, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0085_VLP.run(12, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"85\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-2, 8, 9)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0086_VLP.run(2, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0086_VLP.run(2, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0086_VLP.run(2, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"86\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, 4, 5)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0087_VLP.run(12, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0087_VLP.run(12, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0087_VLP.run(12, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"87\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, -7, 15)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0088_VLP.run(3, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0088_VLP.run(3, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0088_VLP.run(3, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"88\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-4, -2, 3)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0089_VLP.run(7, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0089_VLP.run(7, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0089_VLP.run(7, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"89\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, -3, 3)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0090_VLP.run(6, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0090_VLP.run(6, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0090_VLP.run(6, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"90\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, 6, 7)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0091_VLP.run(2, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0091_VLP.run(2, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0091_VLP.run(2, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"91\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, 10, 15)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0092_VLP.run(5, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0092_VLP.run(5, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0092_VLP.run(5, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"92\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(0, 6, 8)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0093_VLP.run(8, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0093_VLP.run(8, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0093_VLP.run(8, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"93\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(3, 10, 14)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0094_VLP.run(11, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0094_VLP.run(11, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0094_VLP.run(11, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"94\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-5, -3, 10)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0095_VLP.run(8, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0095_VLP.run(8, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0095_VLP.run(8, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"95\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-6, 2, 4)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0096_VLP.run(9, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0096_VLP.run(9, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0096_VLP.run(9, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"96\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(6, 11, 14)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0097_VLP.run(7, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0097_VLP.run(7, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0097_VLP.run(7, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"97\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-3, 4, 10)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0098_VLP.run(5, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0098_VLP.run(5, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0098_VLP.run(5, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"98\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-6, -1, 3)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0099_VLP.run(10, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0099_VLP.run(10, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M1_local_ssa.MutProg0099_VLP.run(10, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"99\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(0, 2, 10)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0100_VLP.run(6, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0100_VLP.run(6, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0100_VLP.run(6, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"100\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-5, 13, 15)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0101_VLP.run(1, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0101_VLP.run(1, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0101_VLP.run(1, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"101\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(1, 3, 10)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0102_VLP.run(3, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0102_VLP.run(3, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0102_VLP.run(3, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"102\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(4, 5, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0103_VLP.run(11, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0103_VLP.run(11, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0103_VLP.run(11, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"103\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-4, 7, 15)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0104_VLP.run(7, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0104_VLP.run(7, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0104_VLP.run(7, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"104\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-6, -3, 6)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0105_VLP.run(7, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0105_VLP.run(7, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0105_VLP.run(7, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"105\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, 1, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0106_VLP.run(5, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0106_VLP.run(5, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0106_VLP.run(5, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"106\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-1, 6, 8)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0107_VLP.run(3, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0107_VLP.run(3, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0107_VLP.run(3, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"107\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(2, 7, 13)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0108_VLP.run(6, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0108_VLP.run(6, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0108_VLP.run(6, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"108\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(4, 6, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0109_VLP.run(1, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0109_VLP.run(1, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0109_VLP.run(1, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"109\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, -6, 6)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0110_VLP.run(11, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0110_VLP.run(11, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0110_VLP.run(11, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"110\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, -4, 10)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0111_VLP.run(1, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0111_VLP.run(1, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0111_VLP.run(1, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"111\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(3, 7, 9)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0112_VLP.run(8, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0112_VLP.run(8, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0112_VLP.run(8, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"112\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, 12, 15)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0113_VLP.run(7, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0113_VLP.run(7, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0113_VLP.run(7, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"113\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(1, 2, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0114_VLP.run(9, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0114_VLP.run(9, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0114_VLP.run(9, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"114\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-6, 12, 13)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0115_VLP.run(7, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0115_VLP.run(7, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0115_VLP.run(7, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"115\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, -5, 15)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0116_VLP.run(10, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0116_VLP.run(10, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0116_VLP.run(10, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"116\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-4, 0, 3)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0117_VLP.run(4, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0117_VLP.run(4, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0117_VLP.run(4, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"117\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-3, -1, 5)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0118_VLP.run(7, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0118_VLP.run(7, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0118_VLP.run(7, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"118\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-5, 0, 7)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0119_VLP.run(2, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0119_VLP.run(2, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0119_VLP.run(2, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"119\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(7, 8, 15)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0120_VLP.run(11, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0120_VLP.run(11, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0120_VLP.run(11, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"120\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, 4, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0121_VLP.run(9, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0121_VLP.run(9, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0121_VLP.run(9, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"121\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, 11, 14)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0122_VLP.run(10, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0122_VLP.run(10, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0122_VLP.run(10, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"122\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-5, 10, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0123_VLP.run(4, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0123_VLP.run(4, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0123_VLP.run(4, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"123\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, -2, 7)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0124_VLP.run(8, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0124_VLP.run(8, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0124_VLP.run(8, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"124\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(0, 6, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0125_VLP.run(6, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0125_VLP.run(6, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0125_VLP.run(6, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"125\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(3, 6, 9)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0126_VLP.run(7, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0126_VLP.run(7, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0126_VLP.run(7, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"126\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-6, 11, 15)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0127_VLP.run(9, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0127_VLP.run(9, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0127_VLP.run(9, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"127\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, 4, 11)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0128_VLP.run(10, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0128_VLP.run(10, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0128_VLP.run(10, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"128\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-6, 0, 1)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0129_VLP.run(3, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0129_VLP.run(3, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0129_VLP.run(3, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"129\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(0, 11, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0130_VLP.run(11, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0130_VLP.run(11, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0130_VLP.run(11, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"130\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, -2, 1)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0131_VLP.run(11, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0131_VLP.run(11, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0131_VLP.run(11, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"131\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(4, 6, 14)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0132_VLP.run(8, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0132_VLP.run(8, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0132_VLP.run(8, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"132\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-3, 6, 15)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0133_VLP.run(10, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0133_VLP.run(10, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0133_VLP.run(10, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"133\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, -6, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0134_VLP.run(7, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0134_VLP.run(7, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0134_VLP.run(7, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"134\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(4, 5, 6)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0135_VLP.run(9, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0135_VLP.run(9, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0135_VLP.run(9, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"135\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, -3, 6)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0136_VLP.run(6, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0136_VLP.run(6, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0136_VLP.run(6, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"136\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, -2, 14)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0137_VLP.run(12, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0137_VLP.run(12, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0137_VLP.run(12, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"137\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-6, 4, 10)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0138_VLP.run(6, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0138_VLP.run(6, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0138_VLP.run(6, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"138\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(5, 6, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0139_VLP.run(9, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0139_VLP.run(9, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0139_VLP.run(9, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"139\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(0, 5, 7)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0140_VLP.run(3, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0140_VLP.run(3, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0140_VLP.run(3, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"140\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(2, 8, 9)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0141_VLP.run(1, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0141_VLP.run(1, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0141_VLP.run(1, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"141\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-6, -5, -2)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0142_VLP.run(5, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0142_VLP.run(5, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0142_VLP.run(5, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"142\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(3, 7, 9)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0143_VLP.run(6, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0143_VLP.run(6, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0143_VLP.run(6, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"143\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, -2, 13)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0144_VLP.run(8, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0144_VLP.run(8, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0144_VLP.run(8, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"144\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-1, 1, 9)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0145_VLP.run(12, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0145_VLP.run(12, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0145_VLP.run(12, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"145\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-2, 8, 10)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0146_VLP.run(3, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0146_VLP.run(3, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0146_VLP.run(3, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"146\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(7, 8, 15)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0147_VLP.run(8, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0147_VLP.run(8, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0147_VLP.run(8, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"147\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(5, 6, 9)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0148_VLP.run(6, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0148_VLP.run(6, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0148_VLP.run(6, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"148\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-5, 8, 9)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0149_VLP.run(2, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0149_VLP.run(2, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M2_global_state.MutProg0149_VLP.run(2, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"149\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(0, 6, 7)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0150_VLP.run(12, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0150_VLP.run(12, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0150_VLP.run(12, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"150\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, 0, 7)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0151_VLP.run(4, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0151_VLP.run(4, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0151_VLP.run(4, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"151\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-2, 0, 5)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0152_VLP.run(9, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0152_VLP.run(9, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0152_VLP.run(9, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"152\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-3, 8, 14)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0153_VLP.run(4, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0153_VLP.run(4, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0153_VLP.run(4, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"153\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, 6, 11)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0154_VLP.run(12, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0154_VLP.run(12, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0154_VLP.run(12, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"154\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-2, 5, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0155_VLP.run(12, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0155_VLP.run(12, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0155_VLP.run(12, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"155\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-2, 5, 7)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0156_VLP.run(5, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0156_VLP.run(5, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0156_VLP.run(5, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"156\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(5, 12, 15)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0157_VLP.run(12, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0157_VLP.run(12, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0157_VLP.run(12, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"157\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, 6, 7)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0158_VLP.run(10, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0158_VLP.run(10, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0158_VLP.run(10, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"158\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, -6, 8)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0159_VLP.run(8, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0159_VLP.run(8, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0159_VLP.run(8, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"159\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-3, 8, 13)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0160_VLP.run(11, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0160_VLP.run(11, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0160_VLP.run(11, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"160\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-3, -2, 7)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0161_VLP.run(9, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0161_VLP.run(9, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0161_VLP.run(9, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"161\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(7, 12, 13)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0162_VLP.run(4, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0162_VLP.run(4, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0162_VLP.run(4, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"162\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, 11, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0163_VLP.run(5, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0163_VLP.run(5, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0163_VLP.run(5, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"163\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(5, 6, 13)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0164_VLP.run(8, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0164_VLP.run(8, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0164_VLP.run(8, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"164\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, -3, 6)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0165_VLP.run(3, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0165_VLP.run(3, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0165_VLP.run(3, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"165\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-5, 0, 8)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0166_VLP.run(5, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0166_VLP.run(5, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0166_VLP.run(5, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"166\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, 12, 14)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0167_VLP.run(7, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0167_VLP.run(7, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0167_VLP.run(7, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"167\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(1, 4, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0168_VLP.run(5, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0168_VLP.run(5, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0168_VLP.run(5, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"168\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-4, 6, 8)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0169_VLP.run(1, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0169_VLP.run(1, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0169_VLP.run(1, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"169\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, -1, 13)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0170_VLP.run(12, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0170_VLP.run(12, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0170_VLP.run(12, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"170\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-2, 5, 11)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0171_VLP.run(4, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0171_VLP.run(4, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0171_VLP.run(4, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"171\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(7, 9, 13)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0172_VLP.run(10, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0172_VLP.run(10, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0172_VLP.run(10, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"172\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, 1, 8)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0173_VLP.run(5, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0173_VLP.run(5, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0173_VLP.run(5, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"173\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, -5, 1)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0174_VLP.run(9, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0174_VLP.run(9, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0174_VLP.run(9, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"174\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, 5, 13)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0175_VLP.run(6, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0175_VLP.run(6, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0175_VLP.run(6, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"175\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(8, 10, 11)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0176_VLP.run(5, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0176_VLP.run(5, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0176_VLP.run(5, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"176\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-6, 3, 13)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0177_VLP.run(3, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0177_VLP.run(3, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0177_VLP.run(3, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"177\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-2, 3, 5)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0178_VLP.run(1, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0178_VLP.run(1, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0178_VLP.run(1, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"178\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, -3, 0)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0179_VLP.run(7, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0179_VLP.run(7, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0179_VLP.run(7, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"179\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, 7, 14)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0180_VLP.run(6, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0180_VLP.run(6, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0180_VLP.run(6, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"180\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-2, 8, 10)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0181_VLP.run(7, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0181_VLP.run(7, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0181_VLP.run(7, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"181\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-4, 4, 6)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0182_VLP.run(8, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0182_VLP.run(8, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0182_VLP.run(8, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"182\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-6, -3, 14)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0183_VLP.run(2, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0183_VLP.run(2, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0183_VLP.run(2, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"183\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(2, 3, 9)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0184_VLP.run(1, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0184_VLP.run(1, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0184_VLP.run(1, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"184\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-6, 10, 15)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0185_VLP.run(2, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0185_VLP.run(2, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0185_VLP.run(2, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"185\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-1, 2, 6)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0186_VLP.run(5, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0186_VLP.run(5, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0186_VLP.run(5, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"186\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(0, 3, 8)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0187_VLP.run(5, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0187_VLP.run(5, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0187_VLP.run(5, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"187\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, 8, 11)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0188_VLP.run(4, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0188_VLP.run(4, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0188_VLP.run(4, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"188\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-3, 9, 11)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0189_VLP.run(12, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0189_VLP.run(12, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0189_VLP.run(12, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"189\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, 5, 14)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0190_VLP.run(11, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0190_VLP.run(11, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0190_VLP.run(11, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"190\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-2, 7, 11)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0191_VLP.run(5, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0191_VLP.run(5, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0191_VLP.run(5, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"191\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-4, -3, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0192_VLP.run(11, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0192_VLP.run(11, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0192_VLP.run(11, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"192\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-1, 4, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0193_VLP.run(5, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0193_VLP.run(5, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0193_VLP.run(5, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"193\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-5, 9, 15)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0194_VLP.run(3, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0194_VLP.run(3, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0194_VLP.run(3, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"194\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-1, 6, 9)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0195_VLP.run(12, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0195_VLP.run(12, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0195_VLP.run(12, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"195\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, -1, 11)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0196_VLP.run(2, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0196_VLP.run(2, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0196_VLP.run(2, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"196\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-2, 3, 5)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0197_VLP.run(6, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0197_VLP.run(6, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0197_VLP.run(6, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"197\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(3, 7, 11)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0198_VLP.run(9, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0198_VLP.run(9, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0198_VLP.run(9, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"198\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-2, -1, 6)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0199_VLP.run(4, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0199_VLP.run(4, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M3_mutable_array.MutProg0199_VLP.run(4, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"199\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, -7, 15)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0200_VLP.run(10, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0200_VLP.run(10, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0200_VLP.run(10, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"200\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-1, 2, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0201_VLP.run(11, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0201_VLP.run(11, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0201_VLP.run(11, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"201\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-6, 11, 13)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0202_VLP.run(3, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0202_VLP.run(3, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0202_VLP.run(3, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"202\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, 10, 13)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0203_VLP.run(3, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0203_VLP.run(3, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0203_VLP.run(3, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"203\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-4, 6, 15)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0204_VLP.run(12, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0204_VLP.run(12, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0204_VLP.run(12, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"204\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(0, 9, 13)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0205_VLP.run(1, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0205_VLP.run(1, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0205_VLP.run(1, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"205\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-5, -3, 3)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0206_VLP.run(6, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0206_VLP.run(6, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0206_VLP.run(6, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"206\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-1, 0, 3)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0207_VLP.run(5, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0207_VLP.run(5, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0207_VLP.run(5, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"207\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(4, 11, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0208_VLP.run(2, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0208_VLP.run(2, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0208_VLP.run(2, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"208\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-4, 5, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0209_VLP.run(1, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0209_VLP.run(1, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0209_VLP.run(1, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"209\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(0, 2, 10)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0210_VLP.run(3, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0210_VLP.run(3, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0210_VLP.run(3, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"210\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, 0, 4)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0211_VLP.run(4, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0211_VLP.run(4, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0211_VLP.run(4, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"211\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, 6, 15)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0212_VLP.run(5, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0212_VLP.run(5, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0212_VLP.run(5, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"212\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(3, 8, 11)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0213_VLP.run(12, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0213_VLP.run(12, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0213_VLP.run(12, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"213\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(0, 4, 8)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0214_VLP.run(9, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0214_VLP.run(9, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0214_VLP.run(9, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"214\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-1, 3, 14)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0215_VLP.run(2, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0215_VLP.run(2, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0215_VLP.run(2, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"215\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, 4, 14)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0216_VLP.run(6, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0216_VLP.run(6, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0216_VLP.run(6, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"216\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, 2, 14)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0217_VLP.run(6, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0217_VLP.run(6, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0217_VLP.run(6, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"217\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-6, 6, 7)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0218_VLP.run(7, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0218_VLP.run(7, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0218_VLP.run(7, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"218\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, -3, 7)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0219_VLP.run(6, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0219_VLP.run(6, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0219_VLP.run(6, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"219\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(5, 11, 15)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0220_VLP.run(11, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0220_VLP.run(11, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0220_VLP.run(11, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"220\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-1, 2, 15)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0221_VLP.run(8, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0221_VLP.run(8, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0221_VLP.run(8, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"221\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-5, 1, 8)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0222_VLP.run(8, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0222_VLP.run(8, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0222_VLP.run(8, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"222\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(7, 8, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0223_VLP.run(10, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0223_VLP.run(10, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0223_VLP.run(10, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"223\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-6, -2, 6)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0224_VLP.run(8, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0224_VLP.run(8, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0224_VLP.run(8, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"224\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-3, 6, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0225_VLP.run(12, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0225_VLP.run(12, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0225_VLP.run(12, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"225\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(1, 5, 8)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0226_VLP.run(8, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0226_VLP.run(8, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0226_VLP.run(8, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"226\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, 5, 11)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0227_VLP.run(9, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0227_VLP.run(9, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0227_VLP.run(9, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"227\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-6, -4, 6)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0228_VLP.run(1, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0228_VLP.run(1, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0228_VLP.run(1, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"228\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-2, 0, 9)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0229_VLP.run(11, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0229_VLP.run(11, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0229_VLP.run(11, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"229\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-5, 11, 13)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0230_VLP.run(6, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0230_VLP.run(6, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0230_VLP.run(6, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"230\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(1, 6, 15)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0231_VLP.run(9, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0231_VLP.run(9, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0231_VLP.run(9, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"231\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(6, 7, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0232_VLP.run(4, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0232_VLP.run(4, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0232_VLP.run(4, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"232\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-5, 6, 7)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0233_VLP.run(5, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0233_VLP.run(5, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0233_VLP.run(5, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"233\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, -3, 2)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0234_VLP.run(12, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0234_VLP.run(12, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0234_VLP.run(12, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"234\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(0, 5, 13)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0235_VLP.run(10, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0235_VLP.run(10, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0235_VLP.run(10, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"235\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(1, 2, 4)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0236_VLP.run(7, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0236_VLP.run(7, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0236_VLP.run(7, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"236\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-6, 0, 7)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0237_VLP.run(11, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0237_VLP.run(11, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0237_VLP.run(11, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"237\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(6, 7, 8)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0238_VLP.run(3, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0238_VLP.run(3, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0238_VLP.run(3, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"238\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-1, 5, 15)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0239_VLP.run(2, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0239_VLP.run(2, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0239_VLP.run(2, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"239\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, 2, 13)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0240_VLP.run(1, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0240_VLP.run(1, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0240_VLP.run(1, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"240\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(0, 2, 4)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0241_VLP.run(5, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0241_VLP.run(5, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0241_VLP.run(5, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"241\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(0, 4, 13)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0242_VLP.run(11, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0242_VLP.run(11, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0242_VLP.run(11, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"242\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, 11, 13)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0243_VLP.run(10, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0243_VLP.run(10, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0243_VLP.run(10, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"243\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(2, 3, 6)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0244_VLP.run(2, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0244_VLP.run(2, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0244_VLP.run(2, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"244\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(1, 2, 7)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0245_VLP.run(6, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0245_VLP.run(6, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0245_VLP.run(6, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"245\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-4, -1, 4)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0246_VLP.run(5, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0246_VLP.run(5, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0246_VLP.run(5, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"246\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-2, 1, 15)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0247_VLP.run(5, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0247_VLP.run(5, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0247_VLP.run(5, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"247\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, -6, -3)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0248_VLP.run(5, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0248_VLP.run(5, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0248_VLP.run(5, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"248\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(5, 7, 15)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0249_VLP.run(11, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0249_VLP.run(11, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4a_upstream_shell.MutProg0249_VLP.run(11, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"249\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(0, 2, 10)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0250_VLP.run(5, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0250_VLP.run(5, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0250_VLP.run(5, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"250\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-5, 3, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0251_VLP.run(4, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0251_VLP.run(4, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0251_VLP.run(4, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"251\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-3, 6, 13)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0252_VLP.run(6, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0252_VLP.run(6, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0252_VLP.run(6, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"252\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(6, 12, 15)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0253_VLP.run(5, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0253_VLP.run(5, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0253_VLP.run(5, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"253\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-5, -2, 13)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0254_VLP.run(12, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0254_VLP.run(12, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0254_VLP.run(12, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"254\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, -3, 4)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0255_VLP.run(8, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0255_VLP.run(8, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0255_VLP.run(8, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"255\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, 2, 7)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0256_VLP.run(9, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0256_VLP.run(9, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0256_VLP.run(9, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"256\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(3, 4, 10)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0257_VLP.run(8, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0257_VLP.run(8, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0257_VLP.run(8, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"257\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-2, 0, 6)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0258_VLP.run(9, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0258_VLP.run(9, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0258_VLP.run(9, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"258\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-5, -4, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0259_VLP.run(3, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0259_VLP.run(3, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0259_VLP.run(3, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"259\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(0, 13, 15)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0260_VLP.run(8, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0260_VLP.run(8, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0260_VLP.run(8, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"260\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, -3, 10)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0261_VLP.run(3, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0261_VLP.run(3, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0261_VLP.run(3, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"261\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-6, 2, 7)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0262_VLP.run(7, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0262_VLP.run(7, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0262_VLP.run(7, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"262\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, -6, 3)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0263_VLP.run(2, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0263_VLP.run(2, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0263_VLP.run(2, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"263\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, -6, 13)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0264_VLP.run(10, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0264_VLP.run(10, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0264_VLP.run(10, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"264\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-5, 6, 7)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0265_VLP.run(8, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0265_VLP.run(8, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0265_VLP.run(8, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"265\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(4, 5, 13)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0266_VLP.run(1, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0266_VLP.run(1, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0266_VLP.run(1, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"266\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, 2, 3)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0267_VLP.run(2, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0267_VLP.run(2, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0267_VLP.run(2, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"267\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(3, 4, 7)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0268_VLP.run(3, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0268_VLP.run(3, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0268_VLP.run(3, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"268\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-5, -2, -1)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0269_VLP.run(9, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0269_VLP.run(9, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0269_VLP.run(9, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"269\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-4, 0, 2)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0270_VLP.run(9, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0270_VLP.run(9, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0270_VLP.run(9, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"270\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-1, 3, 14)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0271_VLP.run(8, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0271_VLP.run(8, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0271_VLP.run(8, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"271\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(7, 10, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0272_VLP.run(9, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0272_VLP.run(9, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0272_VLP.run(9, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"272\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, 6, 13)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0273_VLP.run(12, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0273_VLP.run(12, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0273_VLP.run(12, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"273\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-6, -5, 6)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0274_VLP.run(12, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0274_VLP.run(12, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0274_VLP.run(12, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"274\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-5, 8, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0275_VLP.run(10, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0275_VLP.run(10, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0275_VLP.run(10, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"275\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, -7, 11)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0276_VLP.run(2, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0276_VLP.run(2, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0276_VLP.run(2, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"276\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-6, 1, 3)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0277_VLP.run(3, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0277_VLP.run(3, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0277_VLP.run(3, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"277\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(3, 5, 13)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0278_VLP.run(1, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0278_VLP.run(1, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0278_VLP.run(1, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"278\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-5, -2, 4)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0279_VLP.run(3, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0279_VLP.run(3, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0279_VLP.run(3, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"279\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-5, -2, 0)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0280_VLP.run(11, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0280_VLP.run(11, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0280_VLP.run(11, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"280\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, -1, 2)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0281_VLP.run(1, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0281_VLP.run(1, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0281_VLP.run(1, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"281\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, 3, 6)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0282_VLP.run(6, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0282_VLP.run(6, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0282_VLP.run(6, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"282\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-4, -3, 5)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0283_VLP.run(6, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0283_VLP.run(6, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0283_VLP.run(6, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"283\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(4, 12, 15)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0284_VLP.run(8, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0284_VLP.run(8, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0284_VLP.run(8, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"284\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, -6, 9)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0285_VLP.run(7, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0285_VLP.run(7, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0285_VLP.run(7, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"285\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(8, 9, 14)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0286_VLP.run(10, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0286_VLP.run(10, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0286_VLP.run(10, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"286\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, -4, 4)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0287_VLP.run(6, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0287_VLP.run(6, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0287_VLP.run(6, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"287\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, 0, 4)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0288_VLP.run(9, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0288_VLP.run(9, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0288_VLP.run(9, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"288\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-3, -2, 14)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0289_VLP.run(9, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0289_VLP.run(9, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0289_VLP.run(9, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"289\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(8, 11, 13)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0290_VLP.run(12, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0290_VLP.run(12, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0290_VLP.run(12, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"290\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, -1, 0)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0291_VLP.run(10, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0291_VLP.run(10, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0291_VLP.run(10, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"291\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(0, 1, 12)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0292_VLP.run(8, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0292_VLP.run(8, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0292_VLP.run(8, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"292\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(1, 7, 11)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0293_VLP.run(1, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0293_VLP.run(1, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0293_VLP.run(1, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"293\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-7, -6, 3)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0294_VLP.run(1, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0294_VLP.run(1, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0294_VLP.run(1, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"294\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(0, 5, 7)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0295_VLP.run(8, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0295_VLP.run(8, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0295_VLP.run(8, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"295\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-8, -2, 7)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0296_VLP.run(2, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0296_VLP.run(2, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0296_VLP.run(2, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"296\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-3, 3, 13)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0297_VLP.run(1, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0297_VLP.run(1, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0297_VLP.run(1, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"297\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-5, -4, 1)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0298_VLP.run(4, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0298_VLP.run(4, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0298_VLP.run(4, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"298\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    locally {
      val ys = List(-6, -1, 14)
      val r1 = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0299_VLP.run(6, y, 0); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rr = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0299_VLP.run(6, y, 1); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      val rm = ys.map(y => { val (u, m, o) = arfatect.mut.vlp.M4b_downstream_sink.MutProg0299_VLP.run(6, y, 2); s"{\"y\":$y,\"u\":$u,\"mid\":$m,\"out\":$o}" })
      sb.append(",\"299\":{\"v1\":[" + r1.mkString(",") + "],\"ref\":[" + rr.mkString(",") + "],\"mut\":[" + rm.mkString(",") + "]}")
    }
    sb.append("}")
    println(sb.toString())
