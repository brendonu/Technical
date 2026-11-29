package com.example.technical

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.technical.ui.theme.TechnicalTheme
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Button
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.geometry.Offset
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.foundation.layout.Column

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            TechnicalTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val lines = remember { mutableStateListOf<Line>() }

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        TopPanel(onClear = {lines.clear() })

                        DrawingCanvas(
                            modifier = Modifier.weight(1f),
                            lines = lines
                        )
                    }
                }
            }
        }
    }
}

fun changeBrushSize() {
    // Change brush size
}

fun changeBrushColor() {
    // Change brush color
}

fun enableEraser() {
    // Enable eraser mode
}
@Composable
fun TopPanel(modifier: Modifier = Modifier, onClear: () -> Unit) {
    Row(
        modifier = modifier.fillMaxWidth().statusBarsPadding(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        Button(onClick = { changeBrushSize() }) { Text("Brush size") }
        Button(onClick = { changeBrushColor() }) { Text("Brush color") }
        Button(onClick = onClear) { Text("Clear") }
        Button(onClick = { enableEraser() }) { Text("Eraser") }
    }
}

data class Line(
    val start: Offset,
    val end: Offset
)

@Composable
fun DrawingCanvas(modifier: Modifier = Modifier, lines: MutableList<Line>) {

    Canvas(modifier = modifier.fillMaxSize().pointerInput(Unit){
        detectDragGestures { change, _ ->
            val start = change.previousPosition
            val end = change.position
            lines.add(Line(start, end))
            change.consume()
        }
    }

    ) {
        for (line in lines) {
            drawLine(
                color = Color.Black,
                start = line.start,
                end = line.end,
                strokeWidth = 5f
            )
        }
    }
    }

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TechnicalTheme {
        val lines = remember { mutableStateListOf<Line>() }

        Column(modifier = Modifier.fillMaxSize()) {
            TopPanel(onClear = { lines.clear() })

            DrawingCanvas(
                modifier = Modifier.weight(1f),
                lines = lines
            )
        }
    }
}