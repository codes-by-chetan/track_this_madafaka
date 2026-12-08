# mParivahan Android Trojan — Forensic Analysis Workspace

This repository contains artifacts, decompiled sources, and the forensic analysis report for a dual-stage Android banking trojan and SMS worm campaign (`Mparivahan.apk`). See [MALWARE_ANALYSIS_REPORT.md](MALWARE_ANALYSIS_REPORT.md) for full details.

> [!CAUTION]
> **Do not install or run the `.apk` files in this repository on any physical device.** Analyze only inside an isolated emulator or offline sandbox.

---

## Requirements & Files Excluded via `.gitignore`

GitHub blocks files larger than **100 MB**, so the local **JADX** decompiler archive and extracted directory are excluded in `.gitignore` and are **not** included when you clone this repository:

| Ignored Path | Size | Description |
| :--- | :--- | :--- |
| `jadx.zip` | ~110.79 MB | JADX `v1.5.1` release zip archive |
| `jadx/` | ~121.10 MB (`jadx/lib/jadx-1.5.1-all.jar`) | Extracted JADX `v1.5.1` CLI and GUI binaries (`bin/jadx`, `bin/jadx.bat`, `bin/jadx-gui`, `bin/jadx-gui.bat`) |

### Setup After Cloning

If you want to re-decompile or inspect the `.apk` / `.dex` artifacts locally:

1. **Java 11 or later (64-bit)** must be installed (`java -version`).
2. Download the **JADX 1.5.1** release archive from the official releases page:  
   https://github.com/skylot/jadx/releases
3. Save the downloaded archive as `jadx.zip` in the repo root and extract it into `jadx/` so the layout matches the original workspace:
   ```powershell
   # From the repository root (PowerShell)
   Expand-Archive -Path ".\jadx.zip" -DestinationPath ".\jadx"
   ```
   After extracting, run `.\jadx\bin\jadx.bat` (CLI) or `.\jadx\bin\jadx-gui.bat` (GUI) on Windows (or `./jadx/bin/jadx` on Linux/macOS).

*(Note: All already-decompiled outputs in `decompiled_dex/` and `decompiled_real_payload/` are tracked directly in Git, so you do not need JADX just to read the decompiled Java sources.)*

---

## Repository Contents

- `MALWARE_ANALYSIS_REPORT.md` — Full threat intelligence & reverse-engineering report
- `Mparivahan.apk` / `Mparivahan_original_backup.apk` — Stage 1 dropper sample
- `classes.dex`, `libpayload_arm64-v8a.so`, `libpayload_x86_64.so` — Extracted Stage 1 Dalvik bytecode & native libraries
- `decrypted_payload.apk` — Decrypted Stage 2 payload APK
- `decompiled_dex/`, `decompiled_real_payload/` — Decompiled source trees and resources
- `c2_firebase_dump.json` — Captured exposed Firebase RTDB evidence
- `emulator_screen.png`, `payload_screen.png`, `evidence_sceenshot.jpeg` — Sandbox screenshots
