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
        // ✅ Define questions for each course
        Map<String, List<Question>> courseQuestions = new HashMap<>();

        courseQuestions.put("ADJV", List.of(
        		
        		new Question("Which class in Java represents immutable character sequences?",
        			    List.of("String", "StringBuilder", "StringBuffer", "CharSequence"), 0, "ADJV"),

        			new Question("Which method is used to get the length of a String?",
        			    List.of("size()", "length()", "count()", "getLength()"), 1, "ADJV"),
        			
        			new Question("Which method of Thread is used to check whether a thread is still running?",
        			        List.of("isAlive()", "active()", "isRunning()", "isWorking()"), 0, "ADJV"),

        			new Question("Which class is used to create a thread-safe dynamic array in Java?",
        			        List.of("ArrayList", "Vector", "LinkedList", "CopyOnWriteArrayList"), 1, "ADJV"),


        			new Question("Which operator is used for String concatenation?",
        			    List.of("+", "&&", "||", "*"), 0, "ADJV"),

        			new Question("Which method compares two strings lexicographically?",
        			    List.of("equals()", "equalsIgnoreCase()", "compareTo()", "match()"), 2, "ADJV"),

        			new Question("Which method checks if two strings have the same content?",
        			    List.of("==", "equals()", "compare()", "same()"), 1, "ADJV"),

        			new Question("Which method returns a substring from a String?",
        			    List.of("cut()", "sub()", "substring()", "slice()"), 2, "ADJV"),

        			new Question("Which method converts all characters of a string to uppercase?",
        			    List.of("toUpper()", "upper()", "toUpperCase()", "makeUpper()"), 2, "ADJV"),

        			new Question("Which method trims leading and trailing spaces?",
        			    List.of("stripSpaces()", "trim()", "clean()", "removeSpace()"), 1, "ADJV"),

        			new Question("Which method checks whether a string starts with a given prefix?",
        			    List.of("beginsWith()", "starts()", "startsWith()", "prefix()"), 2, "ADJV"),

        			new Question("Which method returns true if a string contains a sequence of characters?",
        			    List.of("includes()", "has()", "contains()", "inside()"), 2, "ADJV"),

        			new Question("Which method is used to replace characters in a string?",
        			    List.of("swap()", "replace()", "change()", "modify()"), 1, "ADJV"),

        			new Question("Which method splits a string into an array?",
        			    List.of("cut()", "separate()", "split()", "slice()"), 2, "ADJV"),

        			new Question("Which method returns the character at a specific index?",
        			    List.of("charAt()", "getChar()", "index()", "get()"), 0, "ADJV"),

        			new Question("Which class provides mutable string operations?",
        			    List.of("String", "StringTokenizer", "StringBuilder", "Character"), 2, "ADJV"),

        			new Question("Which String method compares ignoring case?",
        			    List.of("equals()", "matchIgnoreCase()", "equalsIgnoreCase()", "compareIgnoreCase()"), 2, "ADJV"),

        			new Question("\"Java\".intern() returns?",
        			    List.of("New String", "String literal reference", "Null", "A boolean"), 1, "ADJV"),

        			new Question("Which method concatenates two strings?",
        			    List.of("add()", "concat()", "join()", "append()"), 1, "ADJV"),

        			new Question("Which of these is NOT a String method?",
        			    List.of("valueOf()", "charAt()", "append()", "substring()"), 2, "ADJV"),

        			new Question("What is the index of the first character in a string?",
        			    List.of("1", "0", "-1", "Depends on JVM"), 1, "ADJV"),

        			new Question("What does equals() compare?",
        			    List.of("Memory address", "Content", "Hashcode only", "Object type"), 1, "ADJV"),

        			new Question("What does '==' compare for Strings?",
        			    List.of("Content", "Length", "Reference", "Unicode value"), 2, "ADJV"),

        			new Question("Which method converts a primitive to String?",
        			    List.of("String.value()", "valueOf()", "convert()", "parseString()"), 1, "ADJV"),

        			new Question("Which method returns string hash value?",
        			    List.of("getHash()", "hash()", "hashCode()", "code()"), 2, "ADJV"),

        			new Question("Which class is thread-safe?",
        			    List.of("StringBuilder", "StringBuffer", "String", "CharSequence"), 1, "ADJV"),

        			new Question("What is the default value of a String reference?",
        			    List.of("Empty string", "null", "undefined", "0"), 1, "ADJV"),

        			new Question("Which method checks if a string ends with a suffix?",
        			    List.of("ends()", "finishWith()", "endsWith()", "tail()"), 2, "ADJV"),

        			new Question("Which method converts all characters to lowercase?",
        			    List.of("low()", "lower()", "toLowerCase()", "downCase()"), 2, "ADJV"),

        			new Question("String is part of which package?",
        			    List.of("java.util", "java.lang", "java.io", "java.string"), 1, "ADJV"),

        			new Question("Which method compares two strings ignoring case and lexicographically?",
        			    List.of("compareToIgnoreCase()", "equalsIgnoreCase()", "matchIgnoreCase()", "lexIgnore()"), 0, "ADJV"),

        			new Question("Which method returns index of a character?",
        			    List.of("find()", "search()", "indexOf()", "locate()"), 2, "ADJV"),

        			new Question("Which method returns last index of a character?",
        			    List.of("indexOf()", "findLast()", "lastIndex()", "lastIndexOf()"), 3, "ADJV"),

        			new Question("Which operator creates a new String object when applied on strings?",
        			    List.of("+", "-", "=", "*"), 0, "ADJV"),

        			new Question("Which method checks if string is empty?",
        			    List.of("isBlank()", "isNull()", "isEmpty()", "empty()"), 2, "ADJV"),

        			new Question("Which method removes leading and trailing whitespace in Java 11?",
        			    List.of("clean()", "strip()", "trimAll()", "sliceSpace()"), 1, "ADJV"),

        			new Question("String pool exists in?",
        			    List.of("Heap", "Stack", "Method area", "Native memory"), 0, "ADJV"),

        			new Question("new String(\"abc\") creates?",
        			    List.of("1 object", "2 objects", "0 objects", "3 objects"), 1, "ADJV"),

        			new Question("Which string method joins multiple strings?",
        			    List.of("merge()", "join()", "pack()", "concatAll()"), 1, "ADJV"),

        			new Question("Which class can tokenize strings?",
        			    List.of("StringParser", "StringTokenizer", "StringDecoder", "Splitter"), 1, "ADJV"),

        			new Question("Which method matches string using regex?",
        			    List.of("regex()", "pattern()", "matches()", "like()"), 2, "ADJV"),

        			new Question("Which format is valid for a string literal?",
        			    List.of("'Hello'", "\"Hello\"", "`Hello`", "$Hello$"), 1, "ADJV"),

        			new Question("Which escape sequence represents a newline?",
        			    List.of("\\n", "\\t", "\\r", "\\s"), 0, "ADJV"),

        			new Question("Which escape sequence represents a tab?",
        			    List.of("\\n", "\\t", "\\r", "\\b"), 1, "ADJV"),

        			new Question("Which converts String to char array?",
        			    List.of("toCharArray()", "charArray()", "splitChars()", "chars()"), 0, "ADJV"),

        			new Question("Which method returns a formatted string?",
        			    List.of("format()", "printf()", "design()", "build()"), 0, "ADJV"),

        			new Question("Which method creates string from bytes?",
        			    List.of("fromBytes()", "byteString()", "String()", "makeBytes()"), 2, "ADJV"),

        			new Question("Which method removes only leading spaces? (Java 11)",
        			    List.of("strip()", "stripLeading()", "trimLeading()", "cutLeading()"), 1, "ADJV"),

        			new Question("Which method repeats a string n times?",
        			    List.of("multiply()", "repeat()", "duplicate()", "times()"), 1, "ADJV"),

        			new Question("Which method converts string to stream of chars?",
        			    List.of("chars()", "toStream()", "charStream()", "getChars()"), 0, "ADJV"),

        			new Question("Which method checks if string is blank?",
        			    List.of("isEmpty()", "isBlank()", "isNull()", "isSpace()"), 1, "ADJV"),
        			new Question("Which method compares two strings and returns 0 if they are equal?",
        				    List.of("compare()", "compareTo()", "equals()", "match()"), 1, "ADJV"),

        				new Question("Which method creates a new String by removing all whitespace?",
        				    List.of("strip()", "removeSpaces()", "replaceAll(\" \", \"\")", "compress()"), 2, "ADJV"),

        				new Question("Which method returns the Unicode value of a character at an index?",
        				    List.of("charAt()", "codePointAt()", "unicode()", "getCode()"), 1, "ADJV"),

        				new Question("Which method returns a byte array of a String?",
        				    List.of("getBytes()", "toBytes()", "bytes()", "byteValue()"), 0, "ADJV"),

        				new Question("Which String method tells whether it matches a regex completely?",
        				    List.of("match()", "fit()", "matches()", "regex()"), 2, "ADJV"),

        				new Question("Strings in Java are stored as a sequence of?",
        				    List.of("int", "char", "byte", "float"), 1, "ADJV"),

        				new Question("Which method extracts a character sequence between indexes?",
        				    List.of("region()", "subSequence()", "cut()", "fragment()"), 1, "ADJV"),

        				new Question("Finding index of substring from a specific position uses?",
        				    List.of("indexOf(sub, fromIndex)", "locate()", "findFrom()", "scan()"), 0, "ADJV"),

        				new Question("String literal values are stored where?",
        				    List.of("Stack", "Method area", "String pool", "Native heap"), 2, "ADJV"),

        				new Question("\"abc\" == new String(\"abc\") results in?",
        				    List.of("true", "false", "depends", "error"), 1, "ADJV"),

        				new Question("Which method returns a copy of the string with replaced regex?",
        				    List.of("replace()", "change()", "replaceAll()", "update()"), 2, "ADJV"),

        				new Question("Which method returns only the first regex replacement?",
        				    List.of("replace()", "replaceFirst()", "replaceOne()", "replaceBegin()"), 1, "ADJV"),

        				new Question("How many objects created? String s = \"hi\" + \"bye\";",
        				    List.of("1", "2", "0", "3"), 0, "ADJV"),

        				new Question("StringBuffer is?",
        				    List.of("Immutable", "Mutable & thread-safe", "Mutable & not thread-safe", "Neither"), 1, "ADJV"),

        				new Question("Which class implements CharSequence?",
        				    List.of("String", "StringBuilder", "StringBuffer", "All of these"), 3, "ADJV"),

        				new Question("Which method returns a string representation of an int?",
        				    List.of("String.int()", "parseInt()", "String.valueOf()", "toString()"), 2, "ADJV"),

        				new Question("Which method checks if a string contains only whitespace?",
        				    List.of("isWhitespace()", "isBlank()", "isEmpty()", "isSpace()"), 1, "ADJV"),

        				new Question("Which statement is true about StringBuilder?",
        				    List.of("It is immutable", "It is synchronized", "It is faster than StringBuffer", "It is deprecated"), 2, "ADJV"),

        				new Question("Which method finds index of last occurrence of substring?",
        				    List.of("lastIndexOf()", "endIndex()", "locateLast()", "searchEnd()"), 0, "ADJV"),

        				new Question("Which String method returns a formatted value?",
        				    List.of("template()", "format()", "build()", "structure()"), 1, "ADJV"),

        				new Question("Which method returns array of characters?",
        				    List.of("getChars()", "toCharArray()", "charArray()", "splitChars()"), 1, "ADJV"),

        				new Question("Which constructor converts char array to String?",
        				    List.of("String(char[])", "String.array()", "Chars.toString()", "convert()"), 0, "ADJV"),

        				new Question("Which method copies characters into an array?",
        				    List.of("copyChars()", "extract()", "getChars()", "charCopy()"), 2, "ADJV"),

        				new Question("Which method appends a boolean to StringBuilder?",
        				    List.of("add()", "append()", "push()", "put()"), 1, "ADJV"),

        				new Question("Which statement about StringBuilder capacity is true?",
        				    List.of("Capacity is equal to length", "Capacity grows automatically", "Capacity never changes", "Capacity must be set manually"), 1, "ADJV"),

        				new Question("Which method ensures StringBuilder has at least given capacity?",
        				    List.of("reserve()", "ensureCapacity()", "capacity()", "expand()"), 1, "ADJV"),

        				new Question("Which method reverses characters in StringBuilder?",
        				    List.of("reverse()", "invert()", "flip()", "rotate()"), 0, "ADJV"),

        				new Question("Which String method returns a char stream?",
        				    List.of("stream()", "chars()", "toStream()", "getChars()"), 1, "ADJV"),

        				new Question("Which method returns number of Unicode code points?",
        				    List.of("length()", "charCount()", "codePointCount()", "unicodeCount()"), 2, "ADJV"),

        				new Question("What does trim() remove?",
        				    List.of("Tabs only", "Spaces only", "Leading & trailing whitespace", "All whitespace everywhere"), 2, "ADJV"),

        				new Question("Which method compares strings lexicographically ignoring case?",
        				    List.of("compareIgnoreCase()", "compareToIgnoreCase()", "equalsIgnoreCase()", "matchIgnoreCase()"), 1, "ADJV"),

        				new Question("Which constructor takes StringBuilder to create String?",
        				    List.of("String(StringBuilder)", "StringBuilder.toString()", "copy()", "buildString()"), 0, "ADJV"),

        				new Question("Which method returns true if string ends with given suffix?",
        				    List.of("finish()", "tail()", "endsWith()", "endMatch()"), 2, "ADJV"),

        				new Question("Which StringBuffer method inserts text at position?",
        				    List.of("put()", "add()", "insert()", "place()"), 2, "ADJV"),

        				new Question("Which method deletes characters in StringBuilder?",
        				    List.of("erase()", "delete()", "remove()", "cut()"), 1, "ADJV"),

        				new Question("Which method deletes a single character in StringBuilder?",
        				    List.of("delete()", "deleteCharAt()", "erase()", "removeAt()"), 1, "ADJV"),

        				new Question("Which method replaces characters in StringBuilder?",
        				    List.of("change()", "update()", "replace()", "modify()"), 2, "ADJV"),

        				new Question("Which constructor converts byte array to String?",
        				    List.of("String(bytes)", "String(byte[])", "byteToString()", "Bytes.toString()"), 1, "ADJV"),

        				new Question("Which method returns substring using begin & end?",
        				    List.of("cut()", "split()", "substring(begin,end)", "slice()"), 2, "ADJV"),

        				new Question("Which String method checks region match?",
        				    List.of("regionMatch()", "regionMatches()", "matchRegion()", "match()"), 1, "ADJV"),

        				new Question("Which creates string literal?",
        				    List.of("String var = new String();", "String var = \"text\";", "String var = String();", "String var = literal(\"text\");"), 1, "ADJV"),

        				new Question("Length of string \"\\n\\tA\"?",
        				    List.of("1", "2", "3", "4"), 2, "ADJV"),

        				new Question("Which method converts String to IntStream?",
        				    List.of("chars()", "stream()", "toStream()", "charStream()"), 0, "ADJV"),

        				new Question("Which method returns canonical representation from pool?",
        				    List.of("canonical()", "represent()", "intern()", "pool()"), 2, "ADJV"),

        				new Question("Which literal is valid?",
        				    List.of("“Java”", "'Java'", "\"Java\"", "`Java`"), 2, "ADJV"),

        				new Question("Which escape represents backslash?",
        				    List.of("\\\\", "\\b", "\\s", "\\v"), 0, "ADJV"),

        				new Question("Which StringBuilder method returns capacity?",
        				    List.of("size()", "capacity()", "length()", "getCap()"), 1, "ADJV"),

        				new Question("Which StringBuffer method appends string?",
        				    List.of("push()", "add()", "append()", "place()"), 2, "ADJV"),

        				new Question("Which method checks if two string regions are equal?",
        				    List.of("matchRegion()", "equals()", "regionMatches()", "equalsRegion()"), 2, "ADJV")

        	));
        
        courseQuestions.put("PYDS", List.of(
        		new Question("Which function is used to create a NumPy array?",
        			    List.of("np.array()", "np.create()", "np.make()", "np.build()"), 0, "PYDS"),

        			new Question("Which function creates an array of zeros?",
        			    List.of("np.zeros()", "np.blank()", "np.empty()", "np.none()"), 0, "PYDS"),
        			new Question("Which NumPy function returns the indices of non-zero elements in an array?",
        			        List.of("np.where()", "np.nonzero()", "np.argwhere()", "np.find()"), 1, "PYDS"),

        			new Question("Which NumPy function is used to stack arrays vertically?",
        			        List.of("np.vstack()", "np.hstack()", "np.append()", "np.stack_vertical()"), 0, "PYDS"),

        			new Question("Which parameter in np.reshape() allows NumPy to compute the dimension automatically?",
        			        List.of("None", "-1", "auto", "np.inf"), 1, "PYDS"),


        			new Question("Which function returns an array of ones?",
        			    List.of("np.full()", "np.ones()", "np.single()", "np.onearray()"), 1, "PYDS"),

        			new Question("Which function is used to check NumPy version?",
        			    List.of("np.version()", "np.__version__", "np.getversion()", "np.v()"), 1, "PYDS"),

        			new Question("Which function creates a sequence with steps?",
        			    List.of("np.range()", "np.linspace()", "np.arange()", "np.steps()"), 2, "PYDS"),

        			new Question("Which function creates evenly spaced numbers between two values?",
        			    List.of("np.lines()", "np.linspace()", "np.arange()", "np.uniform()"), 1, "PYDS"),

        			new Question("Which attribute returns number of dimensions?",
        			    List.of("shape", "size", "ndim", "dtype"), 2, "PYDS"),

        			new Question("Which function returns identity matrix?",
        			    List.of("np.eye()", "np.ident()", "np.identity()", "np.unit()"), 0, "PYDS"),

        			new Question("What does np.random.rand() return?",
        			    List.of("Integers", "Floats between 0 and 1", "Booleans", "Zeros"), 1, "PYDS"),

        			new Question("Which function generates random integers?",
        			    List.of("np.random.int()", "np.random.randint()", "np.random.number()", "np.random.rand()"), 1, "PYDS"),

        			new Question("Which attribute gives array shape?",
        			    List.of("shape", "ndim", "size", "length"), 0, "PYDS"),

        			new Question("How to reshape an array?",
        			    List.of("a.modify()", "a.reshape()", "a.rebuild()", "a.resize()"), 1, "PYDS"),

        			new Question("Which function stacks arrays vertically?",
        			    List.of("np.vstack()", "np.hstack()", "np.vmerge()", "np.concat_v()"), 0, "PYDS"),

        			new Question("Which function stacks arrays horizontally?",
        			    List.of("np.hstack()", "np.vstack()", "np.row_stack()", "np.append()"), 0, "PYDS"),

        			new Question("Which function creates an empty array?",
        			    List.of("np.null()", "np.empty()", "np.zeros()", "np.none()"), 1, "PYDS"),

        			new Question("Which property gives array data type?",
        			    List.of("dtype", "type", "datatype", "data"), 0, "PYDS"),

        			new Question("Which function converts data type?",
        			    List.of("astype()", "convert()", "changetype()", "totype()"), 0, "PYDS"),

        			new Question("Which function returns maximum value?",
        			    List.of("np.max()", "np.maximum()", "np.high()", "np.top()"), 0, "PYDS"),

        			new Question("Which function returns minimum value?",
        			    List.of("np.min()", "np.minimum()", "np.low()", "np.bottom()"), 0, "PYDS"),

        			new Question("Which function returns mean?",
        			    List.of("np.mean()", "np.average()", "np.mid()", "np.med()"), 0, "PYDS"),

        			new Question("Which function returns median?",
        			    List.of("np.middle()", "np.mean()", "np.median()", "np.center()"), 2, "PYDS"),

        			new Question("Which function returns standard deviation?",
        			    List.of("np.std()", "np.deviation()", "np.sdev()", "np.sd()"), 0, "PYDS"),

        			new Question("Which function returns variance?",
        			    List.of("np.var()", "np.variance()", "np.diff()", "np.dev()"), 0, "PYDS"),

        			new Question("Which function finds index of max value?",
        			    List.of("np.argmax()", "np.maxindex()", "np.indexmax()", "np.locmax()"), 0, "PYDS"),

        			new Question("Which function finds index of minimum value?",
        			    List.of("np.argmin()", "np.minindex()", "np.indexmin()", "np.locmin()"), 0, "PYDS"),

        			new Question("Which function concatenates arrays?",
        			    List.of("np.merge()", "np.concat()", "np.concatenate()", "np.link()"), 2, "PYDS"),

        			new Question("Which function calculates dot product?",
        			    List.of("np.dot()", "np.product()", "np.multiply()", "np.vector_dot()"), 0, "PYDS"),

        			new Question("Which function performs matrix multiplication?",
        			    List.of("np.matmul()", "np.matrix()", "np.multiply()", "np.dotmat()"), 0, "PYDS"),

        			new Question("Which function returns transpose?",
        			    List.of("T", "transpose()", "swap_axis()", "flip()"), 0, "PYDS"),

        			new Question("Which function flattens array?",
        			    List.of("flat()", "ravel()", "unroll()", "flatten()"), 1, "PYDS"),

        			new Question("Which function converts list to numpy array?",
        			    List.of("np.array()", "np.convert()", "np.tolist()", "np.matrix()"), 0, "PYDS"),

        			new Question("np.zeros((2,3)) returns?",
        			    List.of("2x3 array of zeros", "3x2 zeros", "2 zeros", "3 zeros"), 0, "PYDS"),

        			new Question("Which function creates diagonal matrix?",
        			    List.of("np.diag()", "np.diagonal()", "np.line()", "np.grid()"), 0, "PYDS"),

        			new Question("Which function repeats array elements?",
        			    List.of("np.repeat()", "np.tile()", "np.copy()", "np.fill()"), 0, "PYDS"),

        			new Question("Which function tiles an array?",
        			    List.of("np.tile()", "np.repeat()", "np.grid()", "np.mul()"), 0, "PYDS"),

        			new Question("Which function returns cumulative sum?",
        			    List.of("np.sumcum()", "np.cumsum()", "np.cum()", "np.totals()"), 1, "PYDS"),

        			new Question("Which function returns cumulative product?",
        			    List.of("np.cumprod()", "np.prod_cum()", "np.product()", "np.multic()"), 0, "PYDS"),

        			new Question("Which function returns unique values?",
        			    List.of("np.distinct()", "np.unique()", "np.only()", "np.single()"), 1, "PYDS"),

        			new Question("Which function sorts an array?",
        			    List.of("np.arrange()", "np.sort()", "np.order()", "np.sorted()"), 1, "PYDS"),

        			new Question("Which function loads array from file?",
        			    List.of("np.load()", "np.read()", "np.import()", "np.fileload()"), 0, "PYDS"),

        			new Question("Which function saves array to file?",
        			    List.of("np.save()", "np.store()", "np.dump()", "np.write()"), 0, "PYDS"),

        			new Question("Which function creates random normal distribution?",
        			    List.of("np.random.norm()", "np.random.gauss()", "np.random.normal()", "np.random.std()"), 2, "PYDS"),

        			new Question("Which attribute gives total number of elements?",
        			    List.of("size", "count", "length", "total"), 0, "PYDS"),

        			new Question("Which attribute gives bytes per element?",
        			    List.of("itemsize", "byte", "sizeof", "chunksize"), 0, "PYDS"),

        			new Question("Which function joins arrays along new axis?",
        			    List.of("np.merge()", "np.stack()", "np.newaxis()", "np.reshape()"), 1, "PYDS"),

        			new Question("Which function converts numpy array to list?",
        			    List.of("tolist()", "list()", "to_array()", "tolistarray()"), 0, "PYDS"),

        			new Question("Which indexing is valid in NumPy?",
        			    List.of("a(1)", "a.1", "a[1]", "a->1"), 2, "PYDS"),

        			new Question("Which function returns boolean array for condition?",
        			    List.of("np.filter()", "np.boolmap()", "np.where()", "np.map()"), 2, "PYDS"),

        			new Question("Which method extracts diagonal elements?",
        			    List.of("diag()", "np.diag()", "diagonal()", "extract_diag()"), 1, "PYDS"),
        			new Question("Which NumPy function performs element-wise comparison and returns a boolean array?",
        				    List.of("np.equal()", "np.compare()", "np.bool()", "np.logic()"), 0, "PYDS"),

        				new Question("Which function is used to create an array view without copying data?",
        				    List.of("np.copy()", "np.view()", "np.asarray()", "np.clone()"), 1, "PYDS"),

        				new Question("Which statement about np.copy() is true?",
        				    List.of("Creates a deep copy", "Creates a shallow copy", "Creates a reference", "Modifies original array"), 0, "PYDS"),

        				new Question("Which function broadcasts two arrays to a common shape?",
        				    List.of("np.shape()", "np.broadcast()", "np.match()", "np.align()"), 1, "PYDS"),

        				new Question("Which function returns memory address of array data?",
        				    List.of("a.address", "a.ptr()", "a.ctypes.data", "a.memory"), 2, "PYDS"),

        				new Question("Which NumPy function performs matrix determinant?",
        				    List.of("np.det()", "np.linalg.det()", "np.matrix.det()", "np.math.det()"), 1, "PYDS"),

        				new Question("Which function computes eigenvalues of a matrix?",
        				    List.of("np.linalg.eig()", "np.eigen()", "np.mat_eig()", "np.values()"), 0, "PYDS"),

        				new Question("Which function solves a system of linear equations?",
        				    List.of("np.solve()", "np.linalg.solve()", "np.lin.solve()", "np.matrix.solve()"), 1, "PYDS"),

        				new Question("np.linalg.inv() is used to compute?",
        				    List.of("Matrix inverse", "Matrix transpose", "Matrix rank", "Matrix sum"), 0, "PYDS"),

        				new Question("Which function computes QR decomposition?",
        				    List.of("np.decomp.qr()", "np.linalg.qr()", "np.qr()", "np.factor()"), 1, "PYDS"),

        				new Question("Which function finds Singular Value Decomposition (SVD)?",
        				    List.of("np.linalg.svd()", "np.decomp()", "np.matrix.svd()", "np.linalg.dec()"), 0, "PYDS"),

        				new Question("Which NumPy function returns matrix rank?",
        				    List.of("np.rank()", "np.linalg.rank()", "np.linalg.matrix_rank()", "np.rnk()"), 2, "PYDS"),

        				new Question("Which method returns the strides of a NumPy array?",
        				    List.of("a.steps", "a.strides", "a.walk()", "a.blocksize"), 1, "PYDS"),

        				new Question("The term 'broadcasting' refers to?",
        				    List.of("Expanding arrays to same shape", "Copying arrays", "Flattening arrays", "Aligning indexes"), 0, "PYDS"),

        				new Question("Which function tests element-wise a > b?",
        				    List.of("np.greater()", "np.more()", "np.higher()", "np.gt()"), 0, "PYDS"),

        				new Question("Which function stacks arrays along a new dimension?",
        				    List.of("np.vstack()", "np.hstack()", "np.stack()", "np.combine()"), 2, "PYDS"),

        				new Question("Which function splits array into multiple sub-arrays?",
        				    List.of("np.break()", "np.divide()", "np.split()", "np.partition()"), 2, "PYDS"),

        				new Question("Which function repeats array blocks?",
        				    List.of("np.block()", "np.repeat()", "np.tile()", "np.cluster()"), 2, "PYDS"),

        				new Question("Which function computes the Kronecker product?",
        				    List.of("np.matmul()", "np.dot()", "np.kron()", "np.tensorprod()"), 2, "PYDS"),

        				new Question("Which describes a view compared to a copy?",
        				    List.of("View shares memory", "View is slower", "View creates new memory", "View is immutable"), 0, "PYDS"),

        				new Question("Which attribute gives number of bytes consumed by array?",
        				    List.of("nbytes", "bytes", "size", "total_bytes"), 0, "PYDS"),

        				new Question("Which function converts array to Fortran-contiguous layout?",
        				    List.of("np.asfortranarray()", "np.fortran()", "np.layout('F')", "np.toF()"), 0, "PYDS"),

        				new Question("Which function flips array vertically?",
        				    List.of("np.vflip()", "np.flip()", "np.flipud()", "np.vertical()"), 2, "PYDS"),

        				new Question("Which function flips array horizontally?",
        				    List.of("np.fliplr()", "np.flip()", "np.rotate()", "np.hflip()"), 0, "PYDS"),

        				new Question("Which function rotates array 90 degrees?",
        				    List.of("np.rot()", "np.rotate()", "np.rot90()", "np.flip()"), 2, "PYDS"),

        				new Question("Which function checks if two arrays have same shape and elements?",
        				    List.of("np.array_equal()", "np.compare()", "np.same()", "np.equal_all()"), 0, "PYDS"),

        				new Question("Which NumPy function checks if any element is True?",
        				    List.of("np.any()", "np.some()", "np.check()", "np.boolany()"), 0, "PYDS"),

        				new Question("Which NumPy function checks if all elements are True?",
        				    List.of("np.all()", "np.every()", "np.alltrue()", "np.complete()"), 0, "PYDS"),

        				new Question("Which function returns sorted unique elements?",
        				    List.of("np.unique()", "np.sortunique()", "np.distinct()", "np.uniquesort()"), 0, "PYDS"),

        				new Question("Which function extracts lower triangle of matrix?",
        				    List.of("np.tril()", "np.low()", "np.lower()", "np.lowertri()"), 0, "PYDS"),

        				new Question("Which function extracts upper triangle of matrix?",
        				    List.of("np.toptri()", "np.upper()", "np.triu()", "np.triangle_upper()"), 2, "PYDS"),

        				new Question("Which function computes element-wise logical AND?",
        				    List.of("np.logical_and()", "np.and()", "np.bitwise_and()", "np.bool_and()"), 0, "PYDS"),

        				new Question("Which function computes bitwise AND?",
        				    List.of("np.logical()", "np.and()", "np.bitwise_and()", "np.booland()"), 2, "PYDS"),

        				new Question("Which function finds non-zero indexes?",
        				    List.of("np.where()", "np.nonzero()", "np.index()", "np.active()"), 1, "PYDS"),

        				new Question("Which NumPy function pads arrays?",
        				    List.of("np.pad()", "np.addpad()", "np.fillpad()", "np.buffer()"), 0, "PYDS"),

        				new Question("Which NumPy function computes histogram?",
        				    List.of("np.hist()", "np.histogram()", "np.bin()", "np.graph()"), 1, "PYDS"),

        				new Question("Which function returns cumulative max?",
        				    List.of("np.maximum.acc()", "np.cummax()", "np.maxsum()", "np.incmax()"), 1, "PYDS"),

        				new Question("Which function returns cumulative min?",
        				    List.of("np.cumlow()", "np.cummin()", "np.min_acc()", "np.lowcum()"), 1, "PYDS"),

        				new Question("Which function compresses array along an axis using boolean mask?",
        				    List.of("np.compress()", "np.where()", "np.mask()", "np.logical_compress()"), 0, "PYDS"),

        				new Question("Which function inserts values along axis?",
        				    List.of("np.put()", "np.insert()", "np.append()", "np.addaxis()"), 1, "PYDS"),

        				new Question("Which function removes elements from array?",
        				    List.of("np.cut()", "np.remove()", "np.delete()", "np.drop()"), 2, "PYDS"),

        				new Question("Which function finds gradient of array?",
        				    List.of("np.gradient()", "np.diff()", "np.derivative()", "np.change()"), 0, "PYDS"),

        				new Question("Which function computes differences between elements?",
        				    List.of("np.delta()", "np.diff()", "np.change()", "np.shift()"), 1, "PYDS"),

        				new Question("Which function rotates axes?",
        				    List.of("np.switch()", "np.rotate()", "np.swapaxes()", "np.flip()"), 2, "PYDS"),

        				new Question("Which function changes dimension order?",
        				    List.of("np.transpose()", "np.swap()", "np.reorder()", "np.axes()"), 0, "PYDS"),

        				new Question("Which function broadcasts shapes together?",
        				    List.of("np.common()", "np.merge()", "np.broadcast_shapes()", "np.unify()"), 2, "PYDS"),

        				new Question("Which NumPy object represents a buffer of binary data?",
        				    List.of("np.bytes()", "np.mem()", "np.ndarray()", "np.memmap()"), 3, "PYDS"),

        				new Question("np.linalg.norm() is used to compute?",
        				    List.of("Matrix inverse", "Vector norm", "Matrix determinant", "Eigenvalue"), 1, "PYDS")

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
        			    List.of("<b>", "<bold>", "<strong>", "Both 1 and 3"), 4, "Web-Development"),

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
        			    List.of("window.location.href", "document.URL", "window.URL", "Both 1 and 2"), 4, "Web-Development"),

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
        			    List.of("document.getElementsByClassName('class');", "document.getElementByClass('class');", "document.querySelector('.class');", "Both 1 and 3"), 4, "Web-Development"),

        			new Question("Which HTML element is used for template content?",
        			    List.of("<template>", "<placeholder>", "<content>", "<pattern>"), 1, "Web-Development"),

        			new Question("How do you make an element sticky?",
        			    List.of("position: sticky;", "position: fixed;", "sticky: true;", "float: sticky;"), 1, "Web-Development"),

        			new Question("How do you convert JSON string to object?",
        			    List.of("JSON.parse(string)", "JSON.stringify(object)", "string.toJSON()", "object.fromJSON(string)"), 1, "Web-Development"),

        			new Question("Which HTML element is used for canvas drawing?",
        			    List.of("<canvas>", "<draw>", "<graphics>", "<paint>"), 1, "Web-Development"),

        			new Question("How do you create a media query?",
        			    List.of("@media (max-width: 600px) {}", "@media screen and (max-width: 600px) {}", "@media max-width 600px {}", "Both 1 and 2"), 4, "Web-Development"),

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
    			new Question("Which statement is used to test a condition in Java?",
    				    List.of("if", "switch", "case", "loop"), 0, "Java-core"),

    				new Question("Which loop executes at least once regardless of condition?",
    				    List.of("for loop", "while loop", "do-while loop", "foreach loop"), 2, "Java-core"),

    				new Question("Which keyword exits the current loop immediately?",
    				    List.of("stop", "exit", "break", "end"), 2, "Java-core"),

    				new Question("Which keyword skips the current iteration of a loop?",
    				    List.of("skip", "continue", "break", "pass"), 1, "Java-core"),

    				new Question("Which of these is a valid switch statement expression type?",
    				    List.of("float", "double", "String", "long"), 2, "Java-core"),

    				new Question("Which block executes when no switch case matches?",
    				    List.of("else", "other", "default", "none"), 2, "Java-core"),

    				new Question("Which loop is best suited when the number of iterations is known?",
    				    List.of("while loop", "for loop", "do-while loop", "switch loop"), 1, "Java-core"),

    				new Question("Which operator is used for equality comparison?",
    				    List.of("=", "equals", "==", ">="), 2, "Java-core"),

    				new Question("What is the output of: if(false) {System.out.print(1);} else {System.out.print(2);}?",
    				    List.of("1", "2", "0", "Compilation error"), 1, "Java-core"),

    				new Question("What is the purpose of the else block?",
    				    List.of("Runs when condition is true", "Runs when condition is false", "Runs always", "Ends the loop"), 1, "Java-core"),

    				new Question("Which loop would you use to iterate through an array?",
    				    List.of("switch", "foreach", "jump", "select"), 1, "Java-core"),

    				new Question("Which keyword marks an infinite loop intentionally?",
    				    List.of("while(true)", "loop()", "for(endless)", "cycle"), 0, "Java-core"),

    				new Question("Which operator is logical AND?",
    				    List.of("&", "&&", "||", "^"), 1, "Java-core"),

    				new Question("Which operator is logical OR?",
    				    List.of("&&", "||", "&", "|"), 1, "Java-core"),

    				new Question("Which loop condition determines exit?",
    				    List.of("Loop counter", "Boolean expression", "Switch case", "Variable type"), 1, "Java-core"),

    				new Question("Which keyword forces immediate exit from switch?",
    				    List.of("stop", "exit", "break", "close"), 2, "Java-core"),

    				new Question("What is the starting index in most loops?",
    				    List.of("1", "0", "-1", "Depends on loop type"), 1, "Java-core"),

    				new Question("What will break do inside nested loops?",
    				    List.of("Exit all loops", "Exit inner loop only", "Restart outer loop", "Exit program"), 1, "Java-core"),

    				new Question("Which statement is used for decision making?",
    				    List.of("for", "switch", "if-else", "loop"), 2, "Java-core"),

    				new Question("Which condition evaluates first in if-else ladder?",
    				    List.of("else", "second if", "first if", "default"), 2, "Java-core"),

    				new Question("Which symbol denotes NOT operator?",
    				    List.of("&", "|", "!", "~"), 2, "Java-core"),

    				new Question("What does continue do inside a loop?",
    				    List.of("Ends loop", "Skips to next iteration", "Restarts program", "Stops JVM"), 1, "Java-core"),

    				new Question("Which part of for loop runs after each iteration?",
    				    List.of("Update expression", "Condition", "Initialization", "Return"), 0, "Java-core"),

    				new Question("Which part of for loop checks loop termination?",
    				    List.of("Initialization", "Condition", "Update", "Body"), 1, "Java-core"),

    				new Question("Which part of for loop runs first?",
    				    List.of("Update", "Condition", "Initialization", "Break"), 2, "Java-core"),

    				new Question("Which code creates an infinite loop?",
    				    List.of("for(int i=0;i<10;i++)", "while(true)", "do{}while(false)", "if(true)"), 1, "Java-core"),

    				new Question("Which statement handles multiple fixed values?",
    				    List.of("if", "else", "switch", "continue"), 2, "Java-core"),

    				new Question("Can switch work with char type?",
    				    List.of("Yes", "No", "Only in Java 8+", "Only static char"), 0, "Java-core"),

    				new Question("Which expression is valid inside for loop?",
    				    List.of("for(;;)", "for()", "for(endless)", "for(loop)"), 0, "Java-core"),

    				new Question("Which statement returns control to caller method?",
    				    List.of("exit", "return", "stop", "break"), 1, "Java-core"),

    				new Question("Which loop guarantees at least one execution?",
    				    List.of("for", "while", "do-while", "foreach"), 2, "Java-core"),

    				new Question("Which block is optional in if-else?",
    				    List.of("if", "else", "Loop counter", "Condition"), 1, "Java-core"),

    				new Question("Which is evaluated only when previous if condition fails?",
    				    List.of("switch", "else-if", "default", "case"), 1, "Java-core"),

    				new Question("Which symbols denote conditional operator?",
    				    List.of("?:", "??", "::", "@@"), 0, "Java-core"),

    				new Question("What does i++ do?",
    				    List.of("Decrements i", "Increments i", "Multiplies i", "Divides i"), 1, "Java-core"),

    				new Question("Which loop is used to iterate through collections?",
    				    List.of("while", "for-each", "switch", "jump"), 1, "Java-core"),

    				new Question("Which operator compares both value and type?",
    				    List.of("=", "!=", "==", "==="), 2, "Java-core"),

    				new Question("What is the output of: while(false){System.out.println(\"A\");}?",
    				    List.of("A", "Compilation error", "No output", "Runs infinitely"), 2, "Java-core"),

    				new Question("Which variable controls loop progress?",
    				    List.of("static variable", "loop counter", "switch label", "return value"), 1, "Java-core"),

    				new Question("Which statement ends only the current case.",
    				    List.of("stop", "break", "return", "pass"), 1, "Java-core"),

    				new Question("Which keyword is used in switch to define options?",
    				    List.of("case", "if", "option", "check"), 0, "Java-core"),

    				new Question("What will while(i<0) execute?",
    				    List.of("Always", "Never if i>=0", "Twice", "Compiles but errors"), 1, "Java-core"),

    				new Question("Which loop allows skipping initialization?",
    				    List.of("for loop", "while loop", "do-while loop", "if-else"), 0, "Java-core"),

    				new Question("Which loop continues until condition becomes false?",
    				    List.of("if", "while", "switch", "case"), 1, "Java-core"),

    				new Question("Which statement tests multiple ranges?",
    				    List.of("switch", "if-else", "break", "continue"), 1, "Java-core"),

    				new Question("Which case ends without break?",
    				    List.of("fall-through", "exit-case", "next-case", "finish-case"), 0, "Java-core"),

    				new Question("Which operator inverts boolean value?",
    				    List.of("&", "|", "!", "%"), 2, "Java-core"),

    				new Question("Which loop syntax is correct?",
    				    List.of("for(i=0;i<5;i++)", "for i<5()", "loop(i<5)", "for:loop"), 0, "Java-core"),
    				new Question("Which logical operator returns true only if both conditions are true?",
    					    List.of("||", "&&", "&", "!"), 1, "Java-core"),

    					new Question("Which operator is used for NOT equal comparison?",
    					    List.of("!=", "==", "=", "<>"), 0, "Java-core"),
    					
    					new Question("Which keyword is used to prevent a method from being overridden in Java?",
    					        List.of("static", "final", "private", "protected"), 1, "Java-core"),


    					new Question("Which loop checks the condition before executing the block?",
    					    List.of("do-while", "for", "switch", "if"), 1, "Java-core"),
    					new Question("Which method is used to convert a string to an integer in Java?",
    					        List.of("Integer.parseInt()", "String.toInt()", "Integer.toString()", "parse.Int()"), 0, "Java-core"),

    					new Question("Which operator is used to compare two object references in Java?",
    					        List.of("equals()", "==", "compare()", "compareTo()"), 1, "Java-core"),


    					new Question("Which keyword is used to define an alternative condition in if block?",
    					    List.of("elseif", "else-if", "elif", "else if"), 1, "Java-core"),

    					new Question("Which statement inside switch must have a constant value?",
    					    List.of("case", "else", "if", "default"), 0, "Java-core"),

    					new Question("Which loop is best suited for reading input until user stops?",
    					    List.of("for", "while", "switch", "case"), 1, "Java-core"),

    					new Question("Which operator is used in ternary operations?",
    					    List.of("?:", "::", "??", "::?"), 0, "Java-core"),

    					new Question("In which loop can initialization be optional?",
    					    List.of("while", "do-while", "for", "switch"), 2, "Java-core"),

    					new Question("Which symbol is used for OR logical operation?",
    					    List.of("&&", "||", "!", "^"), 1, "Java-core"),

    					new Question("Which statement is mandatory in a switch block?",
    					    List.of("case", "default", "break", "none"), 3, "Java-core"),

    					new Question("Which operator checks if both conditions are false?",
    					    List.of("!", "||", "&&", "=="), 1, "Java-core"),

    					new Question("Which block executes only if if-condition is false?",
    					    List.of("else", "switch", "default", "case"), 0, "Java-core"),

    					new Question("What does 'break' inside a switch do?",
    					    List.of("Ends switch", "Skips next case", "Exits program", "Restarts loop"), 0, "Java-core"),

    					new Question("Which loop is commonly used for menu-driven programs?",
    					    List.of("for", "switch", "do-while", "foreach"), 2, "Java-core"),

    					new Question("Which loop is better for reading a file until EOF?",
    					    List.of("for", "while", "switch", "if"), 1, "Java-core"),

    					new Question("What is true about nested if statements?",
    					    List.of("Not allowed", "Allowed", "Cause compile error", "Execute in parallel"), 1, "Java-core"),

    					new Question("Which operator checks if two values are unequal?",
    					    List.of("==", "!=", "<=", "="), 1, "Java-core"),

    					new Question("Which is a valid switch data type?",
    					    List.of("boolean", "String", "float", "double"), 1, "Java-core"),

    					new Question("What happens if break is missing in a switch case?",
    					    List.of("Compilation error", "Fall-through", "Exit program", "Restart JVM"), 1, "Java-core"),

    					new Question("Which operator returns true if any one of the conditions is true?",
    					    List.of("&&", "||", "==", "!="), 1, "Java-core"),

    					new Question("Which keyword is used to continue to the next loop cycle?",
    					    List.of("jump", "exit", "continue", "skip"), 2, "Java-core"),

    					new Question("In for loop, which part is optional?",
    					    List.of("Initialization", "Condition", "Update", "All of these"), 3, "Java-core"),

    					new Question("Which operator is used to compare values?",
    					    List.of("=", "==", "===", "<"), 1, "Java-core"),

    					new Question("Which is a valid if syntax?",
    					    List.of("if condition {}", "if (condition) {}", "if:condition{}", "if=>{}"), 1, "Java-core"),

    					new Question("Which loop executes until a condition becomes false?",
    					    List.of("switch", "for", "if", "case"), 1, "Java-core"),

    					new Question("Which statement evaluates multiple conditions sequentially?",
    					    List.of("switch-case", "for-loop", "if-else-if ladder", "break-case"), 2, "Java-core"),

    					new Question("Which is the entry-controlled loop?",
    					    List.of("do-while", "foreach", "while", "switch"), 2, "Java-core"),

    					new Question("Which block is optional in switch-case?",
    					    List.of("case", "break", "default", "switch"), 2, "Java-core"),

    					new Question("Which operator is used for short-circuit AND?",
    					    List.of("&", "&&", "|", "||"), 1, "Java-core"),

    					new Question("Which statement is executed regardless of all conditions?",
    					    List.of("default", "case", "else", "break"), 0, "Java-core"),

    					new Question("Which loop is suitable for indefinite repetitions?",
    					    List.of("for", "while", "switch", "case"), 1, "Java-core"),

    					new Question("Which operator negates a boolean value?",
    					    List.of("!", "~", "-", "&"), 0, "Java-core"),

    					new Question("What does 'i--' do?",
    					    List.of("Increments i", "Decrements i", "Multiplies i", "Assigns i to zero"), 1, "Java-core"),

    					new Question("Which operator checks relational comparison?",
    					    List.of("++", "--", "<=", "%"), 2, "Java-core"),

    					new Question("Which keyword is used inside loop to end its execution?",
    					    List.of("finish", "stop", "break", "exit"), 2, "Java-core"),

    					new Question("Which statement chooses between multiple fixed values?",
    					    List.of("if", "switch", "else", "while"), 1, "Java-core"),

    					new Question("Which operator is used for XOR?",
    					    List.of("&", "~", "^", "|"), 2, "Java-core"),

    					new Question("Which operator checks greater than?",
    					    List.of("<", "==", ">", "<="), 2, "Java-core"),

    					new Question("Which loop condition executes zero or more times?",
    					    List.of("do-while", "while", "switch", "case"), 1, "Java-core"),

    					new Question("Which loop condition executes one or more times?",
    					    List.of("do-while", "while", "for", "foreach"), 0, "Java-core"),

    					new Question("Which loop type allows multiple variables in initialization?",
    					    List.of("for", "while", "switch", "do-while"), 0, "Java-core"),

    					new Question("Which part of for loop is executed after each iteration?",
    					    List.of("Initialization", "Condition check", "Update expression", "Break"), 2, "Java-core"),

    					new Question("Which operator verifies less than?",
    					    List.of("<", ">", "!=", ">="), 0, "Java-core"),

    					new Question("What is required in for loop condition?",
    					    List.of("Integer", "Boolean expression", "String", "Float"), 1, "Java-core"),

    					new Question("Which statement stops loop execution?",
    					    List.of("continue", "break", "next", "switch"), 1, "Java-core"),

    					new Question("Which allows executing a block when no if-condition is true?",
    					    List.of("else", "switch", "default", "break"), 0, "Java-core"),

    					new Question("Which statement supports fall-through behavior?",
    					    List.of("if", "while", "switch-case", "for"), 2, "Java-core"),

    					new Question("Which loop structure contains initialization, condition, update in one line?",
    					    List.of("for", "while", "do-while", "foreach"), 0, "Java-core"),

    					new Question("Which statement is evaluated only when the previous condition fails?",
    					    List.of("if", "else-if", "switch", "continue"), 1, "Java-core")


        			
            ));

        		
        		courseQuestions.put("C-C++", List.of(
        			    
        				new Question("Which keyword is used to define a class in C++?",
        					    List.of("object", "class", "structure", "type"), 1, "C-C++"),

        					new Question("What is an instance of a class called?",
        					    List.of("method", "object", "module", "package"), 1, "C-C++"),

        					new Question("Which feature binds data and functions together?",
        					    List.of("Inheritance", "Encapsulation", "Abstraction", "Polymorphism"), 1, "C-C++"),

        					new Question("Which concept allows using the same function name with different parameters?",
        					    List.of("Overloading", "Overriding", "Shadowing", "Inline function"), 0, "C-C++"),

        					new Question("Which keyword is used to inherit a class in C++?",
        					    List.of("inherits", "extends", "public", "base"), 2, "C-C++"),

        					new Question("Which is invoked when an object is created?",
        					    List.of("Destructor", "Constructor", "Virtual function", "Template"), 1, "C-C++"),

        					new Question("Which symbol represents scope resolution?",
        					    List.of("::", "->", ".", ":"), 0, "C-C++"),

        					new Question("Which function automatically destroys an object?",
        					    List.of("Destructor", "Constructor", "Free()", "Delete()"), 0, "C-C++"),

        					new Question("Which access specifier allows access only inside the class?",
        					    List.of("public", "private", "protected", "global"), 1, "C-C++"),

        					new Question("Which access specifier is used for inheritance chain?",
        					    List.of("public", "global", "friend", "virtual"), 0, "C-C++"),

        					new Question("What is a class?",
        					    List.of("Variable", "Object", "User-defined data type", "Function"), 2, "C-C++"),

        					new Question("Which function has the same name as the class?",
        					    List.of("Constructor", "Destructor", "Getter", "Setter"), 0, "C-C++"),

        					new Question("Which operator is used to access class members?",
        					    List.of(".", ":", "::", "->"), 0, "C-C++"),

        					new Question("Which operator accesses members using pointer object?",
        					    List.of("::", ".", "->", ":"), 2, "C-C++"),

        					new Question("Which keyword prevents inheritance?",
        					    List.of("stop", "final", "sealed", "private"), 1, "C-C++"),

        					new Question("Which keyword grants access to private members?",
        					    List.of("protected", "friend", "virtual", "inline"), 1, "C-C++"),

        					new Question("Which concept hides internal details?",
        					    List.of("Encapsulation", "Abstraction", "Polymorphism", "Composition"), 1, "C-C++"),

        					new Question("C++ supports which type of inheritance?",
        					    List.of("Single only", "Multiple only", "Hybrid", "Single, Multiple, Multilevel"), 3, "C-C++"),

        					new Question("Which method is called when object goes out of scope?",
        					    List.of("Destructor", "Constructor", "Overloaded operator", "Finalizer"), 0, "C-C++"),

        					new Question("Which symbol represents pointer to member access?",
        					    List.of("->", ".*", "*.", "::"), 1, "C-C++"),

        					new Question("Which type of function is declared with virtual keyword?",
        					    List.of("Inline", "Abstract", "Virtual", "Static"), 2, "C-C++"),

        					new Question("Which OOP concept allows creating new class from existing class?",
        					    List.of("Polymorphism", "Encapsulation", "Inheritance", "Abstraction"), 2, "C-C++"),

        					new Question("Which is used for dynamic memory allocation?",
        					    List.of("malloc()", "alloc()", "new", "create()"), 2, "C-C++"),

        					new Question("Which is the opposite of 'new'?",
        					    List.of("destroy", "free", "delete", "remove"), 2, "C-C++"),

        					new Question("Which method cannot return a value?",
        					    List.of("Constructor", "Regular method", "Static method", "Friend function"), 0, "C-C++"),

        					new Question("Which cannot be inherited?",
        					    List.of("Private members", "Public members", "Protected members", "Constructors"), 3, "C-C++"),

        					new Question("Which defines a blueprint for objects?",
        					    List.of("Function", "Namespace", "Class", "Header"), 2, "C-C++"),

        					new Question("Which method is used to initialize data members?",
        					    List.of("Destructor", "Constructor", "Operator", "Macro"), 1, "C-C++"),

        					new Question("Which C++ feature enables runtime method binding?",
        					    List.of("Static binding", "Function overloading", "Virtual functions", "Inline functions"), 2, "C-C++"),

        					new Question("Which keyword is used to reuse class methods?",
        					    List.of("inherit", "extends", "public", "virtual"), 3, "C-C++"),

        					new Question("Which operator can be overloaded?",
        					    List.of("+", "=", "::", "."), 0, "C-C++"),

        					new Question("Which function cannot be virtual?",
        					    List.of("Destructor", "Constructor", "Member function", "Override function"), 1, "C-C++"),

        					new Question("What is an abstract class?",
        					    List.of("Class with no functions", "Class with at least one pure virtual function", "Class with objects", "Class with destructor"), 1, "C-C++"),

        					new Question("Which is used to declare pure virtual function?",
        					    List.of("= 1", "= 0", "= null", "virtual only"), 1, "C-C++"),

        					new Question("Which type of inheritance has one base and two derived classes?",
        					    List.of("Hierarchical", "Multiple", "Hybrid", "Multilevel"), 0, "C-C++"),

        					new Question("What is function overloading?",
        					    List.of("Same name, different parameters", "Same name, same parameters", "Different classes", "Multiple return types only"), 0, "C-C++"),

        					new Question("What keyword is used for multiple inheritance?",
        					    List.of("base", "extends", "public", "multiple"), 2, "C-C++"),

        					new Question("Which allows object-to-object copy?",
        					    List.of("Copy constructor", "Destructor", "Virtual method", "Static method"), 0, "C-C++"),

        					new Question("Which values are private by default in C++ classes?",
        					    List.of("Class members", "Struct members", "Namespace members", "Global variables"), 0, "C-C++"),

        					new Question("Which keyword restricts method modification?",
        					    List.of("static", "final", "const", "mutable"), 2, "C-C++"),

        					new Question("Which operator creates object dynamically?",
        					    List.of("new", "malloc", "alloc", "create"), 0, "C-C++"),

        					new Question("What is a destructor identifier?",
        					    List.of("~ClassName()", "ClassName()", "!ClassName()", "deleteClass()"), 0, "C-C++"),

        					new Question("Which cannot be overloaded?",
        					    List.of(".", "::", "->", "[]"), 0, "C-C++"),

        					new Question("Which method copies data from one object to another?",
        					    List.of("Constructor", "Copy constructor", "Destructor", "Static constructor"), 1, "C-C++"),

        					new Question("Which allows same operation on different objects?",
        					    List.of("Encapsulation", "Polymorphism", "Abstraction", "Inheritance"), 1, "C-C++"),

        					new Question("Which operator is used in inheritance?",
        					    List.of("::", ":", "->", "public/private/protected"), 3, "C-C++"),

        					new Question("Which class cannot be instantiated?",
        					    List.of("Static class", "Abstract class", "Base class", "Friend class"), 1, "C-C++"),

        					new Question("Which concept allows hiding implementation details?",
        					    List.of("Abstraction", "Polymorphism", "Inheritance", "Overloading"), 0, "C-C++"),

        					new Question("Which object-oriented concept means many forms?",
        					    List.of("Encapsulation", "Polymorphism", "Abstraction", "Static binding"), 1, "C-C++"),
        					new Question("Which feature allows multiple functions with the same name but different parameters in C++?",
        					        List.of("Encapsulation", "Abstraction", "Function Overloading", "Operator Overloading"), 2, "C-C++"),

        					new Question("Which OOP concept is implemented using virtual functions?",
        					        List.of("Compile-time polymorphism", "Runtime polymorphism", "Encapsulation", "Abstraction"), 1, "C-C++"),

        					new Question("Which access specifier makes class members accessible only within the same class?",
        					        List.of("public", "protected", "private", "global"), 2, "C-C++"),

        					new Question("Which symbol is used to define scope resolution in C++?",
        					        List.of("::", "->", ".", ":"), 0, "C-C++"),

        					new Question("What type of inheritance forms a diamond problem in C++?",
        					        List.of("Single", "Hybrid", "Multiple", "Multilevel"), 2, "C-C++"),

        					new Question("Which keyword prevents a class from being inherited?",
        					        List.of("stop", "sealed", "final", "closed"), 2, "C-C++"),

        					new Question("Which function is called automatically when an object goes out of scope?",
        					        List.of("constructor", "destructor", "initializer", "eraser"), 1, "C-C++"),

        					new Question("Which constructor is invoked when an object is copied?",
        					        List.of("Default constructor", "Copy constructor", "Move constructor", "Conversion constructor"), 1, "C-C++"),

        					new Question("Which keyword is used to allocate memory dynamically in C++?",
        					        List.of("alloc", "malloc", "new", "create"), 2, "C-C++"),

        					new Question("Which operator must be overloaded to use objects with cout?",
        					        List.of(">>", "<<", "==", "()"), 1, "C-C++"),

        					new Question("What is used to access members of an object when using a pointer?",
        					        List.of(".", "::", "->", ":"), 2, "C-C++"),

        					new Question("Which method is used to free memory allocated with new?",
        					        List.of("delete", "free", "destroy", "dispose"), 0, "C-C++"),

        					new Question("Which class is used as a base class for all exceptions in C++?",
        					        List.of("std::exception", "std::error", "std::runtime", "base_error"), 0, "C-C++"),

        					new Question("Which concept hides internal details and exposes essential features?",
        					        List.of("Encapsulation", "Abstraction", "Polymorphism", "Overloading"), 1, "C-C++"),

        					new Question("Which keyword is used to call a base class constructor?",
        					        List.of("parent", "base", "super", "None (use initializer list)"), 3, "C-C++"),

        					new Question("Which type of inheritance involves one base class and multiple derived classes?",
        					        List.of("Hierarchical", "Hybrid", "Multiple", "Multilevel"), 0, "C-C++"),

        					new Question("Which keyword is used to define an abstract class in C++?",
        					        List.of("abstract", "virtual", "pure", "sealed"), 1, "C-C++"),

        					new Question("Which statement creates a constant object?",
        					        List.of("const obj;", "const Class obj;", "Class const obj;", "Both B and C"), 3, "C-C++"),

        					new Question("Which member function cannot be overloaded?",
        					        List.of("main()", "constructors", "destructors", "static functions"), 2, "C-C++"),

        					new Question("What is used to implement late binding?",
        					        List.of("Function overloading", "Templates", "Virtual functions", "Friend functions"), 2, "C-C++"),

        					new Question("Which keyword allows access to private members of a class?",
        					        List.of("friend", "protected", "global", "expose"), 0, "C-C++"),

        					new Question("A class inside another class is called?",
        					        List.of("Inner class", "Nested class", "Derived class", "Composite class"), 1, "C-C++"),

        					new Question("Which function is used to overload the assignment operator?",
        					        List.of("operator()", "operator=", "operator->", "operator=="), 1, "C-C++"),

        					new Question("Which type of constructor takes no parameters?",
        					        List.of("Default", "Parameterised", "Copy", "Inline"), 0, "C-C++"),

        					new Question("When does a copy constructor take place?",
        					        List.of("Object creation", "Object assignment", "Passing object by value", "Destructor call"), 2, "C-C++"),

        					new Question("Which keyword prevents overriding?",
        					        List.of("nooverride", "stop", "final", "override"), 2, "C-C++"),

        					new Question("Which operator cannot be overloaded?",
        					        List.of("=", "::", "[]", "()"), 1, "C-C++"),

        					new Question("Which class member is shared by all objects?",
        					        List.of("static", "private", "public", "constant"), 0, "C-C++"),

        					new Question("Which principle binds data and methods together?",
        					        List.of("Abstraction", "Inheritance", "Encapsulation", "Polymorphism"), 2, "C-C++"),

        					new Question("Which is the default access specifier for class members?",
        					        List.of("protected", "public", "private", "internal"), 2, "C-C++"),

        					new Question("Which OOP concept links parent and child classes?",
        					        List.of("Abstraction", "Encapsulation", "Inheritance", "Polymorphism"), 2, "C-C++"),

        					new Question("Which function allocates contiguous memory in C++?",
        					        List.of("new[]", "malloc()", "calloc()", "operator new"), 0, "C-C++"),

        					new Question("What is the type of 'this' pointer inside a class?",
        					        List.of("Object", "Pointer to object", "Address", "Constant pointer"), 3, "C-C++"),

        					new Question("A destructor must have which prefix?",
        					        List.of("~", "@", "#", "$"), 0, "C-C++"),

        					new Question("Which concept allows converting one class type to another?",
        					        List.of("Casting operators", "Friend functions", "Static members", "Inline expansion"), 0, "C-C++"),

        					new Question("Which function is called first when an object is created?",
        					        List.of("setup()", "constructor", "initializer", "start()"), 1, "C-C++"),

        					new Question("Which inheritance type forms a hierarchical tree?",
        					        List.of("Multiple", "Multilevel", "Hierarchical", "Hybrid"), 2, "C-C++"),

        					new Question("Which function cannot be virtual?",
        					        List.of("Constructors", "Destructors", "Member functions", "None"), 0, "C-C++"),

        					new Question("Which cast is the safest in C++ OOP?",
        					        List.of("reinterpret_cast", "const_cast", "static_cast", "dynamic_cast"), 3, "C-C++"),

        					new Question("Which operators are automatically available for classes without overloading?",
        					        List.of("=", "()", "->", "<<"), 0, "C-C++"),

        					new Question("Which concept supports code reusability?",
        					        List.of("Inheritance", "Polymorphism", "Abstraction", "Encapsulation"), 0, "C-C++"),

        					new Question("Which operator allocates memory but does NOT call constructors?",
        					        List.of("new", "malloc()", "calloc()", "operator new"), 1, "C-C++"),
        					new Question("Which type of function cannot be declared as virtual in C++?",
        					        List.of("Destructor", "Constructor", "Member function", "Operator function"), 1, "C-C++"),

        					new Question("Which keyword is used to resolve ambiguity during multiple inheritance?",
        					        List.of("resolve", "scope", "virtual", "link"), 2, "C-C++"),


        					new Question("Which feature enables one interface but multiple implementations?",
        					        List.of("Encapsulation", "Polymorphism", "Inheritance", "Abstraction"), 1, "C-C++"),

        					new Question("What does overriding require?",
        					        List.of("Different return type", "Same signature", "More parameters", "Static keyword"), 1, "C-C++"),

        					new Question("Which cannot be inherited?",
        					        List.of("Constructors", "Methods", "Variables", "Protected members"), 0, "C-C++"),

        					new Question("Which operator returns the size of an object?",
        					        List.of("sizeof", "lengthof", "countof", "measure"), 0, "C-C++"),

        					new Question("Which method is used to initialize constant data members?",
        					        List.of("constructor", "init()", "initializer list", "setup()"), 2, "C-C++"),

        					new Question("What type of function accesses both private and protected members of two classes?",
        					        List.of("Inline", "Virtual", "Friend", "Template"), 2, "C-C++"),

        					new Question("A class that contains only pure virtual functions is called?",
        					        List.of("Static class", "Abstract class", "Concrete class", "Friend class"), 1, "C-C++")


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
