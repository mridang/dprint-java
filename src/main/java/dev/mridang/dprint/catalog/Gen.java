package dev.mridang.dprint.catalog;

import java.util.List;

/** Fixtures for visibility and generics. */
public class Gen {
  /** Creates it. */
  public Gen() {}

  /** Method that becomes protected. */
  public void vis1() {}

  /** Nested class that becomes package-private. */
  public static class VisNested {
    /** Creates it. */
    public VisNested() {}
  }

  /** Nested class whose constructor becomes protected. */
  public static class CtorVis {
    /** Creates it. */
    public CtorVis() {}
  }

  /** Method that becomes public. */
  protected void vis4() {}

  /** Class that gains a type parameter. */
  public static class Box1 {
    /** Creates it. */
    public Box1() {}
  }

  /**
   * Class that loses a type parameter.
   *
   * @param <T> the t
   */
  public static class Box2<T> {
    /** Creates it. */
    public Box2() {}
  }

  /**
   * Class whose type parameter gains a bound.
   *
   * @param <T> the t
   */
  public static class Box3<T> {
    /** Creates it. */
    public Box3() {}
  }

  /**
   * Class whose type parameter loses a bound.
   *
   * @param <T> the t
   */
  public static class Box4<T extends Number> {
    /** Creates it. */
    public Box4() {}
  }

  /**
   * Class whose type parameter is renamed.
   *
   * @param <T> the t
   */
  public static class Box5<T> {
    /** Creates it. */
    public Box5() {}
  }

  /**
   * Class whose type parameter bound tightens.
   *
   * @param <T> the t
   */
  public static class Box6<T extends Number> {
    /** Creates it. */
    public Box6() {}
  }

  /**
   * Class whose type parameters swap.
   *
   * @param <K> the k
   * @param <V> the v
   */
  public static class Pair2<K extends CharSequence, V extends Number> {
    /** Creates it. */
    public Pair2() {}
  }

  /**
   * Parameter wildcard bound changes.
   *
   * @param a the a
   */
  public void wild(List<? extends Number> a) {}

  /**
   * Method type parameter gains a bound.
   *
   * @param <T> the t
   * @param a the a
   */
  public <T> void mb(T a) {}

  /**
   * Method type parameter is removed.
   *
   * @param <T> the t
   * @param a the a
   */
  public <T> void mtp(T a) {}

  /**
   * Interface whose type parameter gains a bound.
   *
   * @param <T> the t
   */
  public interface Iface2<T> {
    /** Does it. */
    void doIt();
  }
}
