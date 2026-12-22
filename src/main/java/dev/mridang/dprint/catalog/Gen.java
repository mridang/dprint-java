package dev.mridang.dprint.catalog;

import java.util.List;

/** Is the class for visibility and generics changes. */
public class Gen {
  /** Creates it. */
  public Gen() {}

  /** Becomes protected. */
  protected void vis1() {}

  /** Is a nested class that loses visibility. */
  static class VisNested {
    /** Creates it. */
    public VisNested() {}
  }

  /** Is a class whose constructor loses visibility. */
  public static class CtorVis {
    /** Creates it. */
    protected CtorVis() {}
  }

  /** Becomes public. */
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
   * Class that gains a bound.
   *
   * @param <T> the t
   */
  public static class Box3<T extends Number> {
    /** Creates it. */
    public Box3() {}
  }

  /**
   * Class that loses a bound.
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
   * Class whose bound tightens.
   *
   * @param <T> the t
   */
  public static class Box6<T extends Integer> {
    /** Creates it. */
    public Box6() {}
  }

  /**
   * Class whose parameters swap.
   *
   * @param <V> the v
   * @param <K> the k
   */
  public static class Pair2<V extends Number, K extends CharSequence> {
    /** Creates it. */
    public Pair2() {}
  }

  /**
   * Wildcard goes away.
   *
   * @param a the a
   */
  public void wild(List<Number> a) {}

  /**
   * Method gains a bound.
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
   * Interface gains a bound.
   *
   * @param <T> the t
   */
  public interface Iface2<T extends Number> {
    /** Does it. */
    void doIt();
  }
}
