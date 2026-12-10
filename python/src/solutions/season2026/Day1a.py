def pop_max(ids):
    max = 0
    max_id = None
    for id in ids.keys():
        if max < ids[id]:
            max = ids[id]
            max_id = id
    ids.pop(max_id)
    return max_id


def solve(input_text):
    ids = dict()
    for number in input_text.splitlines():
        if number in ids:
            ids[number] = ids[number] + 1
        else:
            ids[number] = 1

    a = int(pop_max(ids))
    b = int(pop_max(ids))
    c = int(pop_max(ids))

    return a * b * c
