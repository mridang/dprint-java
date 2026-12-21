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
  public interface K1 {}

  /** Interface that becomes a class. */
  public static class K2 {
    /** Creates it. */
    public K2() {}
  }

  /** Class that becomes an enum. */
  public enum K3 {
    /** The a. */
    A
  }

  /**
   * Class that becomes a record.
   *
   * @param a the a
   */
  public record K4(int a) {}

  /**
   * Record that becomes a class.
   */
  public static class K5 {
    /** Creates it. */
    public K5() {}
  }

  /** Enum that becomes a class. */
  public static class K6 {
    /** Creates it. */
    public K6() {}
  }

  /** Static nested class that becomes an inner class. */
  public class K7 {
    /** Creates it. */
    public K7() {}
  }

  /** Interface that becomes sealed. */
  public sealed interface K8 permits K8Impl {}

  /** Implementation of the interface. */
  public static final class K8Impl implements K8 {
    /** Creates it. */
    public K8Impl() {}
  }

  /** Class that loses its superclass. */
  public static class K9 {
    /** Creates it. */
    public K9() {}
  }

  /** Interface that loses a super-interface. */
  public interface K10 {}

  /** Class that gains an interface. */
  public static class K11 implements java.io.Serializable {
    /** Creates it. */
    public K11() {}
  }

  /**
   * Record that gains a component.
   *
   * @param a the a
   * @param b the b
   */
  public record K12(int a, int b) {}

  /**
   * Record that loses a component.
   *
   * @param a the a
   */
  public record K13(int a) {}

  /** Enum whose constants are reordered. */
  public enum K14 {
    /** The c. */
    C,
    /** The a. */
    A,
    /** The b. */
    B
  }

  /** Enum that gains a constant. */
  public enum K15 {
    /** The a. */
    A,
    /** The b. */
    B
  }
}
