package dev.mridang.dprint.catalog.v21safe;

/** Holds classes with constructors. */
public class NbCtors {
  /** Creates it. */
  public NbCtors() {}

  /** Has a protected constructor. */
  public static class Prot {
    /** Creates it. */
    public Prot() {}
  }

  /** Has a constructor that gains an unchecked exception. */
  public static class Thr {
    /** Creates it. */
    public Thr() throws IllegalArgumentException {}
  }
}
