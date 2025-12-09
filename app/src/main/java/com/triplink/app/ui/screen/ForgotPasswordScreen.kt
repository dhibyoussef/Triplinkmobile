package com.triplink.app.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.triplink.app.ui.theme.*
import com.triplink.app.utils.ResultWrapper
import com.triplink.app.ui.auth.AuthViewModel

@Composable
fun ForgotPasswordScreen(
    onNavigateToLogin: () -> Unit,
    viewModel: AuthViewModel = hiltViewModel()
) {
    val forgotPasswordState by viewModel.forgotPasswordState.collectAsState()
    var email by remember { mutableStateOf("") }
    var submitted by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLight)
            .verticalScroll(rememberScrollState())
    ) {
        // Header with back button
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(Spacing.LG),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onNavigateToLogin) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = PrimaryPurple
                )
            }
            Spacer(modifier = Modifier.weight(1f))
        }

        // Hero Section
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(GradientStart, GradientEnd)
                    )
                )
                .clip(RoundedCornerShape(bottomStart = CornerRadius.XL, bottomEnd = CornerRadius.XL))
        ) {
            AsyncImage(
                model = "https://images.unsplash.com/photo-1526374965328-7f5ae4e8b08f?w=800",
                contentDescription = "Forgot Password Background",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(OverlayDark50)
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(Spacing.LG),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Reset Your Password",
                    style = MaterialTheme.typography.displayMedium,
                    fontWeight = FontWeight.Bold,
                    color = TextWhite,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(Spacing.SM))

                Text(
                    text = "Enter your email to receive reset instructions",
                    style = MaterialTheme.typography.bodyLarge,
                    color = TextWhite,
                    textAlign = TextAlign.Center
                )
            }
        }

        // Form Section
        if (!submitted || forgotPasswordState !is ResultWrapper.Success) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(Spacing.LG),
                verticalArrangement = Arrangement.spacedBy(Spacing.MD)
            ) {
                Text(
                    text = "We'll send you an email with instructions to reset your password.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )

                // Email Field
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Email Address") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(CornerRadius.MD),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(Spacing.SM))

                // Send Button
                Button(
                    onClick = {
                        viewModel.forgotPassword(email)
                        submitted = true
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(ComponentSize.BUTTON_HEIGHT),
                    shape = RoundedCornerShape(CornerRadius.MD),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PrimaryPurple
                    ),
                    enabled = email.isNotBlank() && forgotPasswordState !is ResultWrapper.Loading
                ) {
                    if (forgotPasswordState is ResultWrapper.Loading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(20.dp),
                            color = TextWhite
                        )
                    } else {
                        Text(
                            "Send Reset Link",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                // Error Message
                if (forgotPasswordState is ResultWrapper.Error) {
                    Text(
                        text = (forgotPasswordState as ResultWrapper.Error).message,
                        style = MaterialTheme.typography.bodySmall,
                        color = ErrorRed,
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                Spacer(modifier = Modifier.height(Spacing.MD))

                // Back to Login Link
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Remember your password? ",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                    Text(
                        text = "Sign In",
                        style = MaterialTheme.typography.bodyMedium,
                        color = PrimaryPurple,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.clickable { onNavigateToLogin() }
                    )
                }
            }
        } else if (forgotPasswordState is ResultWrapper.Success<*>) {
            // Success Message
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(Spacing.LG),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(Spacing.MD)
            ) {
                Surface(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(RoundedCornerShape(CornerRadius.FULL)),
                    color = SuccessGreen
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Text(
                            text = "✓",
                            style = MaterialTheme.typography.displayLarge,
                            color = TextWhite
                        )
                    }
                }

                Text(
                    text = "Check Your Email",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = "We've sent password reset instructions to $email. Please check your email and follow the link to reset your password.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(Spacing.LG))

                Button(
                    onClick = onNavigateToLogin,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(ComponentSize.BUTTON_HEIGHT),
                    shape = RoundedCornerShape(CornerRadius.MD),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PrimaryPurple
                    )
                ) {
                    Text(
                        "Back to Sign In",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
