package org.example.auditservice.listeners;

import org.example.events.AppointmentCreatedEvent;
import org.example.events.AppointmentDeletedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class AppointmentEventListener {

    private static final Logger log = LoggerFactory.getLogger(AppointmentEventListener.class);

    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = "appointment-created-queue", durable = "true"),
            exchange = @Exchange(name = "appointments-exchange", type = "topic"),
            key = "appointment.created"
    ))
    public void handleAppointmentCreatedEvent(AppointmentCreatedEvent event) {
        log.info("Received new appointment event: {}.", event);
        // Здесь могла бы быть логика аудита или уведомлений
    }

    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = "appointment-deleted-queue", durable = "true"),
            exchange = @Exchange(name = "appointments-exchange", type = "topic"),
            key = "appointment.deleted"
    ))
    public void handleAppointmentDeletedEvent(AppointmentDeletedEvent event) {
        log.info("Appointment with id={} was deleted.", event.appointmentId());
        // Здесь могла бы быть логика аудита или уведомлений
    }
}
