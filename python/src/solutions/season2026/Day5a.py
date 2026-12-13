def solve(input_text: str):
    buttons = input_text.split(" ")

    results = set()

    for a in range(0, len(buttons)):
        for b in range(0, len(buttons)):
            for c in range(0, len(buttons)):
                screen = "0"
                screen = press(buttons[a], screen)
                screen = press(buttons[b], screen)
                screen = press(buttons[c], screen)
                results.add(screen)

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
