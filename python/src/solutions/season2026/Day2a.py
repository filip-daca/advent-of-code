def solve(input_text):
    path = "roygbv"
    i = 0
    distance = 0

    for char in input_text[:-1]:
        distance += 1
        i = (i + 1) % len(path)
        while path[i] != char:
            distance += 1
            i = (i + 1) % len(path)

    return distance
