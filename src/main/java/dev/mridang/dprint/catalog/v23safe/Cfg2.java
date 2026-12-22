package dev.mridang.dprint.catalog.v23safe;

/** Configures twice. */
public @interface Cfg2 {
  /**
   * Returns a.
   *
   * @return a
   */
  int a() default 1;

  /**
   * Returns b.
   *
   * @return b
   */
  int b() default 2;
}
