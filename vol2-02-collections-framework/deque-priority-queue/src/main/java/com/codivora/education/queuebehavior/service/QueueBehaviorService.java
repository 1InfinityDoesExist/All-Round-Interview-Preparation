package com.codivora.education.queuebehavior.service;

import com.codivora.education.queuebehavior.dto.QueueBehaviorView;
import com.codivora.education.queuebehavior.entity.Task;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;
import org.springframework.stereotype.Service;

@Service
public class QueueBehaviorService {
  public QueueBehaviorView demonstrate() {
    Deque<String> stack = new ArrayDeque<>();
    stack.push("first");
    stack.push("second");

    Queue<String> queue = new ArrayDeque<>();
    queue.offer("first");
    queue.offer("second");

    PriorityQueue<Task> tasks = new PriorityQueue<>(Comparator.comparingInt(Task::priority));
    tasks.offer(new Task("five", 5));
    tasks.offer(new Task("one", 1));
    tasks.offer(new Task("three", 3));
    tasks.offer(new Task("two", 2));
    tasks.offer(new Task("four", 4));

    List<Task> iterationOrder = List.copyOf(tasks);
    List<Task> pollOrder = new ArrayList<>();
    while (!tasks.isEmpty()) {
      pollOrder.add(tasks.poll());
    }

    return new QueueBehaviorView(
        stack.pop(),
        queue.poll(),
        iterationOrder,
        List.copyOf(pollOrder),
        iterationOrder.equals(pollOrder),
        List.of(
            "ArrayDeque provides constant-time operations at both ends",
            "push and pop make it a stack while offer and poll make it a queue",
            "PriorityQueue guarantees only that peek and poll return the highest-priority element",
            "heap-array iteration is not sorted; repeated poll is sorted"));
  }
}
