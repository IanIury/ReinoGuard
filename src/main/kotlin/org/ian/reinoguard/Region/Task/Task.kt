package org.ian.reinoguard.Region.Task

interface Task {

    var nextExecution: Long

    /**
     * true = agenda novamente
     * false = remove da fila
     */
    fun execute(now: Long): Boolean

}