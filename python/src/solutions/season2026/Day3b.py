def solve(input_text):
    a = []
    for line in input_text.splitlines():
        row = []
        for char in line:
            row.append(char)
        a.append(row)

    squares = 0
    for y in range(0, len(a) - 1):
        for x in range(0, len(a[y]) - 1):
            if a[y][x] == "#":
                for i in range(1, len(a)):
                    for r in range(0, i):
                        if y + r < len(a) and x + i - r < len(a[y + r]) and a[y + r][x + i - r] == "#" and \
                                y + i < len(a) and 0 <= x + i - 2 * r < len(a[y + i]) and a[y + i][
                            x + i - 2 * r] == "#" and \
                                y + i - r < len(a) and 0 <= x - r < len(a[y + i - r]) and a[y + i - r][x - r] == "#":
                            squares += 1

    return squares
