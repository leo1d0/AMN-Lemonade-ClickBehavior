package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lemonade.ui.theme.LemonadeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            LemonadeTheme { LemonadeApp() }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LemonadeApp() {
    var step by rememberSaveable { mutableStateOf(1) }
    var squeezeCount by rememberSaveable { mutableStateOf(0) }

    val onImageClick = {
        val next = LemonadeState(step, squeezeCount).onTap()
        step = next.step
        squeezeCount = next.squeezeCount
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(stringResource(R.string.app_name), fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { innerPadding ->
        when (step) {
            1 -> LemonTextAndImage(R.drawable.lemon_tree, R.string.lemon_select,
                R.string.lemon_tree_content_description, onImageClick, Modifier.padding(innerPadding))
            2 -> LemonTextAndImage(R.drawable.lemon_squeeze, R.string.lemon_squeeze,
                R.string.lemon_content_description, onImageClick, Modifier.padding(innerPadding))
            3 -> LemonTextAndImage(R.drawable.lemon_drink, R.string.lemon_drink,
                R.string.lemonade_content_description, onImageClick, Modifier.padding(innerPadding))
            else -> LemonTextAndImage(R.drawable.lemon_restart, R.string.lemon_empty_glass,
                R.string.empty_glass_content_description, onImageClick, Modifier.padding(innerPadding))
        }
    }
}

@Composable
fun LemonTextAndImage(
    @DrawableRes drawableResourceId: Int,
    @StringRes textLabelResourceId: Int,
    @StringRes contentDescriptionResourceId: Int,
    onImageClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Button(
            onClick = onImageClick,
            shape = RoundedCornerShape(40.dp),
            border = BorderStroke(2.dp, Color(105, 205, 216)),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
        ) {
            Image(
                painter = painterResource(drawableResourceId),
                contentDescription = stringResource(contentDescriptionResourceId),
                modifier = Modifier.size(width = 128.dp, height = 160.dp).padding(16.dp)
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = stringResource(textLabelResourceId), fontSize = 18.sp)
    }
}

@Preview(showBackground = true)
@Composable
fun LemonPreview() {
    LemonadeTheme { LemonadeApp() }
}
