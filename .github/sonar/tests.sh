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


# Test-only Fabric fixtures. Keep these off the production classpath.
mkdir -p "$dir/mock"
for artifact in org/mockito/mockito-core/5.21.0 net/bytebuddy/byte-buddy/1.17.7 \
                net/bytebuddy/byte-buddy-agent/1.17.7 org/objenesis/objenesis/3.3; do
  name=${artifact%/*}
  name=${name##*/}
  curl --proto '=https' --proto-redir '=https' -fsSL --retry 3 \
    "https://repo.maven.apache.org/maven2/$artifact/$name-${artifact##*/}.jar" -o "$dir/mock/$name.jar"
done
sha256sum -c <<'CHECKSUMS'
03db23de742cbca42aa3d6127fdace560fac37b036d931870801f84c288bd286  mock/mockito-core.jar
3575dcb8a98faf943d3c1595c47a16047c4fce8a83ebbb26262f1a2f67546357  mock/byte-buddy.jar
a9ba887dca252ad61b7d5153294f34e6f3bdf4b2736b04373d13615a695fc0ff  mock/byte-buddy-agent.jar
02dfd0b0439a5591e35b708ed2f5474eb0948f53abf74637e959b8e4ef69bfeb  mock/objenesis.jar
CHECKSUMS

cd "$GITHUB_WORKSPACE"
for out in "$dir"/[12]*/; do
  echo "Testing ${out#"$dir"/}"
  libs="$dir/mock/*:"$(tr ',' ':' < "$out/libraries")
  javac -proc:none -cp "$out/main:$libs" -d "$out/test" tests/TranslationChecks.java tests/PackHookChecks.java
  java -ea "-javaagent:$dir/mock/mockito-core.jar" "-javaagent:$dir/agent.jar=destfile=$out/tests.exec,includes=io.github.hiveko.vanillafinest.translations.*" \
    -cp "$out/test:$out/main:$libs" io.github.hiveko.vanillafinest.translations.TranslationChecks
  java -jar "$dir/cli.jar" report "$out/tests.exec" --classfiles "$out/main" --xml "$out/jacoco.xml"
done
