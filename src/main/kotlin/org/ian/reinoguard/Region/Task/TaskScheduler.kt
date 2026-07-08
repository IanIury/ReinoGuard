package org.ian.reinoguard.Region.Task

import java.util.PriorityQueue

class TaskScheduler {

    private val queue =
        PriorityQueue(compareBy<Task> { it.nextExecution })

    fun submit(task: Task) {
        queue.add(task)
    }



    fun tick() {

        val now = System.currentTimeMillis()

        while (true) {

            val task = queue.peek() ?: break

            if (task.nextExecution > now)
                break

            queue.poll()

            if (task.execute(now)) {
                queue.add(task)
            }

        }

    }

}