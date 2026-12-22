package dev.mridang.dprint.catalog.safe;

/** Is an annotation. */
public @interface SafeAnn {
  /**
   * Is the first.
   *
   * @return the value
   */
  String a() default "";

  /**
   * Is the second.
   *
   * @return the value
   */
  int b() default 0;
}
