package dev.mridang.dprint.catalog;

import java.io.IOException;
import java.util.List;

/** Is the class for extra combinations. */
public class Extra {
  /** Creates it. */
  public Extra() {}

  /** Is an annotation. */
  public @interface Ann {
    /**
     * Changes its default.
     *
     * @return the value
     */
    String d() default "y";
  }

  /** Is a class whose constructor gains a throws. */
  public static class CtorThrows {
    /**
     * Creates it.
     *
     * @throws IOException never
     */
    public CtorThrows() throws IOException {}
  }

  /** Is an interface whose method return changes. */
  public interface Gen {
    /**
     * Returns items.
     *
     * @return the items
     */
    List<Integer> items();
  }

  /** Is an enum whose constant is renamed. */
  public enum Renamed {
    /** The new. */
    NEW
  }

  /** Is an enum that loses an interface. */
  public enum Impl {
    /** The a. */
    A
  }

  /** Is a field that changes type. */
  public List<Integer> listField;

  /** Becomes package-private. */
  void toPkg() {}

  /** Becomes private. */
  private int toPrivate;

  /**
   * Stops being varargs.
   *
   * @param a the a
   */
  public void vi(int a) {}

  /** Is a parent. */
  public static class Parent {
    /** Creates it. */
    public Parent() {}

    /** Overridden. */
    public void over() {}

    /** Method that moves up. */
    public void up() {}
  }

  /** Child that stops overriding. */
  public static class Child extends Parent {
    /** Creates it. */
    public Child() {}

  }

  /** Is a child whose method moves up. */
  public static class UpChild extends Parent {
    /** Creates it. */
    public UpChild() {}
  }

  /** Is a middle class. */
  public static class Mid extends Child {
    /** Creates it. */
    public Mid() {}
  }

  /** Is an interface with a constant. */
  public interface Consts {
    /** Is a constant. */
    int X = 2;
  }

  /**
   * Array dimensions change.
   *
   * @param a the a
   */
  public void dim(int[][] a) {}

  /**
   * Wildcard bound changes.
   *
   * @return the list
   */
  public List<? extends Integer> wc() {
    return null;
  }
}
