import xerial.sbt.Sonatype.sonatypeCentralHost

ThisBuild / version := sys.env.getOrElse("VERSION", "")

ThisBuild / scalaVersion := "3.5.0"

lazy val root = (project in file("."))
  .settings(
    name := "yadis",
    organization := "io.gitlab.freeeezee",
    idePackagePrefix := Some("io.gitlab.freeeezee.yadis"),
    description := "An automatic, easy to configure dependency injection framework for scala, inspired by .NET's DI framework.",
    homepage := Some(url("https://gitlab.com/Freeeezee/yadis")),
    scmInfo := Some(ScmInfo(
      url("https://gitlab.com/Freeeezee/yadis"),
      "scm:git:https://gitlab.com/Freeeezee/yadis"
    )),
    developers := List(Developer("freeeezee", "Tom Berger", "0.yadis.di@gmail.com", url("https://gitlab.com/Freeeezee"))),
    licenses := Seq("Apache 2.0" -> url("https://gitlab.com/Freeeezee/yadis/-/blob/main/LICENSE")),
    sonatypeCredentialHost := sonatypeCentralHost,
    publishTo := sonatypePublishToBundle.value,
    publishMavenStyle := true,
    versionScheme := Some("semver-spec")
  )

credentials += Credentials(
  "Maven Central Repository",
  "central.sonatype.com",
  sys.env.getOrElse("SONATYPE_USERNAME", ""),
  sys.env.getOrElse("SONATYPE_PASSWORD", "")
)

libraryDependencies ++= Seq(
  "org.scalactic" %% "scalactic" % "3.2.19",
  "org.scalatest" %% "scalatest" % "3.2.19" % Test
)