package com.example.data

import android.util.Log
import com.example.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.TimeUnit

object GeminiApiClient {

    private const val TAG = "GeminiApiClient"
    private const val BASE_URL = "https://generativelanguage.googleapis.com/v1beta/models/gemini-3.5-flash:generateContent"

    private val client = OkHttpClient.Builder()
        .connectTimeout(60, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(60, TimeUnit.SECONDS)
        .build()

    /**
     * Call Gemini 3.5 Flash with both the Teacher key sheet and Student sheet.
     * Returns the raw output string (JSON format expected).
     */
    suspend fun gradeExamSheets(
        teacherBase64: String?,
        studentBase64: String,
        promptOverride: String? = null
    ): String = withContext(Dispatchers.IO) {
        val apiKey = BuildConfig.GEMINI_API_KEY
        if (apiKey.isEmpty() || apiKey == "MY_GEMINI_API_KEY") {
            throw IllegalStateException("API Key is missing or placeholder! Please enter your real Google Gemini API Key in the AI Studio Secrets panel.")
        }

        val prompt = promptOverride ?: """
            Kamu adalah "ATOX_CEK_SOAL" - Aplikasi koreksi lembar ujian OTOMATIS dengan tema Navy Elegan + Gold.
            
            Lakukan AUTO DETECT dan ANALISIS LENGKAP dari gambar lembar ujian murid (Gambar 1) dibanding kunci jawaban guru (Gambar 2 - opsional jika diupload, jika tidak gunakan pengetahuanmu).
            
            AUTO DETECT:
            1. NAMA MURID: Cari di paling atas lembar jawaban.
            2. MATA PELAJARAN: Cari di header atau baris Mata Pelajaran.
            3. JUMLAH SOAL PG: Hitung baris bubble terisi atau kolom jawaban (umumnya 1 sampai 20 atau 25).
            4. JUMLAH ESAI (ISIAN SINGKAT): Hitung jumlah isian singkat (nomor 26 s.d 35).
            5. JUMLAH URAIAN: Hitung di bagian C. Uraian (nomor 1 s.d 5).
            6. TIPE SOAL: Tentukan tipe soal (CAMPURAN).
            7. KUNCI JAWABAN: Bila ada gambar Lembar Guru, gunakan kunci jawabannya. Jika gambar Lembar Guru tidak diunggah, gunakan kunci ini sebagai referensi:
               Pilihan Ganda 1 s.d 20: 1:A, 2:B, 3:C, 4:D, 5:A, 6:C, 7:C, 8:B, 9:C, 10:D, 11:D, 12:C, 13:B, 14:A, 15:B, 16:A, 17:A, 18:C, 19:D, 20:A
               Isian Singkat 26 s.d 35: 26:"Pura dan Gereja", 27:"perbedaan", 28:"Kelenteng", 29:"gomohing", 30:"Prabowo Subianto", 31:"ke-2", 32:"Istana Bogor / Tampaksiring", 33:"5 tahun", 34:"Ngaben, Rambu Solo, Sekaten", 35:"bijak/tidak buang sampah/reboisasi"
               Uraian 1 s.d 5: 1:"Batak/Minang/Melayu/Aceh/Nias", 2:"Gobak Sodor/Bentengan/Engklek/Petak Umpet/Egrang", 3:"Dayak/Banjar/Kutai/Tidung/Paser", 4:"Piket/Membersihkan halaman/Kerja bakti", 5:"Soekarno, Soeharto, Habibie, Gus Dur, Megawati, SBY, Jokowi, Prabowo"

            PROSES KOREKSI:
            - Bubble terisi = ada coretan silang (X) atau arsiran. Baca jawaban murid no 1 s.d 20.
            - Koreksi tulisan isian singkat no 26 s.d 35 dan uraian 1 s.d 5. Hitung skor tiap nomor (Esai: maks 10 per nomor. Uraian: maks 10 per nomor).
            - Hitung persentase isian visual bubble untuk crop PG.
            
            Keluaran HARUS berupa objek JSON lengkap yang berisi seluruh data analisismu sesuai format ini:
            {
              "app": { "name": "ATOX_CEK_SOAL", "version": "1.0.0", "theme": "NAVY_ELEGAN_GOLD" },
              "tab": "HOME",
              "autoDetect": {
                "namaMurid": "Nama terbaca",
                "mataPelajaran": "Mapel terbaca",
                "kelas": "Kelas",
                "tanggal": "Tanggal atau Juni 2026",
                "jumlahPG": 20,
                "jumlahEsai": 10,
                "jumlahUraian": 5,
                "tipeSoal": "CAMPURAN",
                "jumlahPilihan": 4,
                "layoutKertas": "DUA_KOLOM",
                "kunciJawaban": { ... }
              },
              "pilihanGanda": {
                "totalSoal": 20,
                "benar": 0, "salah": 0, "ragu": 0, "kosong": 0,
                "detailDenganCrop": [
                  {
                    "nomor": 1,
                    "kunci": "A",
                    "jawaban": "A",
                    "status": "BENAR",
                    "confidence": 95,
                    "warna": "HIJAU",
                    "icon": "✅",
                    "cropVisual": {
                      "deskripsi": "Crop 4 bubble horizontal No 1",
                      "bubbleA": {"isi": true, "persentase": 95},
                      "bubbleB": {"isi": false, "persentase": 2},
                      "bubbleC": {"isi": false, "persentase": 1},
                      "bubbleD": {"isi": false, "persentase": 2},
                      "bubbleTerisi": "A",
                      "analisis": "Keterangan visual bubble",
                      "alatTulis": "PENSIL_2B",
                      "reviewManual": false
                    }
                  }
                ],
                "ringkasan": { "totalSoal": 20, "benar": 0, "salah": 0, "ragu": 0, "kosong": 0, "persentaseBenar": 0.0 }
              },
              "esai": {
                "jumlahSoal": 10,
                "totalSkorDidapat": 0,
                "totalSkorMaksimal": 100,
                "detailDenganCrop": [
                  {
                    "nomor": 26,
                    "skorMaksimal": 10,
                    "skorDidapat": 8,
                    "teksJawaban": "jawaban terbaca",
                    "confidence": 90,
                    "warna": "HIJAU",
                    "cropVisual": {
                      "deskripsi": "Crop area jawaban",
                      "alatTulis": "PULPEN_HITAM",
                      "kualitasTulisan": "JELAS",
                      "jumlahKata": 3,
                      "analisis": "Analisis tulisan tangan",
                      "reviewManual": false
                    },
                    "catatan": "Komentar evaluasi"
                  }
                ]
              },
              "uraian": {
                "jumlahSoal": 5,
                "totalSkorDidapat": 0,
                "totalSkorMaksimal": 50,
                "detailDenganCrop": [
                  {
                    "nomor": 1,
                    "skorMaksimal": 10,
                    "skorDidapat": 8,
                    "teksJawaban": "jawaban terbaca",
                    "confidence": 85,
                    "warna": "HIJAU",
                    "cropVisual": { ... },
                    "catatan": "Sangat baik"
                  }
                ]
              },
              "nilaiAkhir": {
                "angka": 87.5, "huruf": "A-", "predikat": "Sangat Baik", "warna": "HIJAU", "icon": "🌟"
              },
              "visualSummary": {
                "totalCrop": 35, "cropPG": 20, "cropEsai": 10, "cropUraian": 5, "cropBermasalah": 0, "daftarMasalah": []
              },
              "analisis": {
                "tab": "ANALISIS",
                "distribusiNilai": { "A": 0, "B": 0, "C": 0, "D": 0, "E": 0 },
                "soalTersulit": [], "soalTermudah": [], "rekomendasi": []
              },
              "reviewManual": [],
              "metadata": {
                "processor": "ATOX_CEK_SOAL v1.0",
                "waktuProses": "1.5 detik",
                "jumlahCropDianalisis": 35,
                "confidenceRataRata": 92.5
              }
            }
            
            PENTING: Jawab HANYA dengan JSON valid, jangan ada prolog or markdown ```json ... ```. Pastikan semua field terisi sempurna.
        """.trimIndent()

        try {
            val partsArray = JSONArray()

            // 1. Prompt text part
            partsArray.put(JSONObject().put("text", prompt))

            // 2. Student image part
            val studentPart = JSONObject().put("inlineData", JSONObject().apply {
                put("mimeType", "image/jpeg")
                put("data", studentBase64)
            })
            partsArray.put(studentPart)

            // 3. Teacher image part if available
            if (!teacherBase64.isNullOrEmpty()) {
                val teacherPart = JSONObject().put("inlineData", JSONObject().apply {
                    put("mimeType", "image/jpeg")
                    put("data", teacherBase64)
                })
                partsArray.put(teacherPart)
            }

            val contentObj = JSONObject().put("parts", partsArray)
            val contentsList = JSONArray().put(contentObj)

            val rootJsonObj = JSONObject().apply {
                put("contents", contentsList)
                put("generationConfig", JSONObject().apply {
                    put("responseMimeType", "application/json")
                })
            }

            val requestBody = rootJsonObj.toString().toRequestBody("application/json; charset=utf-8".toMediaType())
            val request = Request.Builder()
                .url("$BASE_URL?key=$apiKey")
                .post(requestBody)
                .build()

            val response = client.newCall(request).execute()
            if (!response.isSuccessful) {
                val errorBody = response.body?.string() ?: ""
                Log.e(TAG, "API call failed code ${response.code}: $errorBody")
                throw IllegalStateException("API call failed: Error Code ${response.code}. $errorBody")
            }

            val responseString = response.body?.string() ?: ""
            Log.d(TAG, "API success: $responseString")

            // Parse candidates
            val resObj = JSONObject(responseString)
            val candidates = resObj.optJSONArray("candidates")
            val firstCandidate = candidates?.optJSONObject(0)
            val resContent = firstCandidate?.optJSONObject("content")
            val parts = resContent?.optJSONArray("parts")
            val firstPart = parts?.optJSONObject(0)
            val textText = firstPart?.optString("text")

            if (textText.isNullOrEmpty()) {
                throw IllegalStateException("Model returned empty text or invalid candidates representation.")
            }

            textText
        } catch (e: Exception) {
            Log.e(TAG, "Error matching exam sheets: ${e.message}", e)
            throw e
        }
    }
}
