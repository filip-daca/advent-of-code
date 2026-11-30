import java.nio.charset.StandardCharsets

def input = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8))

println "Which year? (2020, ...)"
def season = input.readLine()
if (season == null || !(season ==~ /\d{4}/)) {
    System.err.println("Invalid season")
    return
}

println "Which day? (1a, 1b, 2a, ...)"
def day = input.readLine()
def match = day == null ? null : (day =~ /^(\d+)([ab])$/)
if (match == null || !match.matches() || match[0][1].toInteger() < 1) {
    System.err.println("Invalid day")
    return
}

def dayPart = "${match[0][1].toInteger()}${match[0][2]}"
def runnerScript = this.class.classLoader.getResource("GroovyRunner.groovy")
def sourceDirectory = new File(runnerScript.toURI()).parentFile
def solution = new File(sourceDirectory, "solutions/season${season}/Day${dayPart}.groovy")
if (!solution.isFile()) {
    System.err.println("Could not load solution: ${solution}")
    return
}

println "Paste task input ..."
def puzzleInput = new StringBuilder()
String line
while ((line = input.readLine()) != null) {
    puzzleInput.append(line).append(System.lineSeparator())
}

System.setIn(new ByteArrayInputStream(puzzleInput.toString().getBytes(StandardCharsets.UTF_8)))
new GroovyShell(this.class.classLoader).evaluate(solution)