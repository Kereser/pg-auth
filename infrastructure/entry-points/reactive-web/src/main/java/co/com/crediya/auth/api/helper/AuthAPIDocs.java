package co.com.crediya.auth.api.helper;

import static org.springdoc.core.fn.builders.apiresponse.Builder.responseBuilder;
import static org.springdoc.core.fn.builders.content.Builder.contentBuilder;
import static org.springdoc.core.fn.builders.requestbody.Builder.requestBodyBuilder;
import static org.springdoc.core.fn.builders.schema.Builder.schemaBuilder;

import java.util.function.Consumer;

import org.springdoc.core.fn.builders.operation.Builder;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.ErrorResponse;

import co.com.crediya.auth.api.dto.LoginDTORequest;
import co.com.crediya.auth.api.dto.LoginDTOResponse;
import co.com.crediya.auth.model.CommonConstants;
import co.com.crediya.auth.model.user.exceptions.BusinessException;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class AuthAPIDocs {
  public static Consumer<Builder> loginDocs() {
    return builder ->
        builder
            .summary(CommonConstants.Docs.Auth.LOGIN_SUMMARY)
            .description(CommonConstants.Docs.Auth.LOGIN_DESCRIPTION)
            .operationId(CommonConstants.Docs.Auth.LOGIN_OPERATION_ID)
            .requestBody(
                requestBodyBuilder()
                    .required(true)
                    .content(
                        contentBuilder()
                            .mediaType(MediaType.APPLICATION_JSON_VALUE)
                            .schema(schemaBuilder().implementation(LoginDTORequest.class))))
            .response(
                responseBuilder()
                    .responseCode(String.valueOf(HttpStatus.OK.value()))
                    .content(
                        contentBuilder()
                            .mediaType(MediaType.APPLICATION_JSON_VALUE)
                            .schema(schemaBuilder().implementation(LoginDTOResponse.class))))
            .response(
                responseBuilder()
                    .responseCode(String.valueOf(HttpStatus.BAD_REQUEST.value()))
                    .content(
                        contentBuilder()
                            .mediaType(MediaType.APPLICATION_JSON_VALUE)
                            .schema(schemaBuilder().implementation(BusinessException.class))))
            .response(
                responseBuilder()
                    .responseCode(String.valueOf(HttpStatus.INTERNAL_SERVER_ERROR.value()))
                    .content(
                        contentBuilder()
                            .mediaType(MediaType.APPLICATION_JSON_VALUE)
                            .schema(schemaBuilder().implementation(ErrorResponse.class))));
  }

  public static Consumer<Builder> gatStatusDocs() {
    return builder ->
        builder
            .summary(CommonConstants.Docs.Auth.LOGIN_SUMMARY)
            .description(CommonConstants.Docs.Auth.LOGIN_DESCRIPTION)
            .operationId(CommonConstants.Docs.Auth.LOGIN_OPERATION_ID)
            .requestBody(
                requestBodyBuilder()
                    .required(true)
                    .content(
                        contentBuilder()
                            .mediaType(MediaType.APPLICATION_JSON_VALUE)
                            .schema(schemaBuilder().implementation(LoginDTORequest.class))))
            .response(
                responseBuilder()
                    .responseCode(String.valueOf(HttpStatus.OK.value()))
                    .content(
                        contentBuilder()
                            .mediaType(MediaType.APPLICATION_JSON_VALUE)
                            .schema(schemaBuilder().implementation(LoginDTOResponse.class))))
            .response(
                responseBuilder()
                    .responseCode(String.valueOf(HttpStatus.BAD_REQUEST.value()))
                    .content(
                        contentBuilder()
                            .mediaType(MediaType.APPLICATION_JSON_VALUE)
                            .schema(schemaBuilder().implementation(BusinessException.class))))
            .response(
                responseBuilder()
                    .responseCode(String.valueOf(HttpStatus.INTERNAL_SERVER_ERROR.value()))
                    .content(
                        contentBuilder()
                            .mediaType(MediaType.APPLICATION_JSON_VALUE)
                            .schema(schemaBuilder().implementation(ErrorResponse.class))));
  }
}
