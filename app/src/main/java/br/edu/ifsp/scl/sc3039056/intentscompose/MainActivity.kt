package br.edu.ifsp.scl.sc3039056.intentscompose

import android.Manifest.permission.CALL_PHONE
import android.content.Intent
import android.content.pm.PackageManager.PERMISSION_GRANTED
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import br.edu.ifsp.scl.sc3039056.intentscompose.ui.theme.IntentsComposeTheme

class MainActivity : ComponentActivity() {

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            IntentsComposeTheme {

                val context = LocalContext.current
                var parameter by remember { mutableStateOf("Not set yet!!!") }
                var menuExpanded by remember { mutableStateOf(false) }

                val parameterLauncher = rememberLauncherForActivityResult(
                    ActivityResultContracts.StartActivityForResult()
                ) { result ->
                    if (result.resultCode == RESULT_OK) {
                        result.data?.getStringExtra("EXTRA_PARAMETER")?.let {
                            parameter = it
                        }
                    }
                }

                val permissionLauncher = rememberLauncherForActivityResult(
                    ActivityResultContracts.RequestPermission()
                ) { granted ->
                    if (granted) {
                        callPhone(parameter, context)
                    } else {
                        Toast.makeText(context, "Permission required!", Toast.LENGTH_SHORT).show()
                    }
                }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        TopAppBar(
                            title = {
                                Column {
                                    Text("Intents")
                                    Text("MainActivity", style = MaterialTheme.typography.labelSmall)
                                }
                            },
                            actions = {

                                IconButton(onClick = {
                                    val intent = Intent(context, ParameterActivity::class.java)
                                    intent.putExtra("EXTRA_PARAMETER", parameter)
                                    parameterLauncher.launch(intent)
                                }) {
                                    Icon(
                                        painter = painterResource(id = R.drawable.ic_set_parameter),
                                        contentDescription = "Set Parameter"
                                    )
                                }

                                IconButton(onClick = { menuExpanded = true }) {
                                    Icon(Icons.Default.MoreVert, contentDescription = "Menu")
                                }

                                DropdownMenu(
                                    expanded = menuExpanded,
                                    onDismissRequest = { menuExpanded = false }
                                ) {

                                    DropdownMenuItem(
                                        text = { Text("Open URL in Web Browser") },
                                        onClick = {
                                            menuExpanded = false
                                            try {
                                                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(parameter))
                                                context.startActivity(intent)
                                            } catch (e: Exception) {
                                                Toast.makeText(context, "Invalid URL!", Toast.LENGTH_SHORT).show()
                                            }
                                        }
                                    )

                                    DropdownMenuItem(
                                        text = { Text("Dial the phone number") },
                                        onClick = {
                                            menuExpanded = false
                                            val intent = Intent(Intent.ACTION_DIAL)
                                            intent.data = Uri.parse("tel:$parameter")
                                            context.startActivity(intent)
                                        }
                                    )

                                    DropdownMenuItem(
                                        text = { Text("Open dialer with the phone number") },
                                        onClick = {
                                            menuExpanded = false
                                            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                                                if (checkSelfPermission(CALL_PHONE) == PERMISSION_GRANTED) {
                                                    callPhone(parameter, context)
                                                } else {
                                                    permissionLauncher.launch(CALL_PHONE)
                                                }
                                            } else {
                                                callPhone(parameter, context)
                                            }
                                        }
                                    )

                                    DropdownMenuItem(
                                        text = { Text("Pick an image") },
                                        onClick = {
                                            menuExpanded = false
                                            val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
                                            context.startActivity(intent)
                                        }
                                    )
                                }
                            }
                        )
                    }
                ) { padding ->

                    Text(
                        text = parameter,
                        modifier = Modifier.padding(padding)
                    )
                }
            }
        }
    }

    private fun callPhone(number: String, context: android.content.Context) {
        val intent = Intent(Intent.ACTION_CALL)
        intent.data = Uri.parse("tel:$number")
        context.startActivity(intent)
    }
}