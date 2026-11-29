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
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            TechnicalTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val lines = remember { mutableStateListOf<Line>() }
                    val isErasing = remember { mutableStateOf(false) }

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        TopPanel(onClear = {lines.clear() },
                        isErasing = isErasing
                        )

                        DrawingCanvas(
                            modifier = Modifier.weight(1f),
                            lines = lines,
                            isErasing = isErasing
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
fun TopPanel(modifier: Modifier = Modifier, onClear: () -> Unit, isErasing: MutableState<Boolean>) {
    Row(
        modifier = modifier.fillMaxWidth().statusBarsPadding(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        Button(onClick = { changeBrushSize() }) { Text("Brush size") }
        Button(onClick = { changeBrushColor() }) { Text("Brush color") }
        Button(onClick = onClear) { Text("Clear") }
        Button(onClick = { isErasing.value = !isErasing.value }) { Text(if (isErasing.value) "Draw" else "Eraser") }
    }
}

data class Line(
    val start: Offset,
    val end: Offset,
    val color: Color,
    val strokeWidth: Float = 5f
)

@Composable
fun DrawingCanvas(modifier: Modifier = Modifier, lines: MutableList<Line>, isErasing: MutableState<Boolean>) {

    Canvas(modifier = modifier
        .fillMaxSize()
        .background(Color.White)
        .pointerInput(Unit){
        detectDragGestures { change, _ ->
            val start = change.previousPosition
            val end = change.position
            val color = if (isErasing.value)
                Color.White else Color.Black
            val strokeWidth = if (isErasing.value)
                50f else 5f

            lines.add(Line(start, end, color, strokeWidth))
            change.consume()
        }
    }

    ) {
        for (line in lines) {
            drawLine(
                color = line.color,
                start = line.start,
                end = line.end,
                strokeWidth = line.strokeWidth
            )
        }
    }
    }

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TechnicalTheme {
        val lines = remember { mutableStateListOf<Line>() }
        val isErasing = remember { mutableStateOf(false) }

        Column(modifier = Modifier.fillMaxSize()) {
            TopPanel(
                onClear = { lines.clear() },
                isErasing = isErasing
            )

            DrawingCanvas(
                modifier = Modifier.weight(1f),
                lines = lines,
                isErasing = isErasing
            )
        }
    }
}