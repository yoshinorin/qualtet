import sbt.*

object Dependencies {

  val jsoniterVersion = "2.45.0"
  val doobieVersion = "1.0.0-RC13"
  val jwtScalaVersion = "11.0.4"
  val flywayVersion = "13.13.0"
  val http4sVersion = "1.0.0-M50"
  val log4catsVersion = "2.8.0"
  val otel = "1.64.0"
  val otel4s = "1.1.0"
  val otelInstrumentation = "2.26.1-alpha"

  val dependencies = Seq(
    "com.typesafe" % "config" % "1.4.9",
    // NOTE: doobie 1.0.0-RC4 and http4s 1.0.0-M40 dependes on cats-effect 3.5.1
    "org.typelevel" %% "cats-effect" % "3.7.1",
    "org.typelevel" %% "log4cats-core" % log4catsVersion,
    "org.typelevel" %% "log4cats-slf4j" % log4catsVersion,
    "org.http4s" %% "http4s-dsl" % http4sVersion,
    "org.http4s" %% "http4s-ember-server" % http4sVersion,
    "org.http4s" %% "http4s-ember-client" % http4sVersion % Test,
    "org.typelevel" %% "otel4s-oteljava" % otel4s,
    "org.typelevel" %% "otel4s-instrumentation-metrics" % otel4s,
    "io.opentelemetry.instrumentation" % "opentelemetry-runtime-telemetry-java17" % otelInstrumentation,
    "io.opentelemetry.instrumentation" % "opentelemetry-logback-appender-1.0" % otelInstrumentation,
    "io.opentelemetry" % "opentelemetry-exporter-otlp" % otel,
    "io.opentelemetry" % "opentelemetry-sdk-extension-autoconfigure" % otel,
    "com.github.jwt-scala" %% "jwt-core" % jwtScalaVersion,
    "com.github.plokhotnyuk.jsoniter-scala" %% "jsoniter-scala-core" % jsoniterVersion,
    "com.github.plokhotnyuk.jsoniter-scala" %% "jsoniter-scala-macros" % jsoniterVersion % "compile-internal",
    "com.github.plokhotnyuk.jsoniter-scala" %% "jsoniter-scala-macros" % jsoniterVersion % "test-internal",
    "org.mariadb.jdbc" % "mariadb-java-client" % "3.5.11",
    "org.typelevel" %% "doobie-core" % doobieVersion,
    "org.typelevel" %% "doobie-hikari" % doobieVersion,
    // "org.tpolecat" %% "doobie-scalatest" % doobieVersion % Test,
    "org.wvlet.airframe" %% "airframe-ulid" % "2026.2.5",
    "com.github.ben-manes.caffeine" % "caffeine" % "3.3.1",
    "org.flywaydb" % "flyway-core" % flywayVersion,
    "org.flywaydb" % "flyway-mysql" % flywayVersion,
    "ch.qos.logback" % "logback-classic" % "1.6.8",
    "net.logstash.logback" % "logstash-logback-encoder" % "9.0",
    "org.codehaus.janino" % "janino" % "3.1.12",
    "org.springframework.security" % "spring-security-core" % "7.1.3",
    "org.slf4j" % "slf4j-api" % "2.0.20",
    "org.scalatest" %% "scalatest" % "3.2.20" % "test",
    "org.mockito" % "mockito-core" % "5.25.0" % "test"
  )
}
