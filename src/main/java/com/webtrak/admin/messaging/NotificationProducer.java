package com.webtrak.admin.messaging;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
@Slf4j
public class NotificationProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Value("${kafka.topics.leave-request:leave-request-created}")
    private String leaveRequestTopic;

    @Value("${kafka.topics.leave-approved:leave-approved}")
    private String leaveApprovedTopic;

    @Value("${kafka.topics.leave-rejected:leave-rejected}")
    private String leaveRejectedTopic;

    @Value("${kafka.topics.leave-reminder:leave-reminder}")
    private String leaveReminderTopic;

    @Value("${kafka.topics.time-log:time-log-default}")
    private String timeLogTopic;

    public void sendLeaveRequestCreated(Map<String, Object> payload) {
        kafkaTemplate.send(leaveRequestTopic, payload);
        log.info("Sent leave-request-created event");
    }

    public void sendLeaveApproved(Map<String, Object> payload) {
        kafkaTemplate.send(leaveApprovedTopic, payload);
        log.info("Sent leave-approved event");
    }

    public void sendLeaveRejected(Map<String, Object> payload) {
        kafkaTemplate.send(leaveRejectedTopic, payload);
        log.info("Sent leave-rejected event");
    }

    public void sendLeaveReminder(Map<String, Object> payload) {
        kafkaTemplate.send(leaveReminderTopic, payload);
        log.info("Sent leave-reminder event");
    }

    public void sendTimeLogNotification(Map<String, Object> payload) {
        kafkaTemplate.send(timeLogTopic, payload);
        log.info("Sent time-log notification event");
    }
}
