package solutions.season2020

import utils.SimpleReader

def items = SimpleReader.readInput()
def requiredFields = [
        /.*byr:(19[2-9]\d|200[0-2])(\s.*|$)/,
        /.*iyr:(201\d|2020)(\s.*|$)/,
        /.*eyr:(202\d|2030)(\s.*|$)/,
        /.*hgt:(1([5-8]\d|9[0-3])cm|(59|6\d|7[0-6])in)(\s.*|$)/,
        /.*hcl:#[a-f0-9]{6}(\s.*|$)/,
        /.*ecl:(amb|blu|brn|gry|grn|hzl|oth)(\s.*|$)/,
        /.*pid:\d{9}(\s.*|$)/
]

def validCount = 0

static boolean isPassportValid(requiredFields, String passport) {
    boolean hasAll = true
    requiredFields.each {
        hasAll = hasAll && passport.matches(it)
    }

    hasAll
}

def passport = ""
items.each { line ->
    passport = passport + " " + line
    if (line == "") {
        if (isPassportValid(requiredFields, passport)) {
            validCount++
        }
        passport = ""
    }
}
if (isPassportValid(requiredFields, passport)) {
    validCount++
}

println "Found $validCount valid passports"
