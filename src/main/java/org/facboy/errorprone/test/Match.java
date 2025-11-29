package org.facboy.errorprone.test;

public sealed interface Match {

  record EqMatch(String targetKey, String sourceKey) implements Match {}
}
