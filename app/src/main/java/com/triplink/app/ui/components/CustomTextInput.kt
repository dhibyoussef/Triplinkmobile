package com.triplink.app.ui.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.triplink.app.ui.theme.BorderLight
import com.triplink.app.ui.theme.ErrorRed
import com.triplink.app.ui.theme.PrimaryPurple
import com.triplink.app.ui.theme.TextSecondary
import com.triplink.app.ui.theme.TextWhite

@Composable
fun CustomTextInput(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    keyboardType: KeyboardType = KeyboardType.Text,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    isError: Boolean = false
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(placeholder) },
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        visualTransformation = visualTransformation,
        isError = isError,
        shape = RoundedCornerShape(8.dp),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = TextWhite,
            unfocusedContainerColor = TextWhite,
            disabledContainerColor = TextWhite,
            errorContainerColor = TextWhite,
            focusedIndicatorColor = PrimaryPurple,
            unfocusedIndicatorColor = BorderLight,
            errorIndicatorColor = ErrorRed,
            focusedLabelColor = PrimaryPurple,
            unfocusedLabelColor = TextSecondary,
            errorLabelColor = ErrorRed
        )
    )
}