package dev.mridang.dprint.catalog;

import java.util.List;

/** Is the class for visibility and generics changes. */
public class Gen {
  /** Creates it. */
  public Gen() {}

  /** Becomes protected. */
  public void vis1() {}

  /** Is a nested class that loses visibility. */
  public static class VisNested {
    /** Creates it. */
    public VisNested() {}
  }

  /** Is a class whose constructor loses visibility. */
  public static class CtorVis {
    /** Creates it. */
    public CtorVis() {}
  }

  /** Becomes public. */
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
   * Class that gains a bound.
   *
   * @param <T> the t
   */
  public static class Box3<T> {
    /** Creates it. */
    public Box3() {}
  }

  /**
   * Class that loses a bound.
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
   * Class whose bound tightens.
   *
   * @param <T> the t
   */
  public static class Box6<T extends Number> {
    /** Creates it. */
    public Box6() {}
  }

  /**
   * Class whose parameters swap.
   *
   * @param <K> the k
   * @param <V> the v
   */
  public static class Pair2<K extends CharSequence, V extends Number> {
    /** Creates it. */
    public Pair2() {}
  }

  /**
   * Wildcard goes away.
   *
   * @param a the a
   */
  public void wild(List<? extends Number> a) {}

  /**
   * Method gains a bound.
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
   * Interface gains a bound.
   *
   * @param <T> the t
   */
  public interface Iface2<T> {
    /** Does it. */
    void doIt();
  }
}
