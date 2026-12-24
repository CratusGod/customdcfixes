#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
PRISM_DIR="${PRISM_DIR:-$HOME/.local/share/PrismLauncher}"
INSTANCE_DIR="${INSTANCE_DIR:-$PRISM_DIR/instances/DawnCraft - Echoes of Legends/minecraft}"
LIBS_DIR="$PRISM_DIR/libraries"
MODS_DIR="$INSTANCE_DIR/mods"

CP_JARS=(
  "$LIBS_DIR/net/minecraft/client/1.18.2-20220404.173914/client-1.18.2-20220404.173914-srg.jar"
  "$LIBS_DIR/net/minecraftforge/forge/1.18.2-40.2.17/forge-1.18.2-40.2.17-universal.jar"
  "$LIBS_DIR/net/minecraftforge/fmlcore/1.18.2-40.2.17/fmlcore-1.18.2-40.2.17.jar"
  "$LIBS_DIR/net/minecraftforge/fmlloader/1.18.2-40.2.17/fmlloader-1.18.2-40.2.17.jar"
  "$LIBS_DIR/net/minecraftforge/javafmllanguage/1.18.2-40.2.17/javafmllanguage-1.18.2-40.2.17.jar"
  "$LIBS_DIR/net/minecraftforge/forgespi/4.0.15-4.x/forgespi-4.0.15-4.x.jar"
  "$LIBS_DIR/org/spongepowered/mixin/0.8.5/mixin-0.8.5.jar"
  "$LIBS_DIR/org/ow2/asm/asm/9.3/asm-9.3.jar"
  "$LIBS_DIR/org/ow2/asm/asm-tree/9.3/asm-tree-9.3.jar"
  "$LIBS_DIR/org/lwjgl/lwjgl-glfw/3.2.2/lwjgl-glfw-3.2.2.jar"
  "$LIBS_DIR/com/mojang/brigadier/1.0.18/brigadier-1.0.18.jar"
  "$MODS_DIR/cloudstorage-1.1.0-1.18.2.jar"
  "$MODS_DIR/sophisticatedcore-1.18.2-0.6.4.604.jar"
  "$MODS_DIR/epicfight-forge-18.5.26-1.18.2-.jar"
  "$MODS_DIR/WeaponsOfMiracles-18.1.7.38.jar"
  "$MODS_DIR/EpicfightPirates-18.1.6.jar"
  "$MODS_DIR/Apotheosis-1.18.2-5.8.1.jar"
  "$MODS_DIR/Placebo-1.18.2-6.6.7.jar"
  "$MODS_DIR/AgeingSpawners-1.18.2-1.2.4.jar"
)

for j in "${CP_JARS[@]}"; do
  if [[ ! -f "$j" ]]; then
    echo "Missing dependency jar: $j" >&2
    exit 1
  fi
done

CLASSPATH="$(IFS=:; echo "${CP_JARS[*]}")"

rm -rf "$ROOT_DIR/build" "$ROOT_DIR/dist"
mkdir -p "$ROOT_DIR/build/client" "$ROOT_DIR/build/server" "$ROOT_DIR/dist"

build_module() {
  local mod_dir="$1"
  local build_dir="$2"
  local jar_name="$3"

  find "$mod_dir/src/main/java" -name "*.java" > "$build_dir/sources.txt"
  javac --release 17 -proc:none -encoding UTF-8 -cp "$CLASSPATH" -d "$build_dir/classes" @"$build_dir/sources.txt"
  cp -r "$mod_dir/src/main/resources/." "$build_dir/classes/"
  jar --create --file "$ROOT_DIR/dist/$jar_name" \
      --manifest="$mod_dir/src/main/resources/META-INF/MANIFEST.MF" \
      -C "$build_dir/classes" .
  echo "Built dist/$jar_name"
}

build_module "$ROOT_DIR/client-fixes" "$ROOT_DIR/build/client" "customdcfixes-1.2.3.jar"
build_module "$ROOT_DIR/server-fixes" "$ROOT_DIR/build/server" "customdcfixes-server-1.2.6.jar"
