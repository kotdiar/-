package com.englishapp.serieslearning.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.boot.webmvc.error.ErrorController;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import java.net.URI;

@Controller
public class ExceptionController implements ErrorController {

    @RequestMapping( value = "/error", produces = MediaType.TEXT_HTML_VALUE)
    public ResponseEntity<Void> handleError(HttpServletRequest request) {
        Object status = request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);
        int statusCode = (status != null) ? Integer.parseInt(status.toString()) : 500;

        // TODO add error-page
        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create("/error-page.html?code=" + statusCode))
                .build();
    }

}
