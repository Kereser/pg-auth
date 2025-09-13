package co.com.crediya.auth.model;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class CommonConstants {

  @NoArgsConstructor(access = AccessLevel.PRIVATE)
  public static class Docs {

    @NoArgsConstructor(access = AccessLevel.PRIVATE)
    public static class Auth {
      public static final String LOGIN_SUMMARY = "User login";
      public static final String LOGIN_DESCRIPTION = "Login by username and password";
      public static final String LOGIN_OPERATION_ID = "loginUser";
    }

    @NoArgsConstructor(access = AccessLevel.PRIVATE)
    public static class User {
      public static final String REGISTER_USER_SUMMARY = "Save user";
      public static final String REGISTER_USER_DESCRIPTION = "Save a new user credentials";
      public static final String REGISTER_USER_OPERATION_ID = "createUser";

      public static final String FIND_BY_ID_NUMBER_SUMMARY = "Find user";
      public static final String FIND_BY_ID_NUMBER_DESCRIPTION = "Find user by id number";
      public static final String FIND_BY_ID_NUMBER_OPERATION_ID = "findUserByIdNumber";

      @NoArgsConstructor(access = AccessLevel.PRIVATE)
      public static class Param {
        public static final String ID_NUMBER = "idNumber";
        public static final String ID_NUMBER_DESC = "Id number of user to found.";
      }
    }
  }
}
