package dev.mridang.dprint.catalog;

import java.util.List;

/** Fixtures for visibility and generics. */
public class Gen {
  /** Creates it. */
  public Gen() {}

  /** Method that becomes protected. */
  protected void vis1() {}

  /** Nested class that becomes package-private. */
  static class VisNested {
    /** Creates it. */
    public VisNested() {}
  }

  /** Nested class whose constructor becomes protected. */
  public static class CtorVis {
    /** Creates it. */
    protected CtorVis() {}
  }

  /** Method that becomes public. */
  public void vis4() {}

  /**
   * Class that gains a type parameter.
   *
   * @param <T> the t
   */
  public static class Box1<T> {
    /** Creates it. */
    public Box1() {}
  }

  /**
   * Class that loses a type parameter.
   */
  public static class Box2 {
    /** Creates it. */
    public Box2() {}
  }

  /**
   * Class whose type parameter gains a bound.
   *
   * @param <T> the t
   */
  public static class Box3<T extends Number> {
    /** Creates it. */
    public Box3() {}
  }

  /**
   * Class whose type parameter loses a bound.
   *
   * @param <T> the t
   */
  public static class Box4<T> {
    /** Creates it. */
    public Box4() {}
  }

  /**
   * Class whose type parameter is renamed.
   *
   * @param <E> the e
   */
  public static class Box5<E> {
    /** Creates it. */
    public Box5() {}
  }

  /**
   * Class whose type parameter bound tightens.
   *
   * @param <T> the t
   */
  public static class Box6<T extends Integer> {
    /** Creates it. */
    public Box6() {}
  }

  /**
   * Class whose type parameters swap.
   *
   * @param <V> the v
   * @param <K> the k
   */
  public static class Pair2<V extends Number, K extends CharSequence> {
    /** Creates it. */
    public Pair2() {}
  }

  /**
   * Parameter wildcard bound changes.
   *
   * @param a the a
   */
  public void wild(List<Number> a) {}

  /**
   * Method type parameter gains a bound.
   *
   * @param <T> the t
   * @param a the a
   */
  public <T extends Number> void mb(T a) {}

  /**
   * Method type parameter is removed.
   *
   * @param a the a
   */
  public void mtp(Object a) {}

  /**
   * Interface whose type parameter gains a bound.
   *
   * @param <T> the t
   */
  public interface Iface2<T extends Number> {
    /** Does it. */
    void doIt();
  }
}
