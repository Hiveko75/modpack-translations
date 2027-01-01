#!/usr/bin/env bash
set -euo pipefail
dir="$RUNNER_TEMP/sonar-classes"
cd "$dir"
for jar in agent cli; do
  classifier=nodeps
  if [[ $jar == agent ]]; then classifier=runtime; fi
  curl --proto '=https' --proto-redir '=https' -fsSL --retry 3 "https://repo.maven.apache.org/maven2/org/jacoco/org.jacoco.$jar/0.8.14/org.jacoco.$jar-0.8.14-$classifier.jar" -o "$dir/$jar.jar"
done
sha256sum -c <<'CHECKSUMS'
3fb76eea65f81bd9415202bab34b6571728841dff1ab8e6bbe81adc2e299face  agent.jar
811c7f8c6b358c5d68a8973cfa867f6892be7a671b697a4b13c4b447e6daf75c  cli.jar
CHECKSUMS


cd "$GITHUB_WORKSPACE"
for out in "$dir"/*/; do
  libs=$(tr ',' ':' < "$out/libraries")
  javac -proc:none -cp "$out/main:$libs" -d "$out/test" tests/TranslationChecks.java
  java -ea "-javaagent:$dir/agent.jar=destfile=$out/tests.exec,includes=io.github.hiveko.vanillafinest.translations.*" \
    -cp "$out/test:$out/main:$libs" io.github.hiveko.vanillafinest.translations.TranslationChecks
  java -jar "$dir/cli.jar" report "$out/tests.exec" --classfiles "$out/main" --xml "$out/jacoco.xml"
done
