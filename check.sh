#!/usr/bin/env bash
# Build and check assignment 0.
#
#   ./check.sh          compile, run on data/program2.txt (Grammar 2), compare with data/parsetree2.txt
#   ./check.sh 1        same for program1.txt / parsetree1.txt (Grammar 1)
#   ./check.sh FILE     run on any input file, print the output (no comparison)
#   ./check.sh test     compile and run the JUnit tests in test/
#   ./check.sh tokens [FILE]  run only the Tokenizer on FILE (default data/program2.txt), list the lexemes
set -u
cd "$(dirname "$0")"

JUNIT_VERSION=1.14.0
JUNIT_JAR="$HOME/.m2/repository/org/junit/platform/junit-platform-console-standalone/$JUNIT_VERSION/junit-platform-console-standalone-$JUNIT_VERSION.jar"

compile() {
    rm -rf out
    mkdir -p out
    local files
    files=$(find src -name '*.java')
    if [ "${1:-}" = "with-tests" ]; then
        files="$files $(find test -name '*.java')"
        javac -cp "$JUNIT_JAR" -d out $files || exit 1
    else
        javac -d out $files || exit 1
    fi
}

run() {  # run <input> <output>
    java -cp out prop.assignment0.Program "$1" "$2"
}

case "${1:-2}" in
    tokens)
        # Compiles without Program.java, so this works before the Parser exists.
        rm -rf out && mkdir -p out
        javac -d out $(find src tools -name '*.java' ! -name Program.java) || exit 1
        java -cp out prop.assignment0.TokenDump "${2:-data/program2.txt}"
        ;;
    test)
        compile with-tests
        java -jar "$JUNIT_JAR" execute --class-path out --scan-class-path --disable-banner
        ;;
    1|2)
        n="${1:-2}"
        compile
        out=$(mktemp)
        echo "--- program output (stdout) ---"
        run "data/program$n.txt" "$out"
        echo "--- comparing with data/parsetree$n.txt ---"
        if diff -u "data/parsetree$n.txt" "$out"; then
            echo "✔ MATCH: output is identical to parsetree$n.txt"
        else
            echo "✘ DIFFERENT (lines with - are expected, + are yours)"
        fi
        rm -f "$out"
        ;;
    *)
        compile
        out=$(mktemp)
        run "$1" "$out"
        echo "--- output ---"
        cat "$out"
        rm -f "$out"
        ;;
esac
