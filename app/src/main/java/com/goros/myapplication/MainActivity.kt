package com.goros.myapplication


import android.media.Image
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.savedstate.SavedState
import com.goros.myapplication.ui.theme.FundamentalsTheme
import kotlin.reflect.KClass

class User(val name: String, val modifier: Modifier)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val bd = Birthday("Goros", modifier = Modifier
                .fillMaxSize()
                .padding(8.dp))
            FundamentalsTheme {
                Surface(modifier = Modifier.fillMaxSize(), color= MaterialTheme.colorScheme.background) {
                    GreetingImage(
                        birthday = bd,
                        from = stringResource(R.string.signature_text)
                    )
                }
            }
        }
    }
}

class Birthday (val name: String, val modifier: Modifier) {}

class PreviewBirthday: PreviewParameterProvider<Birthday> {
    override val values = sequenceOf(Birthday("Goros", Modifier
        .fillMaxSize()
        .padding(8.dp)))
}

@Composable
@Preview(showBackground = true)
fun GreetingText(@PreviewParameter(provider = PreviewBirthday::class) birthday: Birthday, from: String = "From No one") {
    Column(verticalArrangement = Arrangement.Center, modifier = birthday.modifier) {
        Text(
            text = "Happy Birthday ${birthday.name}",
            fontSize = 100.sp,
            lineHeight = 116.sp,
            textAlign = TextAlign.Center
        )
        Text(
            text = from,
            fontSize = 36.sp,
            modifier = Modifier
                .padding(16.dp).align(alignment = Alignment.CenterHorizontally),
        )
    }
}

@Composable
@Preview(showBackground = true)
fun GreetingImage(@PreviewParameter(provider= PreviewBirthday::class) birthday: Birthday, from: String = "From No one"){
    val image = painterResource( R.drawable.androidparty)
    Box(birthday.modifier) {
        Image(
            painter = image,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            alpha = 0.5F
        )
        GreetingText(
            birthday = birthday,
            from = from,
        )
    }
}



