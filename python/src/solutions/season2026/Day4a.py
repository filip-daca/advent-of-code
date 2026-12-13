def solve(input_text):
    result = 0
    for line in input_text.splitlines():
        result += get_min_instructions(line)

    return result


def get_min_instructions(line):
    result = 1

    while result < len(line):
        solution = dict()

        matches = True
        i = 0
        while matches and i < len(line):
            for j in range(0, result):
                if i + j < len(line) and line[i + j] != "?":
                    if j not in solution:
                        solution[j] = line[i + j]
                    elif solution[j] != line[i + j]:
                        matches = False
            i += result

        if matches:
            return result
        else:
            result += 1

    return result
