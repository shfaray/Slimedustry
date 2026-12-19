# AGENTS.md

Slimedustry is a NeoForge 1.21.1 mod: Java 21, NeoGradle 7 userdev plugin, Gradle 9.2.1 wrapper.
Right now it is the MDK scaffold — one `@Mod` entry point, no content yet. For API questions read
the [NeoForge 1.21.1 docs](https://docs.neoforged.net/docs/1.21.1/); this file only covers what the
docs cannot tell you about this repository.

## Git: local only, never pushed

Agents commit locally and stop there. `git push` is forbidden in this repository in every form —
plain, `--force`, `--tags`, `--all`, `-u origin <branch>`, through `gh`, or by wrapping it in a
script. Pushing is a human decision: the maintainer reviews the branch and pushes it.

The same applies to anything that reaches the network on the repo's behalf: creating or updating
pull requests, pushing tags or releases, and editing remote state. Commit, show the diff, and hand
the branch back.

A push that slips out cannot be undone locally — recovering means rewriting published history.

### Branch: `dev` or a feature branch, never `main`

All work happens on `dev` or a branch cut from it. `main` is read-only for agents: no commits, no
merges, no rebases, no history edits on it. `main` advances only when a human promotes `dev`.

Run `git branch --show-current` before committing. On `main`, switch to `dev` first; if the change is
large enough to want its own branch, cut it from `dev` and name it for the change.

## Commands

`gradlew` is committed without the executable bit (CI runs `chmod +x` for the same reason), so call
it through bash:

```bash
bash ./gradlew build               # compile + jar -> build/libs/slimedustry-1.0.0.jar
bash ./gradlew runClient           # dev client
bash ./gradlew runServer           # dev server, --nogui
bash ./gradlew runData             # datagen -> src/generated/resources
bash ./gradlew runGameTestServer   # runs gametests in namespace slimedustry, then exits
```

The toolchain pins Java 21; a newer local JDK is fine because the foojay resolver provisions 21
itself. Each run config works in `run/<config>/`; client logs land in `run/client/logs/latest.log`.

The first build downloads and decompiles NeoForge, which takes minutes. Later builds are incremental.

## Layout

| Path | What lives there |
| --- | --- |
| `src/main/java/dev/shfaray/slimedustry/Slimedustry.java` | `@Mod` entry point, `MODID` and `LOGGER` constants |
| `src/main/java/dev/shfaray/slimedustry/` | All Java sources; package root must stay `dev.shfaray.slimedustry` |
| `src/main/resources/assets/slimedustry/` | Client assets (models, textures, lang) |
| `src/main/resources/data/slimedustry/` | Datapack content (recipes, loot, tags, worldgen) |
| `src/main/resources/META-INF/neoforge.mods.toml` | Mod metadata, mixin and access-transformer declarations |
| `src/main/resources/slimedustry.mixins.json` | Mixin config; mixins go in `dev.shfaray.slimedustry.mixin` |
| `src/generated/resources/` | Datagen output, already registered as a resource source dir |
| `gradle.properties` | Source of truth for every version and mod identity value |

## Metadata is generated, not written

`gradle.properties` holds `mod_id`, `mod_name`, `mod_version`, `minecraft_version`, `neo_version`
and friends. `ProcessResources` expands them into `neoforge.mods.toml` via `${...}` placeholders, and
a missing property fails the build. To change a version or the display name, edit
`gradle.properties`; a literal version pasted into the toml drifts silently.

Three values must agree, and renaming any one of them is a repository-wide change:
`mod_id` in `gradle.properties`, `Slimedustry.MODID`, and the base package `dev.shfaray.slimedustry`
(which also matches `mod_group_id`).

## Conventions

- Register content through `DeferredRegister` static holders registered in the mod constructor on
  the mod event bus — not through direct `Registry.register` calls scattered across the codebase.
- Namespace every registry name and `ResourceLocation` with `Slimedustry.MODID`, never a string
  literal.
- Generate JSON with a `GatherDataEvent` provider and `runData`, then commit both the provider and
  its output. Hand-editing a file under `src/generated/resources` loses the next `runData`.
- A new mixin needs an entry in `slimedustry.mixins.json` (client-only mixins need their own
  config) or it is never applied.
- Java 21 is the language level; match the existing 4-space indent and import ordering.

## Before you call it done

- `bash ./gradlew build` passes.
- `git status` shows no unexpected changes under `src/generated/resources` — rerun `runData` and
  commit the diff instead of reverting it.
- The work is committed locally on `dev` or a feature branch and left unpushed, with the branch name
  in your summary so the maintainer can review and push it.
- New content is registered and has a model/texture or a datapack file, but do not check it in game.
- Never launch the game (`runClient`, `runServer`, `runGameTestServer`) to verify a change. In-game
  verification is the maintainer's job: say what to check instead of testing it yourself. `runData`
  is still fine when you need to generate resources.
