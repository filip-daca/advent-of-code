# Pop min 3 times
def pop_min(ids):
    min = None
    min_id = None
    for id in ids.keys():
        if min is None or min > ids[id]:
            min = ids[id]
            min_id = id
    ids.pop(min_id)
    return min_id


# Alternate solution - sorting
def sort_key(e, ids):
    return ids[e]


def solve(input_text):
    ids = dict()
    for number in input_text.splitlines():
        if number in ids:
            ids[number] = ids[number] + 1
        else:
            ids[number] = 1

    keys = sorted(ids.keys(), key=lambda id: ids[id])

    a = int(keys[0])
    b = int(keys[1])
    c = int(keys[2])

    return a * b * c
