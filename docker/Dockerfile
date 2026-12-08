# Builder image
# docker buildx imagetools inspect ghcr.io/yoshinorin/docker-sbt:v2.1.2-scala3.9.0jdk25
FROM ghcr.io/yoshinorin/docker-sbt:v2.1.2-scala3.9.0jdk25@sha256:cc541381bb3f36e2bfa6c7e16398c8a311da2c8d282bc8e7a9e7fd6709fd9546 as builder

LABEL maintainer="yoshinorin"
ENV QUALTET_VERSION="v3.5.0"

RUN apt update -y \
  && apt upgrade -y \
  && apt install --no-install-recommends -y git \
  && apt autoremove \
  && apt clean

WORKDIR /usr/opt/qualtet
COPY . .

RUN sh docker/commit-hash.sh \
  && sbt assembly exit \
  && cp ./target/out/jvm/scala-3.9.0/qualtet/qualtet-assembly-${QUALTET_VERSION}.jar qualtet-assembly.jar


# Runtime image
# docker buildx imagetools inspect eclipse-temurin:25.0.5.1_2-jdk-resolute
FROM eclipse-temurin:25.0.5.1_2-jdk-resolute@sha256:0b7981c0306dc94e3ecb33daa687a2c0f6f9b8f47b099c0b5f808e2cd84ebbd2

WORKDIR /usr/opt/qualtet

LABEL maintainer="yoshinorin"

COPY --from=builder /usr/opt/qualtet/qualtet-assembly.jar .
COPY --from=builder /usr/opt/qualtet/qualtet.build_hash .
COPY docker/entry-point.sh entry-point.sh

RUN apt update -y \
  && apt upgrade -y \
  && apt autoremove \
  && apt clean \
  && chmod +x entry-point.sh

ENTRYPOINT [ "/usr/opt/qualtet/entry-point.sh" ]
