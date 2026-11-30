# Advent of Code solutions

Solutions to [Advent of Code](https://adventofcode.com/) puzzles.

## Seasons

- [2015](https://adventofcode.com/2015) — Java
- [2016](https://adventofcode.com/2016) — Java
- [2017](https://adventofcode.com/2017) — Java
- [2018](https://adventofcode.com/2018) — Java

Each solution is named `Day<day><part>`, where the part is `a` or `b`.

## Requirements

- JDK 25 or newer.

## Run

From the repository root, compile the runner and solutions, then start the runner:

```sh
mkdir -p out
javac -d out java/src/Runner.java java/src/solutions/Solution.java java/src/solutions/season2015/*.java java/src/solutions/season2016/*.java
java -cp out Runner
```

Enter a year (for example, `2015`) and a day/part (for example, `1a`) when prompted. Paste the puzzle input, then send
EOF to run the solution (Ctrl+D on macOS/Linux; Ctrl+Z, then Enter, on Windows).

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
