package com.uilover.project290.ui.addexpense.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.unit.dp
import com.uilover.project290.ui.common.SectionLabel
import com.uilover.project290.ui.theme.InputSurface
import com.uilover.project290.ui.theme.OnSurface
import com.uilover.project290.ui.theme.OnSurfaceVariant

@Composable
fun NoteInputSection (
    note: String,
    onNoteChange: (String) -> Unit,
    modifier: Modifier = Modifier
){
    Column( modifier = modifier.fillMaxWidth() ){
        SectionLabel(text = "NOTE (OPTIONAL")

        BasicTextField(
            value = note,
            onValueChange = onNoteChange,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
                .clip(RoundedCornerShape(size = 12.dp))
                .background(color = InputSurface)
                .padding(horizontal =  16.dp, vertical = 16.dp),
            textStyle = MaterialTheme.typography.bodyLarge.copy(color = OnSurface),
            cursorBrush = SolidColor(value = OnSurface),
            singleLine = true,
            decorationBox = { innerTextField ->
                if(note.isEmpty()) {
                    Text(
                        text = "What is this for?",
                        style = MaterialTheme.typography.bodyLarge,
                        color = OnSurfaceVariant.copy(alpha = 0.7f)
                    )
                }
                innerTextField()
            }

        )
    }

}