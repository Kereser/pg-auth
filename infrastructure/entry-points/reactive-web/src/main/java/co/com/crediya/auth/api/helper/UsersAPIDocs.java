package co.com.crediya.auth.api.helper;

import static org.springdoc.core.fn.builders.apiresponse.Builder.responseBuilder;
import static org.springdoc.core.fn.builders.content.Builder.contentBuilder;
import static org.springdoc.core.fn.builders.parameter.Builder.parameterBuilder;
import static org.springdoc.core.fn.builders.requestbody.Builder.requestBodyBuilder;
import static org.springdoc.core.fn.builders.schema.Builder.schemaBuilder;

import java.util.function.Consumer;

import org.springdoc.core.fn.builders.operation.Builder;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.ErrorResponse;

import co.com.crediya.auth.api.dto.CreateUserDTORequest;
import co.com.crediya.auth.api.exceptions.ErrorResponseDTO;
import co.com.crediya.auth.model.CommonConstants;
import co.com.crediya.auth.model.user.dto.UserResponseDTO;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class UsersAPIDocs {
  public static Consumer<Builder> registerNewUserDocs() {
    return builder ->
        builder
            .summary(CommonConstants.Docs.User.REGISTER_USER_SUMMARY)
            .description(CommonConstants.Docs.User.REGISTER_USER_DESCRIPTION)
            .operationId(CommonConstants.Docs.User.REGISTER_USER_OPERATION_ID)
            .requestBody(
                requestBodyBuilder()
                    .required(true)
                    .content(
                        contentBuilder()
                            .mediaType(MediaType.APPLICATION_JSON_VALUE)
                            .schema(schemaBuilder().implementation(CreateUserDTORequest.class))))
            .response(
                responseBuilder()
                    .responseCode(String.valueOf(HttpStatus.CREATED.value()))
                    .content(
                        contentBuilder()
                            .mediaType(MediaType.APPLICATION_JSON_VALUE)
                            .schema(schemaBuilder().implementation(UserResponseDTO.class))))
            .response(
                responseBuilder()
                    .responseCode(String.valueOf(HttpStatus.CONFLICT.value()))
                    .content(
                        contentBuilder()
                            .mediaType(MediaType.APPLICATION_JSON_VALUE)
                            .schema(schemaBuilder().implementation(ErrorResponseDTO.class))))
            .response(
                responseBuilder()
                    .responseCode(HttpStatus.BAD_REQUEST.name())
                    .content(
                        contentBuilder()
                            .mediaType(MediaType.APPLICATION_JSON_VALUE)
                            .schema(schemaBuilder().implementation(ErrorResponseDTO.class))))
            .response(
                responseBuilder()
                    .responseCode(String.valueOf(HttpStatus.INTERNAL_SERVER_ERROR.value()))
                    .content(
                        contentBuilder()
                            .mediaType(MediaType.APPLICATION_JSON_VALUE)
                            .schema(schemaBuilder().implementation(ErrorResponse.class))));
  }

  public static Consumer<Builder> findByIdNumberDocs() {
    return builder ->
        builder
            .summary(CommonConstants.Docs.User.FIND_BY_ID_NUMBER_SUMMARY)
            .description(CommonConstants.Docs.User.FIND_BY_ID_NUMBER_DESCRIPTION)
            .operationId(CommonConstants.Docs.User.FIND_BY_ID_NUMBER_OPERATION_ID)
            .parameter(
                parameterBuilder()
                    .name(CommonConstants.Docs.User.Param.ID_NUMBER)
                    .description(CommonConstants.Docs.User.Param.ID_NUMBER_DESC)
                    .required(true)
                    .schema(schemaBuilder().implementation(String.class)))
            .response(
                responseBuilder()
                    .responseCode(String.valueOf(HttpStatus.FOUND.value()))
                    .content(
                        contentBuilder()
                            .mediaType(MediaType.APPLICATION_JSON_VALUE)
                            .schema(schemaBuilder().implementation(UserResponseDTO.class))))
            .response(
                responseBuilder()
                    .responseCode(String.valueOf(HttpStatus.NOT_FOUND.value()))
                    .content(
                        contentBuilder()
                            .mediaType(MediaType.APPLICATION_JSON_VALUE)
                            .schema(schemaBuilder().implementation(ErrorResponseDTO.class))))
            .response(
                responseBuilder()
                    .responseCode(String.valueOf(HttpStatus.BAD_REQUEST.value()))
                    .content(
                        contentBuilder()
                            .mediaType(MediaType.APPLICATION_JSON_VALUE)
                            .schema(schemaBuilder().implementation(ErrorResponseDTO.class))))
            .response(
                responseBuilder()
                    .responseCode(String.valueOf(HttpStatus.INTERNAL_SERVER_ERROR.value()))
                    .content(
                        contentBuilder()
                            .mediaType(MediaType.APPLICATION_JSON_VALUE)
                            .schema(schemaBuilder().implementation(ErrorResponse.class))));
  }

  public static Consumer<Builder> findAllUsersDocs() {
    return builder ->
        builder
            .summary(CommonConstants.Docs.User.FIND_BY_ID_NUMBER_SUMMARY)
            .description(CommonConstants.Docs.User.FIND_BY_ID_NUMBER_DESCRIPTION)
            .operationId(CommonConstants.Docs.User.FIND_BY_ID_NUMBER_OPERATION_ID)
            .parameter(
                parameterBuilder()
                    .name(CommonConstants.Docs.User.Param.ID_NUMBER)
                    .description(CommonConstants.Docs.User.Param.ID_NUMBER_DESC)
                    .required(true)
                    .schema(schemaBuilder().implementation(String.class)))
            .response(
                responseBuilder()
                    .responseCode(String.valueOf(HttpStatus.FOUND.value()))
                    .content(
                        contentBuilder()
                            .mediaType(MediaType.APPLICATION_JSON_VALUE)
                            .schema(schemaBuilder().implementation(UserResponseDTO.class))))
            .response(
                responseBuilder()
                    .responseCode(String.valueOf(HttpStatus.BAD_REQUEST.value()))
                    .content(
                        contentBuilder()
                            .mediaType(MediaType.APPLICATION_JSON_VALUE)
                            .schema(schemaBuilder().implementation(ErrorResponseDTO.class))))
            .response(
                responseBuilder()
                    .responseCode(String.valueOf(HttpStatus.NOT_FOUND.value()))
                    .content(
                        contentBuilder()
                            .mediaType(MediaType.APPLICATION_JSON_VALUE)
                            .schema(schemaBuilder().implementation(ErrorResponseDTO.class))))
            .response(
                responseBuilder()
                    .responseCode(String.valueOf(HttpStatus.INTERNAL_SERVER_ERROR.value()))
                    .content(
                        contentBuilder()
                            .mediaType(MediaType.APPLICATION_JSON_VALUE)
                            .schema(schemaBuilder().implementation(ErrorResponse.class))));
  }
}
