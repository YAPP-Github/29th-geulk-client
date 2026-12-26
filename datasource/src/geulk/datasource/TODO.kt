package geulk.datasource

import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText

private val client = HttpClient()

@Suppress("UnusedReceiverParameter")
public suspend companion fun Int.testGet(): String =
  client.get("https://jsonplaceholder.typicode.com/posts/1").bodyAsText()