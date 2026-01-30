//import androidx.compose.foundation.layout.*
//import androidx.compose.material3.*
//import androidx.compose.runtime.*
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.text.input.TextFieldValue
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.platform.LocalContext
//import androidx.compose.ui.focus.FocusRequester
//import androidx.compose.ui.focus.focusRequester
//import androidx.compose.ui.platform.LocalFocusManager
//import androidx.compose.ui.platform.LocalSoftwareKeyboardController
//import androidx.compose.foundation.clickable
//import androidx.compose.foundation.text.KeyboardActions
//import androidx.compose.foundation.text.KeyboardOptions
//import androidx.compose.ui.ExperimentalComposeUiApi
//import androidx.compose.ui.text.input.ImeAction
//
//
//import com.example.keybord.ui.theme.KeybordTheme
//@OptIn(ExperimentalComposeUiApi::class)
//@Composable
//fun KeyboardTestScreen() {
//    var text by remember { mutableStateOf(TextFieldValue("")) }
//    var showKeyboard by remember { mutableStateOf(false) }
//    val focusRequester = remember { FocusRequester() }
//    val focusManager = LocalFocusManager.current
//    val keyboardController = LocalSoftwareKeyboardController.current
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .padding(16.dp),
//        horizontalAlignment = Alignment.CenterHorizontally,
//        verticalArrangement = Arrangement.Center
//    ) {
//        TextField(
//            value = text,
//            onValueChange = { text = it },
//            label = { Text("Type here") },
//            modifier = Modifier
//                .fillMaxWidth()
//                .focusRequester(focusRequester)
//                .clickable {
//                    showKeyboard = true
//                    focusRequester.requestFocus()
//                    keyboardController?.hide()
//                },
//            keyboardOptions = KeyboardOptions.Default.copy(
//                imeAction = ImeAction.Done
//            ),
//            keyboardActions = KeyboardActions(
//                onDone = {
//                    focusManager.clearFocus()
//                }
//            )
//        )
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        Text(
//            text = "Test your Abbas Keyboard by tapping in the text field above!",
//            style = MaterialTheme.typography.bodyMedium,
//            modifier = Modifier.padding(16.dp)
//        )
//    }
//}
