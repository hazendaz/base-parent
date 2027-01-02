# base-parent #

[![Java CI](https://github.com/hazendaz/base-parent/actions/workflows/ci.yaml/badge.svg)](https://github.com/hazendaz/base-parent/actions/workflows/ci.yaml)
[![Maven Central](https://img.shields.io/maven-central/v/com.github.hazendaz/base-parent?logo=apache-maven&label=maven%20central)](https://central.sonatype.com/artifact/com.github.hazendaz/base-parent)
[![License](https://img.shields.io/github/license/hazendaz/base-parent?logo=apache)](https://www.apache.org/licenses/LICENSE-2.0)

![hazendaz](src/site/resources/images/hazendaz-banner.jpg)

See site page [here](https://hazendaz.github.io/base-parent/)

## Quick Start ##

If you quickly want to configure maven for most use cases, just download this project and run `mvn clean install`.

Requires
- Maven 3.9.16 or better
- Java 21 or better (only supported versions such as 21, 25, 26, 27-ea, or 28-ea)
- Default target is java 11 but can be modified as needed by overriding it

After running `mvn clean install` against this project, simply add the parent to your pom.

```
<parent>
    <groupId>com.github.hazendaz</groupId>
    <artifactId>base-parent</artifactId>
    <version>60</version>
</parent>
```

This project contains only testing and configuration dependencies beyond maven plugin configurations.  Simply run
`mvn clean install` on your project and everything should build as expected.

## Introduction ##

Configuring maven for the first time can take a lot of work. This projects intent is to remove that barrier to usage.
This project handles majority of use cases when working with maven.  In the simplest of projects, this may mean
nothing more than including this parent pom and describing your project.

Support is provided for extensive `mvn site` providing user with extensive information regarding application.

Source code is formatted using eclipse source format style to ensure projects stay consistent in regards to spacing.
This is disabled by default.  To enable this functionality, simply build companion `build-tools` from hazendaz.

In order to enable compression or format profiles, copy resources from pom-resources folder to root of project.

## Installation ##

Launching the build requires Maven install - everything will download on build.

Type:

    mvn clean install

And add parent to your pom.

```
<parent>
    <groupId>com.github.hazendaz</groupId>
    <artifactId>base-parent</artifactId>
    <version>60</version>
</parent>
```

Run `mvn clean install` against your own project

## Profiles ##

`checker-framework` - Runs the Checker Framework Nullness Checker during main and test compilation.
It reports warnings across the project. The profile explicitly registers Lombok, Hibernate Validator,
MapStruct and the Nullness Checker. Child projects with additional processors must append them to
`annotationProcessors` as well as supplying their processor paths.

NullAway runs through Error Prone even without this profile. By default it warns in JSpecify
`@NullMarked` code. To check an entire package tree, set the following child POM property instead.

```xml
<nullaway.scope>-XepOpt:NullAway:AnnotatedPackages=com.example</nullaway.scope>
```

NullAway handles field initialization checks for both configurations. It allows fields supplied by
Inject, Resource, EJB, PersistenceContext, Spring Autowired and Value, Mockito and JMockit
(`@Mocked`, `@Injectable`, `@Tested`, `@Capturing`). Override `nullaway.injectedFields` with a
comma-separated list of fully qualified annotations to customize the exemptions.
Checker Framework suppresses its three uninitialized-field diagnostics globally because it cannot
filter them by injection annotation. Outside NullAway's scope, missing field initialization therefore
goes unchecked. Nullable dereferences are still checked.

`checks` - Runs Checkstyle, PMD, SpotBugs, JaCoCo, forbidden-apis and the NVD dependency scan.

Run `./mvnw verify -Pchecks` to check compiled main and test classes with
[forbidden-apis](https://github.com/policeman-tools/forbidden-apis/wiki/MavenUsage).
The `jdk-unsafe` and `jdk-non-portable` signatures fail the build on calls such as
`String.toLowerCase()` that depend on the default locale and on uses of internal JDK APIs.
For locale-independent identifiers, use `String.toLowerCase(Locale.ROOT)`.

`compression` - Runs compression against all contained html, css, and javascript.  Requires existence of compression.xml
file to activate.

`eclipse` - Lifecycle mapping exclusions for eclipse.  Activated with existence of property m2e.version.

`format` - Runs eclipse formatting using spaces rather than tabs and 120 rather than 80 character lines.  Requires
existence of format.xml file to activate.

`license-header` - Runs license java file tagging.  Requires existence of license.txt file to activate.

`maven363` - Support when using maven 3.6

`maven389` - Support when using maven 3.8

`maven4` - Support when using maven 4

`release` - Runs gpg against deliverables when releasing not via release plugin such as during deploy.

`rewrite-junit` - Open rewrite recipe to rewrite from junit4 to junit5

`run-it` - Runs integration tests

`wsimport` - Runs wsimport goal.  This is mainly for example as additional configuration is required.

## Version Plugin Consideration ##

Version plugin will fail if any POM is marked as Byte Order Mark is UTF-8 (BOM).
If this occurs, create a new POM and copy the contents over in order to fix.
For reference, this was a problem with [mybatis/mybatis-spring](https://github.com/mybatis/spring/commit/684da1f52c414f4de231e353fc1ef3a8ae4a9f4f).

## Dependencies ##

Normally dependencies would not exist at this level.  The intent here is to include managed dependencies used during build phases.
In order to use any of these, you must define them within your own pom with appropriate scoping.

Dependencies are as follows:
- checker-qual
- error_prone_annotations
- hibernate-validator-annotation-processor
- j2objc-annotations
- lombok
- modernizer-maven-annotations
- spotbugs-annotations

## Plugin Management ##

Majority of plugins will perform on their own.  All managed plugins are listed here.

- build-helper-maven-plugin
- buildplan-maven-plugin
- coveralls-maven-plugin
- cyclonedx-maven-plugin
- dependency-check-maven
- find-and-replace-maven-plugin
- forbiddenapis
- formatter-maven-plugin
- frontend-maven-plugin
- git-commit-id-maven-plugin
- htmlcompressor-maven-plugin
- impsort-maven-plugin
- jacoco-maven-plugin
- jandex-maven-plugin
- jaxws-maven-plugin
- jdepend-maven-plugin
- joinfaces-maven-plugin
- license-maven-plugin
- kotlin-maven-plugin
- lombok-maven-plugin
- makeself-maven-plugin
- maven-antrun-plugin
- maven-assembly-plugin
- maven-checkstyle-plugin
- maven-clean-plugin
- maven-compiler-plugin - useIncrementalCompilation set to false, See https://jira.codehaus.org/browse/MCOMPILER-209
- maven-dependency-plugin
- maven-deploy-plugin
- maven-enforcer-plugin
- maven-failsafe-plugin
- maven-gpg-plugin
- maven-install-plugin
- maven-jar-plugin
- maven-javadoc-plugin
- maven-jxr-plugin
- maven-pdf-plugin - currently issue prevents this from building much more than empty pdf
- maven-pmd-plugin
- maven-project-info-reports-plugin
- maven-release-plugin
- maven-resources-plugin
- maven-scm-plugin
- maven-site-plugin
- maven-source-plugin
- maven-surefire-plugin
- maven-surefire-report-plugin
- maven-war-plugin
- maven-wrapper-plugin
- modernizer-maven-plugin
- rewrite-maven-plugin
- smartsprites-maven-plugin
- sonar-maven-plugin
- sortpom-maven-plugin
- spotbugs-maven-plugin
- spotless-maven-plugin
- spring-boot-maven-plugin
- taglist-maven-plugin
- tidy-maven-plugin
- versions-maven-plugin
- wagon-maven-plugin
- whitespace-maven-plugin
- yuicompressor-maven-plugin

### More to come... ###
