package dev.mridang.dprint.catalog;

/** Fixtures for constants, annotations, moves and deprecation. */
public class Consts {
  /** Creates it. */
  public Consts() {}

  /** String constant whose value changes. */
  public static final String C1 = "one";

  /** Boolean constant whose value changes. */
  public static final boolean C2 = true;

  /** Char constant whose value changes. */
  public static final char C3 = 'a';

  /** Constant that stops being final. */
  public static final int C4 = 1;

  /** Constant that stops being static. */
  public static final int C5 = 1;

  /** Constant whose type changes. */
  public static final int C6 = 1;

  /** Double constant whose value changes. */
  public static final double C15 = 1.5;

  /** Annotation whose elements change. */
  public @interface Ann {
    /**
     * Default is removed.
     *
     * @return the value
     */
    String d() default "x";

    /**
     * Type changes.
     *
     * @return the value
     */
    String t() default "x";

    /**
     * Stays.
     *
     * @return the value
     */
    String s() default "x";
  }

  /** Class that moves to another package. */
  public static class Moved {
    /** Creates it. */
    public Moved() {}
  }

  /** Nested class that moves to the top level. */
  public static class Inner {
    /** Creates it. */
    public Inner() {}
  }

  /** Parent class whose method moves to a subclass. */
  public static class Parent {
    /** Creates it. */
    public Parent() {}

    /** Method that moves down. */
    public void moveDown() {}
  }

  /** Child class. */
  public static class Child extends Parent {
    /** Creates it. */
    public Child() {}
  }

  /** Method that becomes deprecated. */
  public void dep1() {}

  /** Method that becomes deprecated for removal. */
  public void dep2() {}
}
