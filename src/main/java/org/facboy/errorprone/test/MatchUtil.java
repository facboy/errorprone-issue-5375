package org.facboy.errorprone.test;

import java.util.function.Consumer;
import org.facboy.errorprone.test.Match.EqMatch;

public final class MatchUtil {

  public static void collectMatchValues(Match match, Consumer<String> out) {
    switch (match) {
      case EqMatch(String sourceKey, String targetKey) -> {
        out.accept(sourceKey);
        out.accept(targetKey);
      }
      default -> {}
    }
  }
}
