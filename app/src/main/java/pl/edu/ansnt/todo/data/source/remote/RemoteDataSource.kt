package pl.edu.ansnt.todo.data.source.remote

import android.util.Log

class RemoteDataSource(
    private val tasksAPI: TasksAPI
) {
    suspend fun getAll(): List<RemoteTask> {
        return try {
            tasksAPI.service.getTasks()
        } catch (e: Exception) {
            Log.e("RemoteDataSource", "getAll failed", e)
            emptyList()
        }
    }

    suspend fun get(id: String): RemoteTask? {
        return try {
            tasksAPI.service.getTask(id)
        } catch (e: Exception) {
            return null
            // todo: handle exception
        }
    }

    suspend fun add(task: RemoteTask) {
        try {
            tasksAPI.service.addTask(task)
        } catch (e: Exception) {
            // todo: handle exception
        }
    }

    suspend fun updateTask(id: String, task: RemoteTask) {
        try {
            tasksAPI.service.updateTask(id, task)
        } catch (e: Exception) {
            // todo: handle exception
        }
    }

}