package com.tttn.restful.controller;

import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.Locale;

@RestController
public class HelloWorldController {

//    for internationalization
    private MessageSource messageSource;

    HelloWorldController(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

//    INTERNATIONALIZE
    @GetMapping("/hello-world")
    public String helloWorldInternationalize(@RequestParam String username) {

        Locale locale = LocaleContextHolder.getLocale();
        return messageSource.getMessage("greeting.message",new Object[]{username},locale);
    }
}
