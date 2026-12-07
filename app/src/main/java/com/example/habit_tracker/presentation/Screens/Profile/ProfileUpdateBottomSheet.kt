package com.example.habit_tracker.presentation.Screens.Profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.habit_tracker.ui.theme.Appdefault
import com.example.habit_tracker.ui.theme.Habit_TrackerTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileUpdateBottomSheet(
    currentName: String = "Vraj Desai",
    currentEmail: String = "vraj@university.edu",
    darkTheme: Boolean = false,
    isLoading: Boolean = false,
    onDismissRequest: () -> Unit = {},
    onUpdateProfile: (name: String, email: String) -> Unit = { _, _ -> }
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        sheetState = sheetState,
        containerColor = if (darkTheme) Color(0xFF161920) else Color.White,
        scrimColor = Color.Black.copy(alpha = 0.5f),
        dragHandle = {
            Box(
                modifier = Modifier
                    .padding(vertical = 10.dp)
                    .width(40.dp)
                    .height(4.dp)
                    .background(
                        color = if (darkTheme) Color(0xFF333A48) else Color(0xFFE2E8F0),
                        shape = CircleShape
                    )
            )
        }
    ) {
        ProfileUpdateBottomSheetContent(
            currentName = currentName,
            currentEmail = currentEmail,
            darkTheme = darkTheme,
            isLoading = isLoading,
            onDismiss = onDismissRequest,
            onUpdateProfile = onUpdateProfile
        )
    }
}

@Composable
fun ProfileUpdateBottomSheetContent(
    currentName: String = "Vraj Desai",
    currentEmail: String = "vraj@university.edu",
    darkTheme: Boolean = false,
    isLoading: Boolean = false,
    onDismiss: () -> Unit = {},
    onUpdateProfile: (name: String, email: String) -> Unit = { _, _ -> }
) {
    var name by remember { mutableStateOf(currentName) }
    var email by remember { mutableStateOf(currentEmail) }

    val isInputValid = name.isNotBlank() && email.isNotBlank()
    val isChanged = name.trim() != currentName.trim() || email.trim() != currentEmail.trim()

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp)
            .padding(bottom = 32.dp, top = 4.dp)
    ) {
        // Header Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Update Profile",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (darkTheme) Color.White else Color(0xFF0F172A)
                )

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = "Keep your profile details up to date",
                    fontSize = 13.sp,
                    color = Color.Gray
                )
            }

            IconButton(
                onClick = onDismiss,
                modifier = Modifier
                    .size(36.dp)
                    .background(
                        color = if (darkTheme) Color(0xFF222733) else Color(0xFFF1F5F9),
                        shape = CircleShape
                    )
            ) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Close",
                    tint = if (darkTheme) Color.White else Color(0xFF64748B),
                    modifier = Modifier.size(18.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Name Field Label
        Text(
            text = "Full Name",
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp,
            color = if (darkTheme) Color(0xFFE2E8F0) else Color(0xFF334155)
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            placeholder = { Text("Enter your full name", color = Color.Gray) },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Outlined.Person,
                    contentDescription = "Name Icon",
                    tint = if (darkTheme) Color(0xFF94A3B8) else Color(0xFF64748B)
                )
            },
            singleLine = true,
            enabled = !isLoading,
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            colors = TextFieldDefaults.colors(
                unfocusedContainerColor = if (darkTheme) Color(0xFF0F1218) else Color(0xFFF8FAFC),
                focusedContainerColor = if (darkTheme) Color(0xFF0F1218) else Color(0xFFF8FAFC),
                unfocusedIndicatorColor = if (darkTheme) Color(0xFF2A303F) else Color(0xFFE2E8F0),
                focusedIndicatorColor = Appdefault,
                unfocusedTextColor = if (darkTheme) Color.White else Color(0xFF0F172A),
                focusedTextColor = if (darkTheme) Color.White else Color(0xFF0F172A)
            )
        )

        Spacer(modifier = Modifier.height(18.dp))

        // Email Field Label
        Text(
            text = "Email Address",
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp,
            color = if (darkTheme) Color(0xFFE2E8F0) else Color(0xFF334155)
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            placeholder = { Text("you@example.com", color = Color.Gray) },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Outlined.Email,
                    contentDescription = "Email Icon",
                    tint = if (darkTheme) Color(0xFF94A3B8) else Color(0xFF64748B)
                )
            },
            singleLine = true,
            enabled = !isLoading,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Done
            ),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            colors = TextFieldDefaults.colors(
                unfocusedContainerColor = if (darkTheme) Color(0xFF0F1218) else Color(0xFFF8FAFC),
                focusedContainerColor = if (darkTheme) Color(0xFF0F1218) else Color(0xFFF8FAFC),
                unfocusedIndicatorColor = if (darkTheme) Color(0xFF2A303F) else Color(0xFFE2E8F0),
                focusedIndicatorColor = Appdefault,
                unfocusedTextColor = if (darkTheme) Color.White else Color(0xFF0F172A),
                focusedTextColor = if (darkTheme) Color.White else Color(0xFF0F172A)
            )
        )

        Spacer(modifier = Modifier.height(28.dp))

        // Action Buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(
                onClick = onDismiss,
                enabled = !isLoading,
                modifier = Modifier
                    .weight(1f)
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp),
                border = androidx.compose.foundation.BorderStroke(
                    width = 1.dp,
                    color = if (darkTheme) Color(0xFF2A303F) else Color(0xFFCBD5E1)
                ),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = if (darkTheme) Color.White else Color(0xFF334155)
                )
            ) {
                Text(
                    text = "Cancel",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Button(
                onClick = { onUpdateProfile(name.trim(), email.trim()) },
                enabled = isInputValid && isChanged && !isLoading,
                modifier = Modifier
                    .weight(1f)
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Appdefault,
                    disabledContainerColor = Appdefault.copy(alpha = 0.4f),
                    contentColor = Color.White,
                    disabledContentColor = Color.White.copy(alpha = 0.6f)
                )
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        color = Color.White,
                        strokeWidth = 2.dp
                    )
                } else {
                    Text(
                        text = "Update",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

