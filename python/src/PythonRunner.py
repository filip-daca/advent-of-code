import importlib
import re
import sys


def main():
    print("Which year? (2015, 2016, ...)")
    year = sys.stdin.readline().rstrip("\r\n")
    if re.fullmatch(r"\d{4}", year) is None:
        print("Invalid season", file=sys.stderr)
        return

    print("Which day? (1a, 1b, 2a, ...)")
    day = sys.stdin.readline().strip()
    match = re.fullmatch(r"(\d+)([ab])", day)
    if match is None or int(match.group(1)) < 1:
        print("Invalid day", file=sys.stderr)
        return

    day_part = f"{int(match.group(1))}{match.group(2)}"
    module_name = f"solutions.season{year}.Day{day_part}"
    try:
        solution_module = importlib.import_module(module_name)
    except ModuleNotFoundError as error:
        if error.name == module_name or module_name.startswith(f"{error.name}."):
            print(f"Could not load solution: {module_name}", file=sys.stderr)
            return
        raise

    solve = getattr(solution_module, "solve", None)
    if not callable(solve):
        print(f"Solution module must define solve(input_text): {module_name}", file=sys.stderr)
        return

    print("Paste task input ...")
    puzzle_input = sys.stdin.read()
    print("Solution:")
    print(solve(puzzle_input))


if __name__ == "__main__":
    main()