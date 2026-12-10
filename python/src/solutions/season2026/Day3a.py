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
                i = 1
                while x + i < len(a[y]) and y + i < len(a):
                    if a[y][x + i] == "#" and a[y + i][x] == "#" and a[y + i][x + i] == "#":
                        squares += 1
                    i += 1

    return squares
