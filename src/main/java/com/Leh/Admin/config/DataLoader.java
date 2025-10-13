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
        	    new Question("What is a lambda expression in Java?",
        	        List.of("Anonymous function", "Named function", "Static method", "Constructor"), 0, "ADJV"),

        	    new Question("What is the purpose of Optional class?",
        	        List.of("To handle null values", "For mathematical operations", "For string manipulation", "For file handling"), 0, "ADJV"),

        	    new Question("What is stream pipeline in Java?",
        	        List.of("Sequence of stream operations", "File stream", "Network stream", "Byte stream"), 1, "ADJV"),

        	    new Question("What is method reference in Java 8?",
        	        List.of(":: operator", "-> operator", ". operator", "=> operator"), 1, "ADJV"),

        	    new Question("What is the difference between map() and flatMap()?",
        	        List.of("map transforms, flatMap transforms and flattens", "Both are same", "map flattens", "flatMap only transforms"), 2, "ADJV"),

        	    new Question("What is CompletableFuture in Java?",
        	        List.of("For asynchronous programming", "For synchronous programming", "For file operations", "For database operations"), 2, "ADJV"),

        	    new Question("What is the purpose of @FunctionalInterface?",
        	        List.of("Indicates functional interface", "Makes interface abstract", "Creates lambda", "Prevents inheritance"), 3, "ADJV"),

        	    new Question("What is type inference in Java?",
        	        List.of("Compiler infers type", "Manual type declaration", "Runtime type checking", "Dynamic typing"), 3, "ADJV"),

        	    new Question("What is the diamond operator in generics?",
        	        List.of("<> for type inference", "** for exponentiation", "-> for lambda", ":: for method reference"), 0, "ADJV"),

        	    new Question("What is type erasure in generics?",
        	        List.of("Type info removed at runtime", "Type info kept at runtime", "Compile-time checking", "Runtime checking"), 1, "ADJV"),

        	    new Question("What is wildcard in generics?",
        	        List.of("? for unknown type", "* for all types", "& for multiple types", "# for specific type"), 1, "ADJV"),

        	    new Question("What is bounded wildcard?",
        	        List.of("? extends/super Type", "? only", "? any", "? static"), 2, "ADJV"),

        	    new Question("What is annotation in Java?",
        	        List.of("Metadata about code", "Comment", "Documentation", "Variable declaration"), 2, "ADJV"),

        	    new Question("What is @Override annotation?",
        	        List.of("Indicates method overriding", "Indicates overloading", "Creates new method", "Deletes method"), 3, "ADJV"),

        	    new Question("What is @Deprecated annotation?",
        	        List.of("Marks obsolete code", "Marks new code", "Marks private code", "Marks static code"), 3, "ADJV"),

        	    new Question("What is custom annotation?",
        	        List.of("User-defined annotation", "Built-in annotation", "System annotation", "Compiler annotation"), 0, "ADJV"),

        	    new Question("What is retention policy of annotation?",
        	        List.of("How long annotation is retained", "Where annotation is used", "Who can use annotation", "When annotation is created"), 1, "ADJV"),

        	    new Question("What is module system in Java?",
        	        List.of("JPMS for modularity", "Package system", "Class system", "Interface system"), 1, "ADJV"),

        	    new Question("What is module-info.java?",
        	        List.of("Module declaration file", "Package declaration", "Class declaration", "Interface declaration"), 2, "ADJV"),

        	    new Question("What is requires in module?",
        	        List.of("Declares dependency", "Exports package", "Opens package", "Provides service"), 2, "ADJV"),

        	    new Question("What is exports in module?",
        	        List.of("Makes package available", "Hides package", "Requires package", "Uses package"), 3, "ADJV"),

        	    new Question("What is the purpose of var keyword?",
        	        List.of("Local variable type inference", "Global variable", "Constant variable", "Static variable"), 3, "ADJV"),

        	    new Question("What is pattern matching for instanceof?",
        	        List.of("Simplifies type checking", "Complex type checking", "Runtime checking", "Compile-time checking"), 0, "ADJV"),

        	    new Question("What is text blocks in Java?",
        	        List.of("Multi-line strings", "Single-line strings", "Character arrays", "Byte arrays"), 0, "ADJV"),

        	    new Question("What is record in Java?",
        	        List.of("Immutable data carrier", "Mutable data class", "Abstract class", "Interface"), 1, "ADJV"),

        	    new Question("What is sealed class in Java?",
        	        List.of("Restricts inheritance", "Allows all inheritance", "Prevents all inheritance", "Dynamic inheritance"), 1, "ADJV"),

        	    new Question("What is the purpose of permits keyword?",
        	        List.of("Specifies allowed subclasses", "Prevents subclasses", "Allows all subclasses", "Creates subclasses"), 2, "ADJV"),

        	    new Question("What is interface evolution?",
        	        List.of("Adding methods to interface", "Removing methods", "Changing methods", "Deleting interface"), 2, "ADJV"),

        	    new Question("What is default method in interface?",
        	        List.of("Provides implementation", "Abstract method", "Static method", "Private method"), 3, "ADJV"),

        	    new Question("What is static method in interface?",
        	        List.of("Method with implementation", "Abstract method", "Default method", "Private method"), 3, "ADJV"),

        	    new Question("What is private method in interface?",
        	        List.of("Helper method in interface", "Public method", "Protected method", "Abstract method"), 0, "ADJV"),

        	    new Question("What is the purpose of Collectors class?",
        	        List.of("Utility methods for streams", "Collection classes", "Array utilities", "String utilities"), 0, "ADJV"),

        	    new Question("What is groupingBy collector?",
        	        List.of("Groups elements by classifier", "Filters elements", "Maps elements", "Sorts elements"), 1, "ADJV"),

        	    new Question("What is partitioningBy collector?",
        	        List.of("Partitions by predicate", "Groups by key", "Sorts by comparator", "Filters by condition"), 1, "ADJV"),

        	    new Question("What is method reference types?",
        	        List.of("Static, instance, constructor", "Only static", "Only instance", "Only constructor"), 2, "ADJV"),

        	    new Question("What is constructor reference?",
        	        List.of("ClassName::new", "ClassName()", "new ClassName", "ClassName.create"), 2, "ADJV"),

        	    new Question("What is the purpose of Predicate interface?",
        	        List.of("Represents boolean function", "Represents supplier", "Represents consumer", "Represents function"), 3, "ADJV"),

        	    new Question("What is Function interface?",
        	        List.of("Represents function T->R", "Represents supplier", "Represents consumer", "Represents predicate"), 3, "ADJV"),

        	    new Question("What is Consumer interface?",
        	        List.of("Accepts input, returns void", "Returns output", "Tests condition", "Supplies value"), 0, "ADJV"),

        	    new Question("What is Supplier interface?",
        	        List.of("Supplies values", "Consumes values", "Tests values", "Transforms values"), 0, "ADJV"),

        	    new Question("What is UnaryOperator interface?",
        	        List.of("Function where input=output", "Function input!=output", "Consumer", "Supplier"), 1, "ADJV"),

        	    new Question("What is BinaryOperator interface?",
        	        List.of("Function with two same inputs", "Function with different inputs", "Consumer with two inputs", "Supplier with output"), 1, "ADJV"),

        	    new Question("What is parallel stream?",
        	        List.of("Executes operations in parallel", "Executes sequentially", "Single-threaded", "Blocking operations"), 2, "ADJV"),

        	    new Question("What is the purpose of ForkJoinPool?",
        	        List.of("For parallel processing", "For sequential processing", "For file I/O", "For networking"), 2, "ADJV"),

        	    new Question("What is work-stealing algorithm?",
        	        List.of("Idle threads steal work", "All threads share work", "Single thread does all work", "No work sharing"), 3, "ADJV"),

        	    new Question("What is CompletableFuture.supplyAsync()?",
        	        List.of("Runs task asynchronously", "Runs synchronously", "Blocks thread", "Cancels task"), 3, "ADJV"),

        	    new Question("What is thenApply() in CompletableFuture?",
        	        List.of("Transforms result", "Consumes result", "Supplies result", "Handles exception"), 0, "ADJV"),

        	    new Question("What is thenAccept() in CompletableFuture?",
        	        List.of("Consumes result", "Transforms result", "Supplies result", "Composes futures"), 0, "ADJV"),

        	    new Question("What is exceptionally() in CompletableFuture?",
        	        List.of("Handles exceptions", "Transforms result", "Consumes result", "Supplies result"), 1, "ADJV"),

        	    new Question("What is CompletableFuture.allOf()?",
        	        List.of("Waits for all futures", "Waits for any future", "Cancels all futures", "Completes any future"), 1, "ADJV"),
        	    new Question("What is the Java Memory Model?",
        	            List.of("Specification for thread interaction", "Garbage collection algorithm", "Heap memory structure", "Stack memory management"), 0, "ADJV"),

        	        new Question("What is happens-before relationship?",
        	            List.of("Memory visibility guarantee", "Thread execution order", "Method invocation order", "Class loading order"), 0, "ADJV"),

        	        new Question("What is the purpose of synchronized keyword?",
        	            List.of("Prevents race conditions", "Improves performance", "Reduces memory usage", "Speeds up execution"), 1, "ADJV"),

        	        new Question("What is reentrant synchronization?",
        	            List.of("Same thread can reacquire lock", "Different threads share lock", "Lock cannot be reacquired", "Automatic lock release"), 1, "ADJV"),

        	        new Question("What is intrinsic lock in Java?",
        	            List.of("Monitor lock on object", "External lock", "Database lock", "File lock"), 2, "ADJV"),

        	        new Question("What is lock contention?",
        	            List.of("Multiple threads competing for lock", "Single thread holding lock", "No threads using lock", "Lock is available"), 2, "ADJV"),

        	        new Question("What is deadlock in Java?",
        	            List.of("Circular wait for resources", "Single thread blocking", "All threads running", "No threads waiting"), 3, "ADJV"),

        	        new Question("What is livelock in Java?",
        	            List.of("Threads keep retrying but make no progress", "Threads are blocked", "Threads are sleeping", "Threads are terminated"), 3, "ADJV"),

        	        new Question("What is thread starvation?",
        	            List.of("Thread never gets CPU time", "Thread gets too much CPU", "Thread is terminated", "Thread is sleeping"), 0, "ADJV"),

        	        new Question("What is thread pool in Java?",
        	            List.of("Reuses threads for multiple tasks", "Creates new thread for each task", "Single thread for all tasks", "No thread management"), 0, "ADJV"),

        	        new Question("What is Executor framework?",
        	            List.of("For thread management", "For file operations", "For database operations", "For network operations"), 1, "ADJV"),

        	        new Question("What is Callable interface?",
        	            List.of("Returns result and throws exceptions", "Returns void", "Only throws exceptions", "No return type"), 1, "ADJV"),

        	        new Question("What is Future in Java?",
        	            List.of("Represents async computation result", "Represents current computation", "Represents past computation", "Represents synchronous computation"), 2, "ADJV"),

        	        new Question("What is ScheduledExecutorService?",
        	            List.of("For scheduled task execution", "For immediate execution", "For one-time execution", "For manual execution"), 2, "ADJV"),

        	        new Question("What is ThreadLocal in Java?",
        	            List.of("Thread-specific variables", "Global variables", "Shared variables", "Static variables"), 3, "ADJV"),

        	        new Question("What is atomic variable in Java?",
        	            List.of("Thread-safe without locking", "Thread-safe with locking", "Not thread-safe", "Synchronized variable"), 3, "ADJV"),

        	        new Question("What is AtomicInteger?",
        	            List.of("Thread-safe integer", "Regular integer", "Synchronized integer", "Volatile integer"), 0, "ADJV"),

        	        new Question("What is compareAndSet in atomic classes?",
        	            List.of("Atomic compare-and-swap", "Simple assignment", "Increment operation", "Decrement operation"), 0, "ADJV"),

        	        new Question("What is Lock interface in Java?",
        	            List.of("More flexible than synchronized", "Less flexible than synchronized", "Same as synchronized", "Replaces volatile"), 1, "ADJV"),

        	        new Question("What is ReentrantLock?",
        	            List.of("Implementation of Lock interface", "Implementation of synchronized", "Volatile variable", "Atomic variable"), 1, "ADJV"),

        	        new Question("What is ReadWriteLock?",
        	            List.of("Allows multiple readers", "Allows multiple writers", "Single reader/writer", "No concurrent access"), 2, "ADJV"),

        	        new Question("What is Condition interface?",
        	            List.of("Replacement for wait/notify", "Replacement for synchronized", "Replacement for volatile", "Replacement for atomic"), 2, "ADJV"),

        	        new Question("What is CountDownLatch?",
        	            List.of("Waits for set of operations", "Counts up operations", "Synchronizes two threads", "Manages thread pool"), 3, "ADJV"),

        	        new Question("What is CyclicBarrier?",
        	            List.of("Waits for threads at barrier", "Counts down operations", "Single thread synchronization", "Asynchronous operation"), 3, "ADJV"),

        	        new Question("What is Semaphore in Java?",
        	            List.of("Controls access to resources", "Increases performance", "Reduces memory usage", "Manages thread creation"), 0, "ADJV"),

        	        new Question("What is Phaser in Java?",
        	            List.of("Reusable synchronization barrier", "One-time barrier", "Thread counter", "Resource manager"), 0, "ADJV"),

        	        new Question("What is Exchanger in Java?",
        	            List.of("Exchanges data between threads", "Shares data among threads", "Copies data between threads", "Transforms data in threads"), 1, "ADJV"),

        	        new Question("What is ThreadFactory in Java?",
        	            List.of("Customizes thread creation", "Manages thread execution", "Terminates threads", "Synchronizes threads"), 1, "ADJV"),

        	        new Question("What is ForkJoinPool?",
        	            List.of("For divide-and-conquer tasks", "For sequential tasks", "For I/O tasks", "For database tasks"), 2, "ADJV"),

        	        new Question("What is RecursiveTask?",
        	            List.of("Returns result in ForkJoin", "Returns void in ForkJoin", "Throws exception", "No return type"), 2, "ADJV"),

        	        new Question("What is RecursiveAction?",
        	            List.of("No result in ForkJoin", "Returns result in ForkJoin", "Throws exception", "Returns boolean"), 3, "ADJV"),

        	        new Question("What is work-stealing in ForkJoinPool?",
        	            List.of("Idle threads steal work", "All threads share work equally", "Single thread does all work", "Work is distributed randomly"), 3, "ADJV"),

        	        new Question("What is CompletableFuture?",
        	            List.of("Composable async computations", "Simple Future replacement", "Synchronous computations", "Blocking computations"), 0, "ADJV"),

        	        new Question("What is thenCompose() in CompletableFuture?",
        	            List.of("Chains dependent futures", "Chains independent futures", "Combines futures", "Cancels futures"), 0, "ADJV"),

        	        new Question("What is thenCombine() in CompletableFuture?",
        	            List.of("Combines two independent futures", "Chains dependent futures", "Cancels futures", "Transforms futures"), 1, "ADJV"),

        	        new Question("What is allOf() in CompletableFuture?",
        	            List.of("Waits for all futures", "Waits for any future", "Cancels all futures", "Completes first future"), 1, "ADJV"),

        	        new Question("What is anyOf() in CompletableFuture?",
        	            List.of("Waits for any future", "Waits for all futures", "Cancels all futures", "Completes all futures"), 2, "ADJV"),

        	        new Question("What is handle() in CompletableFuture?",
        	            List.of("Handles result and exception", "Handles only result", "Handles only exception", "Cancels on exception"), 2, "ADJV"),

        	        new Question("What is whenComplete() in CompletableFuture?",
        	            List.of("Executes on completion", "Executes on start", "Executes on cancellation", "Executes on exception"), 3, "ADJV"),

        	        new Question("What is completeOnTimeout() in CompletableFuture?",
        	            List.of("Completes with value on timeout", "Cancels on timeout", "Throws exception on timeout", "Retries on timeout"), 3, "ADJV"),

        	        new Question("What is Java Flight Recorder?",
        	            List.of("Low-overhead profiling", "High-overhead profiling", "Memory analyzer", "Code coverage tool"), 0, "ADJV"),

        	        new Question("What is Java Mission Control?",
        	            List.of("JMX management console", "Code editor", "Debugging tool", "Performance monitor"), 0, "ADJV"),

        	        new Question("What is JMX in Java?",
        	            List.of("Java Management Extensions", "Java Memory Extensions", "Java Module Extensions", "Java Method Extensions"), 1, "ADJV"),

        	        new Question("What is MBean in JMX?",
        	            List.of("Managed Bean", "Memory Bean", "Method Bean", "Module Bean"), 1, "ADJV"),

        	        new Question("What is JConsole?",
        	            List.of("JMX monitoring tool", "Code debugging tool", "Performance profiling tool", "Memory analysis tool"), 2, "ADJV"),

        	        new Question("What is VisualVM?",
        	            List.of("All-in-one troubleshooting tool", "Code editor", "Build tool", "Testing tool"), 2, "ADJV"),

        	        new Question("What is Java Profiler?",
        	            List.of("Performance analysis tool", "Code coverage tool", "Static analysis tool", "Debugging tool"), 3, "ADJV"),

        	        new Question("What is heap dump?",
        	            List.of("Snapshot of heap memory", "Snapshot of stack memory", "Snapshot of CPU usage", "Snapshot of thread states"), 3, "ADJV"),

        	        new Question("What is thread dump?",
        	            List.of("Snapshot of thread states", "Snapshot of heap memory", "Snapshot of stack memory", "Snapshot of CPU usage"), 0, "ADJV"),

        	        new Question("What is garbage collection tuning?",
        	            List.of("Optimizing GC performance", "Disabling GC", "Speeding up application", "Reducing memory usage"), 0, "ADJV")
        	    ));
        	

        
        		
        				courseQuestions.put("PYDS", List.of(
        					    new Question("Which SQL command is used to retrieve data from a database?",
        					        List.of("GET", "SELECT", "FETCH", "RETRIEVE"), 1, "PYDS"),

        					    new Question("What is the purpose of WHERE clause in SQL?",
        					        List.of("Sort records", "Group records", "Join tables", "Filter records"), 3, "PYDS"),

        					    new Question("Which clause is used to sort the result set?",
        					        List.of("ORDER BY", "SORT BY", "ARRANGE BY", "GROUP BY"), 0, "PYDS"),

        					    new Question("What does SQL stand for?",
        					        List.of("Simple Query Language", "Structured Query Language", "Standard Query Language", "System Query Language"), 1, "PYDS"),

        					    new Question("Which command is used to insert new data into a table?",
        					        List.of("ADD INTO", "CREATE INTO", "INSERT INTO", "PUT INTO"), 2, "PYDS"),

        					    new Question("What is the purpose of GROUP BY clause?",
        					        List.of("Sort the result set", "Filter records", "Group rows that have same values", "Join multiple tables"), 2, "PYDS"),

        					    new Question("Which operator is used to combine multiple conditions?",
        					        List.of("PLUS", "AND", "WITH", "COMBINE"), 1, "PYDS"),

        					    new Question("What does the LIKE operator do?",
        					        List.of("Compare values", "Check equality", "Search for a pattern", "Perform calculations"), 2, "PYDS"),

        					    new Question("Which command is used to update existing records?",
        					        List.of("MODIFY", "CHANGE", "UPDATE", "ALTER"), 2, "PYDS"),

        					    new Question("What is the purpose of JOIN in SQL?",
        					        List.of("Create new tables", "Combine rows from multiple tables", "Delete tables", "Backup data"), 1, "PYDS"),

        					    new Question("Which function returns the number of rows?",
        					        List.of("SUM()", "TOTAL()", "COUNT()", "NUMBER()"), 2, "PYDS"),

        					    new Question("What does PRIMARY KEY constraint do?",
        					        List.of("Links two tables", "Sets default value", "Allows NULL values", "Uniquely identifies each record"), 3, "PYDS"),

        					    new Question("Which command is used to delete a table?",
        					        List.of("DELETE TABLE", "DROP TABLE", "REMOVE TABLE", "ERASE TABLE"), 1, "PYDS"),

        					    new Question("What is the purpose of HAVING clause?",
        					        List.of("Filter rows", "Sort groups", "Create groups", "Filter groups"), 3, "PYDS"),

        					    new Question("Which JOIN returns all rows from both tables?",
        					        List.of("INNER JOIN", "LEFT JOIN", "FULL OUTER JOIN", "RIGHT JOIN"), 2, "PYDS"),

        					    new Question("What does the BETWEEN operator do?",
        					        List.of("Compare two values", "Select values within a range", "Check for NULL", "Search patterns"), 1, "PYDS"),

        					    new Question("Which command is used to create a new database?",
        					        List.of("MAKE DATABASE", "NEW DATABASE", "CREATE DATABASE", "BUILD DATABASE"), 2, "PYDS"),

        					    new Question("What is the purpose of DISTINCT keyword?",
        					        List.of("Sort values", "Count values", "Sum values", "Return unique values"), 3, "PYDS"),

        					    new Question("Which function returns the average value?",
        					        List.of("AVERAGE()", "MEAN()", "MEDIAN()", "AVG()"), 3, "PYDS"),

        					    new Question("What does FOREIGN KEY constraint do?",
        					        List.of("Uniquely identifies records", "Prevents NULL values", "Sets default values", "Links two tables together"), 3, "PYDS"),

        					    new Question("SELECT * FROM employees WHERE salary > 50000;",
        					        List.of("All employees", "Employees with salary less than 50000", "Employees with salary greater than 50000", "First 50000 employees"), 2, "PYDS"),

        					    new Question("SELECT name, department FROM employees ORDER BY name DESC;",
        					        List.of("Names in ascending order", "Departments in descending order", "Random order", "Names in descending order"), 3, "PYDS"),

        					    new Question("SELECT COUNT(*) FROM orders WHERE status = 'Shipped';",
        					        List.of("Total orders", "Pending orders count", "Order IDs", "Number of shipped orders"), 3, "PYDS"),

        					    new Question("SELECT department, AVG(salary) FROM employees GROUP BY department;",
        					        List.of("Total salary per department", "Department names only", "Employee count per department", "Average salary per department"), 3, "PYDS"),

        					    new Question("UPDATE products SET price = price * 1.1 WHERE category = 'Electronics';",
        					        List.of("Decrease electronics prices", "Set all prices to 10", "Update product names", "Increase electronics prices by 10%"), 3, "PYDS"),

        					    new Question("DELETE FROM customers WHERE last_purchase < '2023-01-01';",
        					        List.of("Add new customers", "Update customer dates", "Backup customer data", "Remove customers who haven't purchased since 2023"), 3, "PYDS"),

        					    new Question("SELECT name FROM students WHERE age BETWEEN 18 AND 25;",
        					        List.of("Students under 18", "Students over 25", "All students", "Students aged 18 to 25"), 3, "PYDS"),

        					    new Question("SELECT product_name, price FROM products ORDER BY price LIMIT 5;",
        					        List.of("5 most expensive products", "First 5 products", "Last 5 products", "5 cheapest products"), 3, "PYDS"),

        					    new Question("SELECT customer_id, COUNT() FROM orders GROUP BY customer_id HAVING COUNT() > 5;",
        					        List.of("All customers", "Customers with exactly 5 orders", "Order details", "Customers with more than 5 orders"), 3, "PYDS"),

        					    new Question("INSERT INTO employees (name, salary) VALUES ('John Doe', 60000);",
        					        List.of("Update employee salary", "Delete employee", "Create new table", "Add new employee John Doe"), 3, "PYDS"),

        					    new Question("Which SQL statement is correct for selecting all columns from 'users' table?",
        					        List.of("SELECT ALL FROM users;", "GET * FROM users;", "SELECT users.*;", "SELECT * FROM users;"), 3, "PYDS"),

        					    new Question("What will this query return: SELECT name FROM customers WHERE city = 'London';",
        					        List.of("All customer names", "London city names", "Customer addresses", "Names of customers from London"), 3, "PYDS"),

        					    new Question("Which query finds products with price between 100 and 500?",
        					        List.of("SELECT * FROM products WHERE price IN (100,500);", "Both 1 and 2", "SELECT * FROM products WHERE price BETWEEN 100 AND 500;", "SELECT * FROM products WHERE price >= 100 AND price <= 500;"), 2, "PYDS"),

        					    new Question("What does this query do: SELECT DISTINCT country FROM suppliers;",
        					        List.of("Shows all supplier countries", "Counts different countries", "Sorts countries", "Shows unique countries from suppliers"), 3, "PYDS"),

        					    new Question("Which query calculates total sales amount?",
        					        List.of("SELECT TOTAL(amount) FROM sales;", "SELECT COUNT(amount) FROM sales;", "SELECT ADD(amount) FROM sales;", "SELECT SUM(amount) FROM sales;"), 3, "PYDS"),

        					    new Question("What is the result of: SELECT UPPER('hello');",
        					        List.of("hello", "Hello", "Error", "HELLO"), 3, "PYDS"),

        					    new Question("Which query finds employees whose name starts with 'A'?",
        					        List.of("SELECT * FROM employees WHERE name = 'A%';", "SELECT * FROM employees WHERE name STARTWITH 'A';", "SELECT * FROM employees WHERE name BEGIN 'A';", "SELECT * FROM employees WHERE name LIKE 'A%';"), 3, "PYDS"),

        					    new Question("What does this query do: SELECT * FROM orders ORDER BY order_date DESC LIMIT 10;",
        					        List.of("10 oldest orders", "First 10 orders", "Last 10 orders by ID", "10 most recent orders"), 3, "PYDS"),

        					    new Question("Which query joins customers and orders tables?",
        					        List.of("SELECT * FROM customers, orders WHERE customers.id = orders.customer_id;", "SELECT * FROM customers LINK orders ON customers.id;", "Both 1 and 2", "SELECT * FROM customers JOIN orders ON customers.id = orders.customer_id;"), 3, "PYDS"),

        					    new Question("What is the purpose of: CREATE INDEX idx_name ON employees(name);",
        					        List.of("Create new table", "Add new column", "Backup data", "Improve search performance on name column"), 3, "PYDS"),

        					    new Question("Which query finds the highest salary?",
        					        List.of("SELECT TOP(salary) FROM employees;", "SELECT HIGHEST(salary) FROM employees;", "SELECT PEAK(salary) FROM employees;", "SELECT MAX(salary) FROM employees;"), 3, "PYDS"),

        					    new Question("What does ALTER TABLE employees ADD COLUMN phone VARCHAR(15); do?",
        					        List.of("Creates new table", "Deletes phone column", "Changes table name", "Adds phone column to employees table"), 3, "PYDS"),

        					    new Question("Which query counts employees in each department?",
        					        List.of("SELECT COUNT() FROM employees GROUP BY department;", "SELECT department, SUM(*) FROM employees;", "SELECT department, TOTAL() FROM employees;", "SELECT department, COUNT() FROM employees GROUP BY department;"), 3, "PYDS"),

        					    new Question("What is NULL in SQL?",
        					        List.of("Zero value", "Empty string", "False value", "Missing or unknown value"), 3, "PYDS"),

        					    new Question("Which query finds customers without phone numbers?",
        					        List.of("SELECT * FROM customers WHERE phone = NULL;", "SELECT * FROM customers WHERE phone = '';", "SELECT * FROM customers WHERE NO phone;", "SELECT * FROM customers WHERE phone IS NULL;"), 3, "PYDS"),

        					    new Question("What does COMMIT do in SQL?",
        					        List.of("Undoes transactions", "Starts transaction", "Ends connection", "Saves transactions permanently"), 3, "PYDS"),

        					    new Question("Which query finds the second highest salary?",
        					        List.of("SELECT SECOND(salary) FROM employees;", "SELECT salary FROM employees ORDER BY salary DESC LIMIT 1,1;", "Both 1 and 3", "SELECT MAX(salary) FROM employees WHERE salary < (SELECT MAX(salary) FROM employees);"), 3, "PYDS"),

        					    new Question("What is a subquery?",
        					        List.of("Simple query", "Main query", "Joined query", "Query within another query"), 3, "PYDS"),

        					    new Question("Which query deletes duplicate emails from customers table?",
        					        List.of("DELETE DUPLICATES FROM customers;", "REMOVE DUPLICATE emails FROM customers;", "DELETE FROM customers WHERE email COUNT > 1;", "DELETE c1 FROM customers c1, customers c2 WHERE c1.id > c2.id AND c1.email = c2.email;"), 3, "PYDS"),

        					    new Question("What does UNION do?",
        					        List.of("Joins two tables", "Creates backup", "Merges databases", "Combines results of two SELECT statements"), 3, "PYDS"),

        					    new Question("Which query finds employees hired in last 30 days?",
        					        List.of("SELECT * FROM employees WHERE hire_date > TODAY - 30;", "SELECT * FROM employees WHERE hire_date LAST 30 DAYS;", "SELECT * FROM employees WHERE hire_date RECENT;", "SELECT * FROM employees WHERE hire_date >= CURDATE() - INTERVAL 30 DAY;"), 3, "PYDS"),

        					    new Question("What is the difference between WHERE and HAVING?",
        					        List.of("WHERE filters groups, HAVING filters rows", "Both are same", "WHERE for SELECT, HAVING for UPDATE", "WHERE filters rows, HAVING filters groups"), 3, "PYDS"),

        					    new Question("Which query creates a backup of customers table?",
        					        List.of("BACKUP TABLE customers;", "COPY customers TO customers_backup;", "SAVE TABLE customers AS backup;", "CREATE TABLE customers_backup AS SELECT * FROM customers;"), 3, "PYDS"),

        					    new Question("What does TRANSACTION ensure?",
        					        List.of("Only some operations complete", "Automatic backup", "Faster execution", "Atomicity - all or nothing"), 3, "PYDS"),

        					    new Question("Which query finds products that have never been ordered?",
        					        List.of("SELECT * FROM products LEFT JOIN orders ON products.id = orders.product_id WHERE orders.id IS NULL;", "SELECT * FROM products WHERE orders_count = 0;", "Both 1 and 2", "SELECT * FROM products WHERE id NOT IN (SELECT product_id FROM orders);"), 3, "PYDS"),

        					    new Question("What is a view in SQL?",
        					        List.of("Physical table", "Temporary table", "Backup table", "Virtual table based on result set"), 3, "PYDS"),

        					    new Question("Which query calculates running total of sales?",
        					        List.of("SELECT date, amount, TOTAL(amount) AS running_total FROM sales;", "SELECT date, amount, ACCUMULATE(amount) FROM sales;", "SELECT date, amount, RUNNING(amount) FROM sales;", "SELECT date, amount, SUM(amount) OVER (ORDER BY date) AS running_total FROM sales;"), 3, "PYDS"),

        					    new Question("What does NORMALIZATION do?",
        					        List.of("Increases data redundancy", "Makes database slower", "Deletes old data", "Reduces data redundancy"), 3, "PYDS"),

        					    new Question("Which query finds departments with average salary > 50000?",
        					        List.of("SELECT department FROM employees WHERE AVG(salary) > 50000 GROUP BY department;", "SELECT department FROM employees HAVING AVG(salary) > 50000;", "SELECT department FROM employees GROUP BY department WHERE AVG(salary) > 50000;", "SELECT department FROM employees GROUP BY department HAVING AVG(salary) > 50000;"), 3, "PYDS"),

        					    new Question("What is ACID properties in databases?",
        					        List.of("Access, Control, Integrity, Data", "Add, Create, Insert, Delete", "All, Common, Internal, Data", "Atomicity, Consistency, Isolation, Durability"), 3, "PYDS"),

        					    new Question("Which query finds the 3rd highest salary?",
        					        List.of("SELECT salary FROM employees ORDER BY salary DESC OFFSET 2 LIMIT 1;", "SELECT MAX(salary) FROM employees WHERE salary < (SELECT MAX(salary) FROM employees WHERE salary < (SELECT MAX(salary) FROM employees));", "All of the above", "SELECT DISTINCT salary FROM employees ORDER BY salary DESC LIMIT 2,1;"), 3, "PYDS"),

        					    new Question("What does FOREIGN KEY constraint ensure?",
        					        List.of("Unique values", "No NULL values", "Default values", "Referential integrity"), 3, "PYDS"),

        					    new Question("Which query calculates percentage of total for each product?",
        					        List.of("SELECT product, amount, PERCENT(amount) FROM sales;", "SELECT product, amount, amount/TOTAL(amount) FROM sales;", "SELECT product, amount, RATIO(amount) FROM sales;", "SELECT product, amount, amount/(SELECT SUM(amount) FROM sales)*100 AS percentage FROM sales;"), 3, "PYDS"),

        					    new Question("What is the purpose of INDEX?",
        					        List.of("Store backup data", "Enforce constraints", "Create relationships", "Improve query performance"), 3, "PYDS"),

        					    new Question("Which query finds employees with same salary?",
        					        List.of("SELECT name FROM employees GROUP BY salary HAVING COUNT(*) > 1;", "SELECT name FROM employees WHERE salary = salary;", "Both 1 and 2", "SELECT e1.name, e2.name FROM employees e1, employees e2 WHERE e1.salary = e2.salary AND e1.id != e2.id;"), 3, "PYDS"),

        					    new Question("What does CASCADE do in FOREIGN KEY?",
        					        List.of("Prevent deletion", "Create backup", "Log changes", "Automatically update/delete related records"), 3, "PYDS"),

        					    new Question("Which query finds the most frequent customer?",
        					        List.of("SELECT customer_id FROM orders WHERE COUNT = MAX;", "SELECT customer_id, MAX(COUNT) FROM orders;", "SELECT TOP customer_id FROM orders;", "SELECT customer_id, COUNT() FROM orders GROUP BY customer_id ORDER BY COUNT() DESC LIMIT 1;"), 3, "PYDS"),

        					    new Question("What is a stored procedure?",
        					        List.of("Temporary query", "View definition", "Backup script", "Prepared SQL code that can be saved and reused"), 3, "PYDS"),

        					    new Question("Which query finds employees with salary greater than their manager?",
        					        List.of("SELECT name FROM employees WHERE salary > manager_salary;", "SELECT name FROM employees COMPARE salary WITH manager;", "SELECT name FROM employees WHERE salary > (SELECT salary FROM managers);", "SELECT e.name FROM employees e, employees m WHERE e.manager_id = m.id AND e.salary > m.salary;"), 3, "PYDS"),

        					    new Question("What is the purpose of TRIGGER?",
        					        List.of("Manually run queries", "Create backups", "Monitor performance", "Automatically execute when certain events occur"), 3, "PYDS"),

        					    new Question("Which query finds customers who ordered all products?",
        					        List.of("SELECT customer_id FROM orders GROUP BY customer_id HAVING COUNT(DISTINCT product_id) = (SELECT COUNT(*) FROM products);", "SELECT customer_id FROM orders WHERE product_id = ALL;", "Both 1 and 2", "SELECT customer_id FROM customers c WHERE NOT EXISTS (SELECT product_id FROM products EXCEPT SELECT product_id FROM orders WHERE customer_id = c.customer_id);"), 3, "PYDS"),

        					    new Question("What does SQL injection mean?",
        					        List.of("Method to insert data", "Way to backup data", "Query optimization technique", "Security vulnerability allowing malicious SQL execution"), 3, "PYDS"),

        					    new Question("Which query finds monthly sales totals?",
        					        List.of("SELECT MONTH(order_date), TOTAL(amount) FROM sales;", "SELECT order_date, SUM(amount) FROM sales GROUP BY order_date;", "SELECT MONTHLY(order_date), amount FROM sales;", "SELECT YEAR(order_date), MONTH(order_date), SUM(amount) FROM sales GROUP BY YEAR(order_date), MONTH(order_date);"), 3, "PYDS"),

        					    new Question("What is a correlated subquery?",
        					        List.of("Independent subquery", "Simple subquery", "Joined subquery", "Subquery that depends on outer query"), 3, "PYDS"),

        					    new Question("Which query finds employees with top 3 salaries in each department?",
        					        List.of("SELECT name, department, salary FROM employees GROUP BY department HAVING salary IN TOP 3;", "SELECT name, department, salary FROM employees ORDER BY department, salary DESC LIMIT 3;", "SELECT name, department, MAX(salary) FROM employees GROUP BY department LIMIT 3;", "SELECT name, department, salary FROM (SELECT name, department, salary, DENSE_RANK() OVER (PARTITION BY department ORDER BY salary DESC) as rank FROM employees) WHERE rank <= 3;"), 3, "PYDS"),

        					    new Question("What does EXPLAIN do in MySQL?",
        					        List.of("Executes the query", "Explains SQL syntax", "Displays table structure", "Shows query execution plan"), 3, "PYDS"),

        					    new Question("Which query finds consecutive login days for users?",
        					        List.of("SELECT user_id FROM logins GROUP BY user_id HAVING COUNT(DISTINCT login_date) >= 3;", "SELECT user_id FROM logins WHERE login_date IN (CURRENT_DATE, CURRENT_DATE-1, CURRENT_DATE-2);", "SELECT user_id FROM logins ORDER BY login_date GROUP BY user_id;", "SELECT user_id, MIN(login_date) start_date, MAX(login_date) end_date FROM (SELECT user_id, login_date, login_date - INTERVAL (DENSE_RANK() OVER (PARTITION BY user_id ORDER BY login_date)) DAY as grp FROM logins) GROUP BY user_id, grp HAVING COUNT(*) >= 3;"), 3, "PYDS"),

        					    new Question("What is the difference between CHAR and VARCHAR?",
        					        List.of("VARCHAR is fixed length, CHAR is variable length", "Both are same", "CHAR for numbers, VARCHAR for text", "CHAR is fixed length, VARCHAR is variable length"), 3, "PYDS"),

        					    new Question("Which query finds manager hierarchy for an employee?",
        					        List.of("SELECT name FROM employees WHERE level = manager;", "SELECT manager_tree FROM employees;", "SELECT name, MANAGERS() FROM employees;", "WITH RECURSIVE emp_hierarchy AS (SELECT id, name, manager_id FROM employees WHERE id = 1 UNION ALL SELECT e.id, e.name, e.manager_id FROM employees e INNER JOIN emp_hierarchy eh ON e.manager_id = eh.id) SELECT * FROM emp_hierarchy;"), 3, "PYDS"),

        					    new Question("What is deadlock in databases?",
        					        List.of("When database crashes", "When query times out", "When index is corrupted", "When two transactions wait for each other"), 3, "PYDS"),

        					    new Question("Which query finds products with price higher than average?",
        					        List.of("SELECT * FROM products WHERE price > AVG(price);", "SELECT * FROM products HAVING price > AVG(price);", "SELECT * FROM products COMPARE price WITH AVG;", "SELECT * FROM products WHERE price > (SELECT AVG(price) FROM products);"), 3, "PYDS"),

        					    new Question("What does NOLOCK hint do?",
        					        List.of("Prevents all reads", "Locks the table", "Creates backup", "Allows dirty reads"), 3, "PYDS"),

        					    new Question("Which query finds customers with same name but different cities?",
        					        List.of("SELECT c1.name, c1.city, c2.city FROM customers c1, customers c2 WHERE c1.name = c2.name AND c1.city != c2.city;", "SELECT name FROM customers WHERE city != city GROUP BY name;", "Both 1 and 2", "SELECT name FROM customers GROUP BY name HAVING COUNT(DISTINCT city) > 1;"), 3, "PYDS"),

        					    new Question("What is database sharding?",
        					        List.of("Vertical partitioning", "Data compression", "Backup strategy", "Horizontal partitioning across multiple servers"), 3, "PYDS"),

        					    new Question("Which query finds employees with no manager (top level)?",
        					        List.of("SELECT * FROM employees WHERE manager_id = 0;", "SELECT * FROM employees WHERE manager_id = '';", "SELECT * FROM employees WHERE manager_id = NULL;", "SELECT * FROM employees WHERE manager_id IS NULL;"), 3, "PYDS"),

        					    new Question("What is the purpose of CASE statement?",
        					        List.of("Case conversion", "Error handling", "Loop execution", "Conditional logic in SQL"), 3, "PYDS"),

        					    new Question("Which query pivots rows to columns?",
        					        List.of("SELECT product, TURN(month, sales) FROM sales;", "SELECT product, PIVOT(sales) FOR month FROM sales;", "SELECT product, CONVERT(month, sales) FROM sales;", "SELECT product, MAX(CASE WHEN month = 'Jan' THEN sales END) as Jan_Sales FROM sales GROUP BY product;"), 3, "PYDS"),

        					    new Question("What does database replication do?",
        					        List.of("Compresses data", "Backs up data", "Deletes old data", "Copies data to multiple servers"), 3, "PYDS"),

        					    new Question("Which query finds duplicate records?",
        					        List.of("SELECT * FROM users WHERE duplicate = true;", "SELECT DUPLICATE(name, email) FROM users;", "SELECT name, email FROM users MARK DUPLICATES;", "SELECT name, email, COUNT() FROM users GROUP BY name, email HAVING COUNT() > 1;"), 3, "PYDS"),

        					    new Question("What is database indexing?",
        					        List.of("Creating backup", "Compressing data", "Encrypting data", "Creating data structure for faster retrieval"), 3, "PYDS"),

        					    new Question("Which query calculates year-over-year growth?",
        					        List.of("SELECT year, sales, (sales - PREVIOUS(sales)) / PREVIOUS(sales) FROM yearly_sales;", "SELECT year, sales, GROWTH(sales) FROM yearly_sales;", "SELECT year, sales, COMPARE(sales) FROM yearly_sales;", "SELECT year, sales, (sales - LAG(sales) OVER (ORDER BY year)) / LAG(sales) OVER (ORDER BY year) * 100 as growth FROM yearly_sales;"), 3, "PYDS"),

        					    new Question("What is database normalization?",
        					        List.of("Making database faster", "Creating backups", "Adding indexes", "Organizing data to reduce redundancy"), 3, "PYDS"),

        					    new Question("Which query finds products never sold?",
        					        List.of("SELECT * FROM products WHERE sold = false;", "SELECT * FROM products WHERE id NOT IN sold_products;", "SELECT * FROM products EXCEPT SELECT product_id FROM order_items;", "SELECT * FROM products p LEFT JOIN order_items oi ON p.id = oi.product_id WHERE oi.product_id IS NULL;"), 3, "PYDS"),

        					    new Question("What does SQL transaction provide?",
        					        List.of("Faster execution", "Automatic backup", "Data compression", "ACID properties"), 3, "PYDS"),

        					    new Question("Which query finds customers with most orders?",
        					        List.of("SELECT customer_id FROM orders WHERE COUNT = MAX;", "SELECT customer_id, MAX(COUNT()) FROM orders;", "SELECT TOP 1 customer_id FROM orders;", "SELECT customer_id, COUNT() as order_count FROM orders GROUP BY customer_id ORDER BY order_count DESC LIMIT 1;"), 3, "PYDS"),

        					    new Question("What is the default port for MySQL?",
        					        List.of("8080", "1433", "5432", "3306"), 3, "PYDS"),

        					    new Question("Which SQL function returns current date?",
        					        List.of("NOW()", "TODAY()", "CURRENT_DATE()", "GETDATE()"), 2, "PYDS"),

        					    new Question("What is the purpose of ROLLBACK?",
        					        List.of("Save changes", "Start transaction", "Undo changes", "Commit changes"), 2, "PYDS"),

        					    new Question("Which constraint ensures column cannot have NULL values?",
        					        List.of("UNIQUE", "PRIMARY KEY", "CHECK", "NOT NULL"), 3, "PYDS"),

        					    new Question("What does the COALESCE function do?",
        					        List.of("Combines strings", "Returns first non-null value", "Counts values", "Calculates average"), 1, "PYDS")
        				
        			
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

        
      
        		courseQuestions.put("python-basic", List.of(
        			    new Question("Which of these is a valid variable name in Python?",
        			        List.of("my-variable", "123variable", "my variable", "my_variable"), 3, "python-basic"),

        			    new Question("What data type is 3.14 in Python?",
        			        List.of("int", "double", "float", "decimal"), 2, "python-basic"),
        			    
        			    new Question("Which operator is used for exponentiation in Python?",
        			        List.of("^", "**", "//", "%%"), 1, "python-basic"),

        			    new Question("What is the output of: print(5 // 2)?",
        			        List.of("2.5", "3", "2", "2.0"), 2, "python-basic"),

        			    new Question("Which loop is used to iterate over a sequence in Python?",
        			        List.of("while", "do-while", "for", "repeat"), 2, "python-basic"),

        			    new Question("What is the result of: 'hello' + 'world'?",
        			        List.of("'hello world'", "'helloworld'", "Error", "'helloworld '"), 1, "python-basic"),

        			    new Question("What does the 'else' clause with a loop do?",
        			        List.of("Executes when loop breaks", "Always executes", "Executes when loop completes normally", "Never executes"), 2, "python-basic"),

        			    new Question("Which method converts a list to a tuple?",
        			        List.of("list_to_tuple()", "tuple()", "convert()", "to_tuple()"), 1, "python-basic"),

        			    new Question("What is the output of: print(10 != 10)?",
        			        List.of("True", "False", "Error", "None"), 1, "python-basic"),

        			    new Question("Which operator is used for string formatting with f-strings?",
        			        List.of("format", "str", "f", "print"), 2, "python-basic"),

        			    new Question("What is the data type of [1, 2, 3]?",
        			        List.of("tuple", "array", "list", "set"), 2, "python-basic"),

        			    new Question("What does the 'strip()' method do?",
        			        List.of("Adds whitespace", "Splits string", "Removes whitespace", "Joins strings"), 2, "python-basic"),

        			    new Question("Which loop is guaranteed to execute at least once?",
        			        List.of("while", "for", "Python doesn't have such loop", "do-while"), 2, "python-basic"),

        			    new Question("What is the result of: 'Python'.lower()?",
        			        List.of("'PYTHON'", "'python'", "'Python'", "Error"), 1, "python-basic"),

        			    new Question("Which operator performs logical AND?",
        			        List.of("&", "and", "&&", "AND"), 1, "python-basic"),

        			    new Question("What is the output of: print(type(5))?",
        			        List.of("<class 'float'>", "<class 'int'>", "<class 'number'>", "<class 'integer'>"), 1, "python-basic"),

        			    new Question("Which method finds the maximum value in a list?",
        			        List.of("maximum()", "largest()", "max()", "biggest()"), 2, "python-basic"),

        			    new Question("What does the 'end' parameter in print() control?",
        			        List.of("When to end the program", "Line ending character", "What to print at the end", "Program termination"), 2, "python-basic"),

        			    new Question("Which data type is used for true/false values?",
        			        List.of("boolean", "int", "bool", "flag"), 2, "python-basic"),

        			    new Question("What is the result of: 10 > 5 and 3 < 2?",
        			        List.of("True", "False", "Error", "None"), 1, "python-basic"),

        			    new Question("Which function returns the length of a list?",
        			        List.of("length()", "size()", "len()", "count()"), 2, "python-basic"),

        			    new Question("What is the output of: print(2 + 2 == 4)?",
        			        List.of("False", "4", "True", "Error"), 2, "python-basic"),

        			    new Question("Which operator performs membership test?",
        			        List.of("member", "contains", "in", "has"), 2, "python-basic"),

        			    new Question("What does the 'split()' method return?",
        			        List.of("single string", "tuple", "list of strings", "dictionary"), 2, "python-basic"),

        			    new Question("Which keyword is used to define a constant?",
        			        List.of("const", "constant", "Python doesn't have constants", "final"), 2, "python-basic"),

        			    new Question("What is the result of: bool('False')?",
        			        List.of("False", "True", "Error", "None"), 1, "python-basic"),

        			    new Question("Which method adds an element at specific position in list?",
        			        List.of("append()", "add()", "insert()", "push()"), 2, "python-basic"),

        			    new Question("What is the output of: print(not True)?",
        			        List.of("True", "False", "Error", "None"), 1, "python-basic"),

        			    new Question("Which operator performs bitwise AND?",
        			        List.of("and", "&", "&&", "AND"), 1, "python-basic"),

        			    new Question("What does the 'upper()' method do?",
        			        List.of("Converts to lowercase", "Capitalizes first letter", "Converts to uppercase", "Makes title case"), 2, "python-basic"),

        			    new Question("Which loop construct is used with an else clause?",
        			        List.of("Only for", "Only while", "Both for and while", "Neither"), 2, "python-basic"),

        			    new Question("What is the result of: 15 // 4?",
        			        List.of("3.75", "4", "3", "3.0"), 2, "python-basic"),

        			    new Question("Which function returns the smallest value?",
        			        List.of("minimum()", "smallest()", "min()", "least()"), 2, "python-basic"),

        			    new Question("What is the output of: print('a' in 'apple')?",
        			        List.of("False", "True", "Error", "None"), 1, "python-basic"),

        			    new Question("Which data type is created using {}?",
        			        List.of("list", "tuple", "dict or set", "array"), 2, "python-basic"),

        			    new Question("What does the 'replace()' method do?",
        			        List.of("Changes data type", "Swaps variables", "Replaces substring", "Updates value"), 2, "python-basic"),

        			    new Question("Which operator has the lowest precedence?",
        			        List.of("and", "not", "or", "=="), 2, "python-basic"),

        			    new Question("What is the result of: 4 ** 0.5?",
        			        List.of("2", "0.5", "2.0", "1.0"), 2, "python-basic"),

        			    new Question("Which method removes all elements from a list?",
        			        List.of("remove()", "delete()", "clear()", "empty()"), 2, "python-basic"),

        			    new Question("What is the output of: print(bool([]))?",
        			        List.of("True", "False", "Error", "None"), 1, "python-basic"),

        			    new Question("Which operator performs identity comparison?",
        			        List.of("==", "=", "is", "==="), 2, "python-basic"),

        			    new Question("What does the 'find()' method return if substring not found?",
        			        List.of("0", "False", "-1", "None"), 2, "python-basic"),

        			    new Question("Which keyword is used to exit a function?",
        			        List.of("exit", "break", "return", "stop"), 2, "python-basic"),

        			    new Question("What is the result of: 'hello'.upper()?",
        			        List.of("'Hello'", "'hello'", "'HELLO'", "Error"), 2, "python-basic"),

        			    new Question("Which method returns the index of an element in list?",
        			        List.of("find()", "search()", "index()", "locate()"), 2, "python-basic"),

        			    new Question("What is the output of: print(10 if 5>3 else 20)?",
        			        List.of("20", "5", "10", "3"), 2, "python-basic"),

        			    new Question("Which operator performs floor division?",
        			        List.of("/", "//", "%", "**"), 1, "python-basic"),

        			    new Question("What does the 'join()' method do?",
        			        List.of("Splits strings", "Combines lists", "Joins strings with separator", "Merges dictionaries"), 2, "python-basic"),

        			    new Question("Which data type is immutable and ordered?",
        			        List.of("list", "dict", "tuple", "set"), 2, "python-basic"),

        			    new Question("What is the result of: 3 + 4 * 2 ** 2?",
        			        List.of("28", "49", "19", "22"), 2, "python-basic"),

        			    new Question("x = 5\ny = 2\nprint(x ** y)",
        			        List.of("10", "7", "25", "52"), 2, "python-basic"),

        			    new Question("numbers = [1, 2, 3, 4, 5]\nprint(numbers[1:4])",
        			        List.of("[1, 2, 3]", "[2, 3, 4]", "[2, 3, 4, 5]", "[1, 2, 3, 4]"), 1, "python-basic"),

        			    new Question("x = 10\nif x > 5:\n    print('A')\nelif x > 8:\n    print('B')\nelse:\n    print('C')",
        			        List.of("B", "C", "A", "Error"), 2, "python-basic"),

        			    new Question("for i in range(3):\n    print(i, end=' ')",
        			        List.of("1 2 3", "0 1 2", "0 1 2 3", "1 2"), 1, "python-basic"),

        			    new Question("a = 'Hello'\nprint(a.lower())",
        			        List.of("HELLO", "hello", "Hello", "Error"), 1, "python-basic"),

        			    new Question("x = 15\ny = 4\nprint(x // y)",
        			        List.of("3.75", "3", "4", "3.0"), 1, "python-basic"),

        			    new Question("numbers = [1, 2, 3]\nnumbers.append(4)\nprint(len(numbers))",
        			        List.of("3", "4", "5", "Error"), 1, "python-basic"),

        			    new Question("i = 0\nwhile i < 3:\n    print(i)\n    i += 1",
        			        List.of("1 2 3", "0 1 2", "0 1 2 3", "1 2"), 1, "python-basic"),

        			    new Question("x = 5\ny = '10'\nprint(x + int(y))",
        			        List.of("510", "15", "Error", "15.0"), 1, "python-basic"),

        			    new Question("text = 'python'\nprint(text[1:4])",
        			        List.of("pyt", "yth", "thon", "pyth"), 1, "python-basic"),

        			    new Question("a = 10\nb = 5\nprint(a > b and b < 3)",
        			        List.of("True", "False", "Error", "None"), 1, "python-basic"),

        			    new Question("for i in range(1, 5, 2):\n    print(i, end=' ')",
        			        List.of("1 2 3 4", "1 3", "1 3 5", "2 4"), 1, "python-basic"),

        			    new Question("x = [1, 2, 3]\ny = x\nprint(y is x)",
        			        List.of("False", "True", "Error", "None"), 1, "python-basic"),

        			    new Question("age = 20\nresult = 'Adult' if age >= 18 else 'Minor'\nprint(result)",
        			        List.of("Minor", "Adult", "Error", "None"), 1, "python-basic"),

        			    new Question("numbers = [1, 2, 3, 4, 5]\nprint(numbers[-1])",
        			        List.of("1", "5", "4", "Error"), 1, "python-basic"),

        			    new Question("x = 7\nif x % 2 == 0:\n    print('Even')\nelse:\n    print('Odd')",
        			        List.of("Even", "Odd", "Error", "None"), 1, "python-basic"),

        			    new Question("s = 'hello'\nprint(s.upper())",
        			        List.of("hello", "HELLO", "Hello", "ERROR"), 1, "python-basic"),

        			    new Question("a = 10\nb = 3\nprint(a % b)",
        			        List.of("3", "1", "0", "3.33"), 1, "python-basic"),

        			    new Question("lst = [1, 2, 3]\nlst.insert(1, 5)\nprint(lst)",
        			        List.of("[5, 1, 2, 3]", "[1, 5, 2, 3]", "[1, 2, 5, 3]", "Error"), 1, "python-basic"),

        			    new Question("count = 0\nwhile count < 3:\n    print(count)\n    count += 1\nelse:\n    print('Done')",
        			        List.of("0 1 2", "0 1 2 Done", "1 2 3 Done", "Error"), 1, "python-basic"),

        			    new Question("x = '5'\ny = 2\nprint(x * y)",
        			        List.of("7", "55", "52", "Error"), 1, "python-basic"),

        			    new Question("text = 'programming'\nprint(text.find('g'))",
        			        List.of("0", "3", "10", "2"), 1, "python-basic"),

        			    new Question("a = True\nb = False\nprint(not a or b)",
        			        List.of("True", "False", "Error", "None"), 1, "python-basic"),

        			    new Question("for i in range(5, 0, -1):\n    print(i, end=' ')",
        			        List.of("1 2 3 4 5", "5 4 3 2 1", "5 4 3 2", "0 1 2 3 4"), 1, "python-basic"),

        			    new Question("x = [1, 2]\ny = [1, 2]\nprint(x == y)",
        			        List.of("False", "True", "Error", "None"), 1, "python-basic"),

        			    new Question("num = 25\nif num > 10 and num < 30:\n    print('In range')\nelse:\n    print('Out of range')",
        			        List.of("Out of range", "In range", "Error", "None"), 1, "python-basic"),

        			    new Question("numbers = [5, 2, 8, 1]\nprint(min(numbers))",
        			        List.of("2", "1", "5", "8"), 1, "python-basic"),

        			    new Question("x = 10\ny = '20'\nprint(str(x) + y)",
        			        List.of("30", "1020", "Error", "1020.0"), 1, "python-basic"),

        			    new Question("s = 'hello world'\nprint(s.split())",
        			        List.of("['hello world']", "['hello', 'world']", "'hello world'", "Error"), 1, "python-basic"),

        			    new Question("a = 15\nb = 4\nprint(a / b)",
        			        List.of("3", "3.75", "3.0", "4"), 1, "python-basic"),

        			    new Question("lst = [1, 2, 3]\nlst.pop()\nprint(lst)",
        			        List.of("[2, 3]", "[1, 2]", "[1, 3]", "Error"), 1, "python-basic"),

        			    new Question("i = 5\nwhile i > 0:\n    print(i)\n    i -= 1\n    if i == 2:\n        break",
        			        List.of("5 4 3 2", "5 4 3", "5 4", "5 4 3 2 1"), 1, "python-basic"),

        			    new Question("x = 3.7\nprint(round(x))",
        			        List.of("3", "4", "3.7", "3.0"), 1, "python-basic"),

        			    new Question("text = 'PYTHON'\nprint(text.lower())",
        			        List.of("PYTHON", "python", "Python", "Error"), 1, "python-basic"),

        			    new Question("a = 8\nb = 3\nprint(a // b + a % b)",
        			        List.of("3", "4", "5", "2"), 1, "python-basic"),

        			    new Question("colors = ['red', 'green', 'blue']\nprint('red' in colors)",
        			        List.of("False", "True", "Error", "None"), 1, "python-basic"),

        			    new Question("x = 0\nfor i in range(3):\n    x += i\nprint(x)",
        			        List.of("0", "3", "6", "1"), 1, "python-basic"),

        			    new Question("a = [1, 2]\nb = a.copy()\nprint(b is a)",
        			        List.of("True", "False", "Error", "None"), 1, "python-basic"),

        			    new Question("score = 85\nif score >= 90:\n    grade = 'A'\nelif score >= 80:\n    grade = 'B'\nelse:\n    grade = 'C'\nprint(grade)",
        			        List.of("A", "B", "C", "Error"), 1, "python-basic"),

        			    new Question("numbers = [1, 2, 3, 4, 5]\nprint(sum(numbers))",
        			        List.of("10", "15", "5", "Error"), 1, "python-basic"),

        			    new Question("x = '10'\ny = 5\nprint(int(x) + y)",
        			        List.of("105", "15", "Error", "15.0"), 1, "python-basic"),

        			    new Question("s = ' hello '\nprint(s.strip())",
        			        List.of("' hello'", "'hello '", "'hello'", "' hello '"), 1, "python-basic"),

        			    new Question("a = 12\nb = 5\nprint(a & b)",
        			        List.of("17", "4", "7", "Error"), 1, "python-basic"),

        			    new Question("lst = [3, 1, 4, 2]\nlst.sort()\nprint(lst)",
        			        List.of("[3, 1, 4, 2]", "[1, 2, 3, 4]", "[4, 3, 2, 1]", "Error"), 1, "python-basic"),

        			    new Question("count = 0\nwhile True:\n    count += 1\n    if count >= 3:\n        break\nprint(count)",
        			        List.of("2", "3", "1", "0"), 1, "python-basic"),

        			    new Question("x = 2.5\nprint(int(x))",
        			        List.of("3", "2", "2.5", "2.0"), 1, "python-basic"),

        			    new Question("text = 'Python Programming'\nprint(text.count('m'))",
        			        List.of("1", "2", "3", "0"), 1, "python-basic"),

        			    new Question("a = 6\nb = 2\nprint(a ** b // a)",
        			        List.of("3", "6", "12", "36"), 1, "python-basic"),

        			    new Question("fruits = ['apple', 'banana', 'cherry']\nprint(fruits.index('banana'))",
        			        List.of("0", "1", "2", "Error"), 1, "python-basic"),

        			    new Question("total = 0\nfor i in range(1, 6):\n    if i % 2 == 0:\n        continue\n    total += i\nprint(total)",
        			        List.of("6", "9", "15", "3"), 1, "python-basic")
        			
            ));

        		
        		courseQuestions.put("C-C++", List.of(
        			    new Question("What is a class in C++?",
        			        List.of("A user-defined data type", "A built-in data type", "A function", "A memory address"), 0, "C-C++"),

        			    new Question("What is an object in C++?",
        			        List.of("A blueprint of a class", "An instance of a class", "A function member", "A data type"), 1, "C-C++"),

        			    new Question("Which keyword is used to create a class in C++?",
        			        List.of("object", "new", "class", "struct"), 2, "C-C++"),

        			    new Question("What is data abstraction in C++?",
        			        List.of("Showing all details", "Memory management", "Function overloading", "Hiding implementation details"), 3, "C-C++"),

        			    new Question("How many objects can be created from a single class?",
        			        List.of("Exactly 10", "Only one", "Maximum 100", "As many as needed"), 3, "C-C++"),

        			    new Question("What is a constructor?",
        			        List.of("A normal function", "A special member function", "A friend function", "A destructor function"), 1, "C-C++"),

        			    new Question("When is a constructor called?",
        			        List.of("When object is created", "When object is destroyed", "When program ends", "When function returns"), 0, "C-C++"),

        			    new Question("What is a default constructor?",
        			        List.of("Constructor with no parameters", "Constructor with all parameters", "Copy constructor", "Destructor"), 0, "C-C++"),

        			    new Question("What is a parameterized constructor?",
        			        List.of("Constructor with parameters", "Copy constructor", "Static constructor", "Constructor without parameters"), 0, "C-C++"),

        			    new Question("What is a copy constructor?",
        			        List.of("Copies files", "Initializes object from another object", "Allocates memory", "Destroys objects"), 1, "C-C++"),

        			    new Question("Can constructors be overloaded?",
        			        List.of("No", "Only in derived classes", "Only with static keyword", "Yes"), 3, "C-C++"),

        			    new Question("What is constructor chaining?",
        			        List.of("Calling one constructor from another", "Linking multiple classes", "Destroying constructors", "Memory allocation"), 0, "C-C++"),

        			    new Question("Can a constructor be virtual?",
        			        List.of("Only in base class", "Yes", "Only with parameters", "No"), 3, "C-C++"),

        			    new Question("What is a conversion constructor?",
        			        List.of("Constructor with single parameter", "Destructor", "Constructor with no parameters", "Copy constructor"), 0, "C-C++"),

        			    new Question("What is a destructor?",
        			        List.of("Initializes objects", "Cleans up when object is destroyed", "Creates objects", "Copies objects"), 1, "C-C++"),

        			    new Question("When is a destructor called?",
        			        List.of("During compilation", "When program starts", "When object goes out of scope", "When object is created"), 2, "C-C++"),

        			    new Question("Can destructors take parameters?",
        			        List.of("No", "Only in base class", "Only one parameter", "Yes"), 0, "C-C++"),

        			    new Question("Can destructors be overloaded?",
        			        List.of("Only with different names", "Yes", "Only in derived classes", "No"), 3, "C-C++"),

        			    new Question("What is the syntax for destructor?",
        			        List.of("ClassName~()", "~ClassName()", "!ClassName()", "ClassName!()"), 1, "C-C++"),

        			    new Question("Can destructor be virtual?",
        			        List.of("Yes", "No", "Only in base class", "Only with parameters"), 0, "C-C++"),

        			    new Question("What is 'this' pointer?",
        			        List.of("Pointer to static member", "Pointer to function", "Pointer to current object", "Pointer to base class"), 2, "C-C++"),

        			    new Question("When is 'this' pointer available?",
        			        List.of("In static functions", "In non-static member functions", "In global functions", "In main function"), 1, "C-C++"),

        			    new Question("What is the type of 'this' pointer?",
        			        List.of("int*", "ClassName*", "const char*", "void*"), 1, "C-C++"),

        			    new Question("Can 'this' pointer be modified?",
        			        List.of("No, it's constant", "Only in derived classes", "Yes", "Only in static functions"), 0, "C-C++"),

        			    new Question("What is the main use of 'this' pointer?",
        			        List.of("To refer to current object", "To call static functions", "To allocate memory", "To delete objects"), 0, "C-C++"),
        			    new Question("What is a static member variable?",
        			            List.of("Constant value", "Shared by all objects", "Unique to each object", "Temporary variable"), 1, "C-C++"),

        			        new Question("How is static member declared?",
        			            List.of("With const keyword", "With static keyword", "With virtual keyword", "With friend keyword"), 1, "C-C++"),

        			        new Question("Where are static members stored?",
        			            List.of("Stack", "Heap", "Data segment", "Register"), 2, "C-C++"),

        			        new Question("Can static members be accessed without object?",
        			            List.of("Yes", "Only in derived classes", "Only in same file", "No"), 0, "C-C++"),

        			        new Question("What is a static member function?",
        			            List.of("Function that can access only static members", "Virtual function", "Friend function", "Function that can access all members"), 0, "C-C++"),

        			        new Question("Can static functions use 'this' pointer?",
        			            List.of("Only with parameters", "No", "Yes", "Only in base class"), 1, "C-C++"),

        			        new Question("What is an enum in C++?",
        			            List.of("Pointer type", "String type", "User-defined type with named constants", "Floating point type"), 2, "C-C++"),

        			        new Question("How is enum declared?",
        			            List.of("EnumName enum {values};", "enum EnumName {values};", "values enum EnumName;", "enum {values} EnumName;"), 1, "C-C++"),

        			        new Question("What is the default underlying type of enum?",
        			            List.of("float", "double", "int", "char"), 2, "C-C++"),

        			        new Question("What are scoped enums (enum class)?",
        			            List.of("Enums with inheritance", "Enums with functions", "Enums with scope", "Enums without values"), 2, "C-C++"),

        			        new Question("Can enums have duplicate values?",
        			            List.of("Yes", "Only with same name", "Only in different enums", "No"), 0, "C-C++"),

        			        new Question("What are access specifiers in C++?",
        			            List.of("public, private, protected", "static, const, virtual", "new, delete, sizeof", "int, float, char"), 0, "C-C++"),

        			        new Question("What is the default access for class members?",
        			            List.of("public", "protected", "private", "package"), 2, "C-C++"),

        			        new Question("What is the default access for struct members?",
        			            List.of("public", "private", "protected", "package"), 0, "C-C++"),

        			        new Question("What can access private members?",
        			            List.of("Only member functions", "Other classes", "Global functions", "Any function"), 0, "C-C++"),

        			        new Question("What can access protected members?",
        			            List.of("Global functions", "Only member functions", "Any class", "Member functions and derived classes"), 3, "C-C++"),

        			        new Question("What is a friend function?",
        			            List.of("Static function", "Function that can access private members", "Virtual function", "Constructor"), 1, "C-C++"),

        			        new Question("Can friend functions be inherited?",
        			            List.of("Only with virtual", "Only in base class", "Yes", "No"), 3, "C-C++"),

        			        new Question("What is a nested class?",
        			            List.of("Class within a class", "Abstract class", "Template class", "Class with inheritance"), 0, "C-C++"),

        			        new Question("What is an abstract class?",
        			            List.of("Class with pure virtual function", "Class with friend functions", "Class with no members", "Class with only static members"), 0, "C-C++"),

        			        new Question("What is a pure virtual function?",
        			            List.of("Function with no body", "Function with = 0", "Static function", "Friend function"), 1, "C-C++"),

        			        new Question("How is object created dynamically?",
        			            List.of("Using new operator", "Using malloc", "Using alloc", "Using create"), 0, "C-C++"),

        			        new Question("How is dynamic object destroyed?",
        			            List.of("Using delete operator", "Using free", "Using destroy", "Using remove"), 0, "C-C++"),

        			        new Question("What is RAII in C++?",
        			            List.of("Resource Acquisition Is Initialization", "Register Allocation Instruction", "Runtime Allocation Information", "Random Access Iterator Interface"), 0, "C-C++"),

        			        new Question("What is object slicing?",
        			            List.of("When derived object assigned to base object", "When memory is allocated", "When object is destroyed", "When constructor fails"), 0, "C-C++"),
        			        new Question("What is a delegating constructor?",
        			                List.of("Constructor that deletes objects", "Constructor that calls another constructor", "Static constructor", "Virtual constructor"), 1, "C-C++"),

        			            new Question("What is an explicit constructor?",
        			                List.of("Prevents implicit conversions", "Makes constructor virtual", "Allows all conversions", "Makes constructor static"), 0, "C-C++"),

        			            new Question("Can constructor be private?",
        			                List.of("Yes", "Only in abstract classes", "Only with friend", "No"), 0, "C-C++"),

        			            new Question("What is a move constructor?",
        			                List.of("Copies all data", "Allocates new memory", "Transfers resources from temporary object", "Destroys old object"), 2, "C-C++"),

        			            new Question("Where are static variables initialized?",
        			                List.of("Outside the class", "Inside constructor", "In main function", "In destructor"), 0, "C-C++"),

        			            new Question("When are static variables initialized?",
        			                List.of("Before main() function", "When first used", "When object is created", "When program ends"), 0, "C-C++"),

        			            new Question("Can static member be constant?",
        			                List.of("Yes", "Only in derived classes", "Only with virtual", "No"), 0, "C-C++"),

        			            new Question("What is static object?",
        			                List.of("Object with static storage duration", "Temporary object", "Constant object", "Object that cannot move"), 0, "C-C++"),

        			            new Question("Can enums be used in switch statements?",
        			                List.of("Only scoped enums", "No", "Only with default", "Yes"), 3, "C-C++"),

        			            new Question("What is enum forward declaration?",
        			                List.of("Declaring enum without values", "Declaring enum in function", "Declaring enum with values", "Declaring enum in class"), 0, "C-C++"),

        			            new Question("Can enum values be explicitly set?",
        			                List.of("Yes", "Only first value", "No", "Only last value"), 0, "C-C++"),

        			            new Question("What is the size of empty enum?",
        			                List.of("Implementation defined", "1 byte", "4 bytes", "0 bytes"), 0, "C-C++"),

        			            new Question("Can 'this' pointer be null?",
        			                List.of("Only in static functions", "Yes always", "No in valid code", "Only in destructor"), 2, "C-C++"),

        			            new Question("How to return current object from method?",
        			                List.of("return *this;", "return this;", "return obj;", "return &this;"), 0, "C-C++"),

        			            new Question("Can 'this' be used in initialization list?",
        			                List.of("No", "Only with static", "Yes", "Only in base class"), 2, "C-C++"),

        			            new Question("What is virtual destructor?",
        			                List.of("Ensures proper destruction of derived objects", "Faster destruction", "Automatic destruction", "Static destruction"), 0, "C-C++"),

        			            new Question("When is virtual destructor needed?",
        			                List.of("When deleting through base pointer", "Never", "Always", "Only with static members"), 0, "C-C++"),

        			            new Question("Can destructor throw exception?",
        			                List.of("Not recommended", "Always", "Never", "Only in debug mode"), 0, "C-C++"),

        			            new Question("What is composition?",
        			                List.of("Is-a relationship", "Has-a relationship", "Inherits relationship", "Uses relationship"), 1, "C-C++"),

        			            new Question("What is aggregation?",
        			                List.of("Weak has-a relationship", "Strong has-a relationship", "Uses relationship", "Is-a relationship"), 0, "C-C++"),

        			            new Question("What is association?",
        			                List.of("Uses relationship", "Is-a relationship", "Contains relationship", "Has-a relationship"), 0, "C-C++"),

        			            new Question("Where are objects stored?",
        			                List.of("Stack or Heap", "Register", "Only Stack", "Only Heap"), 0, "C-C++"),

        			            new Question("What is stack object?",
        			                List.of("Object with automatic storage", "Static object", "Object with dynamic storage", "Global object"), 0, "C-C++"),

        			            new Question("What is heap object?",
        			                List.of("Object with dynamic storage", "Static object", "Register object", "Object with automatic storage"), 0, "C-C++"),

        			            new Question("What is const member function?",
        			                List.of("Function that cannot modify members", "Function that must modify members", "Static function", "Virtual function"), 0, "C-C++"),
        			            new Question("Can const object call non-const methods?",
        			                    List.of("Only static methods", "Only virtual methods", "No", "Yes"), 2, "C-C++"),

        			                new Question("What is mutable member?",
        			                    List.of("Can be modified in const function", "Constant member", "Static member", "Cannot be modified"), 0, "C-C++"),

        			                new Question("What is base class?",
        			                    List.of("Class being inherited from", "Friend class", "Static class", "Class that inherits"), 0, "C-C++"),

        			                new Question("What is derived class?",
        			                    List.of("Class that inherits", "Class being inherited from", "Static class", "Abstract class"), 0, "C-C++"),

        			                new Question("Can constructor be inherited?",
        			                    List.of("No", "Only default constructor", "Yes", "Only copy constructor"), 2, "C-C++"),

        			                new Question("Can operators be overloaded for classes?",
        			                    List.of("Only arithmetic operators", "Only comparison operators", "No", "Yes"), 3, "C-C++"),

        			                new Question("What is the syntax for operator overloading?",
        			                    List.of("returnType operator symbol(parameters)", "operator returnType symbol(parameters)", "symbol operator(parameters)", "function operator symbol()"), 0, "C-C++"),

        			                new Question("Can friend be a class?",
        			                    List.of("Yes", "Only base class", "No", "Only derived class"), 0, "C-C++"),

        			                new Question("Where is friend declaration placed?",
        			                    List.of("In class definition", "Outside class", "In separate file", "In main function"), 0, "C-C++"),

        			                new Question("What is static local variable in function?",
        			                    List.of("Retains value between calls", "Shared among functions", "Reinitialized each call", "Global variable"), 0, "C-C++"),

        			                new Question("When is static local variable initialized?",
        			                    List.of("First time function is called", "During compilation", "When function ends", "When program starts"), 0, "C-C++"),

        			                new Question("What is object lifetime?",
        			                    List.of("Time between construction and destruction", "Time function executes", "Time program runs", "Time memory allocated"), 0, "C-C++"),

        			                new Question("What is storage duration?",
        			                    List.of("How long object exists in memory", "Object value", "Object size", "Object type"), 0, "C-C++"),

        			                new Question("Can enum be a class member?",
        			                    List.of("Yes", "Only private member", "Only public member", "No"), 0, "C-C++"),

        			                new Question("What is anonymous enum?",
        			                    List.of("Enum without name", "Enum in namespace", "Enum in function", "Enum with empty values"), 0, "C-C++"),

        			                new Question("Can 'this' be used in static functions?",
        			                    List.of("No", "Only if function is virtual", "Yes", "Only in base class"), 0, "C-C++"),

        			                new Question("What is the value of 'this' in constructor?",
        			                    List.of("Address of object being constructed", "Random value", "Null pointer", "Address of base class"), 0, "C-C++"),

        			                new Question("Order of constructor calls in inheritance?",
        			                    List.of("Base first, then derived", "Random order", "Simultaneous", "Derived first, then base"), 0, "C-C++"),

        			                new Question("Order of destructor calls in inheritance?",
        			                    List.of("Derived first, then base", "Base first, then derived", "Random order", "Simultaneous"), 0, "C-C++"),

        			                new Question("How to initialize static const integral member?",
        			                    List.of("In class definition", "Outside class", "In constructor", "In destructor"), 0, "C-C++"),

        			                new Question("What is POD (Plain Old Data) in C++?",
        			                    List.of("Compatible with C struct", "Template class", "Class with virtual functions", "Abstract class"), 0, "C-C++"),

        			                new Question("What is trivial constructor?",
        			                    List.of("Compiler-generated default constructor", "Move constructor", "Copy constructor", "Constructor with parameters"), 0, "C-C++"),

        			                new Question("What is rule of three?",
        			                    List.of("Need destructor, copy constructor, copy assignment", "Three constructors needed", "Three inheritance levels", "Three members minimum"), 0, "C-C++"),

        			                new Question("What is rule of five?",
        			                    List.of("Adds move constructor and move assignment to rule of three", "Five inheritance levels", "Five members minimum", "Five constructors needed"), 0, "C-C++"),

        			                new Question("What is rule of zero?",
        			                    List.of("Use compiler-generated special members", "Zero members in class", "No special members", "Zero parameters in constructor"), 0, "C-C++")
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
