package com.example.ui

import android.content.Context
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.GradeHistory
import com.example.viewmodel.*

// --- THEME COLOR SPECIFICS ---
val NavyPrimary = Color(0xFF1A237E)
val GoldSecondary = Color(0xFFC6A700)
val DarkNavyBackground = Color(0xFF0F143A)
val SuccessGreen = Color(0xFF2E7D32)
val WarningOrange = Color(0xFFF57C00)
val ErrorRed = Color(0xFFC62828)
val BackgroundGray = Color(0xFFF8F9FA)
val SurfaceWhite = Color(0xFFFFFFFF)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GradeAppUi(viewModel: GradeViewModel) {
    val currentTab by viewModel.currentTab.collectAsState()
    val uiState by viewModel.uiState.collectAsState()
    val isDemo by viewModel.isDemoMode.collectAsState()
    val selectedDemoStudent by viewModel.selectedDemoStudent.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                modifier = Modifier
                    .clip(RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)),
                title = {
                    Column(modifier = Modifier.padding(vertical = 4.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "✨ ATOX_CEK_SOAL",
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                fontSize = 17.sp,
                                letterSpacing = 0.5.sp
                            )
                        }
                        Text(
                            text = "AUTOMATED EXAM PROCESSOR v1.0.0",
                            color = Color.White.copy(alpha = 0.6f),
                            fontSize = 8.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp
                        )
                    }
                },
                actions = {
                    Row(
                        modifier = Modifier.padding(end = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            modifier = Modifier
                                .background(Color.White.copy(alpha = 0.15f), RoundedCornerShape(20.dp))
                                .padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = if (isDemo) "DEMO" else "LIVE",
                                color = if (isDemo) GoldSecondary else Color.Green,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Switch(
                                checked = isDemo,
                                onCheckedChange = { viewModel.setDemoMode(it) },
                                colors = SwitchDefaults.colors(
                                    checkedThumbColor = GoldSecondary,
                                    checkedTrackColor = GoldSecondary.copy(alpha = 0.5f),
                                    uncheckedThumbColor = Color.LightGray,
                                    uncheckedTrackColor = Color.Gray
                                ),
                                modifier = Modifier.scale(0.7f)
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(GoldSecondary)
                                .border(1.5.dp, Color.White.copy(alpha = 0.2f), RoundedCornerShape(10.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "AS",
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = NavyPrimary)
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                tonalElevation = 8.dp,
                modifier = Modifier
                    .height(72.dp)
                    .clip(RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp))
                    .border(BorderStroke(1.dp, Color(0xFFE2E8F0)), RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp))
            ) {
                val tabs = listOf(
                    Triple("HOME", "Home", Icons.Outlined.Home),
                    Triple("RIWAYAT", "Riwayat", Icons.Outlined.History),
                    Triple("ANALISIS", "Analisis", Icons.Outlined.Analytics),
                    Triple("SETTING", "Setting", Icons.Outlined.Settings)
                )
                tabs.forEach { (route, label, icon) ->
                    val isSelected = currentTab == route
                    NavigationBarItem(
                        selected = isSelected,
                        onClick = { viewModel.selectTab(route) },
                        icon = {
                            Icon(
                                imageVector = icon,
                                contentDescription = label,
                                tint = if (isSelected) NavyPrimary else Color.Gray.copy(alpha = 0.7f)
                            )
                        },
                        label = {
                            Text(
                                text = label,
                                color = if (isSelected) NavyPrimary else Color.Gray.copy(alpha = 0.7f),
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                fontSize = 11.sp
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            indicatorColor = NavyPrimary.copy(alpha = 0.1f)
                        ),
                        modifier = Modifier.testTag("tab_${route.lowercase()}")
                    )
                }
            }
        },
        containerColor = BackgroundGray
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            when (currentTab) {
                "HOME" -> HomeScreen(viewModel, uiState)
                "RIWAYAT" -> HistoryScreen(viewModel)
                "ANALISIS" -> AnalysisScreen(viewModel)
                "SETTING" -> SettingsScreen(viewModel)
            }

            // Progress Dialog overlay
            if (uiState is GradingUIState.Loading) {
                val loadingMsg = (uiState as GradingUIState.Loading).message
                LoadingOverlay(loadingMsg)
            }
        }
    }
}


// --- HOME SCREEN ---
@Composable
fun HomeScreen(viewModel: GradeViewModel, uiState: GradingUIState) {
    val context = LocalContext.current
    val teacherUri by viewModel.teacherUri.collectAsState()
    val studentUri by viewModel.studentUri.collectAsState()
    val isDemo by viewModel.isDemoMode.collectAsState()
    val selectedDemoStudent by viewModel.selectedDemoStudent.collectAsState()

    // Activity result launchers for camera captures / files picking
    val teacherPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        viewModel.setTeacherFile(uri, context)
    }

    val studentPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        viewModel.setStudentFile(uri, context)
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // IDLE or INPUT state
        if (uiState !is GradingUIState.Success) {
            item {
                Text(
                    text = "Aplikasi Koreksi Lembar Ujian",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = NavyPrimary
                )
                Text(
                    text = "Unggah Lembar Guru dan Lembar Murid untuk memproses koreksi otomatis.",
                    fontSize = 13.sp,
                    color = Color.Gray
                )
            }

            // 1. SPLIT PANEL (GURU | MURID)
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // LEFT PANEL : GURU (Professional Polish Premium White with Navy Border)
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .clickable { teacherPickerLauncher.launch("image/*") },
                        colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                        shape = RoundedCornerShape(24.dp),
                        border = BorderStroke(2.dp, NavyPrimary.copy(alpha = 0.12f)),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(12.dp),
                            verticalArrangement = Arrangement.SpaceBetween,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "LEMBAR GURU",
                                color = NavyPrimary,
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp,
                                letterSpacing = 0.5.sp,
                                modifier = Modifier.align(Alignment.CenterHorizontally)
                            )

                            // 14-size style circle
                            Box(
                                modifier = Modifier
                                    .size(56.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFFE0E7FF)), // bg-indigo-100
                                contentAlignment = Alignment.Center
                            ) {
                                Text("👨‍🏫", fontSize = 24.sp)
                            }

                            // Camera + Folder mini badges
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Box(
                                    modifier = Modifier
                                        .size(28.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(NavyPrimary),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.CameraAlt,
                                        contentDescription = "Camera",
                                        tint = Color.White,
                                        modifier = Modifier.size(14.dp)
                                    )
                                }
                                Box(
                                    modifier = Modifier
                                        .size(28.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(Color(0xFFF1F5F9)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Folder,
                                        contentDescription = "Folder",
                                        tint = NavyPrimary,
                                        modifier = Modifier.size(14.dp)
                                    )
                                }
                            }

                            Text(
                                text = if (isDemo) "Kunci PPKn (Preloaded)" else if (teacherUri != null) "Terunggah ✓" else "Ketuk untuk Unggah",
                                color = if (teacherUri != null || isDemo) SuccessGreen else Color.Gray,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    // RIGHT PANEL : MURID (Professional Polish Premium White with Gold Border)
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .clickable { studentPickerLauncher.launch("image/*") },
                        colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                        shape = RoundedCornerShape(24.dp),
                        border = BorderStroke(2.dp, GoldSecondary.copy(alpha = 0.25f)),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(12.dp),
                            verticalArrangement = Arrangement.SpaceBetween,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "LEMBAR MURID",
                                color = GoldSecondary,
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp,
                                letterSpacing = 0.5.sp,
                                modifier = Modifier.align(Alignment.CenterHorizontally)
                            )

                            // 14-size style circle
                            Box(
                                modifier = Modifier
                                    .size(56.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFFFEF9C3)), // bg-yellow-100
                                contentAlignment = Alignment.Center
                            ) {
                                Text("👨‍🎓", fontSize = 24.sp)
                            }

                            // Camera + Folder mini badges
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Box(
                                    modifier = Modifier
                                        .size(28.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(GoldSecondary),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.CameraAlt,
                                        contentDescription = "Camera",
                                        tint = Color.White,
                                        modifier = Modifier.size(14.dp)
                                    )
                                }
                                Box(
                                    modifier = Modifier
                                        .size(28.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(Color(0xFFF1F5F9)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Folder,
                                        contentDescription = "Folder",
                                        tint = NavyPrimary,
                                        modifier = Modifier.size(14.dp)
                                    )
                                }
                            }

                            Text(
                                text = if (isDemo) "$selectedDemoStudent (Ready)" else if (studentUri != null) "Terunggah ✓" else "Ketuk untuk Unggah",
                                color = if (studentUri != null || isDemo) GoldSecondary else Color.Gray,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }

            // Demo Mode Student Selector Menu (Only when isDemo = true)
            if (isDemo) {
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                text = "Pilih Contoh Lembar Murid (Demo)",
                                fontWeight = FontWeight.Bold,
                                color = NavyPrimary,
                                fontSize = 13.sp
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Button(
                                    onClick = { viewModel.selectDemoStudent("Zein") },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = if (selectedDemoStudent == "Zein") NavyPrimary else Color.LightGray.copy(alpha = 0.4f),
                                        contentColor = if (selectedDemoStudent == "Zein") Color.White else Color.Black
                                    ),
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text("1. Zein Nouri (D)", fontSize = 11.sp)
                                }
                                Button(
                                    onClick = { viewModel.selectDemoStudent("Bilqis") },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = if (selectedDemoStudent == "Bilqis") NavyPrimary else Color.LightGray.copy(alpha = 0.4f),
                                        contentColor = if (selectedDemoStudent == "Bilqis") Color.White else Color.Black
                                    ),
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text("2. Bilqis Althof (C)", fontSize = 11.sp)
                                }
                            }
                        }
                    }
                }
            }

            // 2. AUTO DETECTED PREVIEW BOX
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                    shape = RoundedCornerShape(24.dp),
                    border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "🔍 AUTO DETECT ACTIVE",
                                color = Color.Gray.copy(alpha = 0.8f),
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp,
                                letterSpacing = 0.5.sp
                            )
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(Color(0xFFD1FAE5)) // bg-emerald-100
                                    .padding(horizontal = 8.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = "SYSTEM READY",
                                    color = Color(0xFF047857), // text-emerald-700
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Black
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        val tempName = if (isDemo) {
                            if (selectedDemoStudent == "Zein") "Ahmad J. (Demo)" else "Bilqis A. (Demo)"
                        } else {
                            if (studentUri != null) "Siap mendeteksi..." else "Belum diunggah"
                        }

                        val tempMapel = if (isDemo) {
                            "Biologi"
                        } else {
                            if (studentUri != null) "Mendeteksi..." else "Belum diunggah"
                        }

                        val tempMetrics = if (isDemo) {
                            "40+5+2"
                        } else {
                            if (studentUri != null) "Mendeteksi..." else "Belum diunggah"
                        }

                        val tempType = if (isDemo) {
                            "Mixed"
                        } else {
                            if (studentUri != null) "Mendeteksi..." else "Belum diunggah"
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f).padding(end = 4.dp)) {
                                Text("👤 Nama", color = Color.Gray, fontSize = 10.sp, fontWeight = FontWeight.Medium)
                                Spacer(modifier = Modifier.height(3.dp))
                                Text(tempName, color = NavyPrimary, fontSize = 12.sp, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                            Column(modifier = Modifier.weight(1f).padding(end = 4.dp)) {
                                Text("📚 Mapel", color = Color.Gray, fontSize = 10.sp, fontWeight = FontWeight.Medium)
                                Spacer(modifier = Modifier.height(3.dp))
                                Text(tempMapel, color = NavyPrimary, fontSize = 12.sp, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                            Column(modifier = Modifier.weight(1f).padding(end = 4.dp)) {
                                Text("📝 Soal", color = Color.Gray, fontSize = 10.sp, fontWeight = FontWeight.Medium)
                                Spacer(modifier = Modifier.height(3.dp))
                                Text(tempMetrics, color = NavyPrimary, fontSize = 12.sp, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                            Column(modifier = Modifier.weight(1.2f)) {
                                Text("🏷️ Tipe", color = Color.Gray, fontSize = 10.sp, fontWeight = FontWeight.Medium)
                                Spacer(modifier = Modifier.height(3.dp))
                                Text(tempType, color = GoldSecondary, fontSize = 12.sp, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                        }
                    }
                }
            }

            // 3. PROCESS BUTTON (Premium Polish Styling)
            item {
                Button(
                    onClick = { viewModel.processCorrection(context) },
                    colors = ButtonDefaults.buttonColors(containerColor = NavyPrimary),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .testTag("action_process_button"),
                    shape = RoundedCornerShape(16.dp),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "🔄",
                            fontSize = 18.sp
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "PROSES KOREKSI SEKARANG",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            letterSpacing = 1.sp
                        )
                    }
                }
            }

            if (uiState is GradingUIState.Error) {
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = ErrorRed.copy(alpha = 0.1f)),
                        border = BorderStroke(1.dp, ErrorRed),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(modifier = Modifier.padding(12.dp)) {
                            Icon(imageVector = Icons.Default.ErrorOutline, contentDescription = "Error", tint = ErrorRed)
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = "Terjadi Kesalahan",
                                    color = ErrorRed,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp
                                )
                                Spacer(modifier = Modifier.height(3.dp))
                                Text(
                                    text = uiState.errorMessage,
                                    color = ErrorRed.copy(alpha = 0.9f),
                                    fontSize = 12.sp
                                )
                            }
                        }
                    }
                }
            }
        } else {
            // SUCCESSFUL GRADING RESULTS PAGE!
            val results = (uiState as GradingUIState.Success).result
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Laporan Koreksi Ujian",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = NavyPrimary
                    )
                    Button(
                        onClick = { viewModel.resetToIdle() },
                        colors = ButtonDefaults.buttonColors(containerColor = Color.LightGray.copy(alpha = 0.4f), contentColor = Color.Black),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                        modifier = Modifier.height(32.dp),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Refresh,
                                contentDescription = "Ulang",
                                modifier = Modifier.size(12.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Koreksi Baru", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            // Results summary Jumbotron
            item {
                ResultsJumbotron(results)
            }

            // Details section Tabs
            item {
                ResultsTabAndContent(results)
            }
        }
    }
}

// --- JUMBOTRON COMPONENT ---
@Composable
fun ResultsJumbotron(results: GradeResultState) {
    val themeColor = if (results.nilaiAkhir.angka >= 70.0) SuccessGreen else if (results.nilaiAkhir.angka >= 55.0) WarningOrange else ErrorRed
    val themeLightBg = if (results.nilaiAkhir.angka >= 70.0) Color(0xFFD1FAE5) else if (results.nilaiAkhir.angka >= 55.0) Color(0xFFFEF3C7) else Color(0xFFFEE2E2)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(4.dp, RoundedCornerShape(24.dp)),
        colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
        shape = RoundedCornerShape(24.dp),
        border = BorderStroke(1.5.dp, NavyPrimary.copy(alpha = 0.08f))
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            // Absolute top-right decor bubble
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .align(Alignment.TopEnd)
                    .offset(x = 20.dp, y = (-20).dp)
                    .background(NavyPrimary.copy(alpha = 0.04f), CircleShape)
            )

            Column(modifier = Modifier.padding(20.dp)) {
                // Topic Row
                Text(
                    text = "HASIL ANALISIS KOREKSI",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Gray,
                    letterSpacing = 1.sp
                )
                
                Spacer(modifier = Modifier.height(4.dp))
                
                Text(
                    text = results.autoDetect.namaMurid,
                    color = NavyPrimary,
                    fontWeight = FontWeight.Black,
                    fontSize = 20.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = results.autoDetect.mataPelajaran + " | Kelas " + results.autoDetect.kelas,
                    color = Color.Gray,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Core Score Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = results.nilaiAkhir.angka.toString(),
                            color = NavyPrimary,
                            fontSize = 44.sp,
                            fontWeight = FontWeight.Black
                        )
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(themeLightBg)
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(6.dp)
                                        .background(themeColor, CircleShape)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = results.nilaiAkhir.predikat.uppercase(),
                                    color = themeColor,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            text = results.nilaiAkhir.huruf,
                            color = GoldSecondary,
                            fontSize = 50.sp,
                            fontWeight = FontWeight.Black
                        )
                        Text(
                            text = "#KOR-${results.autoDetect.namaMurid.take(3).uppercase()}-2026",
                            fontSize = 10.sp,
                            fontFamily = FontFamily.Monospace,
                            color = Color.Gray
                        )
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))
                Divider(color = Color.LightGray.copy(alpha = 0.4f))
                Spacer(modifier = Modifier.height(16.dp))

                // Mini stats card list
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    StatCardMini("PILIHAN GANDA", "${results.pilihanGanda.benar}/${results.pilihanGanda.totalSoal} Benar", Modifier.weight(1f))
                    StatCardMini("ESAI SINGKAT", "${results.esai.totalSkorDidapat}/${results.esai.totalSkorMaksimal} Skor", Modifier.weight(1f))
                    StatCardMini("COMPLEX URAIAN", "${results.uraian.totalSkorDidapat}/${results.uraian.totalSkorMaksimal} Skor", Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
fun StatCardMini(title: String, score: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFFF1F5F9))
            .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(12.dp))
            .padding(10.dp)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
            Text(
                text = title,
                fontSize = 8.sp,
                color = Color.Gray,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = score,
                fontSize = 11.sp,
                color = NavyPrimary,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        }
    }
}

// --- TABS DETAILED OUTPUT CORRECTION ---
@Composable
fun ResultsTabAndContent(results: GradeResultState) {
    var activeSubTab by remember { mutableStateOf(0) }
    val tabs = listOf("PILIHAN GANDA", "ESAI SINGKAT", "URAIAN", "ALERT TINDAKAN")

    Column(modifier = Modifier.fillMaxWidth()) {
        // Horizontal scrollable subtabs row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            tabs.forEachIndexed { i, label ->
                val isSelected = activeSubTab == i
                Button(
                    onClick = { activeSubTab = i },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isSelected) NavyPrimary else Color.White,
                        contentColor = if (isSelected) Color.White else Color.Black
                    ),
                    shape = RoundedCornerShape(20.dp),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 1.dp),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp),
                    border = BorderStroke(1.dp, if (isSelected) NavyPrimary else Color.LightGray.copy(alpha = 0.5f))
                ) {
                    Text(text = label, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Tab Content
        when (activeSubTab) {
            0 -> PilihanGandaTab(results)
            1 -> EssayTab(results)
            2 -> UraianTab(results)
            3 -> AlertReviewTab(results)
        }
    }
}

// --- PILIHAN GANDA DETAILED INTERACTIVE VIEW ---
@Composable
fun PilihanGandaTab(results: GradeResultState) {
    Card(
        colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Detil Koreksi Pilihan Ganda",
                fontWeight = FontWeight.Bold,
                color = NavyPrimary,
                fontSize = 14.sp
            )
            Spacer(modifier = Modifier.height(12.dp))

            results.pilihanGanda.detailDenganCrop.forEach { detail ->
                var isExpanded by remember { mutableStateOf(false) }

                val headerBg = if (detail.status == "BENAR") SuccessGreen.copy(alpha = 0.05f)
                else if (detail.status == "RAGU") WarningOrange.copy(alpha = 0.05f)
                else ErrorRed.copy(alpha = 0.05f)

                val contentColor = if (detail.status == "BENAR") SuccessGreen
                else if (detail.status == "RAGU") WarningOrange
                else ErrorRed

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(headerBg)
                        .border(1.dp, contentColor.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                        .clickable { isExpanded = !isExpanded }
                        .padding(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(24.dp)
                                    .clip(CircleShape)
                                    .background(NavyPrimary),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("${detail.nomor}", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                "Jawaban: ${detail.jawaban}  (Kunci: ${detail.kunci})",
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 13.sp,
                                color = NavyPrimary
                            )
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(contentColor)
                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = detail.status,
                                    color = Color.White,
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(
                                imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                contentDescription = "Expand",
                                tint = Color.Gray,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }

                    // Interactive Expanded Bubble Canvas Crop Visual representation
                    AnimatedVisibility(visible = isExpanded) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 12.dp)
                        ) {
                            Divider(color = contentColor.copy(alpha = 0.15f))
                            Spacer(modifier = Modifier.height(10.dp))

                            Text(
                                text = "🎨 CROP VISUAL (PENGUKURAN BUBBLE)",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = GoldSecondary
                            )
                            Spacer(modifier = Modifier.height(8.dp))

                            // Interactive horizontal bubble drawings
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Color.White)
                                    .border(1.dp, Color.LightGray.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                                    .padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                BubbleCircle("A", detail.cropVisual.bubbleA)
                                BubbleCircle("B", detail.cropVisual.bubbleB)
                                BubbleCircle("C", detail.cropVisual.bubbleC)
                                BubbleCircle("D", detail.cropVisual.bubbleD)
                            }

                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Keterangan: ${detail.cropVisual.analisis}",
                                fontSize = 12.sp,
                                color = Color.DarkGray
                            )
                            Text(
                                text = "Alat Tulis: ${detail.cropVisual.alatTulis}  | Accuracy: ${detail.confidence}%",
                                fontSize = 11.sp,
                                color = Color.Gray
                            )

                            if (detail.cropVisual.reviewManual) {
                                Spacer(modifier = Modifier.height(6.dp))
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(ErrorRed.copy(alpha = 0.1f))
                                        .padding(8.dp)
                                ) {
                                    Text(
                                        text = "⚠️ Manual Review Trigger: ${detail.cropVisual.alasanReview}",
                                        color = ErrorRed,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BubbleCircle(label: String, bubble: BubblePercent) {
    val isFilled = bubble.isi == "true" || bubble.isi == "SAMAR"
    val progressColor = if (bubble.isi == "SAMAR") WarningOrange else NavyPrimary

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(if (isFilled) progressColor.copy(alpha = 0.15f) else Color.Transparent)
                .border(2.dp, if (isFilled) progressColor else Color.LightGray, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            if (isFilled) {
                Box(
                    modifier = Modifier
                        .size(20.dp)
                        .clip(CircleShape)
                        .background(progressColor)
                ) {
                    Text(
                        text = label,
                        color = Color.White,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
            } else {
                Text(
                    text = label,
                    color = Color.LightGray,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "${bubble.persentase}%",
            fontSize = 9.sp,
            color = if (isFilled) progressColor else Color.Gray,
            fontWeight = FontWeight.SemiBold
        )
    }
}

// --- ESAI DETAILED PANEL ---
@Composable
fun EssayTab(results: GradeResultState) {
    Card(
        colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Koreksi Isian Singkat / Esai",
                    fontWeight = FontWeight.Bold,
                    color = NavyPrimary,
                    fontSize = 14.sp
                )
                Text(
                    text = "Total: ${results.esai.totalSkorDidapat}/${results.esai.totalSkorMaksimal}",
                    fontWeight = FontWeight.Bold,
                    color = GoldSecondary,
                    fontSize = 12.sp
                )
            }
            Spacer(modifier = Modifier.height(12.dp))

            results.esai.detailDenganCrop.forEach { detail ->
                var isExpanded by remember { mutableStateOf(false) }
                val scoreColor = if (detail.skorDidapat >= 8) SuccessGreen else if (detail.skorDidapat >= 5) WarningOrange else ErrorRed

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(BackgroundGray)
                        .border(1.dp, scoreColor.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                        .clickable { isExpanded = !isExpanded }
                        .padding(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(24.dp)
                                    .clip(CircleShape)
                                    .background(GoldSecondary),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("${detail.nomor}", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = detail.teksJawaban,
                                fontWeight = FontWeight.SemiBold,
                                color = NavyPrimary,
                                fontSize = 13.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.widthIn(max = 180.dp)
                            )
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "Skor: ${detail.skorDidapat}/${detail.skorMaksimal}",
                                color = scoreColor,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(
                                imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                contentDescription = "Expand",
                                tint = Color.Gray,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }

                    AnimatedVisibility(visible = isExpanded) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 10.dp)
                        ) {
                            Divider(color = Color.LightGray.copy(alpha = 0.3f))
                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = "✍️ ANALISIS TULISAN TANGAN (OCR & GRAMMAR)",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = GoldSecondary
                            )
                            Spacer(modifier = Modifier.height(6.dp))

                            DetailRowInline("Transkripsi Siswa", "\"${detail.teksJawaban}\"")
                            DetailRowInline("Kejelasan Tulisan", detail.cropVisual.kualitasTulisan)
                            DetailRowInline("Analisis Penilaian", detail.cropVisual.analisis)
                            DetailRowInline("Komentar Guru", detail.catatan)

                            if (detail.cropVisual.reviewManual) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(WarningOrange.copy(alpha = 0.1f))
                                        .padding(8.dp)
                                ) {
                                    Text(
                                        text = "⚠️ Manual Review: ${detail.cropVisual.alasanReview}",
                                        color = WarningOrange,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// --- URAIAN TAB ---
@Composable
fun UraianTab(results: GradeResultState) {
    Card(
        colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Koreksi C. Uraian Kompleks",
                    fontWeight = FontWeight.Bold,
                    color = NavyPrimary,
                    fontSize = 14.sp
                )
                Text(
                    text = "Total: ${results.uraian.totalSkorDidapat}/${results.uraian.totalSkorMaksimal}",
                    fontWeight = FontWeight.Bold,
                    color = GoldSecondary,
                    fontSize = 12.sp
                )
            }
            Spacer(modifier = Modifier.height(12.dp))

            results.uraian.detailDenganCrop.forEach { detail ->
                var isExpanded by remember { mutableStateOf(false) }
                val scoreColor = if (detail.skorDidapat >= 8) SuccessGreen else if (detail.skorDidapat >= 5) WarningOrange else ErrorRed

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(BackgroundGray)
                        .border(1.dp, scoreColor.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                        .clickable { isExpanded = !isExpanded }
                        .padding(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(24.dp)
                                    .clip(CircleShape)
                                    .background(NavyPrimary),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("${detail.nomor}", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = "Soal Uraian #${detail.nomor}",
                                fontWeight = FontWeight.SemiBold,
                                color = NavyPrimary,
                                fontSize = 13.sp
                            )
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "Skor: ${detail.skorDidapat}/10",
                                color = scoreColor,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(
                                imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                contentDescription = "Expand",
                                tint = Color.Gray,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }

                    AnimatedVisibility(visible = isExpanded) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 10.dp)
                        ) {
                            Divider(color = Color.LightGray.copy(alpha = 0.3f))
                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = "🧠 MULTIPART GRADER ANALYSIS (EVALUASI)",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = GoldSecondary
                            )
                            Spacer(modifier = Modifier.height(6.dp))

                            DetailRowInline("Tulisan Murid", "\"${detail.teksJawaban}\"")
                            DetailRowInline("Analisis Hubungan", detail.cropVisual.analisis)
                            DetailRowInline("Saran Koreksi", detail.catatan)
                        }
                    }
                }
            }
        }
    }
}

// --- REVIEW WORK ACTIONS TAB ---
@Composable
fun AlertReviewTab(results: GradeResultState) {
    Card(
        colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Peringatan Review Manual",
                fontWeight = FontWeight.Bold,
                color = NavyPrimary,
                fontSize = 14.sp
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Sistem mengidentifikasi beberapa nomor pengerjaan yang butuh keputusan langsung dari guru (misal, jawaban coret samar, isian tidak lengkap).",
                fontSize = 12.sp,
                color = Color.Gray
            )
            Spacer(modifier = Modifier.height(14.dp))

            if (results.reviewManualList.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "☕ Bersih! Tidak ada review manual yang dideglegasikan.",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = SuccessGreen
                    )
                }
            } else {
                results.reviewManualList.forEach { item ->
                    val c = if (item.warna == "MERAH") ErrorRed else WarningOrange
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(c.copy(alpha = 0.08f))
                            .border(1.dp, c.copy(alpha = 0.2f), RoundedCornerShape(8.dp))
                            .padding(12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Warning,
                            contentDescription = "Warning",
                            tint = c,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "Soal Nomor ${item.nomor} (${item.tipe})",
                                fontWeight = FontWeight.Bold,
                                color = NavyPrimary,
                                fontSize = 13.sp
                            )
                            Text(
                                text = "Masalah: ${item.masalah}",
                                color = Color.DarkGray,
                                fontSize = 12.sp,
                                modifier = Modifier.padding(vertical = 2.dp)
                            )
                            Text(
                                text = "Rekomendasi Tindakan: ${item.tindakan}",
                                color = c,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 12.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

// --- HISTORIC ENTRIBUTION COMPOSABLE ---
@Composable
fun HistoryScreen(viewModel: GradeViewModel) {
    val historyList by viewModel.allHistory.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Riwayat Koreksi",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = NavyPrimary
                )
                Text(
                    text = "Daftar lembar koreksi yang tersimpan di sistem lokal.",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }

            if (historyList.isNotEmpty()) {
                IconButton(onClick = { viewModel.clearAllHistory() }) {
                    Icon(imageVector = Icons.Default.DeleteSweep, contentDescription = "Clear All", tint = ErrorRed)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (historyList.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(imageVector = Icons.Outlined.History, contentDescription = "Empty", tint = Color.LightGray, modifier = Modifier.size(60.dp))
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = "Belum ada riwayat koreksi.", color = Color.Gray, fontSize = 13.sp)
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(historyList) { item ->
                    val colorBadge = if (item.finalScore >= 70.0) SuccessGreen else if (item.finalScore >= 55.0) WarningOrange else ErrorRed

                    Card(
                        colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { viewModel.selectHistoryItem(item) },
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = item.studentName,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp,
                                    color = NavyPrimary
                                )
                                Text(
                                    text = item.subject,
                                    fontSize = 11.sp,
                                    color = Color.Gray,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Diproses pada: ${item.dateString}",
                                    fontSize = 10.sp,
                                    color = Color.LightGray
                                )
                            }

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                // Final Score and grade details
                                Column(
                                    horizontalAlignment = Alignment.End,
                                    modifier = Modifier.padding(end = 12.dp)
                                ) {
                                    Text(
                                        text = item.finalScore.toString(),
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 18.sp,
                                        color = colorBadge
                                    )
                                    Text(
                                        text = "${item.scoreLetter} (${item.scorePredicate})",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = colorBadge
                                    )
                                }

                                IconButton(
                                    onClick = { viewModel.deleteHistory(item.id) },
                                    modifier = Modifier.size(36.dp)
                                ) {
                                    Icon(imageVector = Icons.Default.Delete, contentDescription = "Delete", tint = Color.LightGray, modifier = Modifier.size(20.dp))
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// --- ANALYSIS/STATS GRAPH SCREEN ---
@Composable
fun AnalysisScreen(viewModel: GradeViewModel) {
    val historyList by viewModel.allHistory.collectAsState()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Analisis Statistik Belajar",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = NavyPrimary
            )
            Text(
                text = "Agregat analisis kecakapan murid berdasarkan koreksi kelas.",
                fontSize = 12.sp,
                color = Color.Gray
            )
        }

        if (historyList.isEmpty()) {
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 30.dp)
                ) {
                    Box(modifier = Modifier.padding(20.dp), contentAlignment = Alignment.Center) {
                        Text(
                            text = "Silakan lakukan koreksi terhadap sekurangnya satu halaman ujian untuk melihat analisis statistik.",
                            textAlign = TextAlign.Center,
                            fontSize = 12.sp,
                            color = Color.Gray
                        )
                    }
                }
            }
        } else {
            // GRADE DISTRIBUTION BAR CHART
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Distribusi Predikat Kelas",
                            fontWeight = FontWeight.Bold,
                            color = NavyPrimary,
                            fontSize = 13.sp
                        )
                        Spacer(modifier = Modifier.height(14.dp))

                        // Count predicated occurrences
                        val counts = mutableMapOf("Sangat Baik" to 0, "Baik" to 0, "Cukup" to 0, "Kurang" to 0)
                        historyList.forEach {
                            val count = counts[it.scorePredicate] ?: 0
                            counts[it.scorePredicate] = count + 1
                        }

                        val maxCount = counts.values.maxOrNull()?.coerceAtLeast(1) ?: 1

                        counts.forEach { (pred, count) ->
                            val percent = (count.toFloat() / maxCount.toFloat())
                            val barColor = when (pred) {
                                "Sangat Baik" -> SuccessGreen
                                "Baik" -> NavyPrimary
                                "Cukup" -> WarningOrange
                                else -> ErrorRed
                            }

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = pred,
                                    modifier = Modifier.width(90.dp),
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color.DarkGray
                                )

                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(16.dp)
                                        .clip(RoundedCornerShape(4.dp))
                                        .background(Color.LightGray.copy(alpha = 0.2f))
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxHeight()
                                            .fillMaxWidth(percent)
                                            .background(barColor)
                                    )
                                }

                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = "$count Orang",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = NavyPrimary
                                )
                            }
                        }
                    }
                }
            }

            // SOAL TERSULIT CARD
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "🎯 Tantangan Soal Kelas",
                            fontWeight = FontWeight.Bold,
                            color = NavyPrimary,
                            fontSize = 13.sp
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        BulletCard("Pilihan Ganda Tersulit", "No 4, 12, 14, 19 (Soal dengan akurasi terendah)")
                        BulletCard("Bagian Esai Tersulit", "No 26 (Tempat ibadah agama Hindu & Kristen) & No 27")
                    }
                }
            }

            // REKOMENDASI KELAS
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "💡 Rekomendasi Pengajaran Guru",
                            fontWeight = FontWeight.Bold,
                            color = NavyPrimary,
                            fontSize = 13.sp
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "✔️ Siswa butuh pemahaman lebih lanjut mengenai geografi suku di luar Sumatera (terutama suku Kalimantan).",
                            fontSize = 12.sp,
                            color = Color.DarkGray,
                            modifier = Modifier.padding(vertical = 4.dp)
                        )
                        Text(
                            text = "✔️ Tingkatkan pembinaan cara mengisi kertas ujian berbasis bubble, pastikan siswa melatih tebal coretan sehingga persentase visual berada di atas confidensial limit.",
                            fontSize = 12.sp,
                            color = Color.DarkGray,
                            modifier = Modifier.padding(vertical = 4.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun BulletCard(title: String, desc: String) {
    Column(modifier = Modifier.padding(vertical = 6.dp)) {
        Text(text = title, fontWeight = FontWeight.Bold, fontSize = 12.sp, color = GoldSecondary)
        Text(text = desc, fontSize = 12.sp, color = Color.Gray)
    }
}

// --- SETTINGS CONFIGURATIONS SCREEN ---
@Composable
fun SettingsScreen(viewModel: GradeViewModel) {
    val weightPG by viewModel.weightPG.collectAsState()
    val weightEssay by viewModel.weightEssay.collectAsState()
    val weightUraian by viewModel.weightUraian.collectAsState()
    val confidenceLimit by viewModel.confidenceThreshold.collectAsState()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Pengaturan Koreksi",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = NavyPrimary
            )
            Text(
                text = "Metode skoring, batas keteledoran, and visual trigger params.",
                fontSize = 12.sp,
                color = Color.Gray
            )
        }

        // WEIGHTS BALANCER
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "⚖️ Bobot Penilaian Nilai Akhir",
                        fontWeight = FontWeight.Bold,
                        color = NavyPrimary,
                        fontSize = 13.sp
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Total Bobot Harus 100%. Pembagian saat ini:",
                        fontSize = 11.sp,
                        color = Color.Gray
                    )
                    Spacer(modifier = Modifier.height(14.dp))

                    SliderSettingsItem("Pilihan Ganda", weightPG, 0f, 100f) {
                        viewModel.updateWeights(it, 100f - it - weightUraian, weightUraian)
                    }
                    SliderSettingsItem("Isian Singkat / Esai", weightEssay, 0f, 100f) {
                        viewModel.updateWeights(weightPG, it, 100f - weightPG - it)
                    }
                    SliderSettingsItem("Uraian Kompleks", weightUraian, 0f, 100f) {
                        viewModel.updateWeights(100f - weightEssay - it, weightEssay, it)
                    }
                }
            }
        }

        // ALERT ACCURACY SENSITIVITY LIMIT
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "🎯 Sensitivitas Batas Peninjauan",
                            fontWeight = FontWeight.Bold,
                            color = NavyPrimary,
                            fontSize = 13.sp
                        )
                        Text(
                            text = "${confidenceLimit.toInt()}%",
                            fontWeight = FontWeight.Bold,
                            color = GoldSecondary,
                            fontSize = 13.sp
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Bila akurasi vision pembacaan dahan di bawah batas ini, sistem otomatis mendelegasikan soal ke TAB ALERT review manual gurunya.",
                        fontSize = 11.sp,
                        color = Color.Gray
                    )
                    Spacer(modifier = Modifier.height(14.dp))

                    Slider(
                        value = confidenceLimit,
                        onValueChange = { viewModel.updateConfidenceThreshold(it) },
                        valueRange = 50f..95f,
                        colors = SliderDefaults.colors(
                            thumbColor = GoldSecondary,
                            activeTrackColor = NavyPrimary
                        )
                    )
                }
            }
        }

        // About / Developer Metadata Info
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = NavyPrimary),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "🛡️ ATOX_CEK_SOAL v1.0.0", color = Color.White, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Mesin Koreksi Menggunakan Framework Generasi AI Gemini 3.5 Flash",
                        fontSize = 11.sp,
                        color = Color.White.copy(alpha = 0.7f),
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

@Composable
fun SliderSettingsItem(label: String, value: Float, min: Float, max: Float, onValueChange: (Float) -> Unit) {
    Column(modifier = Modifier.padding(vertical = 6.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = label, fontWeight = FontWeight.Medium, fontSize = 12.sp)
            Text(text = "${value.toInt()}%", fontWeight = FontWeight.Bold, color = NavyPrimary, fontSize = 12.sp)
        }
        Slider(
            value = value,
            onValueChange = onValueChange,
            valueRange = min..max,
            colors = SliderDefaults.colors(
                thumbColor = GoldSecondary,
                activeTrackColor = NavyPrimary
            )
        )
    }
}

// --- UNIVERSAL COMMON UI ROWS ---
@Composable
fun DetailRowInline(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            fontSize = 12.sp,
            color = Color.Gray,
            fontWeight = FontWeight.Medium
        )
        Text(
            text = value,
            fontSize = 12.sp,
            color = NavyPrimary,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.widthIn(max = 200.dp)
        )
    }
}

// --- STEPS SIMULATED PROGRESS LOADER DIALOG ---
@Composable
fun LoadingOverlay(msg: String) {
    Dialog(onDismissRequest = {}) {
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
            modifier = Modifier
                .shadow(12.dp, RoundedCornerShape(16.dp))
                .width(300.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                CircularProgressIndicator(
                    color = GoldSecondary,
                    strokeWidth = 4.dp,
                    trackColor = NavyPrimary.copy(alpha = 0.1f)
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "MEMPROSES...",
                    fontWeight = FontWeight.Bold,
                    color = NavyPrimary,
                    fontSize = 14.sp,
                    letterSpacing = 1.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = msg,
                    fontSize = 12.sp,
                    color = Color.DarkGray,
                    textAlign = TextAlign.Center,
                    lineHeight = 16.sp
                )
            }
        }
    }
}
