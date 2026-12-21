package dev.mridang.dprint.spike;

/** Spike fixture holding the public API that the spike pull requests change. */
public class Api {
  /** Constant that stays. */
  public static final int KEEP_LIMIT = 10;

  /** Constant whose value changes. */
  public static final int LIMIT = 10;

  /** Constant that is removed. */
  public static final int OLD_LIMIT = 5;

  /** Field that stays. */
  public String label;

  /** Field whose type changes. */
  public int count;

  /** Field that is removed. */
  public long stale;

  /** Creates the fixture. */
  public Api() {}

  /**
   * Method whose parameter type changes.
   *
   * @param name the name
   * @return the greeting
   */
  public String greet(int name) {
    return "" + name;
  }

  /**
   * Method that gains a required parameter.
   *
   * @param a first
   * @param b second
   * @param c third
   * @return the sum
   */
  public int add(int a, int b, int c) {
    return a + b + c;
  }

  /**
   * Method that loses a parameter.
   *
   * @param a first
   */
  public void drop(int a) {}

  /**
   * Method whose return type changes.
   *
   * @param a the input
   * @return the output
   */
  public long widen(int a) {
    return a;
  }

  /**
   * Method that is renamed.
   *
   * @param a the input
   */
  public void newName(int a) {}

  /** Method that is removed. */
  public void removeMe() {}

  /** Static method that is removed. */
  public static void staticRemove() {}

  /** Method that becomes private. */
  public void hide() {}

  /** Method that is untouched. */
  public void stable() {}

  /** Nested class that stays. */
  public static class Nested {
    /**
     * Creates it.
     *
     * @param size the size
     */
    public Nested(int size) {}

    /** Nested method that is removed. */
    public void gone() {}

    /** Nested method that stays. */
    public void kept() {}
  }

  /** Nested class that is removed. */
  public static class NestedGone {
    /** Creates it. */
    public NestedGone() {}
  }

  /** Nested enum. */
  public enum Color {
    /** Stays. */
    RED,
    /** Stays. */
    GREEN,
    /** Removed. */
    BLUE
  }

  /** Nested interface. */
  public interface Shape {
    /**
     * Method that stays.
     *
     * @return the area
     */
    double area();

    /** Method that is removed. */
    void draw();
  }

  /**
   * Nested record.
   *
   * @param x the x
   * @param y the y
   */
  public record Point(int x, long y) {}

  /** Base class. */
  public static class Base {
    /** Creates it. */
    public Base() {}
  }

  /** Other base class. */
  public static class OtherBase {
    /** Creates it. */
    public OtherBase() {}
  }

  /** Class whose parent changes. */
  public static class Child extends Base {
    /** Creates it. */
    public Child() {}
  }

  /** Class that implements an interface that is later dropped. */
  public static class Impl implements Shape {
    /** Creates it. */
    public Impl() {}

    @Override
    public double area() {
      return 0;
    }

    @Override
    public void draw() {}
  }

  /** Class whose interface list stays. */
  public static class Plain {
    /** Creates it. */
    public Plain() {}
  }
}
