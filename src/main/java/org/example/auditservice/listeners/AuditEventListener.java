package org.example.auditservice.listeners;

import org.example.antiplagiarism.events.GradeAssignedEvent;
import org.example.antiplagiarism.events.WorkSubmittedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class AuditEventListener {

    private static final Logger log = LoggerFactory.getLogger(AuditEventListener.class);

    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = "audit-work-submitted-queue", durable = "true"),
            exchange = @Exchange(name = "antiplagiarism-exchange", type = "topic"),
            key = "work.submitted"
    ))
    public void handleWorkSubmittedEvent(WorkSubmittedEvent event) {
        log.info("AUDIT: Received WorkSubmittedEvent: {}", event);
    }

    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = "audit-grade-assigned-queue", durable = "true"),
            exchange = @Exchange(name = "antiplagiarism-exchange", type = "topic"),
            key = "grade.assigned"
    ))
    public void handleGradeAssignedEvent(GradeAssignedEvent event) {
        log.info("AUDIT: Received GradeAssignedEvent: {}", event);
    }
}
