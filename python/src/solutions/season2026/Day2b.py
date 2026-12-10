def solve(input_text):
    chars = dict()
    for char in input_text[:-1]:
        chars[char] = chars.get(char, 0) + 1

    order = "rvbgyo"
    rearranged = ""
    for char in order:
        for _ in range(0, chars.get(char, 0)): rearranged += char

    distance = 0
    prev = "r"
    path = "roygbv"
    for char in rearranged:
        if prev == char:
            distance += 6
        else:
            distance += (path.find(char) - path.find(prev)) % 6
        prev = char

    return distance
