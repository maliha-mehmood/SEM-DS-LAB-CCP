# Blood Donor Management System

**Hyderabad Institute For Technology & Management Sciences (HITMS)**  
Department Of Computer Sciences And Related Studies · **Course:** Data Structures Lab · **Section / Batch:** CS-B

## Team Members
| Name | Roll Number |
| :--- | :--- |
| Neha Nadeem | `25BSCS142` |
| Maliha Mehmood | `25BSCS128` |
| Humera Shakeel | `25BSCS161` |
| Hazim Khan | `25BSCS137` |
| Hammad Siddique | `25BSCS131` |

---

## Project Architecture & Files
- **`index.html`**, **`css/styles.css`**, **`js/`**, **`assets/`**, **`logo.png`** — Minimalist, responsive interactive Web GUI (320px to desktop) ready for offline laptop display and **GitHub Pages** live hosting.
- **`BloodDonorManagementSystem.java`** — Original Java console implementation using `ArrayList`, `HashMap`, and `Queue`.
- **`tests/bloodBankService.test.js`** — Automated verification tests covering data structures, validation, compatibility, FIFO queue, and admin donation completion checks.

### Core Data Structures & Features
1. **`ArrayList`** — Master storage for `Donor` records, `DonationRecord` history, and fulfilled requests.
2. **`HashMap`** — Indexes donors by blood group (`A+`, `A-`, `B+`, `B-`, `AB+`, `AB-`, `O+`, `O-`) for fast O(1) lookup.
3. **`Queue` (FIFO)** — Stores incoming `BloodRequest` entries and processes the oldest request first (`peek()` / `poll()`).
4. **Admin Donation Fulfillment** — Verifies blood group compatibility, units needed, donor age eligibility, and medical screening confirmation before completing donation and fulfilling the recipient request.

---

## Running Locally on Any Laptop (No Build Tools Required)
- **Instant Open:** Double-click `index.html` in Chrome, Edge, or Firefox.
- **Optional Local Server:**
  ```bash
  python -m http.server 8080
  ```
  Then open `http://localhost:8080`.
- **Optional Java Console Version:**
  ```bash
  javac BloodDonorManagementSystem.java
  java BloodDonorManagementSystem
  ```

---

## Deploying Live to GitHub & GitHub Pages (From Second Laptop)
1. Install **Git** (or GitHub Desktop) on the second laptop and sign in to GitHub.
2. Create a new public repository on GitHub (e.g. `blood-donor-management-system`).
3. Inside this project folder, run:
   ```bash
   git init
   git add .
   git commit -m "Add Blood Donor Management System GUI and Java source"
   git branch -M main
   git remote add origin https://github.com/<YOUR-USERNAME>/<YOUR-REPO>.git
   git push -u origin main
   ```
4. On GitHub, go to **Settings** → **Pages**.
5. Under **Build and deployment**, select **Deploy from a branch** → **Branch:** `main` and folder `/ (root)` → **Save**.
6. Wait ~30–60 seconds and open:  
   `https://<YOUR-USERNAME>.github.io/<YOUR-REPO>/`
