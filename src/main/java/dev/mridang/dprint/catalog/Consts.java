package dev.mridang.dprint.catalog;

/** Is the class for constant, annotation and move changes. */
public class Consts {
  /** Creates it. */
  public Consts() {}

  /** Is a string. */
  public static final String C1 = "one";

  /** Is a boolean. */
  public static final boolean C2 = true;

  /** Is a char. */
  public static final char C3 = 'a';

  /** Stops being final. */
  public static final int C4 = 1;

  /** Stops being static. */
  public static final int C5 = 1;

  /** Becomes long. */
  public static final int C6 = 1;

  /** Is a double. */
  public static final double C15 = 1.5;

  /** Is an annotation. */
  public @interface Ann {
    /**
     * Loses its default.
     *
     * @return the value
     */
    String d() default "x";

    /**
     * Stays.
     *
     * @return the value
     */
    String s() default "x";

    /**
     * Changes type.
     *
     * @return the value
     */
    String t() default "x";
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

  /** Is a parent. */
  public static class Parent {
    /** Creates it. */
    public Parent() {}

    /** Method that moves down. */
    public void moveDown() {}
  }

  /** Is a child. */
  public static class Child extends Parent {
    /** Creates it. */
    public Child() {}
  }

  /** Method that becomes deprecated. */
  public void dep1() {}

  /** Method that becomes deprecated for removal. */
  public void dep2() {}
}
