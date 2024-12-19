package io.gitlab.freeeezee.yadis

import Lifetime.Singleton

class MultipleTraitsPerImplSpec extends UnitSpec {
  "A component container being built" should {
    "Allow multiple traits per component" in {
      val container = new ComponentContainer

      container.register[A, F](Singleton)
      container.register[B, F](Singleton)

      val provider = container.buildProvider(checkDependencies = false)

      val a = provider.get[A]
      val b = provider.get[B]

      a.getA shouldEqual b.getB
    }
  }
}
