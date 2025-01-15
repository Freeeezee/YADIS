package io.gitlab.freeeezee.yadis

import org.scalatest.matchers.should.Matchers
import org.scalatest.wordspec.AnyWordSpec

abstract class UnitSpec extends AnyWordSpec with Matchers {
  protected def ensureProviderWorks(componentContainer: ComponentContainer, includeG: Boolean = false): Unit = {
    val provider = componentContainer.buildProvider()

    val a = provider.get[A]
    val b = provider.get[B]
    val c = provider.get[C]
    val d = provider.get[D]
    val e = provider.get[E]

    if includeG then {
      val g = provider.get[G]
    }

    a.getA should be("AImpl.doA")
    b.getB should be("BImpl.doB")
    c.getC should be("AImpl.doA BImpl.doB")
    d.getD should be("AImpl.doA BImpl.doB")
  }
}