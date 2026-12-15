import java.util.*;
import java.util.function.*;

public class E12 {
  public static void main(String[] args) {
    var strings = new ArrayList<>(Arrays.asList("aaa", "b", "cc", "", "dddddd", "eeee", "f", "gg"));
  
    System.out.println("Print all strings whose length is 3 or greater:");
    processStrings(strings, /* lambda */, /* lambda */);

    System.out.println("\nSort reverse alphabetically:");
    strings.sort( /* lambda */ );
    System.out.println(strings);

    System.out.println("\nOn one line, print the lengths of all strings if they are not empty:");
    processStrings(strings, /* lambda */, /* lambda */);
    System.out.println();

    System.out.print("\nSort according to string length;");
    System.out.println(" use alphabetical order if two strings have the same length:");
    strings.sort(
      /* multi-line lambda */
    );
    System.out.println(strings);

    // compare the first letter of the two strings, returning true or false:
    BiPredicate<String, String> pred = 
      /* multi-line lambda */
    ;
    System.out.println("\nCopy all strings whose first letter is alphabetically greater than the second parameter into a new list:");
    System.out.println(assemble(strings, "d", pred));

    System.out.println("\nCopy all strings whose first letter is alphabetically less than or equal to the second parameter (or are blank) into a new list:");
    System.out.println(assemble(strings, "e", pred.negate()));
  }

  // The function below is called as follows:
  // processStrings(list, criterion, action);
  // for each item in the "list",
  //  pass to "criterion" which returns true or false,
  //  and perform the "action" if criterion was true

  public static void processStrings(List<String> strings, Predicate<String> criterion, Consumer<String> action) {
    for (var s : strings) {
      if (criterion.test(s)) {
        action.accept(s);
      }
    }
  }  

  public static ArrayList<String> assemble(List<String> strings, String match, BiPredicate<String, String> f) {
    ArrayList<String> abc = new ArrayList<String>();
    processStrings(strings, s -> f.test(match, s), s -> abc.add(s));
    return abc;
  }
}