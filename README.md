# Advent of Code solutions

Solutions to [Advent of Code](https://adventofcode.com/) puzzles.

## Seasons

- [2015](https://adventofcode.com/2015) — Java
- [2016](https://adventofcode.com/2016) — Java
- [2017](https://adventofcode.com/2017) — Java
- [2018](https://adventofcode.com/2018) — Java
- [2020](https://adventofcode.com/2020) — Groovy

Each solution is named `Day<day><part>`, where the part is `a` or `b`.

## Requirements

- JDK 25 or newer.
- Groovy.

## Run

From the repository root, compile the runner and solutions, then start the runner:

```sh
mkdir -p out
javac -d out java/src/GroovyRunner.java java/src/solutions/Solution.java java/src/solutions/season*/*.java
java -cp out GroovyRunner
```

Enter a year (for example, `2015`) and a day/part (for example, `1a`) when prompted. Paste the puzzle input, then send
EOF to run the solution (Ctrl+D on macOS/Linux; Ctrl+Z, then Enter, on Windows).

The Groovy runner is separate. From the repository root, start it with:

```sh
groovy -cp groovy/src groovy/GroovyRunner.groovy
```

Select a season and day/part, then paste the puzzle input and send EOF to run the solution.

```text
                               |
                             \ ' /
                           -- (*) --
                              >*<
                             >0<@<
                            >>>@<<*
                           >@>*<0<<<
                          >*>>@<<<@<<
                         >@>>0<<<*<<@<
                        >*>>0<<@<<<@<<<
                       >@>>*<<@<>*<<0<*<
         \*/          >0>>*<<@<>0><<*<@<<
     ___\\U//___     >*>>@><0<<*>>@><*<0<<
     |\\ | | \\|    >@>>0<*<0>>@<<0<<<*<@<<
     | \\| | _(UU)_ >((*))_>0><*<0><@<<<0<*<
     |\ \| || / //||.*.*.*.|>>@<<*<<@>><0<<<
     |\\_|_|&&_// ||*.*.*.*|_\\db//_
     """"|'.'.'.|~~|.*.*.*|     ____|_
         |'.'.'.|   ^^^^^^|____|>>>>>>|
         ~~~~~~~~         '""""`------'
```
