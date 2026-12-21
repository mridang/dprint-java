package dev.mridang.dprint.catalog;

/** Fixtures for kind and inheritance changes. */
public class Kinds {
  /** Creates it. */
  public Kinds() {}

  /** Base class. */
  public static class Base {
    /** Creates it. */
    public Base() {}
  }

  /** Class that becomes an interface. */
  public static class K1 {
    /** Creates it. */
    public K1() {}
  }

  /** Interface that becomes a class. */
  public interface K2 {}

  /** Class that becomes an enum. */
  public static class K3 {
    /** Creates it. */
    public K3() {}
  }

  /** Class that becomes a record. */
  public static class K4 {
    /** Creates it. */
    public K4() {}
  }

  /**
   * Record that becomes a class.
   *
   * @param a the a
   */
  public record K5(int a) {}

  /** Enum that becomes a class. */
  public enum K6 {
    /** The a. */
    A
  }

  /** Static nested class that becomes an inner class. */
  public static class K7 {
    /** Creates it. */
    public K7() {}
  }

  /** Interface that becomes sealed. */
  public interface K8 {}

  /** Implementation of the interface. */
  public static final class K8Impl implements K8 {
    /** Creates it. */
    public K8Impl() {}
  }

  /** Class that loses its superclass. */
  public static class K9 extends Base {
    /** Creates it. */
    public K9() {}
  }

  /** Interface that loses a super-interface. */
  public interface K10 extends Runnable {}

  /** Class that gains an interface. */
  public static class K11 {
    /** Creates it. */
    public K11() {}
  }

  /**
   * Record that gains a component.
   *
   * @param a the a
   */
  public record K12(int a) {}

  /**
   * Record that loses a component.
   *
   * @param a the a
   * @param b the b
   */
  public record K13(int a, int b) {}

  /** Enum whose constants are reordered. */
  public enum K14 {
    /** The a. */
    A,
    /** The b. */
    B,
    /** The c. */
    C
  }

  /** Enum that gains a constant. */
  public enum K15 {
    /** The a. */
    A
  }
}
