package co.com.crediya.auth.api;

import org.springdoc.webflux.core.fn.SpringdocRouteBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import co.com.crediya.auth.api.helper.AuthAPIDocs;
import co.com.crediya.auth.api.helper.RestConstants;
import co.com.crediya.auth.api.helper.UsersAPIDocs;
import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class RouterRest {

  @Bean
  public RouterFunction<ServerResponse> routerFunction(
      UserHandler userHandler, AuthHandler authHandler) {
    return SpringdocRouteBuilder.route()
        .POST(
            RestConstants.AuthAPI.LOGIN,
            authHandler::listenLogingUseCase,
            ops -> AuthAPIDocs.loginDocs().accept(ops))
        .POST(
            RestConstants.UserAPI.USERS,
            userHandler::listenCreateUserUseCase,
            ops -> UsersAPIDocs.registerNewUserDocs().accept(ops))
        .GET(
            RestConstants.UserAPI.ID_NUMBER,
            userHandler::listenFindUserByIdNumberUseCase,
            ops -> UsersAPIDocs.findByIdNumberDocs().accept(ops))
        .GET(
            RestConstants.UserAPI.USERS,
            userHandler::listFindAllUsersFiltered,
            ops -> UsersAPIDocs.findAllUsersDocs().accept(ops))
        .build();
  }
}
