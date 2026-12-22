package dev.mridang.dprint.catalog.v23fresh;

/** Annotates. */
public @interface Ann {
  /**
   * Returns v.
   *
   * @return v
   */
  int v() default 1;

  /**
   * Returns the name.
   *
   * @return the name
   */
  String name();
}
