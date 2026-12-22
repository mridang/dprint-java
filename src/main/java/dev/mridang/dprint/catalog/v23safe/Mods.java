package dev.mridang.dprint.catalog.v23safe;

/** Holds members that change in safe ways. */
public class Mods {
  /** Is fixed. */
  public int fin = 1;

  /** Is stored. */
  public transient int trans;

  /** Is six. */
  public static final int SIX = 2 * 3;

  /** Creates it. */
  public Mods() {}

  /** Syncs. */
  public synchronized void sync() {}

  /**
   * Orders its tags.
   *
   * @param b the second
   * @param a the first
   */
  public void order(int a, int b) {}

  /**
   * Takes values.
   *
   * @param a the values
   */
  public static void many(String... a) {}

  /**
   * Takes a value.
   *
   * @param a the value
   */
  public void param(String a) {}

  /**
   * Prints.
   *
   * @return the text
   */
  public String toString() {
    return "m";
  }
}
