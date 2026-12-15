package com.kolocare.services;

import config.RabbitMQConfig;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class PatientRabbitProducer {

    private final RabbitTemplate rabbitTemplate;

    public PatientRabbitProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendPatientId(long patientId) {
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.PATIENT_CREATED_QUEUE,
                Long.toString(patientId));
    }
}
