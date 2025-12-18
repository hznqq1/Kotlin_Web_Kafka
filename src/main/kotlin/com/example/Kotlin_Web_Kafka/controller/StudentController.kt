package com.example.Kotlin_Web_Kafka.controller

import com.example.Kotlin_Web_Kafka.model.StudentHobbyMessage
import com.example.Kotlin_Web_Kafka.service.StudentService
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.web.bind.annotation.PathVariable

@Controller
class StudentController(
    private val studentService: StudentService,
    private val kafkaTemplate: KafkaTemplate<String, StudentHobbyMessage>
) {

    @GetMapping("/")
    fun showPage(
        model: Model,
        @RequestParam(required = false) name: String?,
        @RequestParam(required = false) hobby: String?
    ): String {
        // Пока заглушка — можно добавить логику позже
        model.addAttribute("students", emptyList<Any>())
        model.addAttribute("allHobbies", emptyList<String>())
        return "index"
    }

    @PostMapping("/send-to-kafka")
    fun sendToKafka(@RequestBody message: StudentHobbyMessage): String {
        kafkaTemplate.send("student-hobby-updates", message.studentId.toString(), message)
        return "Message sent to Kafka: $message"
    }
}