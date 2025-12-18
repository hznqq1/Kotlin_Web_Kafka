package com.example.Kotlin_Web_Kafka.config

import org.apache.kafka.clients.admin.NewTopic
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.kafka.support.converter.JsonMessageConverter
import org.springframework.kafka.support.converter.RecordMessageConverter

@Configuration
class KafkaConfig {

    @Bean
    fun jsonMessageConverter(): RecordMessageConverter {
        return JsonMessageConverter()
    }

    @Bean
    fun topic(): NewTopic {
        return NewTopic("student-hobby-updates", 1, 1.toShort())
    }
}