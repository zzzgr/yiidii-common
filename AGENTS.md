# Repository Guidelines

## Project Structure & Module Organization
This is a Maven Java 17 repository with `yiidii-framework` as the active reactor module. Framework code lives in `yiidii-framework/src/main/java/cn/yiidii/framework`, grouped by responsibility: `config`, `core`, `filter`, `interceptor`, `satoken`, `util`, and `web`. Runtime resources are in `yiidii-framework/src/main/resources`, including `META-INF/spring.factories` and `i18n/` message bundles. `yiidii-demo/` is a local example Spring Boot app that depends on the framework, but it is not listed in the root `<modules>`.

## Build, Test, and Development Commands
Run commands from the repository root:

- `mvn -q compile`: compile the parent reactor, currently `yiidii-framework`.
- `mvn -q test`: run the Maven test phase for reactor modules.
- `mvn -q -pl yiidii-framework test`: test only the framework module.
- `mvn -q -pl yiidii-demo -am test`: build the framework dependency and run demo tests.
- `mvn clean`: remove generated `target/` output and flattened POM artifacts.

Do not commit `target/` directories or generated `.flattened-pom.xml` files.

## Coding Style & Naming Conventions
Use 4-space indentation, UTF-8 encoding, and Java 17 language features already present in the codebase. Keep packages under `cn.yiidii.*`. Use `PascalCase` for classes, `camelCase` for methods and fields, and `UPPER_SNAKE_CASE` for constants. Follow existing Spring naming patterns such as `*Config`, `*Configuration`, `*Interceptor`, `*Handler`, and `*Util`. Lombok is used for boilerplate; prefer it only where it matches nearby code.

## Testing Guidelines
JUnit 5 is available through `spring-boot-starter-test`. Place framework tests under `yiidii-framework/src/test/java` using the same package layout as production code. Name test classes `*Test` or, for Spring Boot integration tests, `*Tests`. Cover behavior added to serialization, filters, interceptors, exception handling, and configuration classes. Run `mvn -q test` before submitting changes.

## Commit & Pull Request Guidelines
Recent history uses short, focused subjects such as `actuator`, `lombok`, `Dependence update`, and `数据脱敏`; keep commits similarly scoped. Pull requests should include a concise summary, affected modules, dependency or configuration changes, and the exact verification command output or result. Link related issues when available. Screenshots are only useful for changes demonstrated through `yiidii-demo`.
