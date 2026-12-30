package ai.antigem.data.localllm

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/** Lite Super omits the optional on-device LiteRT-LM runtime to keep the APK smaller. */
object LocalLlmEngine {
    data class State(
        val loadedModel: String? = null,
        val backend: String? = null,
        val loading: String? = null,
        val error: String? = "On-device models are not included in AntiGem Lite Super."
    )

    private val _state = MutableStateFlow(State())
    val state: StateFlow<State> = _state.asStateFlow()

    data class ChatMessage(val role: String, val text: String, val images: List<ByteArray> = emptyList())

    data class Request(
        val model: LocalLlmModel,
        val runtimePath: String,
        val backend: String,
        val system: String,
        val messages: List<ChatMessage>,
        val temperature: Double?,
        val topP: Double?,
        val maxTokens: Int?,
        val topK: Int? = null,
        val thinking: Boolean = false,
        val slotId: String? = null,
        val vision: Boolean = false
    )

    interface Sink {
        fun onText(delta: String)
        fun onThought(delta: String)
    }

    data class Result(val text: String, val completionTokens: Int, val totalTokens: Int = 0, val thought: String = "")
    class ContextOverflowException(message: String) : Exception(message)

    fun forget(slotId: String) = Unit
    fun unload(modelPath: String? = null) = Unit
    fun cancel() = Unit
    fun isLoaded(model: LocalLlmModel): Boolean = false
    fun encodeImage(image: ByteArray, maxSide: Int = 1024): ByteArray? = null
    fun warmUp(req: Request) = Unit

    fun generate(req: Request, sink: Sink): Result =
        throw UnsupportedOperationException("On-device models are not included in AntiGem Lite Super.")
}