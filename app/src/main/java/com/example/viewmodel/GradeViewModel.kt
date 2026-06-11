package com.example.viewmodel

import android.content.Context
import android.net.Uri
import android.util.Base64
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.AppDatabase
import com.example.data.GradeHistory
import com.example.data.GradeHistoryRepository
import com.example.data.GradeMockData
import com.example.data.GeminiApiClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import org.json.JSONArray
import org.json.JSONObject
import java.io.InputStream
import java.text.SimpleDateFormat
import java.util.*

// --- Data Models matching system instructions ---

data class AppMetadata(
    val processor: String = "",
    val waktuProses: String = "",
    val jumlahCropDianalisis: Int = 0,
    val confidenceRataRata: Double = 0.0
)

data class SplitPanelInfo(
    val kiriLabel: String = "",
    val kananLabel: String = ""
)

data class AutoDetectInfo(
    val namaMurid: String = "",
    val mataPelajaran: String = "",
    val kelas: String = "",
    val tanggal: String = "",
    val jumlahPG: Int = 0,
    val jumlahEsai: Int = 0,
    val jumlahUraian: Int = 0,
    val tipeSoal: String = "",
    val jumlahPilihan: Int = 4,
    val layoutKertas: String = "",
    val kunciJawaban: Map<String, String> = emptyMap()
)

data class BubblePercent(val isi: String, val persentase: Int)

data class CropVisualPG(
    val deskripsi: String = "",
    val bubbleA: BubblePercent = BubblePercent("false", 0),
    val bubbleB: BubblePercent = BubblePercent("false", 0),
    val bubbleC: BubblePercent = BubblePercent("false", 0),
    val bubbleD: BubblePercent = BubblePercent("false", 0),
    val bubbleTerisi: String = "",
    val analisis: String = "",
    val alatTulis: String = "",
    val reviewManual: Boolean = false,
    val alasanReview: String = ""
)

data class DetailPG(
    val nomor: Int,
    val kunci: String,
    val jawaban: String,
    val status: String,
    val confidence: Int,
    val warna: String,
    val icon: String,
    val cropVisual: CropVisualPG
)

data class PilihanGandaSection(
    val totalSoal: Int = 0,
    val benar: Int = 0,
    val salah: Int = 0,
    val ragu: Int = 0,
    val kosong: Int = 0,
    val detailDenganCrop: List<DetailPG> = emptyList()
)

data class CropVisualEssay(
    val deskripsi: String = "",
    val alatTulis: String = "",
    val kualitasTulisan: String = "",
    val jumlahKata: Int = 0,
    val analisis: String = "",
    val reviewManual: Boolean = false,
    val alasanReview: String = ""
)

data class DetailEssay(
    val nomor: Int,
    val skorMaksimal: Int,
    val skorDidapat: Int,
    val teksJawaban: String,
    val confidence: Int,
    val warna: String,
    val cropVisual: CropVisualEssay,
    val catatan: String = ""
)

data class EsaiSection(
    val jumlahSoal: Int = 0,
    val totalSkorDidapat: Int = 0,
    val totalSkorMaksimal: Int = 0,
    val detailDenganCrop: List<DetailEssay> = emptyList()
)

data class UraianSection(
    val jumlahSoal: Int = 0,
    val totalSkorDidapat: Int = 0,
    val totalSkorMaksimal: Int = 0,
    val detailDenganCrop: List<DetailEssay> = emptyList()
)

data class NilaiAkhir(
    val angka: Double = 0.0,
    val huruf: String = "",
    val predikat: String = "",
    val warna: String = "",
    val icon: String = ""
)

data class VisualSummary(
    val totalCrop: Int = 0,
    val cropPG: Int = 0,
    val cropEsai: Int = 0,
    val cropUraian: Int = 0,
    val cropBermasalah: Int = 0,
    val daftarMasalah: List<String> = emptyList()
)

data class AnalisisInfo(
    val distribusiNilai: Map<String, Int> = emptyMap(),
    val soalTersulit: List<String> = emptyList(),
    val soalTermudah: List<String> = emptyList(),
    val rekomendasi: List<String> = emptyList()
)

data class ReviewManualItem(
    val nomor: Int,
    val tipe: String,
    val masalah: String,
    val warna: String,
    val tindakan: String
)

data class GradeResultState(
    val rawJson: String,
    val autoDetect: AutoDetectInfo,
    val pilihanGanda: PilihanGandaSection,
    val esai: EsaiSection,
    val uraian: UraianSection,
    val nilaiAkhir: NilaiAkhir,
    val visualSummary: VisualSummary,
    val analisis: AnalisisInfo,
    val reviewManualList: List<ReviewManualItem> = emptyList(),
    val metadata: AppMetadata
)

// --- ViewModel State Representatives ---

sealed interface GradingUIState {
    object Idle : GradingUIState
    data class Loading(val message: String) : GradingUIState
    data class Success(val result: GradeResultState) : GradingUIState
    data class Error(val errorMessage: String) : GradingUIState
}

class GradeViewModel(private val repository: GradeHistoryRepository) : ViewModel() {

    private val _uiState = MutableStateFlow<GradingUIState>(GradingUIState.Idle)
    val uiState: StateFlow<GradingUIState> = _uiState.asStateFlow()

    // Tab Navigation state
    private val _currentTab = MutableStateFlow("HOME")
    val currentTab: StateFlow<String> = _currentTab.asStateFlow()

    // File selections (either real images or mock demo flags)
    private val _teacherUri = MutableStateFlow<Uri?>(null)
    val teacherUri: StateFlow<Uri?> = _teacherUri.asStateFlow()

    private val _studentUri = MutableStateFlow<Uri?>(null)
    val studentUri: StateFlow<Uri?> = _studentUri.asStateFlow()

    // Demo states
    private val _isDemoMode = MutableStateFlow(true)
    val isDemoMode: StateFlow<Boolean> = _isDemoMode.asStateFlow()

    private val _selectedDemoStudent = MutableStateFlow("Zein") // "Zein" or "Bilqis"
    val selectedDemoStudent: StateFlow<String> = _selectedDemoStudent.asStateFlow()

    // Real Base64 loaded representations
    private var teacherBase64: String? = null
    private var studentBase64: String? = null

    // Setting configs
    private val _weightPG = MutableStateFlow(40f) // percent
    val weightPG: StateFlow<Float> = _weightPG.asStateFlow()

    private val _weightEssay = MutableStateFlow(30f)
    val weightEssay: StateFlow<Float> = _weightEssay.asStateFlow()

    private val _weightUraian = MutableStateFlow(30f)
    val weightUraian: StateFlow<Float> = _weightUraian.asStateFlow()

    private val _confidenceThreshold = MutableStateFlow(70f) // limit %
    val confidenceThreshold: StateFlow<Float> = _confidenceThreshold.asStateFlow()

    // Room History Flow
    val allHistory: StateFlow<List<GradeHistory>> = repository.allHistory
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun selectTab(tab: String) {
        _currentTab.value = tab
    }

    fun setDemoMode(enabled: Boolean) {
        _isDemoMode.value = enabled
    }

    fun selectDemoStudent(studentName: String) {
        _selectedDemoStudent.value = studentName
    }

    fun setTeacherFile(uri: Uri?, context: Context) {
        _teacherUri.value = uri
        if (uri != null) {
            _isDemoMode.value = false
            viewModelScope.launch(Dispatchers.IO) {
                teacherBase64 = convertUriToBase64(context, uri)
            }
        } else {
            teacherBase64 = null
        }
    }

    fun setStudentFile(uri: Uri?, context: Context) {
        _studentUri.value = uri
        if (uri != null) {
            _isDemoMode.value = false
            viewModelScope.launch(Dispatchers.IO) {
                studentBase64 = convertUriToBase64(context, uri)
            }
        } else {
            studentBase64 = null
        }
    }

    fun updateWeights(pg: Float, essay: Float, uraian: Float) {
        _weightPG.value = pg
        _weightEssay.value = essay
        _weightUraian.value = uraian
    }

    fun updateConfidenceThreshold(threshold: Float) {
        _confidenceThreshold.value = threshold
    }

    private fun convertUriToBase64(context: Context, uri: Uri): String? {
        return try {
            val inputStream: InputStream? = context.contentResolver.openInputStream(uri)
            val bytes = inputStream?.readBytes()
            inputStream?.close()
            if (bytes != null) {
                Base64.encodeToString(bytes, Base64.NO_WRAP)
            } else null
        } catch (e: Exception) {
            Log.e("GradeViewModel", "Error converting Uri to base64: ${e.message}")
            null
        }
    }

    // Runs visual process and grades sheet
    fun processCorrection(context: Context) {
        viewModelScope.launch {
            _uiState.value = GradingUIState.Loading("Menginisialisasi koreksi lembar ujian...")
            delay(1000)

            if (_isDemoMode.value) {
                // RUNNING DETAILED SIMULATION FOR MAXIMUM ENGAGEMENT & HIGH ACCURACY
                val steps = listOf(
                    "Mencari judul kertas... Terdeteksi 'SUMATIF AKHIR SEMESTER GENAP' (100% confidence)",
                    "Mendeteksi Guru Key: PPKn Kelas 4 Semester 2...",
                    "Membaca identitas murid: " + (if (_selectedDemoStudent.value == "Zein") "Zein Nouri Adhiya" else "Bilqis Althofunniswah"),
                    "Menghitung baris multiple choice (Pilihan Ganda): 1 s.d 20...",
                    "Mengkalibrasi visual grid bubble... Mencari area lingkaran...",
                    "Mendeteksi coretan pensil (Pensil 2B, arsiran tebal)...",
                    "Memotong visual crop pertelingan bubble horizontal [A][B][C][D]...",
                    "Membaca tulisan tangan esai singkat (OCR): No 26 s.d 35...",
                    "Menerjemahkan tulisan uraian nomor 1 s.d 5...",
                    "Bandingkan dengan kunci jawaban guru & hitung skor...",
                    "Selesai! Menempa laporan analisis final..."
                )

                for (step in steps) {
                    _uiState.value = GradingUIState.Loading(step)
                    delay(500)
                }

                try {
                    val mockJson = if (_selectedDemoStudent.value == "Zein") {
                        GradeMockData.ZEIN_JSON
                    } else {
                        GradeMockData.BILQIS_JSON
                    }

                    val state = parseGradeResult(mockJson)

                    // Persist to database!
                    val df = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault())
                    val currentDate = df.format(Date())

                    val history = GradeHistory(
                        studentName = state.autoDetect.namaMurid,
                        subject = state.autoDetect.mataPelajaran,
                        dateString = currentDate,
                        finalScore = state.nilaiAkhir.angka,
                        scoreLetter = state.nilaiAkhir.huruf,
                        scorePredicate = state.nilaiAkhir.predikat,
                        textResultJson = mockJson
                    )
                    repository.insert(history)

                    _uiState.value = GradingUIState.Success(state)
                } catch (e: Exception) {
                    _uiState.value = GradingUIState.Error("Gagal memproses mock data: ${e.message}")
                }
            } else {
                // LIVE GEMINI GRADING
                val s64 = studentBase64
                if (s64.isNullOrEmpty()) {
                    _uiState.value = GradingUIState.Error("Ups! Silakan unggah Lembar Murid terlebih dahulu sebelum memulai proses.")
                    return@launch
                }

                _uiState.value = GradingUIState.Loading("Kirim lembar ke Gemini-3.5-flash AI (Mengunggah foto)...")

                try {
                    val rawResponse = GeminiApiClient.gradeExamSheets(
                        teacherBase64 = teacherBase64,
                        studentBase64 = s64
                    )

                    _uiState.value = GradingUIState.Loading("Berhasil menerima respon AI! Melakukan ekstraksi skema JSON...")
                    delay(800)

                    val cleanJson = sanitizeJsonText(rawResponse)
                    val state = parseGradeResult(cleanJson)

                    // Persist to database!
                    val df = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault())
                    val currentDate = df.format(Date())

                    val history = GradeHistory(
                        studentName = state.autoDetect.namaMurid,
                        subject = state.autoDetect.mataPelajaran,
                        dateString = currentDate,
                        finalScore = state.nilaiAkhir.angka,
                        scoreLetter = state.nilaiAkhir.huruf,
                        scorePredicate = state.nilaiAkhir.predikat,
                        textResultJson = cleanJson
                    )
                    repository.insert(history)

                    _uiState.value = GradingUIState.Success(state)
                } catch (e: Exception) {
                    _uiState.value = GradingUIState.Error(e.message ?: "Kesalahan API tidak diketahui.")
                }
            }
        }
    }

    private fun sanitizeJsonText(raw: String): String {
        var clean = raw.trim()
        if (clean.startsWith("```json")) {
            clean = clean.substring(7)
        } else if (clean.startsWith("```")) {
            clean = clean.substring(3)
        }
        if (clean.endsWith("```")) {
            clean = clean.substring(0, clean.length - 3)
        }
        return clean.trim()
    }

    fun selectHistoryItem(history: GradeHistory) {
        viewModelScope.launch {
            _uiState.value = GradingUIState.Loading("Memuat riwayat koreksi...")
            delay(500)
            try {
                val state = parseGradeResult(history.textResultJson)
                _uiState.value = GradingUIState.Success(state)
                _currentTab.value = "HOME"
            } catch (e: Exception) {
                _uiState.value = GradingUIState.Error("Gagal membuka riwayat: ${e.message}")
            }
        }
    }

    fun deleteHistory(id: Long) {
        viewModelScope.launch {
            repository.deleteById(id)
        }
    }

    fun clearAllHistory() {
        viewModelScope.launch {
            repository.clearAll()
        }
    }

    fun resetToIdle() {
        _uiState.value = GradingUIState.Idle
    }

    // --- JSON Schema Parser ---
    private fun parseGradeResult(jsonStr: String): GradeResultState {
        val root = JSONObject(jsonStr)

        // autoDetect
        val autoDetectObj = root.optJSONObject("autoDetect") ?: JSONObject()
        val kunciJawabanMap = mutableMapOf<String, String>()
        val keysObj = autoDetectObj.optJSONObject("kunciJawaban")
        if (keysObj != null) {
            val keys = keysObj.keys()
            while (keys.hasNext()) {
                val key = keys.next()
                kunciJawabanMap[key] = keysObj.optString(key)
            }
        }

        val autoDetect = AutoDetectInfo(
            namaMurid = autoDetectObj.optString("namaMurid", "TIDAK_TERBACA"),
            mataPelajaran = autoDetectObj.optString("mataPelajaran", "TIDAK_TERBACA"),
            kelas = autoDetectObj.optString("kelas", "-"),
            tanggal = autoDetectObj.optString("tanggal", "-"),
            jumlahPG = autoDetectObj.optInt("jumlahPG", 0),
            jumlahEsai = autoDetectObj.optInt("jumlahEsai", 0),
            jumlahUraian = autoDetectObj.optInt("jumlahUraian", 0),
            tipeSoal = autoDetectObj.optString("tipeSoal", "CAMPURAN"),
            jumlahPilihan = autoDetectObj.optInt("jumlahPilihan", 4),
            layoutKertas = autoDetectObj.optString("layoutKertas", "DUA_KOLOM"),
            kunciJawaban = kunciJawabanMap
        )

        // pilihanGanda
        val pgObj = root.optJSONObject("pilihanGanda") ?: JSONObject()
        val pgDetails = mutableListOf<DetailPG>()
        val pgDetailsArr = pgObj.optJSONArray("detailDenganCrop")
        if (pgDetailsArr != null) {
            for (i in 0 until pgDetailsArr.length()) {
                val d = pgDetailsArr.getJSONObject(i)
                val cropObj = d.optJSONObject("cropVisual") ?: JSONObject()

                val bAObj = cropObj.optJSONObject("bubbleA") ?: JSONObject()
                val bBObj = cropObj.optJSONObject("bubbleB") ?: JSONObject()
                val bCObj = cropObj.optJSONObject("bubbleC") ?: JSONObject()
                val bDObj = cropObj.optJSONObject("bubbleD") ?: JSONObject()

                val cropPG = CropVisualPG(
                    deskripsi = cropObj.optString("deskripsi", ""),
                    bubbleA = BubblePercent(
                        bAObj.opt("isi")?.toString() ?: "false",
                        bAObj.optInt("persentase", 0)
                    ),
                    bubbleB = BubblePercent(
                        bBObj.opt("isi")?.toString() ?: "false",
                        bBObj.optInt("persentase", 0)
                    ),
                    bubbleC = BubblePercent(
                        bCObj.opt("isi")?.toString() ?: "false",
                        bCObj.optInt("persentase", 0)
                    ),
                    bubbleD = BubblePercent(
                        bDObj.opt("isi")?.toString() ?: "false",
                        bDObj.optInt("persentase", 0)
                    ),
                    bubbleTerisi = cropObj.optString("bubbleTerisi", ""),
                    analisis = cropObj.optString("analisis", ""),
                    alatTulis = cropObj.optString("alatTulis", ""),
                    reviewManual = cropObj.optBoolean("reviewManual", false),
                    alasanReview = cropObj.optString("alasanReview", "")
                )

                pgDetails.add(
                    DetailPG(
                        nomor = d.optInt("nomor"),
                        kunci = d.optString("kunci"),
                        jawaban = d.optString("jawaban"),
                        status = d.optString("status"),
                        confidence = d.optInt("confidence"),
                        warna = d.optString("warna"),
                        icon = d.optString("icon"),
                        cropVisual = cropPG
                    )
                )
            }
        }

        val pilihanGanda = PilihanGandaSection(
            totalSoal = pgObj.optInt("totalSoal", 0),
            benar = pgObj.optInt("benar", 0),
            salah = pgObj.optInt("salah", 0),
            ragu = pgObj.optInt("ragu", 0),
            kosong = pgObj.optInt("kosong", 0),
            detailDenganCrop = pgDetails
        )

        // esai
        val esaiObj = root.optJSONObject("esai") ?: JSONObject()
        val esaiDetails = mutableListOf<DetailEssay>()
        val esaiArr = esaiObj.optJSONArray("detailDenganCrop")
        if (esaiArr != null) {
            for (i in 0 until esaiArr.length()) {
                val d = esaiArr.getJSONObject(i)
                val cropObj = d.optJSONObject("cropVisual") ?: JSONObject()
                val cropEsai = CropVisualEssay(
                    deskripsi = cropObj.optString("deskripsi", ""),
                    alatTulis = cropObj.optString("alatTulis", ""),
                    kualitasTulisan = cropObj.optString("kualitasTulisan", ""),
                    jumlahKata = cropObj.optInt("jumlahKata", 0),
                    analisis = cropObj.optString("analisis", ""),
                    reviewManual = cropObj.optBoolean("reviewManual", false),
                    alasanReview = cropObj.optString("alasanReview", "")
                )
                esaiDetails.add(
                    DetailEssay(
                        nomor = d.optInt("nomor"),
                        skorMaksimal = d.optInt("skorMaksimal"),
                        skorDidapat = d.optInt("skorDidapat"),
                        teksJawaban = d.optString("teksJawaban"),
                        confidence = d.optInt("confidence"),
                        warna = d.optString("warna"),
                        cropVisual = cropEsai,
                        catatan = d.optString("catatan", "")
                    )
                )
            }
        }
        val esai = EsaiSection(
            jumlahSoal = esaiObj.optInt("jumlahSoal", 0),
            totalSkorDidapat = esaiObj.optInt("totalSkorDidapat", 0),
            totalSkorMaksimal = esaiObj.optInt("totalSkorMaksimal", 0),
            detailDenganCrop = esaiDetails
        )

        // uraian
        val uraianObj = root.optJSONObject("uraian") ?: JSONObject()
        val uraianDetails = mutableListOf<DetailEssay>()
        val uraianArr = uraianObj.optJSONArray("detailDenganCrop")
        if (uraianArr != null) {
            for (i in 0 until uraianArr.length()) {
                val d = uraianArr.getJSONObject(i)
                val cropObj = d.optJSONObject("cropVisual") ?: JSONObject()
                val cropUraian = CropVisualEssay(
                    deskripsi = cropObj.optString("deskripsi", ""),
                    alatTulis = cropObj.optString("alatTulis", ""),
                    kualitasTulisan = cropObj.optString("kualitasTulisan", ""),
                    jumlahKata = cropObj.optInt("jumlahKata", 0),
                    analisis = cropObj.optString("analisis", "")
                )
                uraianDetails.add(
                    DetailEssay(
                        nomor = d.optInt("nomor"),
                        skorMaksimal = d.optInt("skorMaksimal"),
                        skorDidapat = d.optInt("skorDidapat"),
                        teksJawaban = d.optString("teksJawaban"),
                        confidence = d.optInt("confidence"),
                        warna = d.optString("warna"),
                        cropVisual = cropUraian,
                        catatan = d.optString("catatan", "")
                    )
                )
            }
        }
        val uraian = UraianSection(
            jumlahSoal = uraianObj.optInt("jumlahSoal", 0),
            totalSkorDidapat = uraianObj.optInt("totalSkorDidapat", 0),
            totalSkorMaksimal = uraianObj.optInt("totalSkorMaksimal", 0),
            detailDenganCrop = uraianDetails
        )

        // nilaiAkhir
        val naObj = root.optJSONObject("nilaiAkhir") ?: JSONObject()
        val nilaiAkhir = NilaiAkhir(
            angka = naObj.optDouble("angka", 0.0),
            huruf = naObj.optString("huruf", "-"),
            predikat = naObj.optString("predikat", "-"),
            warna = naObj.optString("warna", "ABU"),
            icon = naObj.optString("icon", "")
        )

        // visualSummary
        val vsObj = root.optJSONObject("visualSummary") ?: JSONObject()
        val vsIssues = mutableListOf<String>()
        val vsIssuesArr = vsObj.optJSONArray("daftarMasalah")
        if (vsIssuesArr != null) {
            for (i in 0 until vsIssuesArr.length()) {
                vsIssues.add(vsIssuesArr.getString(i))
            }
        }
        val visualSummary = VisualSummary(
            totalCrop = vsObj.optInt("totalCrop", 0),
            cropPG = vsObj.optInt("cropPG", 0),
            cropEsai = vsObj.optInt("cropEsai", 0),
            cropUraian = vsObj.optInt("cropUraian", 0),
            cropBermasalah = vsObj.optInt("cropBermasalah", 0),
            daftarMasalah = vsIssues
        )

        // analisis
        val anObj = root.optJSONObject("analisis") ?: JSONObject()
        val distVal = mutableMapOf<String, Int>()
        val distObj = anObj.optJSONObject("distribusiNilai")
        if (distObj != null) {
            val keys = distObj.keys()
            while (keys.hasNext()) {
                val key = keys.next()
                distVal[key] = distObj.optInt(key, 0)
            }
        }
        val hardQ = mutableListOf<String>()
        val hardArr = anObj.optJSONArray("soalTersulit")
        if (hardArr != null) {
            for (i in 0 until hardArr.length()) {
                hardQ.add(hardArr.getString(i))
            }
        }
        val easyQ = mutableListOf<String>()
        val easyArr = anObj.optJSONArray("soalTermudah")
        if (easyArr != null) {
            for (i in 0 until easyArr.length()) {
                easyQ.add(easyArr.getString(i))
            }
        }
        val recsList = mutableListOf<String>()
        val recsArr = anObj.optJSONArray("rekomendasi")
        if (recsArr != null) {
            for (i in 0 until recsArr.length()) {
                recsList.add(recsArr.getString(i))
            }
        }
        val analisis = AnalisisInfo(
            distribusiNilai = distVal,
            soalTersulit = hardQ,
            soalTermudah = easyQ,
            rekomendasi = recsList
        )

        // reviewManual
        val rmList = mutableListOf<ReviewManualItem>()
        val rmArr = root.optJSONArray("reviewManual")
        if (rmArr != null) {
            for (i in 0 until rmArr.length()) {
                val d = rmArr.getJSONObject(i)
                rmList.add(
                    ReviewManualItem(
                        nomor = d.optInt("nomor"),
                        tipe = d.optString("tipe"),
                        masalah = d.optString("masalah"),
                        warna = d.optString("warna"),
                        tindakan = d.optString("tindakan")
                    )
                )
            }
        }

        // metadata
        val meta = root.optJSONObject("metadata") ?: JSONObject()
        val metadata = AppMetadata(
            processor = meta.optString("processor", ""),
            waktuProses = meta.optString("waktuProses", ""),
            sampleCheck = true,
            jumlahCropDianalisis = meta.optInt("jumlahCropDianalisis", 0),
            confidenceRataRata = meta.optDouble("confidenceRataRata", 0.0)
        )

        return GradeResultState(
            rawJson = jsonStr,
            autoDetect = autoDetect,
            pilihanGanda = pilihanGanda,
            esai = esai,
            uraian = uraian,
            nilaiAkhir = nilaiAkhir,
            visualSummary = visualSummary,
            analisis = analisis,
            reviewManualList = rmList,
            metadata = metadata
        )
    }

    private fun AppMetadata(
        processor: String,
        waktuProses: String,
        sampleCheck: Boolean,
        jumlahCropDianalisis: Int,
        confidenceRataRata: Double
    ) : AppMetadata = AppMetadata(processor, waktuProses, jumlahCropDianalisis, confidenceRataRata)
}

// ViewModel Factory
class GradeViewModelFactory(private val repository: GradeHistoryRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(GradeViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return GradeViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
