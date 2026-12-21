package dev.mridang.dprint.catalog;

import java.io.IOException;
import java.util.List;

/** Extra combinations. */
public class Extra {
  /** Creates it. */
  public Extra() {}

  /** Annotation whose default value changes. */
  public @interface Ann {
    /**
     * Default changes.
     *
     * @return the value
     */
    String d() default "x";
  }

  /** Constructor holder. */
  public static class CtorThrows {
    /** Creates it. */
    public CtorThrows() {}
  }

  /** Interface whose generic return changes. */
  public interface Gen {
    /**
     * Returns a list.
     *
     * @return the list
     */
    List<String> items();
  }

  /** Enum whose constant is renamed. */
  public enum Renamed {
    /** The old. */
    OLD
  }

  /** Enum that loses an interface. */
  public enum Impl implements Runnable {
    /** The a. */
    A;

    @Override
    public void run() {}
  }

  /** Field whose generic argument changes. */
  public List<String> listField;

  /** Method that becomes package-private. */
  protected void toPkg() {}

  /** Field that becomes private. */
  public int toPrivate;

  /**
   * Varargs of int that becomes a single int.
   *
   * @param a the a
   */
  public void vi(int... a) {}

  /** Parent whose method is overridden. */
  public static class Parent {
    /** Creates it. */
    public Parent() {}

    /** Overridden. */
    public void over() {}
  }

  /** Child that stops overriding. */
  public static class Child extends Parent {
    /** Creates it. */
    public Child() {}

    /** Overridden. */
    @Override
    public void over() {}
  }

  /** Child that gains a method that the parent now has. */
  public static class Lifted extends Parent {
    /** Creates it. */
    public Lifted() {}

    /** Method that moves up. */
    public void up() {}
  }

  /** Subclass that becomes a more specific subclass. */
  public static class Mid extends Parent {
    /** Creates it. */
    public Mid() {}
  }

  /** Interface constant whose value changes. */
  public interface Consts {
    /** The value. */
    int X = 1;
  }

  /** Method whose throws is generic-free but parameter array dimension changes. */
  public void dim(int[] a) {}

  /** Method whose return becomes a wildcard. */
  public List<? extends Number> wc() {
    return null;
  }

  /** Method whose parameter list reorders same types. */
  public void same(int a, int b) {}

  /** Static method that becomes static final-less overload. */
  public static void st(int a) {}

  /** Suppresses unused import. */
  public void io() throws IOException {}
}
