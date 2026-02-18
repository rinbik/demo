package net.sourceforge.sevents.demo.controller

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class AccessController {
    @GetMapping
    fun getValue(): String = "test"
}