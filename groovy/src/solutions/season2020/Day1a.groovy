package solutions.season2020

import utils.SimpleReader

def items = SimpleReader.readInput().collect { it.toInteger() }

for (int a = 0; a < items.size(); a++) {
    for (int b = a + 1; b < items.size(); b++) {
        if (items[a] + items[b] == 2020) {
            println "${items[a]} * ${items[b]} = ${items[a] * items[b]}"
        }
    }
}
