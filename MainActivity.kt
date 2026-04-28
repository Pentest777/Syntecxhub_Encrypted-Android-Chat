import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import kotlin.concurrent.thread

class MainActivity : AppCompatActivity() {

    private val key = "1234567890123456"
    private lateinit var client: ChatClient
    private lateinit var adapter: ArrayAdapter<String>
    private val messages = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val listView = findViewById<ListView>(R.id.chatList)
        val input = findViewById<EditText>(R.id.messageInput)
        val sendBtn = findViewById<Button>(R.id.sendBtn)

        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, messages)
        listView.adapter = adapter

        thread {
            client = ChatClient("YOUR_SERVER_IP", 9999)
            client.connect()

            while (true) {
                val encryptedMsg = client.receiveMessage()
                encryptedMsg?.let {
                    val decrypted = AESUtils.decrypt(it, key)
                    runOnUiThread {
                        messages.add("Friend: $decrypted")
                        adapter.notifyDataSetChanged()
                    }
                }
            }
        }

        sendBtn.setOnClickListener {
            val msg = input.text.toString()
            val encrypted = AESUtils.encrypt(msg, key)

            thread {
                client.sendMessage(encrypted)
            }

            messages.add("Me: $msg")
            adapter.notifyDataSetChanged()
            input.text.clear()
        }
    }
}