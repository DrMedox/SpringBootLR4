package ru.purgin.MyThirdTestAppSpringBoot.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

import ru.purgin.MyThirdTestAppSpringBoot.exception.ValidationFailedException;
import ru.purgin.MyThirdTestAppSpringBoot.model.*;

@Slf4j
@RestController
@RequestMapping("/api")
public class MyController {

    @PostMapping("/process")
    public ResponseEntity<Response> process(@RequestHeader(value = "X-Start-Millis", required = false) String startTs,
                                            @Valid @RequestBody Request request,
                                            BindingResult bindingResult) throws ValidationFailedException {

        log.info("Incoming modified request (S2): {}", request);

        // Для замера времени
        if (startTs != null) {
            try {
                long s1 = Long.parseLong(startTs);
                long s2 = System.currentTimeMillis();
                long delta = s2 - s1;
                log.info("Time delta S1->S2: {} ms", delta);
            } catch (NumberFormatException ignored) {
                log.warn("X-Start-Millis header is not a number: {}", startTs);
            }
        } else {
            log.warn("X-Start-Millis header is missing");
        }

        Response response = Response.builder()
                .uid(request.getUid())
                .operationUid(request.getOperationUid())
                .systemTime(request.getSystemTime())
                .code(Codes.SUCCESS)
                .errorCode(ErrorCodes.EMPTY)
                .errorMessage(ErrorMessages.EMPTY)
                .build();

        log.info("Outgoing response (S2): {}", response);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
