package dev.mridang.dprint.catalog.v24safe;

import java.util.List;

/** Has a method that gains a safe varargs marker. */
public class JVar {
  /** Creates it. */
  public JVar() {}

  /**
   * Takes lists.
   *
   * @param lists the lists
   */
  @SafeVarargs
  public static void many(List<String>... lists) {}
}
