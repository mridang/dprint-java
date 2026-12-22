package dev.mridang.dprint.catalog.v23safe;

/** Holds members that change in ways that keep every caller working. */
public class Mods {
  /** Is fixed. */
  public final int fin = 1;

  /** Is stored. */
  public int trans;

  /** Is six. */
  public static final int SIX = 6;

  /** Creates it. */
  public Mods() {}

  void hidden() {}

  /** Syncs. */
  public void sync() {}

  /**
   * Orders its tags.
   *
   * @param a the first
   * @param b the second
   */
  public void order(int a, int b) {}

  /**
   * Takes values.
   *
   * @param a the values
   */
  @SafeVarargs
  public static void many(String... a) {}

  /**
   * Takes a value.
   *
   * @param a the value
   */
  public void param(final String a) {}

  /**
   * Prints.
   *
   * @return the text
   */
  @Override
  public String toString() {
    return "m";
  }
}
