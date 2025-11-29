package com.example.carbontracker.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.carbontracker.data.UserData
import com.example.carbontracker.data.UserDataState

@OptIn(ExperimentalMaterial3Api::class)  // bắt buộc có vì tính năng Dropdown Menu trong Material 3 vẫn đang ở giai đoạn "thử nghiệm"
@Composable
fun UserInfoScreen(onNextClick: () -> Unit) {
    val occupations = listOf(
        "Học sinh", "Sinh viên", "Giáo viên", "Công chức",
        "Nhân viên văn phòng", "Công nhân", "Khác"
    )
    var selectedOccupation by remember { mutableStateOf(occupations[0]) }
    var expanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = Icons.Default.Person,
            contentDescription = "User Info",
            modifier = Modifier.size(80.dp),
            tint = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Thông tin cá nhân",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Name Input
        OutlinedTextField(
            value = UserDataState.name,
            onValueChange = { UserDataState.name = it },
            label = { Text("Tên (không bắt buộc)") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Age Input
        OutlinedTextField(
            value = UserDataState.age,
            onValueChange = { UserDataState.age = it },
            label = { Text("Tuổi") },
            modifier = Modifier.fillMaxWidth(),
            //Dòng này ép bàn phím điện thoại chỉ hiện bàn phím số khi người dùng bấm vào nhập tuổi. Giúp hạn chế người dùng nhập sai
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        // danh sách nghề nghiệp
        ExposedDropdownMenuBox(
            expanded = expanded, // trạng thái menu đóng/mở
            onExpandedChange = { expanded = !expanded } // đảo ngược nếu đnag đóng thì mở, ngược lại
        ) {
            OutlinedTextField(
                value = selectedOccupation,
                onValueChange = {}, //người dùng không gõ chữ vào ô Nghề nghiệp được
                readOnly = true,   // chỉ đọc, ko nhập
                label = { Text("Nghề nghiệp") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                modifier = Modifier
                    .menuAnchor() // quan trọng làm cho danh sách không bị nhảy lung tung
                    .fillMaxWidth()
            )

            ExposedDropdownMenu( // danh sách ẩn
                expanded = expanded, // liên kết với biến trạng thái ở trên
                onDismissRequest = { expanded = false } // khi bấm ra ngoài menu sẽ đóng lại
            ) {
                // vòng lập tạo ra các vòng lựa chọn
                occupations.forEach { occupation ->
                    DropdownMenuItem(
                        text = { Text(occupation) },
                        onClick = {
                            selectedOccupation = occupation
                            UserDataState.occupation = occupation
                            expanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f)) // để nút button xuống cùng

        Button(
            onClick = onNextClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            enabled = UserDataState.age.isNotEmpty() //Nút này sẽ bị mờ đi (disabled) và không bấm được nếu ô Tuổi đang để trống.
        ) {
            Text(
                text = "Tiếp tục",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}