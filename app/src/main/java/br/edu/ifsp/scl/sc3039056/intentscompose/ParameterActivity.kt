package br.edu.ifsp.scl.sc3039056.intentscompose

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Surface
import br.edu.ifsp.scl.sc3039056.intentscompose.ui.theme.IntentsComposeTheme

class ParameterActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val initialValue = intent.getStringExtra("EXTRA_PARAMETER") ?: ""

        setContent {
            IntentsComposeTheme {
                Surface {
                    ParameterScreen(
                        initialValue = initialValue,
                        onSave = { value ->
                            val intent = Intent()
                            intent.putExtra("EXTRA_PARAMETER", value)
                            setResult(RESULT_OK, intent)
                            finish()
                        }
                    )
                }
            }
        }
    }
}