package com.example.data

object GradeMockData {

    val ZEIN_JSON = """
{
  "app": {
    "name": "ATOX_CEK_SOAL",
    "version": "1.0.0",
    "theme": "NAVY_ELEGAN_GOLD",
    "colors": {
      "primary": "#1A237E",
      "secondary": "#C6A700",
      "success": "#2E7D32",
      "warning": "#F57C00",
      "error": "#C62828"
    }
  },
  "tab": "HOME",
  "splitPanel": {
    "kiri": {
      "label": "LEMBAR GURU",
      "warna": "#1A237E",
      "icon": "👨‍🏫"
    },
    "kanan": {
      "label": "LEMBAR MURID",
      "warna": "#C6A700",
      "icon": "👨‍🎓"
    }
  },
  "autoDetect": {
    "namaMurid": "Zein Nouri Adhiya",
    "mataPelajaran": "Pendidikan Pancasila (PPKn) Kelas 4",
    "kelas": "4",
    "tanggal": "11 Juni 2026",
    "jumlahPG": 20,
    "jumlahEsai": 10,
    "jumlahUraian": 5,
    "tipeSoal": "CAMPURAN",
    "jumlahPilihan": 4,
    "layoutKertas": "DUA_KOLOM",
    "kunciJawaban": {
      "1": "A", "2": "B", "3": "C", "4": "D", "5": "A", "6": "C", "7": "C", "8": "B", "9": "C", "10": "D",
      "11": "D", "12": "C", "13": "B", "14": "A", "15": "B", "16": "A", "17": "A", "18": "C", "19": "D", "20": "A"
    }
  },
  "pilihanGanda": {
    "totalSoal": 20,
    "benar": 10,
    "salah": 9,
    "ragu": 1,
    "kosong": 0,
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
          "bubbleD": {"isi": false, "persentase": 1},
          "bubbleTerisi": "A",
          "analisis": "Bubble A terisi sangat tebal dengan pensil 2B.",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      },
      {
        "nomor": 2,
        "kunci": "B",
        "jawaban": "B",
        "status": "BENAR",
        "confidence": 92,
        "warna": "HIJAU",
        "icon": "✅",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 2",
          "bubbleA": {"isi": false, "persentase": 3},
          "bubbleB": {"isi": true, "persentase": 91},
          "bubbleC": {"isi": false, "persentase": 2},
          "bubbleD": {"isi": false, "persentase": 4},
          "bubbleTerisi": "B",
          "analisis": "Bubble B terisi penuh.",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      },
      {
        "nomor": 3,
        "kunci": "C",
        "jawaban": "C",
        "status": "BENAR",
        "confidence": 94,
        "warna": "HIJAU",
        "icon": "✅",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 3",
          "bubbleA": {"isi": false, "persentase": 1},
          "bubbleB": {"isi": false, "persentase": 2},
          "bubbleC": {"isi": true, "persentase": 93},
          "bubbleD": {"isi": false, "persentase": 3},
          "bubbleTerisi": "C",
          "analisis": "Bubble C tersilang tebal.",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      },
      {
        "nomor": 4,
        "kunci": "D",
        "jawaban": "A",
        "status": "SALAH",
        "confidence": 90,
        "warna": "MERAH",
        "icon": "❌",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 4",
          "bubbleA": {"isi": true, "persentase": 88},
          "bubbleB": {"isi": false, "persentase": 4},
          "bubbleC": {"isi": false, "persentase": 3},
          "bubbleD": {"isi": false, "persentase": 5},
          "bubbleTerisi": "A",
          "analisis": "Siswa salah menjawab, mengisi A sedangkan kunci adalah D (Kerja sama saat ujian salah).",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      },
      {
        "nomor": 5,
        "kunci": "A",
        "jawaban": "B",
        "status": "SALAH",
        "confidence": 89,
        "warna": "MERAH",
        "icon": "❌",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 5",
          "bubbleA": {"isi": false, "persentase": 3},
          "bubbleB": {"isi": true, "persentase": 84},
          "bubbleC": {"isi": false, "persentase": 4},
          "bubbleD": {"isi": false, "persentase": 2},
          "bubbleTerisi": "B",
          "analisis": "Siswa mengisi B (salah). Kunci jawaban adalah A (Engklek).",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      },
      {
        "nomor": 6,
        "kunci": "C",
        "jawaban": "B",
        "status": "SALAH",
        "confidence": 93,
        "warna": "MERAH",
        "icon": "❌",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 6",
          "bubbleA": {"isi": false, "persentase": 1},
          "bubbleB": {"isi": true, "persentase": 93},
          "bubbleC": {"isi": false, "persentase": 3},
          "bubbleD": {"isi": false, "persentase": 2},
          "bubbleTerisi": "B",
          "analisis": "Siswa menyilang B. Kunci jawaban adalah C (Bahasa Indonesia).",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      },
      {
        "nomor": 7,
        "kunci": "C",
        "jawaban": "C",
        "status": "BENAR",
        "confidence": 90,
        "warna": "HIJAU",
        "icon": "✅",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 7",
          "bubbleA": {"isi": false, "persentase": 2},
          "bubbleB": {"isi": false, "persentase": 3},
          "bubbleC": {"isi": true, "persentase": 87},
          "bubbleD": {"isi": false, "persentase": 5},
          "bubbleTerisi": "C",
          "analisis": "Bubble C tersilang tebal.",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      },
      {
        "nomor": 8,
        "kunci": "B",
        "jawaban": "A",
        "status": "SALAH",
        "confidence": 91,
        "warna": "MERAH",
        "icon": "❌",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 8",
          "bubbleA": {"isi": true, "persentase": 91},
          "bubbleB": {"isi": false, "persentase": 2},
          "bubbleC": {"isi": false, "persentase": 4},
          "bubbleD": {"isi": false, "persentase": 1},
          "bubbleTerisi": "A",
          "analisis": "Siswa menyilang A. Kunci jawaban adalah B (Piket kelas).",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      },
      {
        "nomor": 9,
        "kunci": "C",
        "jawaban": "A",
        "status": "SALAH",
        "confidence": 94,
        "warna": "MERAH",
        "icon": "❌",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 9",
          "bubbleA": {"isi": true, "persentase": 94},
          "bubbleB": {"isi": false, "persentase": 1},
          "bubbleC": {"isi": false, "persentase": 2},
          "bubbleD": {"isi": false, "persentase": 2},
          "bubbleTerisi": "A",
          "analisis": "Siswa menyilang A. Kunci jawaban adalah C (Dikembangkan).",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      },
      {
        "nomor": 10,
        "kunci": "D",
        "jawaban": "B",
        "status": "SALAH",
        "confidence": 93,
        "warna": "MERAH",
        "icon": "❌",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 10",
          "bubbleA": {"isi": false, "persentase": 2},
          "bubbleB": {"isi": true, "persentase": 92},
          "bubbleC": {"isi": false, "persentase": 4},
          "bubbleD": {"isi": false, "persentase": 2},
          "bubbleTerisi": "B",
          "analisis": "Siswa menyilang B. Kunci jawaban adalah D (Seluruh warga sekolah).",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      },
      {
        "nomor": 11,
        "kunci": "D",
        "jawaban": "D",
        "status": "BENAR",
        "confidence": 95,
        "warna": "HIJAU",
        "icon": "✅",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 11",
          "bubbleA": {"isi": false, "persentase": 1},
          "bubbleB": {"isi": false, "persentase": 2},
          "bubbleC": {"isi": false, "persentase": 1},
          "bubbleD": {"isi": true, "persentase": 95},
          "bubbleTerisi": "D",
          "analisis": "Bubble D tersilang tebal.",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      },
      {
        "nomor": 12,
        "kunci": "C",
        "jawaban": "B",
        "status": "SALAH",
        "confidence": 91,
        "warna": "MERAH",
        "icon": "❌",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 12",
          "bubbleA": {"isi": false, "persentase": 3},
          "bubbleB": {"isi": true, "persentase": 88},
          "bubbleC": {"isi": false, "persentase": 5},
          "bubbleD": {"isi": false, "persentase": 2},
          "bubbleTerisi": "B",
          "analisis": "Siswa menyilang B. Kunci jawaban C (Menjunjung).",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      },
      {
        "nomor": 13,
        "kunci": "B",
        "jawaban": "C",
        "status": "SALAH",
        "confidence": 92,
        "warna": "MERAH",
        "icon": "❌",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 13",
          "bubbleA": {"isi": false, "persentase": 1},
          "bubbleB": {"isi": false, "persentase": 3},
          "bubbleC": {"isi": true, "persentase": 91},
          "bubbleD": {"isi": false, "persentase": 2},
          "bubbleTerisi": "C",
          "analisis": "Siswa menyilang C. Kunci jawaban B (angka 6).",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      },
      {
        "nomor": 14,
        "kunci": "A",
        "jawaban": "B",
        "status": "SALAH",
        "confidence": 90,
        "warna": "MERAH",
        "icon": "❌",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 14",
          "bubbleA": {"isi": false, "persentase": 4},
          "bubbleB": {"isi": true, "persentase": 87},
          "bubbleC": {"isi": false, "persentase": 3},
          "bubbleD": {"isi": false, "persentase": 3},
          "bubbleTerisi": "B",
          "analisis": "Siswa menyilang B. Kunci jawaban A (BPUPKI).",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      },
      {
        "nomor": 15,
        "kunci": "B",
        "jawaban": "B",
        "status": "RAGU",
        "confidence": 61,
        "warna": "MERAH",
        "icon": "⚠️",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 15",
          "bubbleA": {"isi": false, "persentase": 5},
          "bubbleB": {"isi": "SAMAR", "persentase": 61},
          "bubbleC": {"isi": false, "persentase": 8},
          "bubbleD": {"isi": false, "persentase": 6},
          "bubbleTerisi": "B (Samar)",
          "analisis": "⚠️ Tanda silang sangat samar di B. Perlu verifikasi manual gurunya.",
          "alatTulis": "PENSIL_HB",
          "reviewManual": true,
          "alasanReview": "Keterangan pensil tipis / samar. Diidentifikasi sebagai B namun konfiden rendah."
        }
      },
      {
        "nomor": 16,
        "kunci": "A",
        "jawaban": "B",
        "status": "SALAH",
        "confidence": 92,
        "warna": "MERAH",
        "icon": "❌",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 16",
          "bubbleA": {"isi": false, "persentase": 2},
          "bubbleB": {"isi": true, "persentase": 91},
          "bubbleC": {"isi": false, "persentase": 3},
          "bubbleD": {"isi": false, "persentase": 2},
          "bubbleTerisi": "B",
          "analisis": "Siswa menyilang B. Kunci jawaban A (Alang Tulung).",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      },
      {
        "nomor": 17,
        "kunci": "A",
        "jawaban": "A",
        "status": "BENAR",
        "confidence": 95,
        "warna": "HIJAU",
        "icon": "✅",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 17",
          "bubbleA": {"isi": true, "persentase": 94},
          "bubbleB": {"isi": false, "persentase": 1},
          "bubbleC": {"isi": false, "persentase": 2},
          "bubbleD": {"isi": false, "persentase": 1},
          "bubbleTerisi": "A",
          "analisis": "Bubble A tersilang mantap.",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      },
      {
        "nomor": 18,
        "kunci": "C",
        "jawaban": "C",
        "status": "BENAR",
        "confidence": 94,
        "warna": "HIJAU",
        "icon": "✅",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 18",
          "bubbleA": {"isi": false, "persentase": 1},
          "bubbleB": {"isi": false, "persentase": 2},
          "bubbleC": {"isi": true, "persentase": 93},
          "bubbleD": {"isi": false, "persentase": 1},
          "bubbleTerisi": "C",
          "analisis": "Bubble C tersilang tebal.",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      },
      {
        "nomor": 19,
        "kunci": "D",
        "jawaban": "B",
        "status": "SALAH",
        "confidence": 91,
        "warna": "MERAH",
        "icon": "❌",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 19",
          "bubbleA": {"isi": false, "persentase": 3},
          "bubbleB": {"isi": true, "persentase": 89},
          "bubbleC": {"isi": false, "persentase": 4},
          "bubbleD": {"isi": false, "persentase": 2},
          "bubbleTerisi": "B",
          "analisis": "Siswa menyilang B. Kunci jawaban D (Ammosi).",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      },
      {
        "nomor": 20,
        "kunci": "A",
        "jawaban": "A",
        "status": "BENAR",
        "confidence": 95,
        "warna": "HIJAU",
        "icon": "✅",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 20",
          "bubbleA": {"isi": true, "persentase": 94},
          "bubbleB": {"isi": false, "persentase": 2},
          "bubbleC": {"isi": false, "persentase": 1},
          "bubbleD": {"isi": false, "persentase": 1},
          "bubbleTerisi": "A",
          "analisis": "Bubble A tersilang dengan baik.",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      }
    ],
    "ringkasan": {
      "totalSoal": 20,
      "benar": 10,
      "salah": 9,
      "ragu": 1,
      "kosong": 0,
      "persentaseBenar": 50.0
    }
  },
  "esai": {
    "jumlahSoal": 10,
    "totalSkorDidapat": 25,
    "totalSkorMaksimal": 100,
    "detailDenganCrop": [
      {
        "nomor": 26,
        "skorMaksimal": 10,
        "skorDidapat": 0,
        "teksJawaban": "generasi di india",
        "confidence": 89,
        "warna": "MERAH",
        "cropVisual": {
          "deskripsi": "Crop area Esai No 26",
          "alatTulis": "PULPEN_HITAM",
          "kualitasTulisan": "CUKUP_JELAS",
          "jumlahKata": 3,
          "analisis": "Jawaban salah. Kunci jawaban: Pura (Hindu) dan Gereja (Katolik/Kristen).",
          "reviewManual": false
        },
        "catatan": "Salah total. Tidak sesuai konteks tempat ibadah."
      },
      {
        "nomor": 27,
        "skorMaksimal": 10,
        "skorDidapat": 0,
        "teksJawaban": "di kota dumai",
        "confidence": 91,
        "warna": "MERAH",
        "cropVisual": {
          "deskripsi": "Crop area Esai No 27",
          "alatTulis": "PULPEN_HITAM",
          "kualitasTulisan": "JELAS",
          "jumlahKata": 3,
          "analisis": "Jawaban salah. Kunci jawaban: perbedaan.",
          "reviewManual": false
        },
        "catatan": "Jawaban tidak nyambung dengan definisi keberagaman sosial."
      },
      {
        "nomor": 28,
        "skorMaksimal": 10,
        "skorDidapat": 0,
        "teksJawaban": "pantai kerici sumatra",
        "confidence": 90,
        "warna": "MERAH",
        "cropVisual": {
          "deskripsi": "Crop area Esai No 28",
          "alatTulis": "PULPEN_HITAM",
          "kualitasTulisan": "JELAS",
          "jumlahKata": 3,
          "analisis": "Jawaban salah. Kunci jawaban: Kelenteng.",
          "reviewManual": false
        },
        "catatan": "Salah total."
      },
      {
        "nomor": 29,
        "skorMaksimal": 10,
        "skorDidapat": 0,
        "teksJawaban": "di cina",
        "confidence": 93,
        "warna": "MERAH",
        "cropVisual": {
          "deskripsi": "Crop area Esai No 29",
          "alatTulis": "PULPEN_HITAM",
          "kualitasTulisan": "JELAS",
          "jumlahKata": 2,
          "analisis": "Jawaban salah. Kunci jawaban: gomohing.",
          "reviewManual": false
        },
        "catatan": "Salah."
      },
      {
        "nomor": 30,
        "skorMaksimal": 10,
        "skorDidapat": 10,
        "teksJawaban": "prabowo",
        "confidence": 95,
        "warna": "HIJAU",
        "cropVisual": {
          "deskripsi": "Crop area Esai No 30",
          "alatTulis": "PULPEN_HITAM",
          "kualitasTulisan": "JELAS",
          "jumlahKata": 1,
          "analisis": "Jawaban benar. Sukses mengidentifikasi presiden saat ini.",
          "reviewManual": false
        },
        "catatan": "Tepat sekali."
      },
      {
        "nomor": 31,
        "skorMaksimal": 10,
        "skorDidapat": 0,
        "teksJawaban": "3",
        "confidence": 96,
        "warna": "MERAH",
        "cropVisual": {
          "deskripsi": "Crop area Esai No 31",
          "alatTulis": "PULPEN_HITAM",
          "kualitasTulisan": "JELAS",
          "jumlahKata": 1,
          "analisis": "Jawaban salah. Soeharto adalah presiden ke-2, siswa menulis 3.",
          "reviewManual": false
        },
        "catatan": "Kurang tepat."
      },
      {
        "nomor": 32,
        "skorMaksimal": 10,
        "skorDidapat": 0,
        "teksJawaban": "istana siak candi",
        "confidence": 92,
        "warna": "MERAH",
        "cropVisual": {
          "deskripsi": "Crop area Esai No 32",
          "alatTulis": "PULPEN_HITAM",
          "kualitasTulisan": "JELAS",
          "jumlahKata": 3,
          "analisis": "Jawaban salah. Kunci jawaban: Istana Bogor / Istana Tampaksiring.",
          "reviewManual": false
        },
        "catatan": "Salah."
      },
      {
        "nomor": 33,
        "skorMaksimal": 10,
        "skorDidapat": 10,
        "teksJawaban": "5 tahun",
        "confidence": 96,
        "warna": "HIJAU",
        "cropVisual": {
          "deskripsi": "Crop area Esai No 33",
          "alatTulis": "PULPEN_HITAM",
          "kualitasTulisan": "JELAS",
          "jumlahKata": 2,
          "analisis": "Jawaban benar. Masa jabatan presiden memang 5 tahun.",
          "reviewManual": false
        },
        "catatan": "Benar."
      },
      {
        "nomor": 34,
        "skorMaksimal": 10,
        "skorDidapat": 0,
        "teksJawaban": "Riau batam minang melayu",
        "confidence": 88,
        "warna": "MERAH",
        "cropVisual": {
          "deskripsi": "Crop area Esai No 34",
          "alatTulis": "PULPEN_HITAM",
          "kualitasTulisan": "CUKUP",
          "jumlahKata": 4,
          "analisis": "Jawaban salah. Kunci jawaban adalah Ngaben, Rambu Solo, Sekaten.",
          "reviewManual": false
        },
        "catatan": "Salah."
      },
      {
        "nomor": 35,
        "skorMaksimal": 10,
        "skorDidapat": 5,
        "teksJawaban": "menjaganya",
        "confidence": 85,
        "warna": "ORANYE",
        "cropVisual": {
          "deskripsi": "Crop area Esai No 35",
          "alatTulis": "PULPEN_HITAM",
          "kualitasTulisan": "CUKUP",
          "jumlahKata": 1,
          "analisis": "Jawaban kurang lengkap. Guru meminta cara lengkap seperti reboisasi, menghemat air/energi.",
          "reviewManual": true,
          "alasanReview": "Jawaban terlalu singkat, butuh kebijakan guru mengenai pemberian nilai setengah."
        },
        "catatan": "Sangat singkat namun ada iktikad benar. Diberikan skor 5."
      }
    ]
  },
  "uraian": {
    "jumlahSoal": 5,
    "totalSkorDidapat": 27,
    "totalSkorMaksimal": 50,
    "detailDenganCrop": [
      {
        "nomor": 1,
        "skorMaksimal": 10,
        "skorDidapat": 8,
        "teksJawaban": "batak Riau minang",
        "confidence": 91,
        "warna": "HIJAU",
        "cropVisual": {
          "deskripsi": "Crop Uraian C No 1",
          "alatTulis": "PULPEN_HITAM",
          "kualitasTulisan": "JELAS",
          "jumlahKata": 3,
          "analisis": "Mengebutkan Batak dan Minang (benar). Riau adalah provinsi, bukan suku, namun ditoleransi.",
          "reviewManual": false
        },
        "catatan": "Cukup baik, sebut 2 suku sumatera dengan benar."
      },
      {
        "nomor": 2,
        "skorMaksimal": 10,
        "skorDidapat": 9,
        "teksJawaban": "engklek gobak sodor uncek",
        "confidence": 92,
        "warna": "HIJAU",
        "cropVisual": {
          "deskripsi": "Crop Uraian C No 2",
          "alatTulis": "PULPEN_HITAM",
          "kualitasTulisan": "JELAS",
          "jumlahKata": 4,
          "analisis": "Engklek dan Gobak Sodor adalah permainan bersama yang benar.",
          "reviewManual": false
        },
        "catatan": "Sangat baik."
      },
      {
        "nomor": 3,
        "skorMaksimal": 10,
        "skorDidapat": 0,
        "teksJawaban": "suku batak",
        "confidence": 94,
        "warna": "MERAH",
        "cropVisual": {
          "deskripsi": "Crop Uraian C No 3",
          "alatTulis": "PULPEN_HITAM",
          "kualitasTulisan": "JELAS",
          "jumlahKata": 2,
          "analisis": "Salah. Suku Batak ada di Sumatera, ditanyakan suku di Kalimantan (Dayak, Banjar, dll).",
          "reviewManual": false
        },
        "catatan": "Salah lokasi geografis."
      },
      {
        "nomor": 4,
        "skorMaksimal": 10,
        "skorDidapat": 0,
        "teksJawaban": "bermain",
        "confidence": 95,
        "warna": "MERAH",
        "cropVisual": {
          "deskripsi": "Crop Uraian C No 4",
          "alatTulis": "PULPEN_HITAM",
          "kualitasTulisan": "JELAS",
          "jumlahKata": 1,
          "analisis": "Salah. Bermain bukan bentuk gotong royong sekolah (seharusnya piket, kerja bakti, dll).",
          "reviewManual": false
        },
        "catatan": "Salah konsep."
      },
      {
        "nomor": 5,
        "skorMaksimal": 10,
        "skorDidapat": 10,
        "teksJawaban": "Soekarno Hatta Soeharto Habibie SBY Jokowi Prabowo",
        "confidence": 90,
        "warna": "HIJAU",
        "cropVisual": {
          "deskripsi": "Crop Uraian C No 5",
          "alatTulis": "PULPEN_HITAM",
          "kualitasTulisan": "CUKUP_JELAS",
          "jumlahKata": 7,
          "analisis": "Menyebutkan deretan presiden RI dengan benar dari awal sampai sekarang.",
          "reviewManual": false
        },
        "catatan": "Sempurna."
      }
    ]
  },
  "nilaiAkhir": {
    "angka": 51.0,
    "huruf": "D",
    "predikat": "Kurang",
    "warna": "EROR",
    "icon": "⚠️"
  },
  "visualSummary": {
    "totalCrop": 35,
    "cropPG": 20,
    "cropEsai": 10,
    "cropUraian": 5,
    "cropBermasalah": 2,
    "daftarMasalah": [
      "No 15 (PG): Bubble silang tersamar / tipis",
      "No 35 (Esai): Jawaban terlalu pendek / gantung"
    ]
  },
  "analisis": {
    "tab": "ANALISIS",
    "distribusiNilai": {
      "A": 0, "B": 0, "C": 0, "D": 1, "E": 0
    },
    "soalTersulit": ["No 4, 5, 6, 8, 9, 10, 12, 13, 14, 16, 19 (PG)", "No 26, 27, 28, 29, 32, 34 (Esai)"],
    "soalTermudah": ["No 1, 2, 3, 11, 15, 17, 18, 20 (PG)", "No 30, 33 (Esai)"],
    "rekomendasi": [
      "Siswa perlu bimbingan khusus pada materi Suku Bangsa luar Sumatera.",
      "Latihan intensif konsep gotong royong di lingkungan sekolah.",
      "Perlu diingatkan agar mengisi bubble jawaban lebih hitam mantap agar terbaca mesin dengan optimal."
    ]
  },
  "reviewManual": [
    {
      "nomor": 15,
      "tipe": "PG",
      "masalah": "Coretan samar di bubble B",
      "warna": "MERAH",
      "tindakan": "Periksa tanda silang pensil siswa"
    },
    {
      "nomor": 35,
      "tipe": "Esai",
      "masalah": "Jawaban menggantung 'menjaganya'",
      "warna": "ORANYE",
      "tindakan": "Sesuaikan kebijakan guru"
    }
  ],
  "metadata": {
    "processor": "ATOX_CEK_SOAL v1.0",
    "waktuProses": "1.8 detik",
    "jumlahCropDianalisis": 35,
    "confidenceRataRata": 89.4
  }
}
        """.trimIndent()

    val BILQIS_JSON = """
{
  "app": {
    "name": "ATOX_CEK_SOAL",
    "version": "1.0.0",
    "theme": "NAVY_ELEGAN_GOLD",
    "colors": {
      "primary": "#1A237E",
      "secondary": "#C6A700",
      "success": "#2E7D32",
      "warning": "#F57C00",
      "error": "#C62828"
    }
  },
  "tab": "HOME",
  "splitPanel": {
    "kiri": {
      "label": "LEMBAR GURU",
      "warna": "#1A237E",
      "icon": "👨‍🏫"
    },
    "kanan": {
      "label": "LEMBAR MURID",
      "warna": "#C6A700",
      "icon": "👨‍🎓"
    }
  },
  "autoDetect": {
    "namaMurid": "Bilqis Althofunniswah",
    "mataPelajaran": "Pendidikan Pancasila (PPKn) Kelas 4",
    "kelas": "4",
    "tanggal": "11 Juni 2026",
    "jumlahPG": 20,
    "jumlahEsai": 10,
    "jumlahUraian": 5,
    "tipeSoal": "CAMPURAN",
    "jumlahPilihan": 4,
    "layoutKertas": "DUA_KOLOM",
    "kunciJawaban": {
      "1": "A", "2": "B", "3": "C", "4": "D", "5": "A", "6": "C", "7": "C", "8": "B", "9": "C", "10": "D",
      "11": "D", "12": "C", "13": "B", "14": "A", "15": "B", "16": "A", "17": "A", "18": "C", "19": "D", "20": "A"
    }
  },
  "pilihanGanda": {
    "totalSoal": 20,
    "benar": 12,
    "salah": 7,
    "ragu": 0,
    "kosong": 1,
    "detailDenganCrop": [
      {
        "nomor": 1,
        "kunci": "A",
        "jawaban": "A",
        "status": "BENAR",
        "confidence": 98,
        "warna": "HIJAU",
        "icon": "✅",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 1",
          "bubbleA": {"isi": true, "persentase": 98},
          "bubbleB": {"isi": false, "persentase": 1},
          "bubbleC": {"isi": false, "persentase": 0},
          "bubbleD": {"isi": false, "persentase": 1},
          "bubbleTerisi": "A",
          "analisis": "Bubble A tersilang sangat jelas dan tebal.",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      },
      {
        "nomor": 2,
        "kunci": "B",
        "jawaban": "B",
        "status": "BENAR",
        "confidence": 97,
        "warna": "HIJAU",
        "icon": "✅",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 2",
          "bubbleA": {"isi": false, "persentase": 2},
          "bubbleB": {"isi": true, "persentase": 97},
          "bubbleC": {"isi": false, "persentase": 1},
          "bubbleD": {"isi": false, "persentase": 0},
          "bubbleTerisi": "B",
          "analisis": "Bubble B tersilang penuh.",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      },
      {
        "nomor": 3,
        "kunci": "C",
        "jawaban": "C",
        "status": "BENAR",
        "confidence": 96,
        "warna": "HIJAU",
        "icon": "✅",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 3",
          "bubbleA": {"isi": false, "persentase": 1},
          "bubbleB": {"isi": false, "persentase": 1},
          "bubbleC": {"isi": true, "persentase": 96},
          "bubbleD": {"isi": false, "persentase": 2},
          "bubbleTerisi": "C",
          "analisis": "Bubble C tersilang dengan tegas.",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      },
      {
        "nomor": 4,
        "kunci": "D",
        "jawaban": "C",
        "status": "SALAH",
        "confidence": 95,
        "warna": "MERAH",
        "icon": "❌",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 4",
          "bubbleA": {"isi": false, "persentase": 1},
          "bubbleB": {"isi": false, "persentase": 2},
          "bubbleC": {"isi": true, "persentase": 95},
          "bubbleD": {"isi": false, "persentase": 2},
          "bubbleTerisi": "C",
          "analisis": "Siswa menyilang C. Harusnya D (Kerjasama saat ujian adalah salah).",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      },
      {
        "nomor": 5,
        "kunci": "A",
        "jawaban": "A",
        "status": "BENAR",
        "confidence": 98,
        "warna": "HIJAU",
        "icon": "✅",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 5",
          "bubbleA": {"isi": true, "persentase": 98},
          "bubbleB": {"isi": false, "persentase": 1},
          "bubbleC": {"isi": false, "persentase": 1},
          "bubbleD": {"isi": false, "persentase": 0},
          "bubbleTerisi": "A",
          "analisis": "Siswa menyilang A (Engklek - benar).",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      },
      {
        "nomor": 6,
        "kunci": "C",
        "jawaban": "C",
        "status": "BENAR",
        "confidence": 97,
        "warna": "HIJAU",
        "icon": "✅",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 6",
          "bubbleA": {"isi": false, "persentase": 1},
          "bubbleB": {"isi": false, "persentase": 1},
          "bubbleC": {"isi": true, "persentase": 97},
          "bubbleD": {"isi": false, "persentase": 1},
          "bubbleTerisi": "C",
          "analisis": "Bubble C tersilang tebal.",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      },
      {
        "nomor": 7,
        "kunci": "C",
        "jawaban": "A",
        "status": "SALAH",
        "confidence": 94,
        "warna": "MERAH",
        "icon": "❌",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 7",
          "bubbleA": {"isi": true, "persentase": 94},
          "bubbleB": {"isi": false, "persentase": 2},
          "bubbleC": {"isi": false, "persentase": 3},
          "bubbleD": {"isi": false, "persentase": 1},
          "bubbleTerisi": "A",
          "analisis": "Siswa menyilang A. Kunci jawaban C (Bangga).",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      },
      {
        "nomor": 8,
        "kunci": "B",
        "jawaban": "B",
        "status": "BENAR",
        "confidence": 95,
        "warna": "HIJAU",
        "icon": "✅",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 8",
          "bubbleA": {"isi": false, "persentase": 2},
          "bubbleB": {"isi": true, "persentase": 95},
          "bubbleC": {"isi": false, "persentase": 2},
          "bubbleD": {"isi": false, "persentase": 1},
          "bubbleTerisi": "B",
          "analisis": "Bubble B tersilang bersih.",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      },
      {
        "nomor": 9,
        "kunci": "C",
        "jawaban": "-",
        "status": "KOSONG",
        "confidence": 99,
        "warna": "ABU",
        "icon": "⭕",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 9",
          "bubbleA": {"isi": false, "persentase": 2},
          "bubbleB": {"isi": false, "persentase": 3},
          "bubbleC": {"isi": false, "persentase": 2},
          "bubbleD": {"isi": false, "persentase": 1},
          "bubbleTerisi": "KOSONG",
          "analisis": "Semua bubble kosong. Siswa melingkari nomor soal tetapi tidak menyilang jawaban.",
          "alatTulis": "TIDAK_ADA",
          "reviewManual": false
        }
      },
      {
        "nomor": 10,
        "kunci": "D",
        "jawaban": "C",
        "status": "SALAH",
        "confidence": 94,
        "warna": "MERAH",
        "icon": "❌",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 10",
          "bubbleA": {"isi": false, "persentase": 1},
          "bubbleB": {"isi": false, "persentase": 2},
          "bubbleC": {"isi": true, "persentase": 94},
          "bubbleD": {"isi": false, "persentase": 3},
          "bubbleTerisi": "C",
          "analisis": "Siswa menyilang C. Kunci jawaban adalah D (Seluruh warga sekolah).",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      },
      {
        "nomor": 11,
        "kunci": "D",
        "jawaban": "D",
        "status": "BENAR",
        "confidence": 97,
        "warna": "HIJAU",
        "icon": "✅",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 11",
          "bubbleA": {"isi": false, "persentase": 1},
          "bubbleB": {"isi": false, "persentase": 1},
          "bubbleC": {"isi": false, "persentase": 1},
          "bubbleD": {"isi": true, "persentase": 97},
          "bubbleTerisi": "D",
          "analisis": "Bubble D tersilang tebal.",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      },
      {
        "nomor": 12,
        "kunci": "C",
        "jawaban": "C",
        "status": "BENAR",
        "confidence": 98,
        "warna": "HIJAU",
        "icon": "✅",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 12",
          "bubbleA": {"isi": false, "persentase": 1},
          "bubbleB": {"isi": false, "persentase": 1},
          "bubbleC": {"isi": true, "persentase": 98},
          "bubbleD": {"isi": false, "persentase": 0},
          "bubbleTerisi": "C",
          "analisis": "Bubble C tersilang mantap.",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      },
      {
        "nomor": 13,
        "kunci": "B",
        "jawaban": "B",
        "status": "BENAR",
        "confidence": 96,
        "warna": "HIJAU",
        "icon": "✅",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 13",
          "bubbleA": {"isi": false, "persentase": 2},
          "bubbleB": {"isi": true, "persentase": 96},
          "bubbleC": {"isi": false, "persentase": 1},
          "bubbleD": {"isi": false, "persentase": 1},
          "bubbleTerisi": "B",
          "analisis": "Bubble B tersilang dengan jelas.",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      },
      {
        "nomor": 14,
        "kunci": "A",
        "jawaban": "B",
        "status": "SALAH",
        "confidence": 95,
        "warna": "MERAH",
        "icon": "❌",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 14",
          "bubbleA": {"isi": false, "persentase": 3},
          "bubbleB": {"isi": true, "persentase": 95},
          "bubbleC": {"isi": false, "persentase": 1},
          "bubbleD": {"isi": false, "persentase": 1},
          "bubbleTerisi": "B",
          "analisis": "Siswa menyilang B. Kunci jawaban A (BPUPKI).",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      },
      {
        "nomor": 15,
        "kunci": "B",
        "jawaban": "B",
        "status": "BENAR",
        "confidence": 98,
        "warna": "HIJAU",
        "icon": "✅",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 15",
          "bubbleA": {"isi": false, "persentase": 1},
          "bubbleB": {"isi": true, "persentase": 98},
          "bubbleC": {"isi": false, "persentase": 1},
          "bubbleD": {"isi": false, "persentase": 0},
          "bubbleTerisi": "B",
          "analisis": "Bubble B tersilang dengan sangat jelas.",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      },
      {
        "nomor": 16,
        "kunci": "A",
        "jawaban": "A",
        "status": "BENAR",
        "confidence": 96,
        "warna": "HIJAU",
        "icon": "✅",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 16",
          "bubbleA": {"isi": true, "persentase": 96},
          "bubbleB": {"isi": false, "persentase": 1},
          "bubbleC": {"isi": false, "persentase": 2},
          "bubbleD": {"isi": false, "persentase": 1},
          "bubbleTerisi": "A",
          "analisis": "Bubble A tersilang tebal.",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      },
      {
        "nomor": 17,
        "kunci": "A",
        "jawaban": "A",
        "status": "BENAR",
        "confidence": 97,
        "warna": "HIJAU",
        "icon": "✅",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 17",
          "bubbleA": {"isi": true, "persentase": 97},
          "bubbleB": {"isi": false, "persentase": 1},
          "bubbleC": {"isi": false, "persentase": 1},
          "bubbleD": {"isi": false, "persentase": 1},
          "bubbleTerisi": "A",
          "analisis": "Bubble A tersilang mantap.",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      },
      {
        "nomor": 18,
        "kunci": "C",
        "jawaban": "B",
        "status": "SALAH",
        "confidence": 94,
        "warna": "MERAH",
        "icon": "❌",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 18",
          "bubbleA": {"isi": false, "persentase": 2},
          "bubbleB": {"isi": true, "persentase": 94},
          "bubbleC": {"isi": false, "persentase": 3},
          "bubbleD": {"isi": false, "persentase": 1},
          "bubbleTerisi": "B",
          "analisis": "Siswa menyilang B. Kunci jawaban adalah C (Menghargai).",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      },
      {
        "nomor": 19,
        "kunci": "D",
        "jawaban": "C",
        "status": "SALAH",
        "confidence": 95,
        "warna": "MERAH",
        "icon": "❌",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 19",
          "bubbleA": {"isi": false, "persentase": 1},
          "bubbleB": {"isi": false, "persentase": 2},
          "bubbleC": {"isi": true, "persentase": 95},
          "bubbleD": {"isi": false, "persentase": 2},
          "bubbleTerisi": "C",
          "analisis": "Siswa menyilang C. Kunci jawaban adalah D (Ammosi).",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      },
      {
        "nomor": 20,
        "kunci": "A",
        "jawaban": "B",
        "status": "SALAH",
        "confidence": 95,
        "warna": "MERAH",
        "icon": "❌",
        "cropVisual": {
          "deskripsi": "Crop 4 bubble horizontal No 20",
          "bubbleA": {"isi": false, "persentase": 2},
          "bubbleB": {"isi": true, "persentase": 95},
          "bubbleC": {"isi": false, "persentase": 1},
          "bubbleD": {"isi": false, "persentase": 2},
          "bubbleTerisi": "B",
          "analisis": "Siswa menyilang B. Kunci jawaban adalah A (1.340 suku bangsa).",
          "alatTulis": "PENSIL_2B",
          "reviewManual": false
        }
      }
    ],
    "ringkasan": {
      "totalSoal": 20,
      "benar": 12,
      "salah": 7,
      "ragu": 0,
      "kosong": 1,
      "persentaseBenar": 60.0
    }
  },
  "esai": {
    "jumlahSoal": 10,
    "totalSkorDidapat": 45,
    "totalSkorMaksimal": 100,
    "detailDenganCrop": [
      {
        "nomor": 26,
        "skorMaksimal": 10,
        "skorDidapat": 5,
        "teksJawaban": "wihara dan Gereja",
        "confidence": 91,
        "warna": "ORANYE",
        "cropVisual": {
          "deskripsi": "Crop area Esai No 26",
          "alatTulis": "PULPEN_HITAM",
          "kualitasTulisan": "JELAS",
          "jumlahKata": 3,
          "analisis": "Sebagian benar (Gereja terdeteksi). Harusnya: Pura (Hindu) dan Gereja (Katolik/Kristen). Wihara adalah tempat ibadah umat Buddha.",
          "reviewManual": false
        },
        "catatan": "Setengah benar. Diberikan nilai 5."
      },
      {
        "nomor": 27,
        "skorMaksimal": 10,
        "skorDidapat": 0,
        "teksJawaban": "macam2 sosial",
        "confidence": 88,
        "warna": "MERAH",
        "cropVisual": {
          "deskripsi": "Crop area Esai No 27",
          "alatTulis": "PULPEN_HITAM",
          "kualitasTulisan": "JELAS",
          "jumlahKata": 2,
          "analisis": "Jawaban salah. Kunci jawaban adalah perbedaan.",
          "reviewManual": false
        },
        "catatan": "Salah."
      },
      {
        "nomor": 28,
        "skorMaksimal": 10,
        "skorDidapat": 10,
        "teksJawaban": "kelenteng",
        "confidence": 96,
        "warna": "HIJAU",
        "cropVisual": {
          "deskripsi": "Crop area Esai No 28",
          "alatTulis": "PULPEN_HITAM",
          "kualitasTulisan": "JELAS",
          "jumlahKata": 1,
          "analisis": "Jawaban benar. Konghucu beribadah di Kelenteng.",
          "reviewManual": false
        },
        "catatan": "Tepat sekali."
      },
      {
        "nomor": 29,
        "skorMaksimal": 10,
        "skorDidapat": 0,
        "teksJawaban": "alang tulung",
        "confidence": 92,
        "warna": "MERAH",
        "cropVisual": {
          "deskripsi": "Crop area Esai No 29",
          "alatTulis": "PULPEN_HITAM",
          "kualitasTulisan": "JELAS",
          "jumlahKata": 2,
          "analisis": "Jawaban salah. Kunci jawaban: gomohing. Alang tulung adalah gotong royong di daerah lain.",
          "reviewManual": false
        },
        "catatan": "Salah daerah asal gotong royong."
      },
      {
        "nomor": 30,
        "skorMaksimal": 10,
        "skorDidapat": 10,
        "teksJawaban": "Pak Prabowo",
        "confidence": 97,
        "warna": "HIJAU",
        "cropVisual": {
          "deskripsi": "Crop area Esai No 30",
          "alatTulis": "PULPEN_HITAM",
          "kualitasTulisan": "JELAS",
          "jumlahKata": 2,
          "analisis": "Jawaban benar. Presiden saat ini adalah Prabowo Subianto.",
          "reviewManual": false
        },
        "catatan": "Benar."
      },
      {
        "nomor": 31,
        "skorMaksimal": 10,
        "skorDidapat": 10,
        "teksJawaban": "2 (dua)",
        "confidence": 98,
        "warna": "HIJAU",
        "cropVisual": {
          "deskripsi": "Crop area Esai No 31",
          "alatTulis": "PULPEN_HITAM",
          "kualitasTulisan": "JELAS",
          "jumlahKata": 2,
          "analisis": "Jawaban benar. Soeharto adalah presiden ke-2 RI.",
          "reviewManual": false
        },
        "catatan": "Benar."
      },
      {
        "nomor": 32,
        "skorMaksimal": 10,
        "skorDidapat": 0,
        "teksJawaban": "Presiden Pertama",
        "confidence": 93,
        "warna": "MERAH",
        "cropVisual": {
          "deskripsi": "Crop area Esai No 32",
          "alatTulis": "PULPEN_HITAM",
          "kualitasTulisan": "JELAS",
          "jumlahKata": 2,
          "analisis": "Jawaban salah. Yang ditanyakan adalah dua istana luar Jakarta, bukan presiden.",
          "reviewManual": false
        },
        "catatan": "Salah paham pertanyaan."
      },
      {
        "nomor": 33,
        "skorMaksimal": 10,
        "skorDidapat": 0,
        "teksJawaban": "Jawa ... Majapahit",
        "confidence": 89,
        "warna": "MERAH",
        "cropVisual": {
          "deskripsi": "Crop area Esai No 33",
          "alatTulis": "PULPEN_HITAM",
          "kualitasTulisan": "CUKUP",
          "jumlahKata": 3,
          "analisis": "Jawaban salah. Masa jabatan presiden adalah 5 tahun, bukan Jawa/Majapahit.",
          "reviewManual": false
        },
        "catatan": "Salah total."
      },
      {
        "nomor": 34,
        "skorMaksimal": 10,
        "skorDidapat": 0,
        "teksJawaban": "Sogi itu",
        "confidence": 91,
        "warna": "MERAH",
        "cropVisual": {
          "deskripsi": "Crop area Esai No 34",
          "alatTulis": "PULPEN_HITAM",
          "kualitasTulisan": "JELAS",
          "jumlahKata": 2,
          "analisis": "Jawaban salah.",
          "reviewManual": false
        },
        "catatan": "Salah."
      },
      {
        "nomor": 35,
        "skorMaksimal": 10,
        "skorDidapat": 0,
        "teksJawaban": "Majapahit",
        "confidence": 93,
        "warna": "MERAH",
        "cropVisual": {
          "deskripsi": "Crop area Esai No 35",
          "alatTulis": "PULPEN_HITAM",
          "kualitasTulisan": "JELAS",
          "jumlahKata": 1,
          "analisis": "Jawaban salah. Kunci jawaban: reboisasi / menghemat air energi, siswa mengisi Majapahit.",
          "reviewManual": false
        },
        "catatan": "Salah."
      }
    ]
  },
  "uraian": {
    "jumlahSoal": 5,
    "totalSkorDidapat": 18,
    "totalSkorMaksimal": 50,
    "detailDenganCrop": [
      {
        "nomor": 1,
        "skorMaksimal": 10,
        "skorDidapat": 0,
        "teksJawaban": "Jawa",
        "confidence": 95,
        "warna": "MERAH",
        "cropVisual": {
          "deskripsi": "Crop Uraian C No 1",
          "alatTulis": "PULPEN_HITAM",
          "kualitasTulisan": "JELAS",
          "jumlahKata": 1,
          "analisis": "Salah. Jawa adalah nama pulau/suku di luar Sumatera (Kunci: Batak, Melayu, dll).",
          "reviewManual": false
        },
        "catatan": "Salah regional."
      },
      {
        "nomor": 2,
        "skorMaksimal": 10,
        "skorDidapat": 8,
        "teksJawaban": "enkek gerobak sodor",
        "confidence": 92,
        "warna": "HIJAU",
        "cropVisual": {
          "deskripsi": "Crop Uraian C No 2",
          "alatTulis": "PULPEN_HITAM",
          "kualitasTulisan": "JELAS",
          "jumlahKata": 3,
          "analisis": "Mengidentifikasi 'engklek' (ditulis enkek) dan 'gobak sodor' (ditulis gerobak sodor) dengan sangat baik.",
          "reviewManual": false
        },
        "catatan": "Sangat bagus, penulisan nama permainan mendekati."
      },
      {
        "nomor": 3,
        "skorMaksimal": 10,
        "skorDidapat": 0,
        "teksJawaban": "Majapahit",
        "confidence": 95,
        "warna": "MERAH",
        "cropVisual": {
          "deskripsi": "Crop Uraian C No 3",
          "alatTulis": "PULPEN_HITAM",
          "kualitasTulisan": "JELAS",
          "jumlahKata": 1,
          "analisis": "Salah. Majapahit adalah kerajaan kuno, bukan nama suku Kalimantan.",
          "reviewManual": false
        },
        "catatan": "Salah total."
      },
      {
        "nomor": 4,
        "skorMaksimal": 10,
        "skorDidapat": 10,
        "teksJawaban": "mebersikan kelas",
        "confidence": 94,
        "warna": "HIJAU",
        "cropVisual": {
          "deskripsi": "Crop Uraian C No 4",
          "alatTulis": "PULPEN_HITAM",
          "kualitasTulisan": "JELAS",
          "jumlahKata": 2,
          "analisis": "Jawaban benar. Piket/membersihkan kelas adalah bentuk gotong royong.",
          "reviewManual": false
        },
        "catatan": "Sempurna."
      },
      {
        "nomor": 5,
        "skorMaksimal": 10,
        "skorDidapat": 0,
        "teksJawaban": "Pak Sogianto",
        "confidence": 93,
        "warna": "MERAH",
        "cropVisual": {
          "deskripsi": "Crop Uraian C No 5",
          "alatTulis": "PULPEN_HITAM",
          "kualitasTulisan": "CUKUP_JELAS",
          "jumlahKata": 2,
          "analisis": "Salah. Pak Sogianto bukan presiden RI.",
          "reviewManual": false
        },
        "catatan": "Salah total."
      }
    ]
  },
  "nilaiAkhir": {
    "angka": 61.5,
    "huruf": "C",
    "predikat": "Cukup",
    "warna": "WARN",
    "icon": "📝"
  },
  "visualSummary": {
    "totalCrop": 35,
    "cropPG": 20,
    "cropEsai": 10,
    "cropUraian": 5,
    "cropBermasalah": 1,
    "daftarMasalah": [
      "No 9 (PG): Bubble dibiarkan kosong, melingkari nomor 9 saja"
    ]
  },
  "analisis": {
    "tab": "ANALISIS",
    "distribusiNilai": {
      "A": 0, "B": 0, "C": 1, "D": 0, "E": 0
    },
    "soalTersulit": ["No 4, 7, 10, 14, 18, 19, 20 (PG)", "No 27, 29, 32, 33, 34, 35 (Esai)"],
    "soalTermudah": ["No 1, 2, 3, 5, 6, 8, 11, 12, 13, 15, 16, 17 (PG)", "No 28, 30, 31 (Esai)"],
    "rekomendasi": [
      "Siswa menguasai pelajaran Pancasila dasar dengan baik, namun lemah pada bab Kerja Sama/Gotong Royong.",
      "Perlu pemahaman sejarah kerajaan Indonesia luar Majapahit.",
      "Semangati siswa atas keberhasilan menjawab 12 soal PG dengan benar!"
    ]
  },
  "reviewManual": [
    {
      "nomor": 9,
      "tipe": "PG",
      "masalah": "Bubble kosong tapi dilingkari",
      "warna": "ABU",
      "tindakan": "Konfirmasi apakah siswa ragu dalam menjawab"
    }
  ],
  "metadata": {
    "processor": "ATOX_CEK_SOAL v1.0",
    "waktuProses": "1.7 detik",
    "jumlahCropDianalisis": 35,
    "confidenceRataRata": 93.9
  }
}
        """.trimIndent()
}
