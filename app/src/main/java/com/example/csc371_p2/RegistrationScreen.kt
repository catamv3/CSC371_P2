package com.example.csc371_p2

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.csc371_p2.ui.theme.CSC371_P2Theme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistrationScreen(
    navController: NavController,
    modifier: Modifier = Modifier
) {
    var firstName by remember { mutableStateOf("") }
    var familyName by remember { mutableStateOf("") }
    var dateOfBirth by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    var firstNameError by remember { mutableStateOf("") }
    var familyNameError by remember { mutableStateOf("") }
    var dateOfBirthError by remember { mutableStateOf("") }
    var emailError by remember { mutableStateOf("") }
    var passwordError by remember { mutableStateOf("") }

    var showSuccessDialog by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Header
        Text(
            text = "Create Account",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 32.dp, top = 16.dp)
        )

        // First Name Field
        OutlinedTextField(
            value = firstName,
            onValueChange = {
                firstName = it
                firstNameError = ""
            },
            label = { Text("First Name") },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "First Name Icon"
                )
            },
            isError = firstNameError.isNotEmpty(),
            supportingText = {
                if (firstNameError.isNotEmpty()) {
                    Text(text = firstNameError, color = MaterialTheme.colorScheme.error)
                }
            },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp)
        )

        // Family Name Field
        OutlinedTextField(
            value = familyName,
            onValueChange = {
                familyName = it
                familyNameError = ""
            },
            label = { Text("Family Name") },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Family Name Icon"
                )
            },
            isError = familyNameError.isNotEmpty(),
            supportingText = {
                if (familyNameError.isNotEmpty()) {
                    Text(text = familyNameError, color = MaterialTheme.colorScheme.error)
                }
            },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp)
        )

        // Date of Birth Field
        OutlinedTextField(
            value = dateOfBirth,
            onValueChange = {
                dateOfBirth = it
                dateOfBirthError = ""
            },
            label = { Text("Date of Birth (DD/MM/YYYY)") },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.DateRange,
                    contentDescription = "Date of Birth Icon"
                )
            },
            isError = dateOfBirthError.isNotEmpty(),
            supportingText = {
                if (dateOfBirthError.isNotEmpty()) {
                    Text(text = dateOfBirthError, color = MaterialTheme.colorScheme.error)
                }
            },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp)
        )

        // Email Field
        OutlinedTextField(
            value = email,
            onValueChange = {
                email = it
                emailError = ""
            },
            label = { Text("Email") },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Email,
                    contentDescription = "Email Icon"
                )
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            isError = emailError.isNotEmpty(),
            supportingText = {
                if (emailError.isNotEmpty()) {
                    Text(text = emailError, color = MaterialTheme.colorScheme.error)
                }
            },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp)
        )

        // Password Field
        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
                passwordError = ""
            },
            label = { Text("Password") },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Lock,
                    contentDescription = "Password Icon"
                )
            },
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            isError = passwordError.isNotEmpty(),
            supportingText = {
                if (passwordError.isNotEmpty()) {
                    Text(text = passwordError, color = MaterialTheme.colorScheme.error)
                }
            },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp)
        )

        // Register Button
        Button(
            onClick = {
                // Reset all errors
                firstNameError = ""
                familyNameError = ""
                dateOfBirthError = ""
                emailError = ""
                passwordError = ""

                // Validate all fields
                var isValid = true

                // Validate First Name
                when {
                    firstName.isBlank() -> {
                        firstNameError = "First name is required"
                        isValid = false
                    }
                    firstName.length < 3 -> {
                        firstNameError = "First name must be at least 3 characters"
                        isValid = false
                    }
                    firstName.length > 30 -> {
                        firstNameError = "First name must not exceed 30 characters"
                        isValid = false
                    }
                }

                // Validate Family Name
                when {
                    familyName.isBlank() -> {
                        familyNameError = "Family name is required"
                        isValid = false
                    }
                    familyName.length < 3 -> {
                        familyNameError = "Family name must be at least 3 characters"
                        isValid = false
                    }
                    familyName.length > 30 -> {
                        familyNameError = "Family name must not exceed 30 characters"
                        isValid = false
                    }
                }

                // Validate Date of Birth
                if (dateOfBirth.isBlank()) {
                    dateOfBirthError = "Date of birth is required"
                    isValid = false
                } else if (!isValidDate(dateOfBirth)) {
                    dateOfBirthError = "Invalid date format. Use DD/MM/YYYY"
                    isValid = false
                }

                // Validate Email
                if (email.isBlank()) {
                    emailError = "Email is required"
                    isValid = false
                } else if (!isValidEmail(email)) {
                    emailError = "Invalid email format"
                    isValid = false
                }

                // Validate Password
                when {
                    password.isBlank() -> {
                        passwordError = "Password is required"
                        isValid = false
                    }
                    password.length < 6 -> {
                        passwordError = "Password must be at least 6 characters"
                        isValid = false
                    }
                }

                // If all validations pass, show success and navigate back
                if (isValid) {
                    showSuccessDialog = true
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text("Register")
        }

        // Back to Login Button
        TextButton(
            onClick = { navController.popBackStack() },
            modifier = Modifier.padding(top = 8.dp)
        ) {
            Text("Already have an account? Login")
        }
    }

    // Success Dialog
    if (showSuccessDialog) {
        AlertDialog(
            onDismissRequest = { },
            title = { Text("Registration Successful!") },
            text = { Text("Your account has been created successfully.") },
            confirmButton = {
                Button(
                    onClick = {
                        showSuccessDialog = false
                        navController.popBackStack()
                    }
                ) {
                    Text("OK")
                }
            }
        )
    }
}

// Email validation function
fun isValidEmail(email: String): Boolean {
    val emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$".toRegex()
    return emailRegex.matches(email)
}

// Date validation function (DD/MM/YYYY format)
fun isValidDate(date: String): Boolean {
    val dateRegex = "^(0[1-9]|[12][0-9]|3[01])/(0[1-9]|1[012])/((19|20)\\d\\d)$".toRegex()
    if (!dateRegex.matches(date)) return false

    // Additional validation for valid date ranges
    val parts = date.split("/")
    val day = parts[0].toInt()
    val month = parts[1].toInt()
    val year = parts[2].toInt()

    // Check month-specific day limits
    val daysInMonth = when (month) {
        2 -> if (isLeapYear(year)) 29 else 28
        4, 6, 9, 11 -> 30
        else -> 31
    }

    return day <= daysInMonth
}

// Leap year check
fun isLeapYear(year: Int): Boolean {
    return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)
}

@Preview(showBackground = true)
@Composable
fun RegistrationScreenPreview() {
    CSC371_P2Theme {
        RegistrationScreen(navController = rememberNavController())
    }
}