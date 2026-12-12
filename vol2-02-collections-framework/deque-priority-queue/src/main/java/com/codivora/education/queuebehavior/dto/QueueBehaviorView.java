package com.codivora.education.queuebehavior.dto;

import com.codivora.education.queuebehavior.entity.Task;
import java.util.List;

public record QueueBehaviorView(
    String stackPop,
    String queuePoll,
    List<Task> priorityQueueIteration,
    List<Task> priorityQueuePollOrder,
    boolean iterationIsSorted,
    List<String> rules) {}
