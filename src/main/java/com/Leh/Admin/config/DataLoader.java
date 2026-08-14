package com.Leh.Admin.config;

import com.Leh.Admin.model.Question;
import com.Leh.Admin.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import jakarta.transaction.Transactional;
import java.util.*;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private QuestionRepository questionRepo;

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        // Define questions for each course
        Map<String, List<Question>> courseQuestions = new HashMap<>();

        courseQuestions.put("ADJV", List.of(
        		
        		new Question("Which keyword is used for decision making in Java?",
        		        List.of("when", "if", "case", "select"), 1, "ADJV"),

        		new Question("Which block runs when if condition is false?",
        		        List.of("elif", "else", "default", "otherwise"), 1, "ADJV"),

        		new Question("Which structure checks multiple conditions in order?",
        		        List.of("if", "if-else", "if-else-if", "switch"), 2, "ADJV"),

        		new Question("Which keyword starts a switch statement?",
        		        List.of("case", "switch", "select", "choose"), 1, "ADJV"),

        		new Question("Which label handles no matching case in switch?",
        		        List.of("none", "else", "default", "other"), 2, "ADJV"),

        		new Question("Which statement exits a switch or loop?",
        		        List.of("stop", "end", "break", "exit"), 2, "ADJV"),

        		new Question("Which causes fall-through in switch?",
        		        List.of("continue", "missing break", "default", "return"), 1, "ADJV"),

        		new Question("Which can be used as switch expression (Java 8)?",
        		        List.of("int", "String", "enum", "all of these"), 3, "ADJV"),

        		new Question("Which operator tests equality in conditions?",
        		        List.of("=", "==", "===", "equals"), 1, "ADJV"),

        		new Question("Which operator means not equal?",
        		        List.of("!=", "==", "=", "<>"), 0, "ADJV"),

        		new Question("Which operator checks greater than?",
        		        List.of("<", ">", "<=", ">="), 1, "ADJV"),

        		new Question("Which operator checks less than or equal?",
        		        List.of("<=", ">=", "==", "!="), 0, "ADJV"),

        		new Question("Which logical operator checks both conditions true?",
        		        List.of("||", "and", "&&", "|"), 2, "ADJV"),

        		new Question("Which logical operator checks at least one true?",
        		        List.of("&&", "or", "||", "&"), 2, "ADJV"),

        		new Question("Which logical operator negates condition?",
        		        List.of("!", "~", "not", "^"), 0, "ADJV"),

        		new Question("Which keyword is used for nested conditions?",
        		        List.of("nested", "if inside if", "elif", "double"), 1, "ADJV"),

        		new Question("Which block runs when all if-else-if fail?",
        		        List.of("none", "default", "else", "end"), 2, "ADJV"),

        		new Question("Which statement can replace long if-else chains?",
        		        List.of("for", "switch", "while", "goto"), 1, "ADJV"),

        		new Question("Which statement allows multiple discrete choices?",
        		        List.of("if", "if-else", "switch", "loop"), 2, "ADJV"),

        		new Question("Which is valid if syntax in Java?",
        		        List.of("if a>5", "if(a>5)", "if: a>5", "if a>5:"), 1, "ADJV"),

        		new Question("Which part is mandatory in if statement?",
        		        List.of("else", "condition", "colon", "default"), 1, "ADJV"),

        		new Question("Which is optional in if statement?",
        		        List.of("condition", "if", "else", "parentheses"), 2, "ADJV"),

        		new Question("Which data type is NOT allowed in switch (Java 8)?",
        		        List.of("int", "char", "String", "double"), 3, "ADJV"),

        		new Question("Which keyword is used to jump out of if block?",
        		        List.of("break", "continue", "return", "exit"), 2, "ADJV"),

        		new Question("Which statement ends program execution from main?",
        		        List.of("break", "return", "stop", "end"), 1, "ADJV"),

        		new Question("Which can be used in switch case label?",
        		        List.of("variable", "expression", "constant", "method call"), 2, "ADJV"),

        		new Question("Which is true about switch cases?",
        		        List.of("must be unique", "can repeat", "must be variables", "must be strings only"), 0, "ADJV"),

        		new Question("Which executes when no break is present?",
        		        List.of("only first case", "only default", "all following cases", "none"), 2, "ADJV"),

        		new Question("Which keyword exits only the current loop?",
        		        List.of("return", "exit", "break", "stop"), 2, "ADJV"),

        		new Question("Which keyword skips current iteration in loops?",
        		        List.of("skip", "pass", "continue", "next"), 2, "ADJV"),

        		new Question("Which operator has higher precedence?",
        		        List.of("&&", "||", "=", "!="), 0, "ADJV"),

        		new Question("Which compares object references?",
        		        List.of("equals()", "==", "compare()", "same()"), 1, "ADJV"),

        		new Question("Which compares object content?",
        		        List.of("==", "equals()", "same()", "compareTo()"), 1, "ADJV"),

        		new Question("Which statement supports ranges in cases (Java 14)?",
        		        List.of("if", "switch", "while", "for"), 1, "ADJV"),

        		new Question("Which symbol separates case and code?",
        		        List.of("->", ":", "::", ";"), 1, "ADJV"),

        		new Question("Which is enhanced switch syntax?",
        		        List.of("case x ->", "case x :", "case(x)", "when x"), 0, "ADJV"),

        		new Question("Which block executes after switch completes normally?",
        		        List.of("end", "stop", "none", "next"), 2, "ADJV"),

        		new Question("Which statement can return value from switch (Java 14)?",
        		        List.of("yield", "return", "give", "send"), 0, "ADJV"),

        		new Question("Which keyword returns value from switch expression?",
        		        List.of("return", "yield", "give", "break"), 1, "ADJV"),

        		new Question("Which is valid chained condition?",
        		        List.of("a>b>c", "a>b && b>c", "a>b & b>c", "a>b,b>c"), 1, "ADJV"),

        		new Question("Which executes when condition is true?",
        		        List.of("else", "default", "if block", "case"), 2, "ADJV"),

        		new Question("Which can replace nested ifs for equality checks?",
        		        List.of("for", "switch", "while", "goto"), 1, "ADJV"),

        		new Question("Which keyword begins conditional statement?",
        		        List.of("test", "if", "case", "when"), 1, "ADJV"),

        		new Question("Which operator checks identity and type not required?",
        		        List.of("==", "equals()", "===", "is"), 0, "ADJV"),

        		new Question("Which is valid switch on enum?",
        		        List.of("switch(int)", "switch(enumVar)", "switch(double)", "switch(list)"), 1, "ADJV"),

        		new Question("Which block is mandatory in switch?",
        		        List.of("default", "case", "switch", "break"), 2, "ADJV"),

        		new Question("Which part is optional in switch?",
        		        List.of("switch", "case", "default", "expression"), 2, "ADJV"),

        		new Question("Which statement exits method immediately?",
        		        List.of("break", "continue", "return", "stop"), 2, "ADJV"),

        		new Question("Which logical operator has highest precedence?",
        		        List.of("||", "&&", "!", "&"), 2, "ADJV"),

        		new Question("Which checks multiple boolean conditions?",
        		        List.of("if", "if-else", "logical operators", "switch"), 2, "ADJV"),

        		new Question("Which is NOT relational operator?",
        		        List.of("<", ">", "==", "&&"), 3, "ADJV"),

        		new Question("Which is relational operator?",
        		        List.of("+", "==", "*", "&"), 1, "ADJV"),

        		new Question("Which checks both value and reference equality?",
        		        List.of("==", "equals()", "both", "none"), 3, "ADJV"),

        		new Question("Which supports pattern matching (Java 17)?",
        		        List.of("if", "switch", "for", "while"), 1, "ADJV"),

        		new Question("Which executes when case matches?",
        		        List.of("only label", "case block", "switch header", "default"), 1, "ADJV"),

        		new Question("Which prevents fall-through?",
        		        List.of("continue", "return", "break", "yield"), 2, "ADJV"),

        		new Question("Which can be used in switch case (Java 8)?",
        		        List.of("float", "double", "long", "char"), 3, "ADJV"),

        		new Question("Which keyword is used for alternative condition after if?",
        		        List.of("else", "elif", "when", "case"), 0, "ADJV"),

        		new Question("Which executes when no case matches?",
        		        List.of("none", "else", "default", "end"), 2, "ADJV"),

        		new Question("Which operator joins boolean expressions?",
        		        List.of("+", "&&", "==", ">"), 1, "ADJV"),

        		new Question("Which statement tests conditions sequentially?",
        		        List.of("switch", "if-else-if", "for", "while"), 1, "ADJV"),

        		new Question("Which is valid multi-case label (Java 14)?",
        		        List.of("case 1,2 ->", "case 1|2 :", "case(1,2)", "case 1 and 2"), 0, "ADJV"),

        		new Question("Which keyword jumps to next loop iteration?",
        		        List.of("skip", "next", "continue", "pass"), 2, "ADJV"),

        		new Question("Which can be used in condition?",
        		        List.of("assignment", "method call returning boolean", "class", "package"), 1, "ADJV"),

        		new Question("Which operator short-circuits?",
        		        List.of("&", "|", "&&", "^"), 2, "ADJV"),

        		new Question("Which operator does NOT short-circuit?",
        		        List.of("&&", "||", "&", "!="), 2, "ADJV"),

        		new Question("Which is invalid in switch case?",
        		        List.of("final int", "constant", "literal", "variable"), 3, "ADJV"),

        		new Question("Which checks range in switch (Java 14)?",
        		        List.of("if", "pattern matching", "for", "while"), 1, "ADJV"),

        		new Question("Which executes when condition false and no else?",
        		        List.of("default", "nothing", "error", "case"), 1, "ADJV"),

        		new Question("Which can replace long equality if chains?",
        		        List.of("switch", "loop", "array", "map"), 0, "ADJV"),

        		new Question("Which operator checks logical NOT?",
        		        List.of("~", "!", "^", "not"), 1, "ADJV"),

        		new Question("Which is NOT part of if statement?",
        		        List.of("condition", "block", "case", "else"), 2, "ADJV"),

        		new Question("Which part groups statements in if?",
        		        List.of("()", "{}", "[]", "<>"), 1, "ADJV"),

        		new Question("Which statement selects one path?",
        		        List.of("loop", "if-else", "array", "method"), 1, "ADJV"),

        		new Question("Which switch style returns value directly?",
        		        List.of("statement switch", "expression switch", "old switch", "classic switch"), 1, "ADJV"),

        		new Question("Which keyword ends a case early?",
        		        List.of("stop", "end", "break", "close"), 2, "ADJV"),

        		new Question("Which supports multiple case labels together?",
        		        List.of("if", "switch", "while", "for"), 1, "ADJV"),

        		new Question("Which is true about if-else?",
        		        List.of("only one branch runs", "all run", "none run", "random"), 0, "ADJV"),

        		new Question("Which is valid nested condition?",
        		        List.of("if a>0 if b>0", "if(a>0){if(b>0){}}", "if a>0 then if b>0", "if(a>0,b>0)"), 1, "ADJV"),

        		new Question("Which operator checks both sides evaluated always?",
        		        List.of("&&", "||", "&", "!="), 2, "ADJV"),

        		new Question("Which keyword is used in enhanced switch arrow syntax?",
        		        List.of(":", "->", "::", "=>"), 1, "ADJV"),

        		new Question("Which block runs when case matches in arrow switch?",
        		        List.of("next line", "right side of ->", "default only", "whole switch"), 1, "ADJV"),

        		new Question("Which replaces break in arrow switch?",
        		        List.of("return", "yield", "continue", "stop"), 1, "ADJV"),

        		new Question("Which can be tested in if?",
        		        List.of("boolean expression", "class", "package", "method"), 0, "ADJV"),

        		new Question("Which statement is selection control?",
        		        List.of("for", "if-else", "while", "do-while"), 1, "ADJV"),
        		
        		new Question("Which keyword is used to execute alternative code when condition is false?",
        		        List.of("elif", "else", "default", "otherwise"), 1, "ADJV"),

        		new Question("Which symbol groups condition in if statement?",
        		        List.of("{}", "[]", "()", "<>"), 2, "ADJV"),

        		new Question("Which keyword is used to define multiple branches after if?",
        		        List.of("elseif", "elif", "else if", "case"), 2, "ADJV"),

        		new Question("Which Java type cannot be used in switch?",
        		        List.of("byte", "short", "long", "char"), 2, "ADJV"),

        		new Question("Which statement executes when condition is true?",
        		        List.of("else block", "default block", "if block", "case block"), 2, "ADJV"),

        		new Question("Which block executes when no case matches?",
        		        List.of("else", "none", "default", "error"), 2, "ADJV"),

        		new Question("Which keyword prevents execution of next case?",
        		        List.of("continue", "stop", "break", "exit"), 2, "ADJV"),

        		new Question("Which operator is used to combine boolean expressions?",
        		        List.of("+", "&&", "==", "*"), 1, "ADJV"),

        		new Question("Which operator short-circuits evaluation?",
        		        List.of("&", "|", "&&", "^"), 2, "ADJV"),

        		new Question("Which operator always evaluates both sides?",
        		        List.of("&&", "||", "&", "!"), 2, "ADJV"),

        		new Question("Which part is optional in if-else?",
        		        List.of("if", "condition", "else", "parentheses"), 2, "ADJV"),

        		new Question("Which statement checks values against constants?",
        		        List.of("if", "switch", "for", "while"), 1, "ADJV"),

        		new Question("Which keyword returns from method immediately?",
        		        List.of("break", "stop", "return", "exit"), 2, "ADJV"),

        		new Question("Which keyword begins a decision structure?",
        		        List.of("choose", "if", "case", "when"), 1, "ADJV"),

        		new Question("Which is invalid switch case label?",
        		        List.of("final int", "literal", "constant expression", "variable"), 3, "ADJV")





        	));
        
        courseQuestions.put("PYDS", List.of(
        		new Question("Which symbol is used to assign a value in Python?",
        		        List.of("=", "==", ":=", "=>"), 0, "PYDS"),

        		new Question("Which data type stores whole numbers?",
        		        List.of("float", "int", "str", "bool"), 1, "PYDS"),

        		new Question("Which data type stores decimal values?",
        		        List.of("int", "float", "str", "bool"), 1, "PYDS"),

        		new Question("Which function returns the type of a variable?",
        		        List.of("typeof()", "type()", "dtype()", "check()"), 1, "PYDS"),

        		new Question("Which data type is immutable?",
        		        List.of("list", "dict", "tuple", "set"), 2, "PYDS"),

        		new Question("Which keyword deletes a variable?",
        		        List.of("remove", "del", "delete", "clear"), 1, "PYDS"),

        		new Question("Which data type stores True or False?",
        		        List.of("int", "bool", "str", "float"), 1, "PYDS"),

        		new Question("Which operator checks equality?",
        		        List.of("=", "==", "===", "<>"), 1, "PYDS"),

        		new Question("Which operator checks identity?",
        		        List.of("is", "==", "equals", "same"), 0, "PYDS"),

        		new Question("Which operator checks membership?",
        		        List.of("in", "is", "==", "has"), 0, "PYDS"),

        		new Question("Which operator performs exponentiation?",
        		        List.of("^", "**", "//", "exp"), 1, "PYDS"),

        		new Question("Which operator performs floor division?",
        		        List.of("/", "%", "//", "**"), 2, "PYDS"),

        		new Question("Which operator returns remainder?",
        		        List.of("%", "/", "//", "**"), 0, "PYDS"),

        		new Question("Which operator performs logical AND?",
        		        List.of("and", "&", "&&", "both"), 0, "PYDS"),

        		new Question("Which operator performs logical OR?",
        		        List.of("or", "|", "||", "either"), 0, "PYDS"),

        		new Question("Which operator negates condition?",
        		        List.of("!", "not", "~", "^"), 1, "PYDS"),

        		new Question("Which data type stores text?",
        		        List.of("int", "float", "str", "bool"), 2, "PYDS"),

        		new Question("Which function converts value to integer?",
        		        List.of("int()", "float()", "str()", "bool()"), 0, "PYDS"),

        		new Question("Which function converts value to float?",
        		        List.of("int()", "float()", "double()", "real()"), 1, "PYDS"),

        		new Question("Which function converts value to string?",
        		        List.of("string()", "text()", "str()", "char()"), 2, "PYDS"),

        		new Question("Which value represents no value?",
        		        List.of("0", "False", "None", "Empty"), 2, "PYDS"),

        		new Question("Which function returns absolute value?",
        		        List.of("abs()", "absolute()", "val()", "fix()"), 0, "PYDS"),

        		new Question("Which function returns maximum value?",
        		        List.of("big()", "largest()", "max()", "high()"), 2, "PYDS"),

        		new Question("Which function returns minimum value?",
        		        List.of("low()", "min()", "least()", "small()"), 1, "PYDS"),

        		new Question("Which operator compares greater than?",
        		        List.of("<", ">", "<=", ">="), 1, "PYDS"),

        		new Question("Which operator compares less than or equal?",
        		        List.of("<=", ">=", "==", "!="), 0, "PYDS"),

        		new Question("Which operator checks not equal?",
        		        List.of("!=", "==", "=", "<"), 0, "PYDS"),

        		new Question("Which operator assigns and adds?",
        		        List.of("+=", "=+", "add=", "plus="), 0, "PYDS"),

        		new Question("Which operator assigns and subtracts?",
        		        List.of("-=", "=-", "sub=", "minus="), 0, "PYDS"),

        		new Question("Which operator assigns and multiplies?",
        		        List.of("*=", "x=", "times=", "mul="), 0, "PYDS"),

        		new Question("Which operator assigns and divides?",
        		        List.of("/=", "div=", "=/", "assign/"), 0, "PYDS"),

        		new Question("Which data type allows duplicate values?",
        		        List.of("set", "dict", "list", "None"), 2, "PYDS"),

        		new Question("Which data type stores key-value pairs?",
        		        List.of("tuple", "dict", "set", "list"), 1, "PYDS"),

        		new Question("Which data type is ordered and mutable?",
        		        List.of("tuple", "list", "set", "dict"), 1, "PYDS"),

        		new Question("Which data type is unordered?",
        		        List.of("list", "tuple", "set", "str"), 2, "PYDS"),

        		new Question("Which function returns length of variable?",
        		        List.of("length()", "len()", "size()", "count()"), 1, "PYDS"),

        		new Question("Which variable name is valid?",
        		        List.of("1var", "my-var", "my_var", "my var"), 2, "PYDS"),

        		new Question("Which symbol is not allowed in variable name?",
        		        List.of("_", "letters", "numbers", "-"), 3, "PYDS"),

        		new Question("Which operator performs bitwise AND?",
        		        List.of("&", "|", "^", "~"), 0, "PYDS"),

        		new Question("Which operator performs bitwise OR?",
        		        List.of("|", "&", "^", "||"), 0, "PYDS"),

        		new Question("Which operator performs XOR?",
        		        List.of("^", "|", "&", "~"), 0, "PYDS"),

        		new Question("Which operator performs bitwise NOT?",
        		        List.of("!", "~", "^", "&"), 1, "PYDS"),

        		new Question("Which operator shifts bits left?",
        		        List.of("<<", ">>", "<", ">"), 0, "PYDS"),

        		new Question("Which operator shifts bits right?",
        		        List.of(">>", "<<", ">", "<"), 0, "PYDS"),

        		new Question("Which data type supports slicing?",
        		        List.of("int", "float", "str", "bool"), 2, "PYDS"),

        		new Question("Which type can store mixed values?",
        		        List.of("int", "float", "list", "bool"), 2, "PYDS"),

        		new Question("Which value evaluates to False?",
        		        List.of("1", "True", "0", "10"), 2, "PYDS"),

        		new Question("Which value evaluates to True?",
        		        List.of("0", "None", "''", "5"), 3, "PYDS"),

        		new Question("Which operator checks same object reference?",
        		        List.of("is", "==", "!=", "in"), 0, "PYDS"),

        		new Question("Which function converts to boolean?",
        		        List.of("bool()", "boolean()", "logic()", "convert()"), 0, "PYDS"),

        		new Question("Which data type is hashable?",
        		        List.of("list", "dict", "set", "tuple"), 3, "PYDS"),

        		new Question("Which type stores binary data?",
        		        List.of("bin", "bytes", "byte", "binary"), 1, "PYDS"),

        		new Question("Which built-in function returns memory id?",
        		        List.of("loc()", "id()", "mem()", "address()"), 1, "PYDS"),

        		new Question("Which type is returned by input()?",
        		        List.of("int", "float", "str", "bool"), 2, "PYDS"),

        		new Question("Which operator is right associative?",
        		        List.of("**", "+", "*", "-"), 0, "PYDS"),

        		new Question("Which operator has highest precedence?",
        		        List.of("+", "*", "=", "and"), 1, "PYDS"),

        		new Question("Which data type supports indexing?",
        		        List.of("int", "float", "str", "bool"), 2, "PYDS"),

        		new Question("Which operator concatenates strings?",
        		        List.of("+", "&", "*", "%"), 0, "PYDS"),

        		new Question("Which operator repeats string?",
        		        List.of("+", "&", "*", "%"), 2, "PYDS"),

        		new Question("Which function converts number to binary?",
        		        List.of("binary()", "bin()", "toBin()", "convert()"), 1, "PYDS"),

        		new Question("Which function converts number to hex?",
        		        List.of("hex()", "base16()", "toHex()", "convertHex()"), 0, "PYDS"),

        		new Question("Which data type uses []?",
        		        List.of("tuple", "set", "list", "dict"), 2, "PYDS"),

        		new Question("Which data type uses {}?",
        		        List.of("tuple", "set", "dict", "list"), 2, "PYDS"),

        		new Question("Which data type uses ()?",
        		        List.of("tuple", "list", "dict", "set"), 0, "PYDS"),

        		new Question("Which operator checks greater or equal?",
        		        List.of(">=", "<=", "==", "!="), 0, "PYDS"),

        		new Question("Which operator checks less than?",
        		        List.of("<", ">", "<=", ">="), 0, "PYDS"),

        		new Question("Which function rounds number?",
        		        List.of("round()", "floor()", "ceil()", "approx()"), 0, "PYDS"),

        		new Question("Which type is returned by comparison?",
        		        List.of("int", "bool", "str", "float"), 1, "PYDS"),

        		new Question("Which operator is assignment?",
        		        List.of("=", "==", "+=", "assign"), 0, "PYDS"),

        		new Question("Which data type is mutable?",
        		        List.of("tuple", "str", "list", "int"), 2, "PYDS"),

        		new Question("Which type is immutable?",
        		        List.of("list", "dict", "tuple", "set"), 2, "PYDS"),

        		new Question("Which operator is unary?",
        		        List.of("++", "+", "-", "*"), 1, "PYDS"),

        		new Question("Which value is empty list?",
        		        List.of("()", "[]", "{}", "None"), 1, "PYDS"),

        		new Question("Which value is empty tuple?",
        		        List.of("()", "[]", "{}", "None"), 0, "PYDS"),

        		new Question("Which value is empty dict?",
        		        List.of("()", "[]", "{}", "None"), 2, "PYDS"),

        		new Question("Which data type supports unpacking?",
        		        List.of("int", "tuple", "bool", "float"), 1, "PYDS"),

        		new Question("Which function checks instance?",
        		        List.of("type()", "isinstance()", "check()", "typeof()"), 1, "PYDS"),

        		new Question("Which operator checks not in?",
        		        List.of("!in", "not in", "in not", "none"), 1, "PYDS"),

        		new Question("Which type is iterable but not indexable?",
        		        List.of("list", "tuple", "set", "str"), 2, "PYDS"),
        		
        		new Question("Which operator checks if a value lies between two numbers?",
        		        List.of("between", "and", "in range", "a < x < b"), 3, "PYDS"),

        		new Question("Which data type is used to store real and imaginary parts?",
        		        List.of("float", "complex", "int", "double"), 1, "PYDS"),

        		new Question("Which function converts an integer to a character?",
        		        List.of("chr()", "char()", "ascii()", "ord()"), 0, "PYDS"),

        		new Question("Which function converts a character to its Unicode code?",
        		        List.of("chr()", "char()", "ascii()", "ord()"), 3, "PYDS"),

        		new Question("Which operator checks if two variables refer to different objects?",
        		        List.of("!=", "is not", "not is", "<>"), 1, "PYDS"),

        		new Question("Which data type is returned by divmod()?",
        		        List.of("list", "tuple", "set", "dict"), 1, "PYDS"),

        		new Question("Which value does bool('0') return?",
        		        List.of("True", "False", "None", "Error"), 0, "PYDS"),

        		new Question("Which operator performs power assignment?",
        		        List.of("**=", "^=", "pow=", "*="), 0, "PYDS"),

        		new Question("Which data type is best for storing unique values?",
        		        List.of("list", "tuple", "set", "dict"), 2, "PYDS"),

        		new Question("Which function returns quotient and remainder together?",
        		        List.of("divide()", "mod()", "divmod()", "quotient()"), 2, "PYDS"),

        		new Question("Which operator performs floor division assignment?",
        		        List.of("//=", "/=", "%=", "**="), 0, "PYDS"),

        		new Question("Which value does bool([]) return?",
        		        List.of("True", "False", "None", "Error"), 1, "PYDS"),

        		new Question("Which data type supports bitwise operations directly?",
        		        List.of("float", "str", "int", "list"), 2, "PYDS"),

        		new Question("Which built-in type represents mutable binary data?",
        		        List.of("bytes", "bytearray", "binary", "bin"), 1, "PYDS"),

        		new Question("Which function returns largest Unicode value supported?",
        		        List.of("max()", "ord()", "sys.maxunicode", "unicode()"), 2, "PYDS"),

        		new Question("Which operator performs modulo assignment?",
        		        List.of("%=", "mod=", "=/", "//="), 0, "PYDS"),

        		new Question("Which data type is returned by hash()?",
        		        List.of("str", "float", "int", "bool"), 2, "PYDS"),

        		new Question("Which operator compares object content?",
        		        List.of("is", "==", "equals", "same"), 1, "PYDS"),

        		new Question("Which operator is evaluated last in expression?",
        		        List.of("*", "+", "=", "and"), 2, "PYDS"),

        		new Question("Which value does bool({}) return?",
        		        List.of("True", "False", "None", "Error"), 1, "PYDS"),

        		new Question("Which data type is returned by isinstance()?",
        		        List.of("int", "bool", "str", "type"), 1, "PYDS")





 	));

        
        		
        				

        courseQuestions.put("Web-Development", List.of(
        		new Question("What does HTML stand for?",
        			    List.of("HyperText Markup Language", "HighTech Modern Language", "Hyper Transfer Markup Language", "Home Tool Markup Language"), 1, "Web-Development"),

        			new Question("Which tag is used to create a hyperlink in HTML?",
        			    List.of("<a>", "<link>", "<href>", "<hyper>"), 1, "Web-Development"),

        			new Question("What does CSS stand for?",
        			    List.of("Cascading Style Sheets", "Computer Style Sheets", "Creative Style System", "Colorful Style Sheets"), 1, "Web-Development"),

        			new Question("Which property is used to change text color in CSS?",
        			    List.of("color", "text-color", "font-color", "text-style"), 1, "Web-Development"),

        			new Question("How do you write 'Hello World' in an alert box?",
        			    List.of("alert('Hello World');", "msg('Hello World');", "alertBox('Hello World');", "message('Hello World');"), 1, "Web-Development"),

        			new Question("Which HTML tag is used for the largest heading?",
        			    List.of("<h1>", "<head>", "<h6>", "<heading>"), 1, "Web-Development"),

        			new Question("How do you select an element with id 'demo' in CSS?",
        			    List.of("#demo", ".demo", "demo", "*demo"), 1, "Web-Development"),

        			new Question("Which JavaScript keyword is used to declare a variable?",
        			    List.of("var, let, const", "variable", "string", "int"), 1, "Web-Development"),

        			new Question("What is the correct HTML element for inserting a line break?",
        			    List.of("<br>", "<break>", "<lb>", "<newline>"), 1, "Web-Development"),

        			new Question("Which property is used to change the font in CSS?",
        			    List.of("font-family", "font-style", "text-font", "font-type"), 1, "Web-Development"),

        			new Question("How do you create a function in JavaScript?",
        			    List.of("function myFunction()", "function:myFunction()", "function = myFunction()", "create myFunction()"), 1, "Web-Development"),

        			new Question("Which HTML attribute is used to define inline styles?",
        			    List.of("style", "styles", "class", "font"), 1, "Web-Development"),

        			new Question("How do you make text bold in HTML?",
        			    List.of("<b>", "<bold>", "<strong>", "Both 1 and 3"), 3, "Web-Development"),

        			new Question("Which CSS property controls text size?",
        			    List.of("font-size", "text-size", "font-style", "text-font"), 1, "Web-Development"),

        			new Question("How do you write an IF statement in JavaScript?",
        			    List.of("if (condition)", "if condition", "if: condition", "if = condition"), 1, "Web-Development"),

        			new Question("Which HTML element is used to specify a footer?",
        			    List.of("<footer>", "<bottom>", "<foot>", "<end>"), 1, "Web-Development"),

        			new Question("How do you add a background color in CSS?",
        			    List.of("background-color", "bgcolor", "color-background", "background"), 1, "Web-Development"),

        			new Question("Which operator is used to assign a value in JavaScript?",
        			    List.of("=", "==", "===", "->"), 1, "Web-Development"),

        			new Question("What is the correct HTML for creating a checkbox?",
        			    List.of("<input type='checkbox'>", "<checkbox>", "<input type='check'>", "<check>"), 1, "Web-Development"),

        			new Question("How do you select elements with class 'menu' in CSS?",
        			    List.of(".menu", "#menu", "menu", "*menu"), 1, "Web-Development"),

        			new Question("How to create an array in JavaScript?",
        			    List.of("var colors = ['red', 'green', 'blue'];", "var colors = ('red', 'green', 'blue');", "var colors = 'red', 'green', 'blue';", "array colors = ['red', 'green', 'blue'];"), 1, "Web-Development"),

        			new Question("Which HTML element defines the title of the document?",
        			    List.of("<title>", "<head>", "<meta>", "<header>"), 1, "Web-Development"),

        			new Question("How do you make a list that lists items with numbers?",
        			    List.of("<ol>", "<ul>", "<list>", "<dl>"), 1, "Web-Development"),

        			new Question("Which CSS property is used to change the left margin?",
        			    List.of("margin-left", "padding-left", "left-margin", "indent"), 1, "Web-Development"),

        			new Question("How do you round 7.25 to the nearest integer?",
        			    List.of("Math.round(7.25)", "round(7.25)", "Math.rnd(7.25)", "rnd(7.25)"), 1, "Web-Development"),

        			new Question("Which HTML element is used for navigation links?",
        			    List.of("<nav>", "<navigation>", "<navigate>", "<links>"), 1, "Web-Development"),

        			new Question("How do you apply CSS to multiple elements?",
        			    List.of("Separate selectors with commas", "Separate selectors with semicolons", "Use multiple style tags", "Use @import"), 1, "Web-Development"),

        			new Question("What will this return: Boolean(10 > 9)?",
        			    List.of("true", "false", "NaN", "undefined"), 1, "Web-Development"),

        			new Question("Which HTML element is used for important text?",
        			    List.of("<strong>", "<important>", "<b>", "<i>"), 1, "Web-Development"),

        			new Question("How do you make each word in a text start with capital letter?",
        			    List.of("text-transform: capitalize;", "text-transform: uppercase;", "text-style: capitalize;", "font-capital: true;"), 1, "Web-Development"),

        			new Question("What is the correct way to write a JavaScript array?",
        			    List.of("var colors = ['red', 'green', 'blue'];", "var colors = (1:'red', 2:'green', 3:'blue');", "var colors = 'red', 'green', 'blue';", "var colors = [/red/, /green/, /blue/];"), 1, "Web-Development"),

        			new Question("Which HTML attribute specifies an alternate text for an image?",
        			    List.of("alt", "title", "src", "href"), 1, "Web-Development"),

        			new Question("How do you select all p elements inside a div element?",
        			    List.of("div p", "div.p", "div + p", "div > p"), 1, "Web-Development"),

        			new Question("How do you declare a JavaScript variable?",
        			    List.of("var carName;", "variable carName;", "v carName;", "string carName;"), 1, "Web-Development"),

        		
        			new Question("What is the correct HTML for making a drop-down list?",
        			    List.of("<select>", "<list>", "<dropdown>", "<input type='dropdown'>"), 1, "Web-Development"),

        			new Question("How do you make a text input field in HTML?",
        			    List.of("<input type='text'>", "<input type='textfield'>", "<textinput>", "<textfield>"), 1, "Web-Development"),

        			new Question("Which CSS property is used to change the text color of an element?",
        			    List.of("color", "text-color", "fgcolor", "font-color"), 1, "Web-Development"),

        			new Question("How to write an IF statement for executing code if 'i' is NOT equal to 5?",
        			    List.of("if (i != 5)", "if (i <> 5)", "if i =! 5 then", "if (i not 5)"), 1, "Web-Development"),

        			new Question("How do you insert a comment in HTML?",
        			    List.of("<!-- comment -->", "// comment", "/* comment */", "' comment"), 1, "Web-Development"),

        			new Question("How do you insert a comment in CSS?",
        			    List.of("/* comment */", "// comment", "<!-- comment -->", "' comment"), 1, "Web-Development"),

        			new Question("How do you insert a comment in JavaScript?",
        			    List.of("// comment", "<!-- comment -->", "' comment", "* comment"), 1, "Web-Development"),

        			new Question("Which HTML element is used for video content?",
        			    List.of("<video>", "<media>", "<movie>", "<vid>"), 1, "Web-Development"),

        			new Question("Which CSS property controls the space between elements?",
        			    List.of("margin", "padding", "spacing", "border"), 1, "Web-Development"),

        			new Question("What is the correct JavaScript syntax to change HTML content?",
        			    List.of("document.getElementById('demo').innerHTML = 'Hello';", "document.getElement('demo').innerHTML = 'Hello';", "document.getElementById('demo') = 'Hello';", "#demo.innerHTML = 'Hello';"), 1, "Web-Development"),

        			new Question("Which HTML element is used for table row?",
        			    List.of("<tr>", "<td>", "<th>", "<table-row>"), 1, "Web-Development"),

        			new Question("How do you make a list without bullets?",
        			    List.of("list-style-type: none;", "list-style: no-bullet;", "list-bullet: none;", "bullet-style: none;"), 1, "Web-Development"),

        			new Question("How do you create a JavaScript object?",
        			    List.of("var person = {firstName:'John', lastName:'Doe'};", "var person = (firstName:'John', lastName:'Doe');", "var person = <firstName:'John', lastName:'Doe'>;", "object person = {firstName:'John', lastName:'Doe'};"), 1, "Web-Development"),

        			new Question("Which HTML element defines emphasized text?",
        			    List.of("<em>", "<i>", "<italic>", "<emphasis>"), 1, "Web-Development"),

        			new Question("How do you display a border like: top=10px, bottom=15px, left=5px, right=20px?",
        			    List.of("border-width: 10px 20px 15px 5px;", "border: 10px 20px 15px 5px;", "border-size: 10px 20px 15px 5px;", "border-width: top=10px right=20px bottom=15px left=5px;"), 1, "Web-Development"),

        			new Question("What is the correct way to write a JavaScript for loop?",
        			    List.of("for (i = 0; i <= 5; i++)", "for i = 1 to 5", "for (i <= 5; i++)", "for (i = 0; i <= 5)"), 1, "Web-Development"),

        			new Question("Which HTML element is used for audio content?",
        			    List.of("<audio>", "<sound>", "<mp3>", "<music>"), 1, "Web-Development"),

        			new Question("How do you make a font italic in CSS?",
        			    List.of("font-style: italic;", "font: italic;", "text-style: italic;", "style: italic;"), 1, "Web-Development"),

        			new Question("How do you find the number with the highest value?",
        			    List.of("Math.max(x, y)", "Math.highest(x, y)", "top(x, y)", "max(x, y)"), 1, "Web-Development"),

        			new Question("What is the correct HTML for creating a text area?",
        			    List.of("<textarea>", "<input type='textarea'>", "<textbox>", "<input type='textbox'>"), 1, "Web-Development"),

        			new Question("How do you group selectors in CSS?",
        			    List.of("Separate each selector with a comma", "Separate each selector with a plus sign", "Separate each selector with a space", "Put them in brackets"), 1, "Web-Development"),

        			new Question("Which event occurs when user clicks on an HTML element?",
        			    List.of("onclick", "onmouseclick", "onchange", "onmouseover"), 1, "Web-Development"),

        			new Question("How do you select an element with tag name 'p' in CSS?",
        			    List.of("p", ".p", "#p", "*p"), 1, "Web-Development"),

        			new Question("How do you create a function in JavaScript?",
        			    List.of("function myFunction()", "function = myFunction()", "function:myFunction()", "create function myFunction()"), 1, "Web-Development"),

        			new Question("Which HTML element is used for form?",
        			    List.of("<form>", "<input-form>", "<fieldset>", "<submit>"), 1, "Web-Development"),

        			new Question("How do you add a black border around all div elements?",
        			    List.of("div { border: 1px solid black; }", "div { border-style: black; }", "div { border-color: black; }", "div { border-width: 1px; }"), 1, "Web-Development"),

        			new Question("What will this code return: 'Hello'.length?",
        			    List.of("5", "6", "Hello", "undefined"), 1, "Web-Development"),

        			new Question("Which HTML element is used for important text?",
        			    List.of("<strong>", "<b>", "<important>", "<i>"), 1, "Web-Development"),

        			new Question("How do you make a text bold in CSS?",
        			    List.of("font-weight: bold;", "text-style: bold;", "font: bold;", "style: bold;"), 1, "Web-Development"),

        			new Question("How do you check if a variable is an array?",
        			    List.of("Array.isArray(variable)", "variable.isArray()", "typeof variable === 'array'", "variable instanceof Array"), 1, "Web-Development"),

        			new Question("Which HTML element defines the main content?",
        			    List.of("<main>", "<content>", "<section>", "<body>"), 1, "Web-Development"),

        			new Question("How do you make a div element with 50% width and centered?",
        			    List.of("div { width: 50%; margin: 0 auto; }", "div { width: 50%; align: center; }", "div { width: 50%; position: center; }", "div { width: 50%; text-align: center; }"), 1, "Web-Development"),

        			new Question("What is the result of: '5' + 2?",
        			    List.of("'52'", "7", "Error", "NaN"), 1, "Web-Development"),

        			new Question("Which HTML element is used for sidebar content?",
        			    List.of("<aside>", "<sidebar>", "<nav>", "<div class='sidebar'>"), 1, "Web-Development"),

        			new Question("How do you make a responsive image?",
        			    List.of("img { max-width: 100%; height: auto; }", "img { width: 100%; }", "img { responsive: true; }", "img { size: auto; }"), 1, "Web-Development"),

        			new Question("How do you create a new date object in JavaScript?",
        			    List.of("var d = new Date();", "var d = Date();", "var d = new Date;", "var d = currentDate();"), 1, "Web-Development"),

        			new Question("Which HTML element is used for figure caption?",
        			    List.of("<figcaption>", "<caption>", "<figure-text>", "<img-caption>"), 1, "Web-Development"),

        			new Question("How do you create a flex container?",
        			    List.of("display: flex;", "display: flexbox;", "flex: true;", "container-type: flex;"), 1, "Web-Development"),

        			new Question("How do you convert a string to uppercase?",
        			    List.of("text.toUpperCase()", "text.upperCase()", "text.toUpper()", "upperCase(text)"), 1, "Web-Development"),

        			new Question("Which HTML element is used for progress bar?",
        			    List.of("<progress>", "<meter>", "<bar>", "<load>"), 1, "Web-Development"),

        			new Question("How do you create a grid layout?",
        			    List.of("display: grid;", "display: grid-layout;", "layout: grid;", "grid: true;"), 1, "Web-Development"),

        			new Question("How do you remove the last element from an array?",
        			    List.of("array.pop()", "array.removeLast()", "array.delete()", "array.slice(-1)"), 1, "Web-Development"),

        			new Question("Which HTML element is used for details widget?",
        			    List.of("<details>", "<widget>", "<accordion>", "<expand>"), 1, "Web-Development"),

        			new Question("How do you create a CSS animation?",
        			    List.of("@keyframes", "@animation", "@move", "@animate"), 1, "Web-Development"),

        			new Question("How do you check if a number is integer?",
        			    List.of("Number.isInteger(num)", "num.isInteger()", "typeof num === 'integer'", "isInteger(num)"), 1, "Web-Development"),

        			new Question("Which HTML element is used for marking text?",
        			    List.of("<mark>", "<highlight>", "<em>", "<strong>"), 1, "Web-Development"),

        			new Question("How do you create a transition in CSS?",
        			    List.of("transition: property duration;", "animate: property duration;", "change: property duration;", "transform: property duration;"), 1, "Web-Development"),

        			new Question("How do you get the current URL?",
        			    List.of("window.location.href", "document.URL", "window.URL", "Both 1 and 2"), 3, "Web-Development"),

        			new Question("Which HTML element is used for time?",
        			    List.of("<time>", "<datetime>", "<clock>", "<timestamp>"), 1, "Web-Development"),

        			new Question("How do you create a box shadow?",
        			    List.of("box-shadow: 2px 2px 5px gray;", "shadow: 2px 2px 5px gray;", "box-effect: shadow;", "element-shadow: 2px 2px 5px gray;"), 1, "Web-Development"),

        			new Question("How do you redirect to another page?",
        			    List.of("window.location.href = 'new.html';", "navigateTo('new.html');", "window.redirect('new.html');", "location.change('new.html');"), 1, "Web-Development"),

        			new Question("Which HTML element is used for dialog box?",
        			    List.of("<dialog>", "<modal>", "<popup>", "<alert>"), 1, "Web-Development"),

        			new Question("How do you create a gradient background?",
        			    List.of("background: linear-gradient(red, blue);", "gradient: linear(red, blue);", "background-color: gradient(red, blue);", "bg-gradient: linear(red, blue);"), 1, "Web-Development"),

        			new Question("How do you get an element by class name?",
        			    List.of("document.getElementsByClassName('class');", "document.getElementByClass('class');", "document.querySelector('.class');", "Both 1 and 3"), 3, "Web-Development"),

        			new Question("Which HTML element is used for template content?",
        			    List.of("<template>", "<placeholder>", "<content>", "<pattern>"), 1, "Web-Development"),

        			new Question("How do you make an element sticky?",
        			    List.of("position: sticky;", "position: fixed;", "sticky: true;", "float: sticky;"), 1, "Web-Development"),

        			new Question("How do you convert JSON string to object?",
        			    List.of("JSON.parse(string)", "JSON.stringify(object)", "string.toJSON()", "object.fromJSON(string)"), 1, "Web-Development"),

        			new Question("Which HTML element is used for canvas drawing?",
        			    List.of("<canvas>", "<draw>", "<graphics>", "<paint>"), 1, "Web-Development"),

        			new Question("How do you create a media query?",
        			    List.of("@media (max-width: 600px) {}", "@media screen and (max-width: 600px) {}", "@media max-width 600px {}", "Both 1 and 2"), 3, "Web-Development"),

        			new Question("How do you add an element to the beginning of an array?",
        			    List.of("array.unshift(element)", "array.push(element)", "array.addFirst(element)", "array[0] = element"), 1, "Web-Development"),

        			new Question("Which HTML element is used for SVG graphics?",
        			    List.of("<svg>", "<vector>", "<graphic>", "<img type='svg'>"), 1, "Web-Development"),

        			new Question("How do you center text vertically?",
        			    List.of("Use flexbox with align-items: center;", "vertical-align: middle;", "text-vertical: center;", "align-vertical: center;"), 1, "Web-Development"),

        			new Question("How do you check if a property exists in object?",
        			    List.of("'property' in object", "object.hasProperty('property')", "object.property !== undefined", "Both 1 and 3"), 4, "Web-Development"),

        			new Question("Which HTML element is used for data list?",
        			    List.of("<datalist>", "<list>", "<options>", "<select-list>"), 1, "Web-Development"),

        			new Question("How do you create a CSS variable?",
        			    List.of(":root { --main-color: red; }", ":root { $main-color: red; }", "var --main-color: red;", "css-variable --main-color: red;"), 1, "Web-Development"),

        			new Question("How do you remove duplicates from array?",
        			    List.of("[...new Set(array)]", "array.unique()", "array.removeDuplicates()", "array.filter((item, index) => array.indexOf(item) === index)"), 1, "Web-Development")
            ));

        
      
    	courseQuestions.put("Java-core", List.of(
    			new Question("What is polymorphism in Java?",
    			        List.of("Performing one task in one way", "Performing one task in different ways", "Performing many tasks at once", "None"), 1, "Java-core"),

    			new Question("Which type of polymorphism is achieved using method overloading?",
    			        List.of("Runtime", "Compile-time", "Dynamic", "Late binding"), 1, "Java-core"),

    			new Question("Which type of polymorphism is achieved using method overriding?",
    			        List.of("Compile-time", "Runtime", "Static", "Early binding"), 1, "Java-core"),

    			new Question("Method overloading depends on:",
    			        List.of("Return type", "Method name only", "Parameter list", "Access modifier"), 2, "Java-core"),

    			new Question("Method overriding depends on:",
    			        List.of("Same method name and parameters", "Different return type", "Different access modifier", "Different class name"), 0, "Java-core"),

    			new Question("Which keyword is used to call the parent class method?",
    			        List.of("this", "base", "super", "parent"), 2, "Java-core"),

    			new Question("Which binding is used in method overloading?",
    			        List.of("Late binding", "Dynamic binding", "Static binding", "Runtime binding"), 2, "Java-core"),

    			new Question("Which binding is used in method overriding?",
    			        List.of("Static binding", "Early binding", "Dynamic binding", "Compile-time binding"), 2, "Java-core"),

    			new Question("Which of the following supports runtime polymorphism?",
    			        List.of("Final methods", "Static methods", "Method overriding", "Constructor"), 2, "Java-core"),

    			new Question("Which method cannot be overridden?",
    			        List.of("public method", "final method", "protected method", "default method"), 1, "Java-core"),

    			new Question("Polymorphism is also known as:",
    			        List.of("Overloading", "Overriding", "Operator binding", "Dynamic behavior"), 3, "Java-core"),

    			new Question("Which keyword prevents method overriding?",
    			        List.of("final", "super", "static", "private"), 0, "Java-core"),

    			new Question("Which methods cannot participate in runtime polymorphism?",
    			        List.of("Overridden methods", "Non-static methods", "Static methods", "Abstract methods"), 2, "Java-core"),

    			new Question("Can constructor be overloaded?",
    			        List.of("Yes", "No", "Only default constructor", "Only parameterized constructor"), 0, "Java-core"),

    			new Question("Can constructor be overridden?",
    			        List.of("Yes", "No", "Sometimes", "Only static constructors"), 1, "Java-core"),

    			new Question("Which of the following supports compile-time polymorphism?",
    			        List.of("Method overloading", "Method overriding", "Interfaces", "Abstract class"), 0, "Java-core"),

    			new Question("Which concept allows multiple methods with the same name but different parameters?",
    			        List.of("Inheritance", "Encapsulation", "Overloading", "Abstraction"), 2, "Java-core"),

    			new Question("Which concept allows child class to redefine parent class method?",
    			        List.of("Abstraction", "Overriding", "Encapsulation", "Overloading"), 1, "Java-core"),

    			new Question("Dynamic method dispatch is related to:",
    			        List.of("Overloading", "Overriding", "Encapsulation", "Abstraction"), 1, "Java-core"),

    			new Question("Overriding method must have:",
    			        List.of("Different name", "Different parameters", "Same signature", "No return type"), 2, "Java-core"),

    			new Question("Which class method is called at runtime based on object reference?",
    			        List.of("Static method", "Private method", "Overridden method", "Constructor"), 2, "Java-core"),

    			new Question("Which does NOT support polymorphism?",
    			        List.of("Interfaces", "Abstract classes", "Static methods", "Virtual methods"), 2, "Java-core"),

    			new Question("Which access modifier allows overriding?",
    			        List.of("Private", "Default", "Protected", "Static"), 2, "Java-core"),

    			new Question("Can private methods be overridden?",
    			        List.of("Yes", "No", "Only static methods", "Sometimes"), 1, "Java-core"),

    			new Question("Polymorphism allows:",
    			        List.of("Same method different forms", "Different name same form", "Same constructor", "Same variable"), 0, "Java-core"),

    			new Question("Which operator supports polymorphism heavily?",
    			        List.of("this", "super", "instanceof", "new"), 2, "Java-core"),

    			new Question("Which of the following is true about overriding?",
    			        List.of("Return type must be same", "Method name can be different", "Parameters must differ", "Class name must differ"), 0, "Java-core"),

    			new Question("Which feature helps in achieving runtime polymorphism?",
    			        List.of("Static binding", "Dynamic binding", "Final methods", "Private methods"), 1, "Java-core"),

    			new Question("Overloaded methods must differ in:",
    			        List.of("Return type only", "Parameter list", "Access modifier", "Package"), 1, "Java-core"),

    			new Question("Can we overload main() method?",
    			        List.of("Yes", "No", "Only static", "Only public"), 0, "Java-core"),

    			new Question("Can we override main() method?",
    			        List.of("Yes", "No", "Sometimes", "Only static"), 1, "Java-core"),

    			new Question("Overridden method return type may be:",
    			        List.of("Different", "Covariant", "Void always", "Final"), 1, "Java-core"),

    			new Question("Which keyword is used in overriding hierarchy?",
    			        List.of("this", "super", "return", "final"), 1, "Java-core"),

    			new Question("Runtime polymorphism requires:",
    			        List.of("Inheritance", "Encapsulation", "Abstraction", "Static binding"), 0, "Java-core"),

    			new Question("Which is resolved at compile-time?",
    			        List.of("Overloading", "Overriding", "Dynamic dispatch", "Virtual method"), 0, "Java-core"),

    			new Question("Which is resolved at runtime?",
    			        List.of("Overloading", "Static binding", "Overriding", "Final method"), 2, "Java-core"),

    			new Question("Can abstract methods be overridden?",
    			        List.of("No", "Yes", "Only static", "Only public"), 1, "Java-core"),

    			new Question("Which method call depends on object type not reference type?",
    			        List.of("Static method", "Private method", "Overridden method", "Final method"), 2, "Java-core"),

    			new Question("Which supports different implementation in child classes?",
    			        List.of("Overriding", "Overloading", "Final class", "Interface constant"), 0, "Java-core"),

    			new Question("Polymorphism is a part of:",
    			        List.of("Encapsulation", "Abstraction", "Inheritance", "All of these"), 3, "Java-core"),

    			new Question("Which does NOT allow polymorphism?",
    			        List.of("final class", "abstract class", "interface", "normal class"), 0, "Java-core"),

    			new Question("Static polymorphism is also called:",
    			        List.of("Late binding", "Early binding", "Runtime binding", "Dynamic binding"), 1, "Java-core"),

    			new Question("Runtime polymorphism is also called:",
    			        List.of("Early binding", "Static binding", "Late binding", "Compile binding"), 2, "Java-core"),

    			new Question("Which annotation ensures overriding?",
    			        List.of("@Override", "@Over", "@Method", "@Parent"), 0, "Java-core"),

    			new Question("If @Override is missing and method signature mismatches:",
    			        List.of("Compile-time error", "Runtime error", "No effect", "Silent overriding"), 0, "Java-core"),

    			new Question("Method overriding increases:",
    			        List.of("Memory", "Flexibility", "Execution time only", "Compilation time"), 1, "Java-core"),

    			new Question("Polymorphism is implemented using:",
    			        List.of("Virtual method table", "Stack memory", "Heap memory", "JVM cache"), 0, "Java-core"),

    			new Question("Which cannot be overloaded?",
    			        List.of("Constructors", "Methods", "Operators", "Static blocks"), 3, "Java-core"),

    			new Question("Which cannot be overridden?",
    			        List.of("Static methods", "Non-static methods", "Abstract methods", "Protected methods"), 0, "Java-core"),

    			new Question("Can we override final methods?",
    			        List.of("Yes", "No", "Sometimes", "Only static"), 1, "Java-core"),

    			new Question("Which concept helps in code reusability and polymorphism?",
    			        List.of("Inheritance", "Abstraction", "Encapsulation", "Packages"), 0, "Java-core"),

    			new Question("Which method is invoked when object is referred by parent class?",
    			        List.of("Child class overridden", "Parent class only", "Random method", "Static method always"), 0, "Java-core"),

    			new Question("Can overloaded methods have different return types?",
    			        List.of("No", "Yes", "Only static", "Only int"), 1, "Java-core"),

    			new Question("Method overriding occurs between:",
    			        List.of("Same class", "Different unrelated classes", "Parent and child classes", "Interfaces only"), 2, "Java-core"),

    			new Question("Method overloading occurs within:",
    			        List.of("Multiple classes", "Same class", "Interfaces only", "Packages only"), 1, "Java-core"),

    			new Question("Which class defines behavior overridden in child?",
    			        List.of("Parent class", "Child class", "Interface", "Abstract"), 0, "Java-core"),

    			new Question("Polymorphism helps to:",
    			        List.of("Reduce flexibility", "Provide single form", "Provide multiple behaviors", "Remove inheritance"), 2, "Java-core"),

    			new Question("What happens if two methods differ only by return type?",
    			        List.of("Overloaded", "Overridden", "Compile-time error", "Runtime error"), 2, "Java-core"),

    			new Question("Which type of argument allows overloading?",
    			        List.of("Different count", "Different type", "Both", "None"), 2, "Java-core"),

    			new Question("Method overriding requires:",
    			        List.of("Different parameters", "Same parameters", "Different name", "Static modifier"), 1, "Java-core"),

    			new Question("Which enables multiple implementations of interface method?",
    			        List.of("Overriding", "Overloading", "Static binding", "Private method"), 0, "Java-core"),

    			new Question("Which allows late binding in Java?",
    			        List.of("Inheritance", "Method overriding", "Interfaces", "All"), 3, "Java-core"),

    			new Question("Polymorphism improves:",
    			        List.of("Security", "Complexity", "Code flexibility", "Performance only"), 2, "Java-core"),

    			new Question("Which is NOT required for overriding?",
    			        List.of("Same method name", "Same parameters", "Same access modifier", "Inheritance"), 2, "Java-core"),

    			new Question("Can we override static methods?",
    			        List.of("Yes", "No", "Sometimes", "Only void"), 1, "Java-core"),

    			new Question("What is method hiding?",
    			        List.of("Static overriding", "Runtime hiding", "Compile-time masking of static methods", "None"), 2, "Java-core"),

    			new Question("Runtime polymorphism does NOT work with:",
    			        List.of("Parent reference", "Child object", "Static method", "Overridden method"), 2, "Java-core"),

    			new Question("Which table helps JVM resolve method calls?",
    			        List.of("Lookup table", "Virtual table", "Static table", "Bind table"), 1, "Java-core"),

    			new Question("Which must be same in overriding?",
    			        List.of("Method name only", "Parameter only", "Method signature", "Return type only"), 2, "Java-core"),

    			new Question("Overloaded methods belong to:",
    			        List.of("Different class", "Same class", "Interface only", "Abstract class only"), 1, "Java-core"),

    			new Question("Overridden methods belong to:",
    			        List.of("Same class", "Different unrelated", "Parent-child relation", "Interface only"), 2, "Java-core"),

    			new Question("Which cannot be polymorphic?",
    			        List.of("Final class", "Normal class", "Interface", "Abstract class"), 0, "Java-core"),

    			new Question("Dynamic method dispatch chooses method based on:",
    			        List.of("Reference type", "Object type", "Class name", "Package"), 1, "Java-core"),

    			new Question("Which helps Java achieve runtime flexibility?",
    			        List.of("Overloading", "Overriding", "Constructors", "Packages"), 1, "Java-core"),

    			new Question("Which feature allows same method to act differently?",
    			        List.of("Inheritance", "Polymorphism", "Encapsulation", "Abstraction"), 1, "Java-core"),

    			new Question("Polymorphism helps in:",
    			        List.of("Tight coupling", "Loose coupling", "No coupling", "Static execution"), 1, "Java-core"),

    			new Question("Which improves maintainability using method overriding?",
    			        List.of("Static binding", "Dynamic binding", "Private binding", "Constructor chaining"), 1, "Java-core"),

    			new Question("Method hiding occurs when:",
    			        List.of("Non-static overridden", "Static method with same signature", "Final overridden", "None"), 1, "Java-core"),

    			new Question("Which feature allows multiple implementations sharing same interface?",
    			        List.of("Abstraction", "Polymorphism", "Encapsulation", "Static typing"), 1, "Java-core"),

    			new Question("Which is required to override abstract method?",
    			        List.of("Same signature", "Different name", "Static type", "Private access"), 0, "Java-core"),

    			new Question("Method overriding provides:",
    			        List.of("Compile time resolution", "Runtime polymorphism", "Static polymorphism", "No polymorphism"), 1, "Java-core"),

    			new Question("Which ensures correct overriding behavior?",
    			        List.of("@Check", "@Override", "@Method", "@Verify"), 1, "Java-core"),

    			new Question("Which is an example of runtime polymorphism?",
    			        List.of("Constructor overloading", "Method overriding", "Operator overloading", "Method hiding"), 1, "Java-core"),

    			new Question("Which is an example of compile time polymorphism?",
    			        List.of("Method overriding", "Method overloading", "Dynamic dispatch", "Inheritance"), 1, "Java-core"),
    			
    			new Question("Which keyword is used to refer the current object in Java?",
    			        List.of("self", "current", "this", "object"), 2, "Java-core"),

    			new Question("Which keyword is used to call the parent class constructor?",
    			        List.of("this", "parent", "super", "base"), 2, "Java-core"),

    			new Question("Which statement is used to stop loop execution completely?",
    			        List.of("stop", "break", "continue", "exit"), 1, "Java-core"),

    			new Question("Which statement skips the current iteration of loop?",
    			        List.of("stop", "break", "skip", "continue"), 3, "Java-core"),

    			new Question("Which loop always executes at least once?",
    			        List.of("for", "while", "do-while", "foreach"), 2, "Java-core"),

    			new Question("Which keyword defines a constant variable in Java?",
    			        List.of("static", "const", "final", "immutable"), 2, "Java-core"),

    			new Question("Which method is the entry point of a Java program?",
    			        List.of("main()", "start()", "run()", "execute()"), 0, "Java-core"),

    			new Question("Which operator compares two values?",
    			        List.of("=", "==", ":=", "is"), 1, "Java-core"),

    			new Question("Which access modifier makes members accessible everywhere?",
    			        List.of("private", "protected", "default", "public"), 3, "Java-core"),

    			new Question("Which block is executed before main() method?",
    			        List.of("constructor", "static block", "instance block", "loop block"), 1, "Java-core"),

    			new Question("Which keyword prevents method overriding?",
    			        List.of("static", "private", "final", "protected"), 2, "Java-core"),

    			new Question("Which keyword is used to inherit a class?",
    			        List.of("extends", "implements", "inherit", "include"), 0, "Java-core"),

    			new Question("Which loop is best suited for traversing arrays directly?",
    			        List.of("while", "for", "enhanced for", "do-while"), 2, "Java-core"),

    			new Question("Which operator is used to allocate memory for objects?",
    			        List.of("malloc", "alloc", "new", "create"), 2, "Java-core"),

    			new Question("Which keyword is used to define a block that must execute?",
    			        List.of("try", "catch", "finally", "throw"), 2, "Java-core"),

    			new Question("Which keyword is used to handle exceptions?",
    			        List.of("handle", "catch", "error", "try"), 1, "Java-core")



        			
            ));

        		
        		courseQuestions.put("C-C++", List.of(
        			    
        				new Question("Which operator is used for assignment in C++?",
        				        List.of("==", "=", ":=", "::"), 1, "C-C++"),
        				
        				new Question("Which operator has the highest precedence in C++?",
        				        List.of("++", "*", "=", "&&"), 0, "C-C++"),

        				new Question("Which loop is most suitable when number of iterations is unknown?",
        				        List.of("for loop", "while loop", "do-while loop", "switch"), 1, "C-C++"),

        				new Question("Which keyword is used to exit from all loops in nested structure?",
        				        List.of("stop", "exit", "break", "goto"), 3, "C-C++"),

        				new Question("Which operator evaluates condition first in logical operations?",
        				        List.of("||", "&&", "&", "|"), 1, "C-C++"),

        				new Question("Which statement executes only one of many possible blocks?",
        				        List.of("if", "if-else", "switch", "loop"), 2, "C-C++"),

        				new Question("Which loop executes body even if condition is false initially?",
        				        List.of("for", "while", "do-while", "none"), 2, "C-C++"),

        				new Question("Which type of loop can create infinite loop easily?",
        				        List.of("for", "while", "do-while", "all of these"), 3, "C-C++"),

        				new Question("Which symbol is used to access elements of 2D array?",
        				        List.of("()", "[]", "{}", "<>"), 1, "C-C++"),

        				new Question("Which statement executes when all conditions fail in if-else ladder?",
        				        List.of("default", "else", "none", "end"), 1, "C-C++"),

        				new Question("Which operator performs bitwise AND?",
        				        List.of("&", "&&", "|", "!"), 0, "C-C++"),

        				new Question("Which statement can directly transfer control to a specific label?",
        				        List.of("if", "goto", "switch", "break"), 1, "C-C++"),

        				new Question("Which loop condition is checked after executing loop body?",
        				        List.of("while", "for", "do-while", "switch"), 2, "C-C++"),

        				new Question("Which declaration correctly initializes an array of 4 integers?",
        				        List.of("int a[4]={1,2,3,4};", "int a[]={};", "int a(4);", "int a{4};"), 0, "C-C++"),

        				new Question("Which keyword is optional inside switch statement?",
        				        List.of("case", "switch", "default", "break"), 3, "C-C++"),

        				new Question("Which expression is valid inside if condition?",
        				        List.of("5=5", "a==b", "a:=b", "a===b"), 1, "C-C++"),

        				new Question("Which loop allows initialization, condition, and increment together?",
        				        List.of("while", "do-while", "for", "none"), 2, "C-C++"),

        				new Question("Which operator is used to check if two values are not equal?",
        				        List.of("!=", "==", "<", ">"), 0, "C-C++"),


        				new Question("Which operator compares two values for equality?",
        				        List.of("==", "=", "<>", "is"), 0, "C-C++"),

        				new Question("Which operator returns remainder?",
        				        List.of("/", "%", "//", "rem"), 1, "C-C++"),

        				new Question("Which operator performs logical AND?",
        				        List.of("&", "&&", "and", "||"), 1, "C-C++"),

        				new Question("Which operator performs logical OR?",
        				        List.of("||", "|", "or", "&&"), 0, "C-C++"),

        				new Question("Which operator negates condition?",
        				        List.of("!", "~", "not", "neg"), 0, "C-C++"),

        				new Question("Which operator increments value by 1?",
        				        List.of("++", "--", "+", "+="), 0, "C-C++"),

        				new Question("Which operator decrements value by 1?",
        				        List.of("--", "++", "-=", "+"), 0, "C-C++"),

        				new Question("Which operator shifts bits left?",
        				        List.of(">>", "<<", "<", ">"), 1, "C-C++"),

        				new Question("Which operator shifts bits right?",
        				        List.of("<<", ">>", "<", ">"), 1, "C-C++"),

        				new Question("Which operator has highest precedence?",
        				        List.of("+", "*", "=", "&&"), 1, "C-C++"),

        				new Question("Which operator checks condition?",
        				        List.of("&&", "||", "?:", "<>"), 2, "C-C++"),

        				new Question("What is the starting index of array in C++?",
        				        List.of("1", "0", "-1", "Depends"), 1, "C-C++"),

        				new Question("Which syntax declares integer array?",
        				        List.of("int arr();", "int arr[];", "int arr;", "array int;"), 1, "C-C++"),

        				new Question("Which value is stored in uninitialized array?",
        				        List.of("0", "Garbage value", "1", "null"), 1, "C-C++"),

        				new Question("Which operator accesses array elements?",
        				        List.of("()", "[]", "{}", "<>"), 1, "C-C++"),

        				new Question("Which loop is used to repeat statements fixed number of times?",
        				        List.of("while", "for", "do-while", "switch"), 1, "C-C++"),

        				new Question("Which loop executes at least once?",
        				        List.of("for", "while", "do-while", "goto"), 2, "C-C++"),

        				new Question("Which statement stops loop?",
        				        List.of("stop", "end", "break", "return"), 2, "C-C++"),

        				new Question("Which statement skips current iteration?",
        				        List.of("skip", "continue", "next", "pass"), 1, "C-C++"),

        				new Question("Which keyword is used for conditional branching?",
        				        List.of("switch", "case", "if", "goto"), 2, "C-C++"),

        				new Question("Which keyword is used with if for alternative block?",
        				        List.of("else", "elif", "otherwise", "next"), 0, "C-C++"),

        				new Question("Which statement allows multiple condition checking?",
        				        List.of("if-else", "switch", "loop", "goto"), 1, "C-C++"),

        				new Question("Which keyword ends switch case?",
        				        List.of("stop", "break", "exit", "end"), 1, "C-C++"),

        				new Question("Which case executes when no matching case?",
        				        List.of("case 0", "default", "else", "none"), 1, "C-C++"),

        				new Question("Which loop is entry controlled?",
        				        List.of("while", "do-while", "goto", "none"), 0, "C-C++"),

        				new Question("Which loop is exit controlled?",
        				        List.of("while", "do-while", "for", "goto"), 1, "C-C++"),

        				new Question("Which operator is used to compare greater than?",
        				        List.of("<", ">", "<=", ">="), 1, "C-C++"),

        				new Question("Which operator checks less than or equal?",
        				        List.of("<", ">=", "<=", "=="), 2, "C-C++"),

        				new Question("Which operator checks not equal?",
        				        List.of("!", "!=", "<>", "="), 1, "C-C++"),

        				new Question("Which statement is used for repeated execution?",
        				        List.of("repeat", "loop", "while", "run"), 2, "C-C++"),

        				new Question("Which loop is best when iterations known?",
        				        List.of("while", "for", "do", "goto"), 1, "C-C++"),

        				new Question("Which operator is used in conditions?",
        				        List.of("logical", "bitwise", "relational", "assignment"), 2, "C-C++"),

        				new Question("Which keyword is used to jump to labeled statement?",
        				        List.of("goto", "jump", "move", "switch"), 0, "C-C++"),

        				new Question("What happens if break is missing in switch?",
        				        List.of("error", "fall-through", "exit", "stop"), 1, "C-C++"),

        				new Question("Which operator performs multiplication?",
        				        List.of("+", "*", "/", "%"), 1, "C-C++"),

        				new Question("Which operator performs division?",
        				        List.of("*", "/", "%", "+"), 1, "C-C++"),

        				new Question("Which operator is unary?",
        				        List.of("++", "+", "-", "*"), 0, "C-C++"),

        				new Question("Which statement is used to decide two conditions?",
        				        List.of("two-if", "nested if", "double-if", "multi-if"), 1, "C-C++"),

        				new Question("Which syntax is correct for if statement?",
        				        List.of("if(condition)", "if condition", "if:condition", "if(condition);"), 0, "C-C++"),

        				new Question("Which loop supports increment in header?",
        				        List.of("for", "while", "do-while", "switch"), 0, "C-C++"),

        				new Question("Which keyword defines infinite loop?",
        				        List.of("while(true)", "for(;;)", "do forever", "loop()"), 1, "C-C++"),

        				new Question("Which loop executes body before checking condition?",
        				        List.of("while", "for", "do-while", "none"), 2, "C-C++"),

        				new Question("Which expression is valid array declaration?",
        				        List.of("int a[5];", "int a();", "int[] a;", "array int;"), 0, "C-C++"),

        				new Question("Which operator is used in ternary operation?",
        				        List.of("?:", "::", "??", "!!"), 0, "C-C++"),

        				new Question("Which part is evaluated first in for loop?",
        				        List.of("condition", "initialization", "increment", "body"), 1, "C-C++"),

        				new Question("Which operator performs bitwise OR?",
        				        List.of("|", "||", "&", "^"), 0, "C-C++"),

        				new Question("Which operator performs XOR?",
        				        List.of("**", "^", "~", "&"), 1, "C-C++"),

        				new Question("Which condition creates infinite while loop?",
        				        List.of("while(false)", "while(true)", "while(0)", "while(null)"), 1, "C-C++"),

        				new Question("Which statement terminates program?",
        				        List.of("stop", "break", "exit(0)", "close"), 2, "C-C++"),

        				new Question("Which keyword is used to create nested condition?",
        				        List.of("nested", "nested if", "if inside if", "double"), 2, "C-C++"),

        				new Question("Which operator is relational?",
        				        List.of("+", "==", "*", "&"), 1, "C-C++"),

        				new Question("Which operator has lowest precedence?",
        				        List.of("&&", "||", "+", "="), 3, "C-C++"),

        				new Question("Which data structure stores multiple same-type values?",
        				        List.of("array", "list", "stack", "class"), 0, "C-C++"),

        				new Question("Which array element access is correct?",
        				        List.of("arr(1)", "arr{1}", "arr[1]", "arr<1>"), 2, "C-C++"),

        				new Question("Which value is first element of array?",
        				        List.of("arr[0]", "arr[1]", "arr[2]", "arr[-1]"), 0, "C-C++"),

        				new Question("Which type of array has same rows and columns?",
        				        List.of("linear", "2D", "square", "matrix"), 3, "C-C++"),

        				new Question("Which symbol defines array size?",
        				        List.of("()", "[]", "{}", "<>"), 1, "C-C++"),

        				new Question("Which operator is modulus operator?",
        				        List.of("/", "%", "//", "$"), 1, "C-C++"),

        				new Question("Which operator is condition operator?",
        				        List.of("?", ":", "?:", "::"), 2, "C-C++"),

        				new Question("Which keyword is used for alternative switch case?",
        				        List.of("else", "case", "otherwise", "select"), 1, "C-C++"),

        				new Question("Which label handles unmatched switch value?",
        				        List.of("default", "else", "none", "other"), 0, "C-C++"),

        				new Question("Which loop is best when condition dependent?",
        				        List.of("for", "while", "switch", "goto"), 1, "C-C++"),

        				new Question("Which control structure is selection statement?",
        				        List.of("loop", "if-else", "array", "operator"), 1, "C-C++"),

        				new Question("Which loop works for collections in C++11?",
        				        List.of("foreach", "range for", "auto loop", "enhanced loop"), 1, "C-C++"),

        				new Question("Which operator checks both sides true?",
        				        List.of("&&", "&", "||", "!"), 0, "C-C++"),

        				new Question("Which operator checks any one true?",
        				        List.of("&&", "||", "&", "!"), 1, "C-C++"),

        				new Question("Which loop supports nested loops?",
        				        List.of("for", "while", "do-while", "all"), 3, "C-C++"),

        				new Question("Which operator checks greater or equal?",
        				        List.of("<=", ">=", "==", "!="), 1, "C-C++"),

        				new Question("Which statement is correct to declare 2D array?",
        				        List.of("int a[][];", "int a[3][3];", "int[3] a[];", "2d int a;"), 1, "C-C++"),

        				new Question("Which operator performs unary minus?",
        				        List.of("+", "-", "*", "/"), 1, "C-C++"),

        				new Question("Which loop uses initialization, condition, increment?",
        				        List.of("while", "for", "do-while", "none"), 1, "C-C++"),

        				new Question("Which execution stops switch instantly?",
        				        List.of("exit", "stop", "break", "return"), 2, "C-C++"),

        				new Question("Which operator is used in increment condition?",
        				        List.of("+", "++", "+=", "add"), 1, "C-C++"),

        				new Question("Which statement is NOT looping?",
        				        List.of("for", "while", "switch", "do-while"), 2, "C-C++"),

        				new Question("Which operator is bitwise NOT?",
        				        List.of("!", "~", "^", "&"), 1, "C-C++"),

        				new Question("Which element is last element of arr[5]?",
        				        List.of("arr[5]", "arr[4]", "arr[3]", "arr[6]"), 1, "C-C++"),

        				new Question("Which method checks condition repeatedly?",
        				        List.of("looping", "iteration", "recursion", "both"), 1, "C-C++"),

        				new Question("Which statement is used in decision making?",
        				        List.of("if", "switch", "?:", "all"), 3, "C-C++"),

        				new Question("Which loop executes block repeatedly until false?",
        				        List.of("while", "for", "do", "repeat"), 0, "C-C++"),

        				new Question("Which operator compares value and type not needed?",
        				        List.of("==", "=", "!=", ">"), 0, "C-C++"),

        				new Question("Which control structure jumps inside labels?",
        				        List.of("if", "goto", "switch", "loop"), 1, "C-C++"),

        				new Question("Which array access leads to runtime bug?",
        				        List.of("arr[0]", "arr[5]", "arr[10]", "arr[-1]"), 2, "C-C++")




        			            ));

        		
	courseQuestions.put("Python-Basic", List.of(
        			    
			// THESE QUESTIONS ARE FOR 3:00 BATCH
			
//			new Question("Which operator is used for exponentiation in Python?",
//			        List.of("^", "**", "pow", "exp"), 1, "Python-basic"),
//
//			new Question("Which operator is used for floor division?",
//			        List.of("//", "/", "%", "**"), 0, "Python-basic"),
//
//			new Question("Which operator compares two values for equality?",
//			        List.of("=", "==", "===", "equals"), 1, "Python-basic"),
//
//			new Question("Which operator returns remainder in division?",
//			        List.of("%", "/", "//", "&"), 0, "Python-basic"),
//
//			new Question("Which operator checks identity?",
//			        List.of("is", "==", "equals", "same"), 0, "Python-basic"),
//
//			new Question("Which operator checks membership?",
//			        List.of("in", "is", "==", "has"), 0, "Python-basic"),
//
//			new Question("Which logical operator represents AND?",
//			        List.of("and", "&", "&&", "both"), 0, "Python-basic"),
//
//			new Question("Which logical operator represents OR?",
//			        List.of("or", "|", "||", "either"), 0, "Python-basic"),
//
//			new Question("Which logical operator represents NOT?",
//			        List.of("!", "not", "~", "^"), 1, "Python-basic"),
//
//			new Question("Which operator is used for bitwise AND?",
//			        List.of("&", "|", "^", "~"), 0, "Python-basic"),
//
//			new Question("Which operator is used for bitwise OR?",
//			        List.of("|", "&", "^", "||"), 0, "Python-basic"),
//
//			new Question("Which operator shifts bits left?",
//			        List.of("<<", ">>", "<", ">"), 0, "Python-basic"),
//
//			new Question("Which operator shifts bits right?",
//			        List.of(">>", "<<", ">", "<"), 0, "Python-basic"),
//
//			new Question("Which assignment operator adds and assigns?",
//			        List.of("+=", "=+", "add=", "&="), 0, "Python-basic"),
//
//			new Question("Which assignment operator subtracts and assigns?",
//			        List.of("-=", "=-", "--", "-assign"), 0, "Python-basic"),
//
//			new Question("Which assignment operator multiplies and assigns?",
//			        List.of("*=", "x=", "&*", "times="), 0, "Python-basic"),
//
//			new Question("Which assignment operator divides and assigns?",
//			        List.of("/=", "div=", "=/", "assign/"), 0, "Python-basic"),
//
//			new Question("Which function returns the absolute value?",
//			        List.of("abs()", "absolute()", "absValue()", "val()"), 0, "Python-basic"),
//
//			new Question("Which function gives maximum value?",
//			        List.of("max()", "maxvalue()", "largest()", "big()"), 0, "Python-basic"),
//
//			new Question("Which function gives minimum value?",
//			        List.of("low()", "least()", "min()", "small()"), 2, "Python-basic"),
//
//			new Question("Which data type stores decimal numbers?",
//			        List.of("int", "float", "str", "bool"), 1, "Python-basic"),
//
//			new Question("Which data type stores whole numbers?",
//			        List.of("float", "bool", "int", "str"), 2, "Python-basic"),
//
//			new Question("Which data type stores True or False?",
//			        List.of("logic", "boolean", "bool", "binary"), 2, "Python-basic"),
//
//			new Question("Which function converts value to integer?",
//			        List.of("int()", "integer()", "toInt()", "convert()"), 0, "Python-basic"),
//
//			new Question("Which function converts value to float?",
//			        List.of("float()", "toFloat()", "decimal()", "number()"), 0, "Python-basic"),
//
//			new Question("Which function converts to string?",
//			        List.of("string()", "char()", "text()", "str()"), 3, "Python-basic"),
//
//			new Question("Which datatype represents text?",
//			        List.of("int", "float", "str", "bool"), 2, "Python-basic"),
//
//			new Question("Which datatype stores multiple values?",
//			        List.of("list", "int", "float", "bool"), 0, "Python-basic"),
//
//			new Question("Which datatype stores key-value pairs?",
//			        List.of("tuple", "dict", "set", "list"), 1, "Python-basic"),
//
//			new Question("Which datatype does not allow duplicates?",
//			        List.of("list", "tuple", "set", "dict"), 2, "Python-basic"),
//
//			new Question("Which datatype is immutable?",
//			        List.of("list", "dict", "tuple", "set"), 2, "Python-basic"),
//
//			new Question("Which value represents empty value?",
//			        List.of("0", "False", "None", "Empty"), 2, "Python-basic"),
//
//			new Question("Which function returns datatype?",
//			        List.of("datatype()", "typeof()", "type()", "dtype()"), 2, "Python-basic"),
//
//			new Question("Which function returns length?",
//			        List.of("size()", "len()", "length()", "count()"), 1, "Python-basic"),
//
//			new Question("What is indexing start position in Python?",
//			        List.of("1", "0", "-1", "2"), 1, "Python-basic"),
//
//			new Question("Which slicing prints first 3 characters?",
//			        List.of("str[1:3]", "str[0:2]", "str[0:3]", "str[:2]"), 2, "Python-basic"),
//
//			new Question("Which operator concatenates strings?",
//			        List.of("+", "&", "*", "%"), 0, "Python-basic"),
//
//			new Question("Which operator repeats string?",
//			        List.of("+", "&", "*", "%"), 2, "Python-basic"),
//
//			new Question("Which method converts string to uppercase?",
//			        List.of("upper()", "uppercase()", "caps()", "toUpper()"), 0, "Python-basic"),
//
//			new Question("Which method converts string to lowercase?",
//			        List.of("down()", "small()", "lower()", "low()"), 2, "Python-basic"),
//
//			new Question("Which method removes spaces from both sides?",
//			        List.of("trim()", "strip()", "clean()", "remove()"), 1, "Python-basic"),
//
//			new Question("Which method replaces substring?",
//			        List.of("replace()", "change()", "swap()", "edit()"), 0, "Python-basic"),
//
//			new Question("Which method splits string?",
//			        List.of("divide()", "cut()", "split()", "break()"), 2, "Python-basic"),
//
//			new Question("Which keyword starts a loop?",
//			        List.of("for", "loop", "iterate", "repeat"), 0, "Python-basic"),
//
//			new Question("Which loop runs until condition false?",
//			        List.of("for", "while", "do", "repeat"), 1, "Python-basic"),
//
//			new Question("Which statement exits loop?",
//			        List.of("stop", "exit", "break", "end"), 2, "Python-basic"),
//
//			new Question("Which statement skips current loop iteration?",
//			        List.of("skip", "continue", "pass", "next"), 1, "Python-basic"),
//
//			new Question("Which statement does nothing?",
//			        List.of("leave", "none", "pass", "skip"), 2, "Python-basic"),
//
//			new Question("Which keyword is used for decision making?",
//			        List.of("switch", "if", "when", "case"), 1, "Python-basic"),
//
//			new Question("Which block executes when if condition is false?",
//			        List.of("else", "elif", "otherwise", "none"), 0, "Python-basic"),
//
//			new Question("Which keyword is used for multiple conditions?",
//			        List.of("elseif", "elif", "else if", "when"), 1, "Python-basic"),
//
//			new Question("Which comparison means greater than?",
//			        List.of("<", ">", "<=", ">="), 1, "Python-basic"),
//
//			new Question("Which comparison means greater or equal?",
//			        List.of("<=", ">=", "==", "!="), 1, "Python-basic"),
//
//			new Question("Which comparison checks not equal?",
//			        List.of("!=", "==", "=", "<>"), 0, "Python-basic"),
//
//			new Question("Which loop iterates fixed number of times?",
//			        List.of("while", "repeat", "for", "loop"), 2, "Python-basic"),
//
//			new Question("Which function generates sequence in loop?",
//			        List.of("list()", "range()", "seq()", "numbers()"), 1, "Python-basic"),
//
//			new Question("Which condition makes infinite loop?",
//			        List.of("while False", "for()", "while True", "loop forever"), 2, "Python-basic"),
//
//			new Question("Which function takes user input?",
//			        List.of("scan()", "get()", "read()", "input()"), 3, "Python-basic"),
//
//			new Question("What is return type of input()?",
//			        List.of("int", "float", "str", "bool"), 2, "Python-basic"),
//
//			new Question("Which operator is used in conditions?",
//			        List.of("logic", "comparison", "boolean", "math"), 1, "Python-basic"),
//
//			new Question("Which function checks maximum in list?",
//			        List.of("big()", "max()", "largest()", "top()"), 1, "Python-basic"),
//
//			new Question("Which function checks minimum in list?",
//			        List.of("min()", "least()", "low()", "tiny()"), 0, "Python-basic"),
//
//			new Question("Which datatype is returned by true condition?",
//			        List.of("int", "bool", "str", "float"), 1, "Python-basic"),
//
//			new Question("Which value represents false logic?",
//			        List.of("1", "None", "True", "nonzero"), 1, "Python-basic"),
//
//			new Question("Which keyword executes only when condition true?",
//			        List.of("if", "while", "for", "else"), 0, "Python-basic"),
//
//			new Question("Which loop is best for lists?",
//			        List.of("while", "for", "do", "repeat"), 1, "Python-basic"),
//
//			new Question("Which operator checks if value exists in list?",
//			        List.of("in", "is", "==", "contains"), 0, "Python-basic"),
//
//			new Question("Which operator checks if value not in list?",
//			        List.of("!in", "notin", "not in", "none"), 2, "Python-basic"),
//
//			new Question("Which statement handles multiple elif conditions?",
//			        List.of("switch", "multiple if", "if-elif-else", "case"), 2, "Python-basic"),
//
//			new Question("Which loop supports else block?",
//			        List.of("while", "for", "both", "none"), 2, "Python-basic"),
//
//			new Question("Which statement runs when loop finishes normally?",
//			        List.of("else in loop", "end", "complete", "stop"), 0, "Python-basic"),
//
//			new Question("Which operator checks both conditions true?",
//			        List.of("and", "or", "not", "&"), 0, "Python-basic"),
//
//			new Question("Which operator checks at least one true?",
//			        List.of("not", "or", "and", "|"), 1, "Python-basic"),
//
//			new Question("Which statement handles nested conditions?",
//			        List.of("nested if", "switch", "case", "loop if"), 0, "Python-basic"),
//
//			new Question("Which loop is best for infinite execution?",
//			        List.of("for", "while True", "repeat", "loop forever"), 1, "Python-basic"),
//
//			new Question("Which datatype supports slicing?",
//			        List.of("int", "float", "str", "bool"), 2, "Python-basic"),
//
//			new Question("Which function reverses string?",
//			        List.of("reverse()", "reversed()", "slice", "no direct function"), 3, "Python-basic"),
//
//			new Question("Which function counts characters?",
//			        List.of("count()", "len()", "length()", "size()"), 1, "Python-basic"),
//
//			new Question("Which method checks alphabetic characters?",
//			        List.of("isalpha()", "isletter()", "alpha()", "letters()"), 0, "Python-basic"),
//
//			new Question("Which datatype supports indexing?",
//			        List.of("int", "float", "str", "bool"), 2, "Python-basic"),
//
//			new Question("Which datatype supports repetition?",
//			        List.of("str", "int", "float", "bool"), 0, "Python-basic"),
//
//			new Question("Which datatype supports concatenation?",
//			        List.of("str", "bool", "int", "float"), 0, "Python-basic"),
//			
//			new Question("Which keyword is used to define a function in Python?",
//			        List.of("func", "define", "def", "function"), 2, "Python-basic"),
//
//			new Question("Which function returns the square root of a number?",
//			        List.of("sqrt()", "square()", "root()", "powroot()"), 0, "Python-basic"),
//
//			new Question("Which operator is used for equality comparison?",
//			        List.of("==", "=", "===", "::"), 0, "Python-basic"),
//
//			new Question("Which function converts a number to binary?",
//			        List.of("binary()", "bin()", "toBinary()", "convert()"), 1, "Python-basic"),
//
//			new Question("Which symbol is used for commenting a single line?",
//			        List.of("//", "#", "/*", "--"), 1, "Python-basic"),
//
//			new Question("Which method removes an item from a list by value?",
//			        List.of("delete()", "remove()", "pop()", "discard()"), 1, "Python-basic"),
//
//			new Question("Which method removes the last item from a list?",
//			        List.of("delete()", "remove()", "pop()", "discard()"), 2, "Python-basic"),
//
//			new Question("Which keyword is used to handle exceptions?",
//			        List.of("error", "except", "catch", "handle"), 1, "Python-basic"),
//
//			new Question("Which loop is preferred when number of iterations is known?",
//			        List.of("while", "for", "do", "repeat"), 1, "Python-basic"),
//
//			new Question("Which loop continues until condition becomes false?",
//			        List.of("for", "while", "repeat", "loop"), 1, "Python-basic"),
//
//			new Question("Which keyword is used to start an else block?",
//			        List.of("else", "other", "otherwise", "next"), 0, "Python-basic"),
//
//			new Question("Which data structure is mutable?",
//			        List.of("tuple", "list", "str", "bytes"), 1, "Python-basic"),
//
//			new Question("Which data type is returned by input() function?",
//			        List.of("int", "float", "str", "bool"), 2, "Python-basic"),
//
//			new Question("Which keyword is used to define a class?",
//			        List.of("define", "object", "class", "create"), 2, "Python-basic"),
//
//			new Question("Which built-in function converts a string to uppercase?",
//			        List.of("upper()", "uppercase()", "caps()", "toUpper()"), 0, "Python-basic"),
//
//			new Question("Which logical operator represents NOT operation?",
//			        List.of("!", "not", "~", "<>"), 1, "Python-basic"),
//
//			new Question("Which function converts a string into a list of words?",
//			        List.of("split()", "divide()", "words()", "separate()"), 0, "Python-basic"),
//
//			new Question("Which keyword is used for multiple conditional checks?",
//			        List.of("elseif", "elif", "else if", "when"), 1, "Python-basic")
//			
//			
			
			
			
			/// THESE QUESTIONS FOR THE 12:30 AND 7:00 BATCH


			new Question("Which keyword is used for decision making in Python?",
			        List.of("switch", "if", "case", "when"), 1, "Python-basic"),

			new Question("Which block runs when if condition is false?",
			        List.of("elif", "else", "otherwise", "default"), 1, "Python-basic"),

			new Question("Which keyword checks multiple conditions?",
			        List.of("elseif", "elif", "else if", "when"), 1, "Python-basic"),

			new Question("Which loop runs while condition is true?",
			        List.of("for", "while", "repeat", "do"), 1, "Python-basic"),

			new Question("Which loop runs fixed number of times?",
			        List.of("while", "repeat", "for", "loop"), 2, "Python-basic"),

			new Question("Which keyword skips current iteration?",
			        List.of("skip", "pass", "continue", "break"), 2, "Python-basic"),

			new Question("Which keyword exits a loop?",
			        List.of("exit", "stop", "break", "end"), 2, "Python-basic"),

			new Question("Which keyword does nothing?",
			        List.of("none", "skip", "pass", "leave"), 2, "Python-basic"),

			new Question("Which keyword creates infinite loop?",
			        List.of("for()", "while True", "loop()", "repeat"), 1, "Python-basic"),

			new Question("Which statement checks two conditions?",
			        List.of("if-else", "nested if", "loop if", "switch"), 1, "Python-basic"),

			new Question("Which block runs when loop finishes normally?",
			        List.of("end", "stop", "else", "done"), 2, "Python-basic"),

			new Question("Which loop supports else block?",
			        List.of("for", "while", "both", "none"), 2, "Python-basic"),

			new Question("Which comparison checks equality?",
			        List.of("=", "==", "===", "<>"), 1, "Python-basic"),

			new Question("Which comparison checks not equal?",
			        List.of("!=", "==", "=", "<"), 0, "Python-basic"),

			new Question("Which comparison means greater than?",
			        List.of("<", ">", "<=", ">="), 1, "Python-basic"),

			new Question("Which comparison means less than or equal?",
			        List.of("<=", ">=", "==", "!="), 0, "Python-basic"),

			new Question("Which logical operator checks both true?",
			        List.of("or", "and", "not", "&"), 1, "Python-basic"),

			new Question("Which logical operator checks any one true?",
			        List.of("and", "or", "not", "|"), 1, "Python-basic"),

			new Question("Which logical operator negates condition?",
			        List.of("!", "not", "~", "^"), 1, "Python-basic"),

			new Question("Which statement handles many choices?",
			        List.of("if", "if-else", "if-elif-else", "loop"), 2, "Python-basic"),

			new Question("Which loop checks condition after running body?",
			        List.of("for", "while", "do-while", "none"), 3, "Python-basic"),

			new Question("Which loop is best for lists?",
			        List.of("while", "repeat", "for", "do"), 2, "Python-basic"),

			new Question("Which keyword is used for nested condition?",
			        List.of("nested", "if inside if", "elif", "double if"), 1, "Python-basic"),

			new Question("Which keyword tests condition?",
			        List.of("when", "if", "case", "switch"), 1, "Python-basic"),

			new Question("Which loop repeats until condition false?",
			        List.of("for", "while", "repeat", "do"), 1, "Python-basic"),

			new Question("Which statement skips to next iteration?",
			        List.of("break", "pass", "continue", "exit"), 2, "Python-basic"),

			new Question("Which block runs if no elif is true?",
			        List.of("default", "else", "none", "end"), 1, "Python-basic"),

			new Question("Which creates infinite for loop?",
			        List.of("for i in range(5)", "for i in []", "for i in range(0)", "for i in iter(int,1)"), 3, "Python-basic"),

			new Question("Which loop is entry controlled?",
			        List.of("for", "while", "both", "none"), 2, "Python-basic"),

			new Question("Which condition is always false?",
			        List.of("1>0", "5==5", "0>1", "True"), 2, "Python-basic"),

			new Question("Which condition is always true?",
			        List.of("0", "False", "5>1", "None"), 2, "Python-basic"),
			
			new Question("Which keyword is used to test a condition?",
			        List.of("test", "if", "check", "when"), 1, "Python-basic"),

			new Question("Which block runs when if condition is true?",
			        List.of("else", "elif", "if", "default"), 2, "Python-basic"),

			new Question("Which keyword is used for alternative condition?",
			        List.of("else", "elif", "when", "case"), 1, "Python-basic"),

			new Question("Which statement is used for multiple conditions?",
			        List.of("if", "if-else", "if-elif-else", "switch"), 2, "Python-basic"),

			new Question("Which loop runs while condition is true?",
			        List.of("for", "while", "repeat", "do"), 1, "Python-basic"),

			new Question("Which loop is used for iterating sequences?",
			        List.of("while", "for", "do", "repeat"), 1, "Python-basic"),

			new Question("Which keyword stops a loop completely?",
			        List.of("stop", "exit", "break", "end"), 2, "Python-basic"),

			new Question("Which keyword skips current iteration?",
			        List.of("pass", "skip", "continue", "next"), 2, "Python-basic"),

			new Question("Which keyword is used for empty block?",
			        List.of("null", "empty", "pass", "none"), 2, "Python-basic"),

			new Question("Which creates infinite loop?",
			        List.of("while False", "while True", "for i in []", "if True"), 1, "Python-basic"),

			new Question("Which loop executes at least once?",
			        List.of("for", "while", "do-while", "none"), 3, "Python-basic"),

			new Question("Which block runs if all conditions fail?",
			        List.of("elif", "default", "else", "none"), 2, "Python-basic"),

			new Question("Which statement is used inside loops?",
			        List.of("if", "break", "continue", "both 2 and 3"), 3, "Python-basic"),

			new Question("Which condition checks equality?",
			        List.of("=", "==", "===", "!="), 1, "Python-basic"),

			new Question("Which condition checks not equal?",
			        List.of("!=", "==", "=", "<>"), 0, "Python-basic"),

			new Question("Which operator checks greater than?",
			        List.of("<", ">", "<=", ">="), 1, "Python-basic"),

			new Question("Which operator checks less than?",
			        List.of("<", ">", "<=", ">="), 0, "Python-basic"),

			new Question("Which logical operator checks both true?",
			        List.of("or", "and", "not", "&"), 1, "Python-basic"),

			new Question("Which logical operator checks any one true?",
			        List.of("and", "or", "not", "|"), 1, "Python-basic"),

			new Question("Which logical operator negates condition?",
			        List.of("!", "not", "~", "^"), 1, "Python-basic"),

			new Question("Which loop uses range()?",
			        List.of("while", "for", "repeat", "do"), 1, "Python-basic"),

			new Question("Which block is optional in if?",
			        List.of("if", "else", "condition", "colon"), 1, "Python-basic"),

			new Question("Which keyword exits a function?",
			        List.of("break", "stop", "return", "exit"), 2, "Python-basic"),

			new Question("Which statement checks multiple elif?",
			        List.of("if", "if-else", "if-elif-else", "loop"), 2, "Python-basic"),


			new Question("Which loop uses range()?",
			        List.of("while", "for", "repeat", "do"), 1, "Python-basic"),

			new Question("Which block is optional in if?",
			        List.of("if", "else", "condition", "colon"), 1, "Python-basic"),

			new Question("Which keyword stops function execution?",
			        List.of("exit", "stop", "return", "break"), 2, "Python-basic"),

			new Question("Which is valid if syntax?",
			        List.of("if a>5", "if(a>5)", "if a>5:", "if: a>5"), 2, "Python-basic"),

			new Question("Which is valid while syntax?",
			        List.of("while a<5", "while(a<5)", "while a<5:", "while: a<5"), 2, "Python-basic"),

			new Question("Which is valid for syntax?",
			        List.of("for i range(5)", "for i in range(5)", "for(i=0;i<5;i++)", "for i:5"), 1, "Python-basic"),

			new Question("Which loop runs minimum once?",
			        List.of("for", "while", "do-while", "none"), 3, "Python-basic"),

			new Question("Which condition uses membership test?",
			        List.of("a==b", "a is b", "a in b", "a>b"), 2, "Python-basic"),

			new Question("Which condition checks identity?",
			        List.of("==", "is", "in", ">"), 1, "Python-basic"),

			new Question("Which logical operator has highest priority?",
			        List.of("or", "and", "not", "&"), 2, "Python-basic"),

			new Question("Which loop works with iterables?",
			        List.of("while", "for", "repeat", "goto"), 1, "Python-basic"),

			new Question("Which loop is used for unknown iterations?",
			        List.of("for", "while", "repeat", "do"), 1, "Python-basic"),

			new Question("Which keyword makes empty loop body?",
			        List.of("pass", "skip", "none", "leave"), 0, "Python-basic"),

			new Question("Which statement exits only current loop?",
			        List.of("exit", "return", "break", "stop"), 2, "Python-basic"),

			new Question("Which condition uses logical operators?",
			        List.of("a+b", "a>b", "a and b", "a*2"), 2, "Python-basic"),

			new Question("Which if checks two conditions?",
			        List.of("if", "if-else", "nested if", "elif"), 2, "Python-basic"),

			new Question("Which keyword handles second condition?",
			        List.of("else", "elif", "when", "case"), 1, "Python-basic"),

			new Question("Which creates empty loop?",
			        List.of("while False", "while True", "for i in []", "both 1 and 3"), 3, "Python-basic"),

			new Question("Which loop has no condition?",
			        List.of("for(;;)", "while True", "do forever", "none"), 1, "Python-basic"),

			new Question("Which is correct nested if?",
			        List.of("if a>0 if b>0:", "if a>0: if b>0:", "if(a>0){if(b>0)}", "if a>0 then if b>0"), 1, "Python-basic"),

			new Question("Which loop can use break?",
			        List.of("for", "while", "both", "none"), 2, "Python-basic"),

			new Question("Which loop can use continue?",
			        List.of("for", "while", "both", "none"), 2, "Python-basic"),

			new Question("Which condition tests list emptiness?",
			        List.of("if list==None", "if list", "if len==0", "if empty"), 1, "Python-basic"),

			new Question("Which loop checks iterable length automatically?",
			        List.of("while", "for", "repeat", "do"), 1, "Python-basic"),

			new Question("Which condition uses chaining?",
			        List.of("a>b and b>c", "a>b>c", "a>b & b>c", "a>b,b>c"), 1, "Python-basic"),

			new Question("Which is correct multiple elif?",
			        List.of("if, else, elif", "if-elif-elif-else", "if-else-elif", "elif-if"), 1, "Python-basic"),

			new Question("Which statement ends program?",
			        List.of("break", "exit()", "pass", "continue"), 1, "Python-basic"),

			new Question("Which loop repeats until false?",
			        List.of("for", "while", "do", "repeat"), 1, "Python-basic"),

			new Question("Which condition checks not in?",
			        List.of("!in", "not in", "in not", "none"), 1, "Python-basic"),

			new Question("Which keyword tests boolean?",
			        List.of("if", "check", "bool", "test"), 0, "Python-basic"),

			new Question("Which loop has index variable?",
			        List.of("for", "while", "repeat", "do"), 0, "Python-basic"),

			new Question("Which block executes when all if conditions fail?",
			        List.of("elif", "default", "else", "none"), 2, "Python-basic"),

			new Question("Which condition checks greater or equal?",
			        List.of(">=", "<=", "==", "!="), 0, "Python-basic"),

			new Question("Which condition checks less than?",
			        List.of("<", ">", "<=", ">="), 0, "Python-basic"),

			new Question("Which loop supports range?",
			        List.of("while", "for", "repeat", "do"), 1, "Python-basic"),

			new Question("Which keyword exits function?",
			        List.of("break", "stop", "return", "exit"), 2, "Python-basic"),

			new Question("Which condition checks membership?",
			        List.of("is", "in", "==", ">"), 1, "Python-basic"),

			new Question("Which statement is selection structure?",
			        List.of("loop", "if-else", "array", "operator"), 1, "Python-basic"),

			new Question("Which loop is best for sequences?",
			        List.of("while", "for", "do", "repeat"), 1, "Python-basic"),

			new Question("Which loop uses condition first?",
			        List.of("for", "while", "do", "repeat"), 1, "Python-basic"),

			new Question("Which if has another if inside?",
			        List.of("double if", "nested if", "elif", "switch"), 1, "Python-basic"),

			new Question("Which condition uses logical OR?",
			        List.of("a and b", "a or b", "a & b", "a+b"), 1, "Python-basic"),

			new Question("Which loop is easiest for counting?",
			        List.of("while", "for", "repeat", "do"), 1, "Python-basic"),

			new Question("Which block is not mandatory in if?",
			        List.of("condition", "colon", "else", "indentation"), 2, "Python-basic"),

			new Question("Which statement is not loop?",
			        List.of("for", "while", "if", "repeat"), 2, "Python-basic")



        				));

        		

        		
        // ✅ Sync each course
        for (Map.Entry<String, List<Question>> entry : courseQuestions.entrySet()) {
            String course = entry.getKey();
            List<Question> questions = entry.getValue();

            System.out.println("🧹 Clearing old questions for course: " + course);
            questionRepo.deleteByCourse(course);

            System.out.println("📝 Seeding " + questions.size() + " questions for course: " + course);
            questionRepo.saveAll(questions);
        }

        System.out.println("✅ All courses synced successfully!");
    }
}
