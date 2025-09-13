package co.com.crediya.auth.api.helper;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class RestConstants {

  @NoArgsConstructor(access = AccessLevel.PRIVATE)
  public static class Api {
    public static final String STATUS = "/status";
  }

  @NoArgsConstructor(access = AccessLevel.PRIVATE)
  public static class AuthAPI {
    public static final String LOGIN = "/api/v1/auth/login";
  }

  @NoArgsConstructor(access = AccessLevel.PRIVATE)
  public static class UserAPI {
    public static final String USERS = "/api/v1/users";
    public static final String ID_NUMBER = "/api/v1/users/{idNumber}";

    @NoArgsConstructor(access = AccessLevel.PRIVATE)
    public static class PathVar {
      public static final String ID_NUMBER = "idNumber";
    }
  }
}
