package com.example.bt2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bt2.ui.theme.Bt2Theme

private val HeaderBlue = Color(0xFF294D7D)
private val ScreenBackground = Color(0xFFF3F4F8)
private val MainText = Color(0xFF24272D)
private val SecondaryText = Color(0xFF70757D)
private val MissingText = Color(0xFFB66C50)
private val SummaryBackground = Color(0xFFE7EDF6)

data class Student(
    val name: String,
    val email: String?,
    val phone: String?
)

private val students = listOf(
    Student("Nguyễn Văn An", "an@sv.edu.vn", "0901 234 567"),
    Student("Trần Thị Bình", null, "0912 888 999"),
    Student("Lê Minh Chi", "chi@sv.edu.vn", null),
    Student("Phạm Quốc Dũng", null, null),
    Student("Võ Thanh Em", "em@sv.edu.vn", "0933 111 222")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(HeaderBlue.toArgb()),
            navigationBarStyle = SystemBarStyle.light(
                ScreenBackground.toArgb(),
                ScreenBackground.toArgb()
            )
        )
        setContent {
            Bt2Theme(dynamicColor = false) {
                StudentListScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun StudentListScreen() {
    var missingEmailCount = 0
    for (student in students) {
        if (student.email == null) missingEmailCount++
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = ScreenBackground,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Danh sách sinh viên",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = HeaderBlue,
                    titleContentColor = Color.White
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(ScreenBackground)
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            for (student in students) {
                StudentCard(student)
            }
            SummaryRow(studentCount = students.size, missingEmailCount = missingEmailCount)
        }
    }
}

@Composable
private fun StudentCard(student: Student) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(11.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 13.dp, vertical = 9.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = student.name,
                color = MainText,
                fontSize = 14.sp,
                lineHeight = 18.sp,
                fontWeight = FontWeight.SemiBold
            )
            StudentDetail(label = "Email", value = student.email)
            StudentDetail(label = "SĐT", value = student.phone)
        }
    }
}

@Composable
private fun StudentDetail(label: String, value: String?) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(
            text = "$label: ",
            color = SecondaryText,
            fontSize = 11.sp,
            lineHeight = 15.sp
        )
        Text(
            text = value ?: "Chưa cập nhật",
            color = if (value == null) MissingText else SecondaryText,
            fontSize = 11.sp,
            lineHeight = 15.sp,
            fontStyle = if (value == null) FontStyle.Italic else FontStyle.Normal
        )
    }
}

@Composable
private fun SummaryRow(studentCount: Int, missingEmailCount: Int) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = SummaryBackground,
        shape = RoundedCornerShape(10.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 13.dp, vertical = 11.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Tổng: $studentCount sinh viên",
                color = HeaderBlue,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Thiếu email: ", color = SecondaryText, fontSize = 12.sp)
                Text(
                    text = missingEmailCount.toString(),
                    color = MissingText,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
private fun StudentListPreview() {
    Bt2Theme(dynamicColor = false) {
        StudentListScreen()
    }
}
