// Utilis: Version 1.2 (Optimization update)

//------------------------------------
// *Optimized the Utilis code;
// *Added a few new functions;
// *Made my coding style predictable;
// *Code now looks more human;
// *Changed the demo script;
//------------------------------------

// Public domain Utilis toolkit. Requires Java 21+ versions to run smoothly.

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;
import java.util.Arrays;
import java.util.Objects;
import java.util.stream.IntStream;
import java.util.ArrayList;

// Class: Main
public class Main {
  // Built-in variables and lists
  private static final String EXAMPLE_GREETING = "Hello, World!";
  private static final int INDENT = 4;
  private static final double VERSION = 1.2;

  private static final List<String> ANIMALS = List.of(
      "Dog",
      "Cat",
      "Hamster",
      "Horse",
      "Mouse",
      "Eagle",
      "Fox",
      "Wolf"
  );

  // Main
  public static void main(String[] args) {
    Utilis.banner(Utilis.format("Welcome to Java's Custom 'Utilis v@' Toolkit!", VERSION));
    Utilis.skipLine();
    Utilis.log(EXAMPLE_GREETING);
    Utilis.skipLine();
    Utilis.lineDivision();
    Utilis.skipLine();

    Utilis.formattedLog("Your lucky animal: @", Utilis.randindex(ANIMALS));
    Utilis.formattedLog("Your lucky number: @", Utilis.randindex(Utilis.getRange(0, 10)));
    Utilis.skipLine();

    Utilis.log("------- [How lucky are you?] -------");
    for (int n : Utilis.getRange(1, 9)) {
      Utilis.formattedLog(
          "@@@% chance: @",
          "|",
          Utilis.getIndented("", INDENT),
          n * 10,
          Utilis.customReturn(
              Utilis.getChance(n * 10),
              "✅ PASSED!",
              "❌ NOT PASSED"
          ) // customReturn: Nested method, depth: 1
      ); // formattedLog: End of nested methods
    }
    Utilis.drawLineWithLength(36);

  }

}



// Class: Utilis
class Utilis {
  // Nested Class: Helper
  private static class Helper {
    // Lists
    static final List<Object> FALSY_THINGS = Arrays.asList(
      0,
      0L,
      0.0,
      -0.0,
      0.0f,
      -0.0f,
      (byte) 0,
      (short) 0,

      Double.NaN,
      Float.NaN,
      List.of(),

      null,
      "",
      false,
      '\0'
    );

    // Functions
    public static String getLocation() {

      StackWalker.StackFrame caller = StackWalker.getInstance()
          .walk(frames -> frames.skip(2).findFirst())
          .orElse(null);
      String location = (caller != null)
          ? caller.getFileName() + ", line: " + caller.getLineNumber() + ""
          : "unknown";
      
      return location;
    }

    public static void drawLine(int len) {
      System.err.println("-".repeat(len));
    }

  } // End of Nested Class: Helper

  
  // Variables
  private static final Scanner SCANNER = new Scanner(System.in);

  // Console
  public static void log(Object text) {
    // Prints anything to the console
    System.out.println(String.valueOf(text));
  }


  public static void panic(Object text) {
    // Shows a red error message to the console
    System.err.println(String.valueOf(text));
  }

  public static void formattedLog(String text, Object... variables) {
    // Prints formatted text to the console
    if (text == null) { return; }
    System.out.println(format(text, variables));
  }

  public static void formattedPanic(String text, Object... variables) {
    // Prints red formatted error text to the console
    if (text == null) { return; }
    System.err.println(format(text, variables));
  }


  public static void banner(Object text) {
    // Creates a decorated banner that appears on the console
    System.out.println("===-----x [" + text + "] x---===");
  }

  public static void lineDivision() {
    // Prints a long line made for organizing the console
    System.out.println("-------------------------------------------------------------------");
  }

  public static void skipLine() {
    System.out.println("");
  }

  public static void drawLineWithLength(int len) {
    System.out.println("-".repeat(len));
  }

  // String organization
  public static String getIndented(Object text, int len) {
    String output = " ".repeat(len); output += String.valueOf(text);
    return output;
  }

  public static String reverse(Object text) {
    return new StringBuilder(String.valueOf(text))
        .reverse()
        .toString();
  }

  public static String format(String string, Object... variables) {
    // Returns a formatted/concatenated string. To do string concatenation with this function,
    // you use @ to represent variables you placed at the 2nd+ parameters.
    // @ evaluates to a variable's value in the order you've organized your variables inside
    // the 2nd+ parameters. For example:
    // final static String CHUNK1 = "Hello";
    // final static String CHUNK2 = "World";
    // static String phrase = "";
    // phrase = Utilis.format("@, @!", CHUNK1, CHUNK2);
    // Utilis.log(PHRASE);
    // ----------------------------------
    // Hello, World!
    // Note: Backticks (`) coming behind an at sign (@) make format() consider @ as a raw, actual @ symbol.

    if (string == null) { return null; }

    StringBuilder output = new StringBuilder();
    int varIndex = 0;

    for (int i = 0; i < string.length(); i++) {
      char letter = string.charAt(i);
      char prevChar = (i > 0) ? string.charAt(i - 1) : '\0';
      char nextChar = (i + 1 < string.length()) ? string.charAt(i + 1) : '\0';

      if (letter == '@' && varIndex < variables.length && prevChar != '`') {
        output.append(variables[varIndex]);
        varIndex++;
      } else if (!(letter == '`' && nextChar == '@')) {
        output.append(letter);
      }
    }

    return output.toString();
  }


  // Condition Helpers
  public static boolean isText(Object input) {
    return input instanceof String || input instanceof Character;
  }

  public static boolean isNumber(Object input) {
    return input instanceof Number;
  }

  public static boolean isBoolean(Object input) {
    return input instanceof Boolean;
  }

  public static boolean isNull(Object input) {
    return input == null;
  }

  public static boolean isFalsy(Object input) {
    return (Helper.FALSY_THINGS.contains(input));
  }

  public static boolean isTruthy(Object input) {
    return (!(Helper.FALSY_THINGS.contains(input)));
  }

  public static boolean isSame(Object item1, Object item2) {
    return Objects.equals(item1, item2);
  }

  public static Object customReturn(boolean condition, Object returnIfTrue, Object returnIfFalse) {
    return (condition)
        ? returnIfTrue
        : returnIfFalse;
  }

  public static boolean not(boolean condition) {
    return !(condition);
  }

  public static boolean or(boolean condition1, boolean condition2) {
    return condition1 || condition2;
  }

  public static boolean and(boolean condition1, boolean condition2) {
    return condition1 && condition2;
  }

  public static boolean nand(boolean condition1, boolean condition2) {
    return !(condition1 && condition2);
  }

  public static boolean nor(boolean condition1, boolean condition2) {
    return !(condition1 || condition2);
  }

  public static boolean xor(boolean condition1, boolean condition2) {
    return (condition1 || condition2) && !(condition1 && condition2);
  }

  public static boolean xnor(boolean condition1, boolean condition2) {
    return !((condition1 || condition2) && !(condition1 && condition2));
  }

  public static boolean buffer(boolean condition) {
    return condition;
  }

  // Precise Helper Functions For Math
  public static double addition(double a, double b) {
    return BigDecimal.valueOf(a)
        .add(BigDecimal.valueOf(b))
        .doubleValue();
  }

  public static double subtraction(double a, double b) {
    return BigDecimal.valueOf(a)
        .subtract(BigDecimal.valueOf(b))
        .doubleValue();
  }

  public static double multiplication(double a, double b) {
    return BigDecimal.valueOf(a)
        .multiply(BigDecimal.valueOf(b))
        .doubleValue();
  }

  public static Double division(double a, double b) {
    if (b == 0.0 || !Double.isFinite(a) || !Double.isFinite(b)) {
      final String location = Helper.getLocation();
      Helper.drawLine(30);
      System.err.println("Java.Utilis: ArithmeticError (Non-fatal): User called Utilis.division() in an attempt to divide '" + a + "' by '" + b + "'. The program failed to do that operation because Java considers it to have bad values. The error was found at the file: '" + location + "'.");
      Helper.drawLine(10);
      System.err.println("[Recommended solution: Make sure you've called Utilis.division() with a non-zero second parameter ('b'). Check for any sneaky variables set to 0, -Infinity, Infinity, or NaN, too.]");
      System.err.println("""
      Example:
      |  final static double ZERO = 0.0;
      |  Utilis.log(Utilis.toString(Utilis.division(10.0, ZERO))); // This is wrong ❌, can't divide by 0
      |  ----------------------
      |  final static double TWO = 2.0;
      |  Utilis.log(Utilis.toString(Utilis.division(10.0, TWO))); // This is correct ✅, the output will be "5.0".
      """);
      Helper.drawLine(30);
      return null;
    }

    return BigDecimal.valueOf(a)
        .divide(BigDecimal
            .valueOf(b),
            10,
            RoundingMode.HALF_DOWN
        )
        .doubleValue();
  }

  // Control Flow Managing
  public static void waitS(double seconds) {
    // Waits for any given amount in seconds.
    try {
      Thread.sleep((long) (seconds * 1000));
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
  }

  public static void waitMS(long milliseconds) {
    // Waits for any given amount in milliseconds.
    try {
      Thread.sleep(milliseconds);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
  }

  public static void test(boolean condition) {
    if (!(condition)) {
      final String location = Helper.getLocation();
      Helper.drawLine(30);
      System.err.println("Java.Utilis: TestError (fatal): An Utilis.test() condition evaluated to 'false' at the file: '" + location + "'.");
      Helper.drawLine(10);
      System.err.println("[Recommended solution: Inspect your variables' values up until you reach an Utilis.test() function and look for any logic bugs.]");
      System.exit(1);
    }
  }

  // Type safety
  public static void isInitialized(Object variable) {
    // Raises a fatal error if the variable is defined as null.
    if (variable == null) {
      final String location = Helper.getLocation();
      Helper.drawLine(30);
      System.err.println("Java.Utilis: InitializationError (fatal): A 'Utilis.isInitialized()' function was called, and the variable passed into its parameters evaluated to 'null' because it was not initialized. The error was found at the file: '" + location + "'.");
      Helper.drawLine(10);
      System.err.println("[Recommended solution: Always initialize your variable and give it a starting value that is not 'null' so it can be used inside your code without facing a 'NullPointerException' runtime error. If you want to be warned without having your code to crash, check the code below me.]");
      System.err.println("""
      Warning about null values without crashing:
      |  final static Object UNINITIALIZED_VARIABLE = null;
      |  Utilis.isInitialized(UNINITIALIZED_VARIABLE); // This is wrong if you don't want to crash ❌
      |  ----------------------
      |  final static String WARNING = "was not initialized!";
      |  final static Object UNINITIALIZED_VARIABLE = null;
      |  if (Utilis.isNull(UNINITIALIZED_VARIABLE)) {
      |    Utilis.formattedPanic("UNINITIALIZED_VARIABLE @", WARNING); // This is correct ✅. You will see red text saying "UNITIALIZED_VARIABLE was not initialized!".
      |  }
      """);
      System.err.println("""
      Avoiding NullPointerException:
      |  final static String NOTHING = null;
      |  final static int LENGTH = NOTHING.length(); // This is wrong ❌, and raises a NullPointerException error.
      |  ----------------------
      |  final static String NOTHING = ""; // This assigns a non-null value to 'NOTHING'. Creating an empty string here keeps the variable "falsy", but doesn't make Java complain about 'null' values.
      |  final static int LENGTH = NOTHING.length(); // This works and is correct ✅, and this will evaluate to '0'.
      |  Utilis.log(LENGTH); // The output will be "0".
      """);
      Helper.drawLine(30);
      System.exit(1);
    }
  }

  public static String getType(Object variable) {
    if (variable == null) {
      return "null";
    } else if (variable instanceof String) {
      return "String";
    } else if (variable instanceof Integer) {
      return "int";
    } else if (variable instanceof Boolean) {
      return "boolean";
    } else if (variable instanceof Double) {
      return "double";
    } else if (variable instanceof Float) {
      return "float";
    } else if (variable instanceof Short) {
      return "short";
    } else if (variable instanceof Long) {
      return "long";
    } else if (variable instanceof Byte) {
      return "byte";
    } else if (variable instanceof Character) {
      return "char";
    } else if (variable instanceof List) {
      return "List";
    } else {
      return "enum/customType";
    }
  }

  // Data type conversion
  public static String toString(Object input) {
    return String.valueOf(input);
  }

  public static Integer toInt(Object input) {
    try {

      return (input instanceof Number num)
          ? num.intValue()
          : Integer.parseInt(
                String.valueOf(input)
                .trim()
            );

    } catch (NumberFormatException e) {
      final String location = Helper.getLocation();
      Helper.drawLine(30);
      System.err.println("Java.Utilis: TypeError (Non-fatal): Could not convert '" + input + "' into 'int' at the file: '" + location + "'.");
      Helper.drawLine(10);
      System.err.println("[Recommended solution: Make sure the variable/constant you've passed into the parameters can be converted into the desired type, free of lossy conversions.]");
      System.err.println("""
      Example:
      |  Utilis.log(Utilis.toString(10 + Utilis.toInt("abc"))); // This is wrong ❌
      |  ----------------------
      |  Utilis.log(Utilis.toString(10 + Utilis.toInt("5"))); // This is correct ✅, the output will be "15".
      """);
      Helper.drawLine(30);
      return null;
    }
  }

  public static Double toDouble(Object input) {

    try {

      return (input instanceof Number num)
          ? num.doubleValue()
          : Double.parseDouble(String.valueOf(input).trim());

    } catch (NumberFormatException e) {
      final String location = Helper.getLocation();
      Helper.drawLine(30);
      System.err.println("Java.Utilis: TypeError (Non-fatal): Could not convert '" + input + "' into 'double' at the file: '" + location + "'.");
      Helper.drawLine(10);
      System.err.println("[Recommended solution: Make sure the variable or constant you've passed into the parameters can be converted to the desired type, free of lossy conversions.]");
      System.err.println("""
      Example:
      |  Utilis.log(Utilis.toString(10.0 + Utilis.toDouble("abc"))); // This is wrong ❌
      |  ----------------------
      |  Utilis.log(Utilis.toString(Utilis.addition(10.0, Utilis.toDouble("0.5")))); // This is correct ✅, the output will be "10.5".
      """);
      Helper.drawLine(30);
      return null;

    }

  }

  // Input Handling
  public static String getInput(Object text) {
    // Waits for user input. To print nothing, simply pass an empty string into the parameters.
    if (!("".equals(text))) { System.out.println(String.valueOf(text)); }
    return SCANNER.nextLine();
  }

  public static Integer getIntInput(Object text) {
    // A version of getInput() that automatically converts input into an integer.
    // If you don't want the default error text, pass a second parameter with the error text you want.
    while (true) {
      String input = "";
      if (!("".equals(text))) { System.out.println(String.valueOf(text)); }
      input = SCANNER.nextLine();
      try {
        return Integer.parseInt(input.trim());
      } catch (NumberFormatException e) {
        final String location = Helper.getLocation();
        Helper.drawLine(30);
        System.err.println("Java.Utilis: TypeError (Non-fatal): Could not convert '" + input + "' into 'int' at the file: '" + location + "'.");
        Helper.drawLine(10);
        System.err.println("[Recommended solution: Try to submit a whole number next time!]");
        Helper.drawLine(30);
      }
    }
  }

  public static Integer getIntInput(Object text, Object errorText) {
    // A version of getIntInput() that lets you write custom error text.
    String input = "";
    while (true) {
      input = "";
      if (!("".equals(text))) { System.out.println(String.valueOf(text)); }
      input = SCANNER.nextLine();
      try {
        return Integer.parseInt(input.trim());
      } catch (NumberFormatException e) {
        System.err.println(String.valueOf(errorText));
      }
    }
  }

  public static Double getDoubleInput(Object text) {
    // A version of getInput() that automatically converts input into a double.
    // If you don't want the default error text, pass a second parameter with the error text you want.
    String input = "";
    while (true) {
      input = "";
      if (!("".equals(text))) { System.out.println(String.valueOf(text)); }
      input = SCANNER.nextLine();
      try {
        return Double.parseDouble(input.trim());
      } catch (NumberFormatException e) {
        final String location = Helper.getLocation();
        Helper.drawLine(30);
        System.err.println("Java.Utilis: TypeError (Non-fatal): Could not convert '" + input + "' into 'double' at the file: '" + location + "'.");
        Helper.drawLine(10);
        System.err.println("[Recommended solution: Try to submit a number next time!]");
        Helper.drawLine(30);
      }
    }
  }

  public static Double getDoubleInput(Object text, Object errorText) {
    // A version of getDoubleInput() that lets you write custom error text.
    // If you don't want to print any error message, pass an empty string into the second parameter.
    String input = "";
    while (true) {
      input = "";
      if (!("".equals(text))) { System.out.println(String.valueOf(text)); }
      input = SCANNER.nextLine();
      try {
        return Double.parseDouble(input.trim());
      } catch (NumberFormatException e) {
        System.err.println(String.valueOf(errorText));
      }
    }
  }

  // Intermediate Math
  public static double exponentiation(double operand1, double operand2) {
    // Calculates exponentiation.
    return Math.pow(operand1, operand2);
  }

  public static double sqrt(double number) {
    // Calculates the square root of any given number.
    return Math.sqrt(number);
  }

  public static double cbrt(double number) {
    // Calculates the cube root of any given number.
    return Math.cbrt(number);
  }

  public static double nthrt(double operand1, double operand2) {
    // Calculates the n-th root of a double.
    return Math.pow(operand2, 1.0 / operand1);
  }

  // Randomization
  public static int randint(int min, int max) {
    // Returns a random integer inside the given range
    return ThreadLocalRandom
        .current()
        .nextInt(min, max + 1);
  }

  public static boolean getChance(double probabilityPercent) {
    // Returns false if the probabilityPercent% chance fails. Returns true if it succeeds.
    return ThreadLocalRandom
        .current()
        .nextDouble(0, 100) < probabilityPercent;
  }

  public static <T> T randindex(List<T> items) {
    // Returns a random element from any given list.
    if (items == null || items.isEmpty()) { return null; }
    int index = ThreadLocalRandom
        .current()
        .nextInt(items.size());
    return items.get(index);
  }

  // List Handling
  public static <T> T get1Indexed(List<T> items, int index) {
    // Good for beginners and people who come from languages that use 1-indexed lists.
    if (items == null) {
      final String location = Helper.getLocation();
      Helper.drawLine(30);
      System.err.println("Java.Utilis: NullError (Non-fatal): 'Utilis.filterDuplicates' was unable to filter a list's duplicates because User tried to pass in a 'list' defined as 'null' into 'filterDuplicates()' function's parameters at the file: '" + location + "'.");
      Helper.drawLine(10);
      System.err.println("[Recommended solution: Initialize your list and set up its starting values.]");
      Helper.drawLine(30);
      return null;
    }

    if (items.size() == 0) {
      final String location = Helper.getLocation();
      Helper.drawLine(30);
      System.err.println("Java.Utilis: IndexError (Non-fatal): Program failed to execute 'get1Indexed(listName, " + index + ")' because the given list was too short to search for any item. The error was found at the file: '" + location + "'.");
      Helper.drawLine(10);
      System.err.println("[Recommended solution: Add more items to your list.]");
      Helper.drawLine(30);
      return null;
    }

    if (index < 1 || index > items.size()) {
      final String location = Helper.getLocation();
      Helper.drawLine(30);
      System.err.println("Java.Utilis: IndexError (Non-fatal): 'Utilis.get1Indexed(listName, index)' failed to run because the index '" + index + "' of '" + items + "' is out of bounds at the file: '" + location + "'.");
      Helper.drawLine(10);
      System.err.println("[Recommended solution: Adapt your list to contain the required index, or adapt the index to fit inside the size of your list (1 to " + items.size() + ").]");
      System.err.println("""
      Example:
      |  Utilis.log(Utilis.get1Indexed(List.of("Hello", "World"), 3)); // This is wrong ❌
      |  ----------------------
      |  Utilis.log(Utilis.get1Indexed(List.of("Hello", "World"), 2)); // This is correct ✅, the output will be "World".
      """);
      Helper.drawLine(30);
      return null;
    }

    return items.get(index - 1);
  }

  public static List<Integer> getRange(int min, int max) {
    // Returns a list with integers inside the range you've chosen. Doesn't ignore any numbers.
    return IntStream
        .rangeClosed(min, max)
        .boxed()
        .toList();
  }

  public static <T> List<T> filterDuplicates(List<T> group) {
    List<T> usedThings = new ArrayList<>();

    if (group == null) {
      final String location = Helper.getLocation();
      Helper.drawLine(30);
      System.err.println("Java.Utilis: NullError (Non-fatal): 'Utilis.filterDuplicates' was unable to filter a list's duplicates because User tried to pass in a 'list' defined as 'null' into 'filterDuplicates()' function's parameters at the file: '" + location + "'.");
      Helper.drawLine(10);
      System.err.println("[Recommended solution: Initialize your list and set up its starting values.]");
      Helper.drawLine(30);
      return usedThings;
    } else if (group.size() == 0 ) {
      final String location = Helper.getLocation();
      Helper.drawLine(30);
      System.err.println("Java.Utilis: IndexError (Non-fatal): 'Utilis' was unable to filter a list's duplicates because User tried to pass in a 'list' with no items into a 'filterDuplicates()' function's parameters at the file: '" + location + "'.");
      Helper.drawLine(10);
      System.err.println("[Recommended solution: Add an item to your list.]");
      Helper.drawLine(30);
      return usedThings;
    }

    for (T thing : group) {
      if (!(usedThings.contains(thing))) { usedThings.add(thing); }
    }

    return usedThings;
  }

}
