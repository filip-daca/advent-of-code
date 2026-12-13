from collections import deque


def solve(input_text: str):
    buttons = input_text.split(" ")
    results = set()

    screens_to_visit = deque()
    screens_to_visit.append("0")

    while len(screens_to_visit) > 0:
        screen = screens_to_visit.popleft()
        if screen not in results:
            results.add(screen)
            for button in buttons:
                new_screen = press(button, screen)
                if len(new_screen) < 5:
                    screens_to_visit.append(new_screen)

    sum = 0
    for result in results:
        sum += int(result)

    return sum


def press(button, screen):
    if "*" in button:
        return str(int(screen) * int(button[2:-1]))
    elif "/" in button:
        return str(int(screen) // int(button[2:-1]))
    elif "->" in button:
        return screen.replace(button[1:2], button[4:5])
    elif "bksp" in button:
        if len(screen) <= 1 or screen == "0":
            return "0"
        else:
            return screen[:-1]
    elif "oct" in button:
        return f"{int(screen):o}"
    else:
        if screen == "0":
            return button[1:2]
        else:
            return screen + button[1:2]
