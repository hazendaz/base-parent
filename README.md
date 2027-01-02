# base-parent #

[![Java CI](https://github.com/hazendaz/base-parent/actions/workflows/ci.yaml/badge.svg)](https://github.com/hazendaz/base-parent/actions/workflows/ci.yaml)
[![Maven Central](https://img.shields.io/maven-central/v/com.github.hazendaz/base-parent?logo=apache-maven&label=maven%20central)](https://central.sonatype.com/artifact/com.github.hazendaz/base-parent)
[![License](https://img.shields.io/github/license/hazendaz/base-parent?logo=apache)](https://www.apache.org/licenses/LICENSE-2.0)

![hazendaz](src/site/resources/images/hazendaz-banner.jpg)

See site page [here](https://hazendaz.github.io/base-parent/)

## Quick Start ##

Use Maven 3.9.16 or later with JDK 21, 25, 27, 28 or 29. The default Java target is 11.
To change it, set both `java.version` and `java.release.version` in the child POM.

To use the released parent, add this to your project's `pom.xml` and run `mvn verify`.

```xml
<parent>
    <groupId>com.github.hazendaz</groupId>
    <artifactId>base-parent</artifactId>
    <version>64</version>
    <relativePath />
</parent>
```

The sections below describe the development branch. To try its features locally, run
`./mvnw clean install` in this repository and use `65-SNAPSHOT` as the parent version.
On Windows, use `mvnw.cmd` in place of `./mvnw`.

## Testing changes to the parent ##

Run `./mvnw verify -Prun-it -Dlicense.skip=true` to build the sample projects under
[`src/it`](src/it). To select one project, add `-Dinvoker.test=consumer`.
Each project's build log is under `target/it/<project>/build.log`.

The consumer test runs a Lombok and MapStruct mapper and inspects the main and test JARs,
including their source and Javadoc archives. The webapp test checks the WAR. Both verify
the contents of LICENSE and NOTICE files in `META-INF`.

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

`format` - Copy [format.xml](pom-resources/format.xml) into the project root to enable
Eclipse formatting, import sorting, Spotless, POM sorting and whitespace cleanup.
These steps modify files during the build. Spotless excludes Java files in `target` and `node_modules`.

`license-header` - Applies Java license headers when `LICENSE_HEADER` exists in the project root.

`maven4` - Selects Maven 4 plugin versions and compiler settings for Maven 4.0.0-rc-7.

`release` - Signs artifacts with GPG during verification.

`run-it` - Runs the Maven Invoker integration projects.

`wsimport` - Provides a starting point for generating Java sources from WSDL files.

## POM encoding ##

Save POM files as UTF-8 without a byte order mark (BOM) for compatibility with the Versions Maven Plugin.

## Dependencies ##

Child projects inherit `checker-qual` and `jspecify` in compile scope. The parent also provides
`error_prone_annotations`, `j2objc-annotations`, `lombok`, `mapstruct`, `modernizer-maven-annotations`,
`nullaway-annotations` and `spotbugs-annotations` in provided scope.

## Plugin Management ##

The parent manages the following plugins. A managed version alone does not bind a plugin to the lifecycle.
Run `mvn help:effective-pom` in a child project to inspect its active executions.

- build-helper-maven-plugin
- buildnumber-maven-plugin
- buildplan-maven-plugin
- central-publishing-maven-plugin
- coveralls-maven-plugin
- cyclonedx-maven-plugin
- dependency-check-maven
- dependency-lock-maven-plugin
- directory-maven-plugin
- find-and-replace-maven-plugin
- forbiddenapis
- formatter-maven-plugin
- frontend-maven-plugin
- git-commit-id-maven-plugin
- htmlcompressor-maven-plugin
- impsort-maven-plugin
- jacoco-maven-plugin
- jandex-maven-plugin
- jautodoc-maven-plugin
- jaxws-maven-plugin
- joinfaces-maven-plugin
- kotlin-maven-plugin
- license-maven-plugin
- lombok-maven-plugin
- makeself-maven-plugin
- maven-antrun-plugin
- maven-assembly-plugin
- maven-changelog-plugin
- maven-changes-plugin
- maven-checkstyle-plugin
- maven-clean-plugin
- maven-compiler-plugin
- maven-dependency-plugin
- maven-deploy-plugin
- maven-enforcer-plugin
- maven-failsafe-plugin
- maven-gpg-plugin
- maven-install-plugin
- maven-invoker-plugin
- maven-jar-plugin
- maven-javadoc-plugin
- maven-jxr-plugin
- maven-plugin-plugin
- maven-plugin-report-plugin
- maven-pmd-plugin
- maven-project-info-reports-plugin
- maven-release-plugin
- maven-resources-plugin
- maven-scm-publish-plugin
- maven-site-plugin
- maven-source-plugin
- maven-surefire-plugin
- maven-surefire-report-plugin
- maven-war-plugin
- maven-wrapper-plugin
- modernizer-maven-plugin
- opencleanup-maven-plugin
- smartsprites-maven-plugin
- sonar-maven-plugin
- sortpom-maven-plugin
- spotbugs-maven-plugin
- spotless-maven-plugin
- spring-boot-maven-plugin
- taglist-maven-plugin
- tidy-maven-plugin
- versions-maven-plugin
- whitespace-maven-plugin
- yuicompressor-maven-plugin
