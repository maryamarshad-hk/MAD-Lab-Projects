package com.example.myapplication

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt

private val programmes = listOf(
    "Software Engineering Technology",
    "Computer Science",
    "Information Technology"
)
private const val PROGRAMME_PROMPT = "Select programme"

@Composable
fun RegistrationScreen(modifier: Modifier = Modifier) {
    var fullName by remember { mutableStateOf("") }
    var rollNumber by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var programme by remember { mutableStateOf("") }
    var menuExpanded by remember { mutableStateOf(false) }
    var studyMode by remember { mutableStateOf("") }
    var mobileDev by remember { mutableStateOf(false) }
    var webDev by remember { mutableStateOf(false) }
    var testing by remember { mutableStateOf(false) }
    var updates by remember { mutableStateOf(false) }
    var hours by remember { mutableStateOf(0f) }
    var submitted by remember { mutableStateOf(false) }
    var success by remember { mutableStateOf(false) }

    val nameMissing = fullName.trim().isEmpty()
    val rollMissing = rollNumber.trim().isEmpty()
    val emailMissing = email.trim().isEmpty()
    val programmeMissing = programme.isEmpty()
    val modeMissing = studyMode.isEmpty()
    val isValid = !nameMissing && !rollMissing && !emailMissing &&
            !programmeMissing && !modeMissing

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .imePadding()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Student Registration", style = MaterialTheme.typography.headlineSmall)

        FormTextField(
            label = "Full name",
            value = fullName,
            onValueChange = { fullName = it; success = false },
            error = if (submitted && nameMissing) "Full name is required" else null
        )
        FormTextField(
            label = "Roll number",
            value = rollNumber,
            onValueChange = { rollNumber = it; success = false },
            error = if (submitted && rollMissing) "Roll number is required" else null
        )
        FormTextField(
            label = "Email",
            value = email,
            onValueChange = { email = it; success = false },
            error = if (submitted && emailMissing) "Email is required" else null,
            keyboardType = KeyboardType.Email
        )

        Text("Programme", style = MaterialTheme.typography.titleSmall)
        Box {
            OutlinedButton(
                onClick = { menuExpanded = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (programme.isEmpty()) PROGRAMME_PROMPT else programme)
            }
            DropdownMenu(
                expanded = menuExpanded,
                onDismissRequest = { menuExpanded = false }
            ) {
                programmes.forEach { item ->
                    DropdownMenuItem(
                        text = { Text(item) },
                        onClick = {
                            programme = item
                            menuExpanded = false
                            success = false
                        }
                    )
                }
            }
        }
        if (submitted && programmeMissing) ErrorText("Please select a programme")

        Text("Study mode", style = MaterialTheme.typography.titleSmall)
        listOf("On campus", "Online").forEach { option ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .selectable(
                        selected = studyMode == option,
                        onClick = { studyMode = option; success = false },
                        role = Role.RadioButton
                    )
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(selected = studyMode == option, onClick = null)
                Spacer(Modifier.width(8.dp))
                Text(option)
            }
        }
        if (submitted && modeMissing) ErrorText("Please select a study mode")

        Text("Interests (optional)", style = MaterialTheme.typography.titleSmall)
        CheckRow("Mobile Development", mobileDev) { mobileDev = it; success = false }
        CheckRow("Web Development", webDev) { webDev = it; success = false }
        CheckRow("Software Testing", testing) { testing = it; success = false }

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Receive course updates")
            Switch(checked = updates, onCheckedChange = { updates = it; success = false })
        }

        Text(
            "Weekly study hours: ${hours.roundToInt()}",
            style = MaterialTheme.typography.titleSmall
        )
        Slider(
            value = hours,
            onValueChange = { hours = it.roundToInt().toFloat(); success = false },
            valueRange = 0f..20f,
            steps = 19
        )

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = {
                submitted = true
                success = isValid
            }) { Text("Register") }

            OutlinedButton(onClick = {
                fullName = ""
                rollNumber = ""
                email = ""
                programme = ""
                menuExpanded = false
                studyMode = ""
                mobileDev = false
                webDev = false
                testing = false
                updates = false
                hours = 0f
                submitted = false
                success = false
            }) { Text("Reset") }
        }

        if (success) {
            Text(
                "Registration form completed successfully",
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun FormTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    error: String?,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        singleLine = true,
        isError = error != null,
        supportingText = if (error != null) { { Text(error) } } else null,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
private fun CheckRow(label: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .toggleable(value = checked, onValueChange = onChange, role = Role.Checkbox)
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(checked = checked, onCheckedChange = null)
        Spacer(Modifier.width(8.dp))
        Text(label)
    }
}

@Composable
private fun ErrorText(message: String) {
    Text(
        message,
        color = MaterialTheme.colorScheme.error,
        style = MaterialTheme.typography.bodySmall
    )
}

@Preview(showBackground = true, heightDp = 900)
@Composable
fun RegistrationScreenPreview() {
    MaterialTheme { RegistrationScreen() }
}