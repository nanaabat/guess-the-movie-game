#!/usr/bin/env bash
# Compile and play Guess the Movie. Requires JDK 17 or newer.
set -euo pipefail
cd "$(dirname "$0")"
mkdir -p build/classes
javac --release 17 -encoding UTF-8 -d build/classes \
  src/main/java/GuessTheMovie.java \
  src/main/java/MovieLogic.java
java -cp build/classes GuessTheMovie
