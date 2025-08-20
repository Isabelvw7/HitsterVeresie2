package com.example.hitster20

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.spotify.sdk.android.auth.AuthorizationClient
import com.spotify.sdk.android.auth.AuthorizationRequest
import com.spotify.sdk.android.auth.AuthorizationResponse

class MainActivity : AppCompatActivity() {
    companion object {
        const val CLIENT_ID = "fae229dbecc649f399a60f097cc92701"
        const val REDIRECT_URI = "yourapp://callback" // moet matchen met Spotify Dashboard
        const val REQUEST_CODE = 1337
    }

    private var accessToken: String? = null // <-- nullable maken

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main) // let Android Studio 'R' importeren (NIET VERSION_CODES.R)

        findViewById<Button>(R.id.btnLogin).setOnClickListener {
            val request = AuthorizationRequest.Builder(
                CLIENT_ID,
                AuthorizationResponse.Type.TOKEN,
                REDIRECT_URI
            )
                .setScopes(arrayOf(
                    "user-read-playback-state",
                    "user-modify-playback-state",
                    "streaming"
                ))
                .build()

            AuthorizationClient.openLoginActivity(this, REQUEST_CODE, request)
        }

        findViewById<Button>(R.id.btnPlay).setOnClickListener {
            Log.d("SpotifyAuth", "🎵 Probeer af te spelen – token: $accessToken")
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, intent: Intent?) {
        super.onActivityResult(requestCode, resultCode, intent)
        Log.d("SpotifyAuth", "onActivityResult: rc=$requestCode, result=$resultCode")
        if (requestCode == REQUEST_CODE) {
            val response = AuthorizationClient.getResponse(resultCode, intent)
            Log.d("SpotifyAuth", "Spotify response type: ${response.type}")
            when (response.type) {
                AuthorizationResponse.Type.TOKEN -> {
                    accessToken = response.accessToken
                    Log.d("SpotifyAuth", "✅ Token ontvangen: $accessToken")
                }
                AuthorizationResponse.Type.ERROR -> {
                    Log.e("SpotifyAuth", "❌ Fout: ${response.error}")
                }
                else -> {
                    Log.d("SpotifyAuth", "ℹ️ Geannuleerd of onbekend")
                }
            }
        }
    }
}
