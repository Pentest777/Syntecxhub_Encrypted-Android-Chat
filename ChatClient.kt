import java.io.*
import java.net.Socket

class ChatClient(val host: String, val port: Int) {
    private lateinit var socket: Socket
    private lateinit var writer: PrintWriter
    private lateinit var reader: BufferedReader

    fun connect() {
        socket = Socket(host, port)
        writer = PrintWriter(socket.getOutputStream(), true)
        reader = BufferedReader(InputStreamReader(socket.getInputStream()))
    }

    fun sendMessage(msg: String) {
        writer.println(msg)
    }

    fun receiveMessage(): String? {
        return reader.readLine()
    }
}