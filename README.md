# CPU Cizelgeleme Simulasyonu (Java)

UYB207 Isletim Sistemleri dersi final simulasyon projesi.

Surec sayisi, her surecin gelis/calisma suresi ve quantum degeri Scanner ile kullanicidan alinir.
Uc CPU cizelgeleme algoritmasi ayni surecler uzerinde calistirilir; her biri icin Gantt semasi,
ortalama bekleme ve ortalama donus suresi yazdirilir.

## Algoritmalar
- **FCFS** - Ilk Gelen Ilk Calisir
- **SJF** - En Kisa Is Once (kesintisiz)
- **Round Robin** - quantum = 2

## Yapi
| Dosya | Gorev |
|---|---|
| `Surec.java` | Surec bilgileri (gelis, sure, bitis) ve bekleme/donus hesabi |
| `Scheduler.java` | Soyut taban sinif: Gantt cikti ve ortalama hesaplari |
| `FCFS.java`, `SJF.java`, `RoundRobin.java` | Algoritmaya ozgu cizelgeleme mantigi |
| `Main.java` | Scanner ile girisleri alir, algoritmalari calistirir, karsilastirir |

## Calistirma
```
cd src
javac *.java
java Main
```

Her surec icin gelis ve calisma suresi tek satirda girilir (ornek: `0 5`).
