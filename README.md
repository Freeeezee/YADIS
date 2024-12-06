# YADIS - Yet Another Dependency Injection Framework for Scala

![pipeline](https://gitlab.com/Freeeezee/yadis/badges/main/pipeline.svg) ![coverage](https://gitlab.com/Freeeezee/yadis/badges/main/coverage.svg) [![GitLab License](https://img.shields.io/gitlab/license/64783000)](https://gitlab.com/Freeeezee/yadis/-/blob/main/LICENSE) [![Maven Central Version](https://img.shields.io/maven-central/v/io.gitlab.freeeezee/yadis_3)](https://central.sonatype.com/artifact/io.gitlab.freeeezee/yadis_3)

YADIS is an automatic, easy to configure dependency injection framework for scala, inspired by .NET's DI framework.

## Features

- Container-based component registration allows for flexible configuration.
- Injects instances through the constructor - no need to modify component classes with annotations or other statements.
- If constructors are not sufficient, instances can also be created through factory methods.
- Components registered with a trait they are derived from can be injected through their trait or implementation.
- Registration is type-safe and an optional check at startup finds any missing dependencies.
- Components are registered with a lifetime that determines whether instances are reused or newly instantiated.

## Installation

Add dependency in `build.sbt`:

```scala
"io.gitlab.freeeezee" %% "yadis" %% "x.x.x"
```

## Usage Overview

The following is just an overview of YADIS' features. More detailed information is found in the javadoc of methods and classes.

The core of YADIS are the `ComponentContainer` and the `ComponentProvider`, which is built from a configured container.

### Container Configuration

Create a container and add components using the `register()` methods.

```scala
val container = new ComponentContainer

container.register[A, AImpl](Singleton)
container.register[B, BImpl](() => new BImpl, Transient)
container.register[C](Singleton)
```

### Dependency Resolving

Build a component provider from the container and get objects with injected dependencies.

```scala
val provider = componentContainer.buildProvider()

val a = provider.get[A]
val b = provider.get[B]
val c = provider.get[C]
```

## Contributing

If there is any feature you would like to see or a bug, file an issue and I'll do my best to implement/fix it. 

Otherwise, feel free to send a pull request with features or fixes. 
