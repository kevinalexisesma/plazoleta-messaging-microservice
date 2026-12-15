package com.pragma.plazoleta.messaging.api.router;

import com.pragma.plazoleta.messaging.api.config.OpenApiConfig;
import com.pragma.plazoleta.messaging.api.dto.SendSmsRequest;
import com.pragma.plazoleta.messaging.api.error.GlobalErrorHandler;
import com.pragma.plazoleta.messaging.api.handler.SmsHandler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springdoc.core.annotations.RouterOperation;
import org.springdoc.core.annotations.RouterOperations;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;

import static org.springframework.web.servlet.function.RouterFunctions.route;

@Configuration
public class SmsRouterRest {

    public static final String SMS_PATH = "/api/v1/sms";

    private static final String SMS_TAG = "SMS";

    @Bean
    @RouterOperations({
            @RouterOperation(
                    path = SMS_PATH,
                    method = RequestMethod.POST,
                    operation = @Operation(
                            operationId = "sendSms",
                            summary = "Send an SMS to a phone number",
                            tags = SMS_TAG,
                            security = @SecurityRequirement(name = OpenApiConfig.BEARER_AUTH_SCHEME),
                            requestBody = @RequestBody(
                                    required = true,
                                    content = @Content(
                                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                                            schema = @Schema(implementation = SendSmsRequest.class)
                                    )
                            ),
                            responses = {
                                    @ApiResponse(
                                            responseCode = "202",
                                            description = "SMS accepted for delivery"
                                    ),
                                    @ApiResponse(
                                            responseCode = "400",
                                            description = "Missing phone number or message, "
                                                    + "or malformed request body",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_PROBLEM_JSON_VALUE,
                                                    schema = @Schema(implementation = ProblemDetail.class)
                                            )
                                    ),
                                    @ApiResponse(
                                            responseCode = "401",
                                            description = "Missing, invalid or expired access token",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_PROBLEM_JSON_VALUE,
                                                    schema = @Schema(implementation = ProblemDetail.class)
                                            )
                                    ),
                                    @ApiResponse(
                                            responseCode = "403",
                                            description = "The caller is not an employee",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_PROBLEM_JSON_VALUE,
                                                    schema = @Schema(implementation = ProblemDetail.class)
                                            )
                                    ),
                                    @ApiResponse(
                                            responseCode = "500",
                                            description = "Unexpected error",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_PROBLEM_JSON_VALUE,
                                                    schema = @Schema(implementation = ProblemDetail.class)
                                            )
                                    ),
                                    @ApiResponse(
                                            responseCode = "503",
                                            description = "The SMS service is not available",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_PROBLEM_JSON_VALUE,
                                                    schema = @Schema(implementation = ProblemDetail.class)
                                            )
                                    )
                            }
                    )
            )
    })
    public RouterFunction<ServerResponse> smsRoutes(SmsHandler smsHandler, GlobalErrorHandler globalErrorHandler) {
        return route()
                .POST(SMS_PATH, smsHandler::sendSms)
                .onError(Exception.class, globalErrorHandler::handle)
                .build();
    }
}
