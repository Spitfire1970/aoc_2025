import Dependencies._

ThisBuild / scalaVersion     := "2.13.16"
ThisBuild / version          := "0.1.0-SNAPSHOT"
ThisBuild / organization     := "com.example"
ThisBuild / organizationName := "aoc"

lazy val root = (project in file("."))
  .settings(
    name := "aoc",
    libraryDependencies += munit % Test,
      libraryDependencies += "com.lihaoyi" %% "os-lib" % "0.11.6"

)

// See https://www.scala-sbt.org/1.x/docs/Using-Sonatype.html for instructions on how to publish to Sonatype.
