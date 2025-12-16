# MySQL Workbench Setup Guide

## Your Configuration

```
✅ MySQL Workbench: Installed
✅ Username: root
✅ Host: localhost:3306
✅ Database: restaurant_db
```

---

## 🚀 Quick Setup (5 Minutes)

### Step 1: Create Database with MySQL Workbench

1. **Open MySQL Workbench**
   - Look for MySQL Workbench icon on your desktop or Start menu
   - Click to open

2. **Connect to MySQL**
   - You should see a connection called "Local instance MySQL80" or similar
   - Double-click it to connect (or use your existing connection)
   - If prompted for password, enter your MySQL root password
   - ✅ You should see "Database" in the left sidebar

3. **Run Database Script**
   - Click: **File** → **Open SQL Script**
   - Navigate to: `c:\Myproject\Hotel_Reservation\restaurant-reservation-api\src\main\resources\`
   - Select: `init-database.sql`
   - Click: **Open**

4. **Execute Script**
   - You'll see the SQL code in the editor
   - Click the ⚡ **Execute** button (or press **Ctrl+Enter**)
   - Scroll down to see output: "Query OK" messages
   - ✅ Database `restaurant_db` is now created!

5. **Verify Database Created**
   - Look at the left sidebar under "SCHEMAS"
   - You should see: `restaurant_db` listed
   - Click the ⚡ icon next to it to refresh if needed
   - Expand `restaurant_db` to see the 4 tables:
     - users
     - restaurants
     - tables
     - reservations

---

### Step 2: Update Application Password

1. **Open File Explorer**
   - Navigate to: `c:\Myproject\Hotel_Reservation\restaurant-reservation-api\src\main\resources\`

2. **Open application.properties**
   - Right-click: `application.properties`
   - Select: **Open with** → **Notepad** (or VS Code)

3. **Find and Update Password Line**
   - Look for line 6: `spring.datasource.password=your_mysql_root_password`
   - Replace `your_mysql_root_password` with your actual MySQL root password
   - Example: `spring.datasource.password=MyPassword123`
   - ⚠️ **IMPORTANT:** Don't change anything else!

4. **Save File**
   - Press: **Ctrl+S**
   - Close the editor

---

### Step 3: Start the Backend

1. **Open PowerShell or Command Prompt**
   - Windows: Press **Windows + R**, type `powershell`, press **Enter**
   - Or: Start Menu → Search "Command Prompt" or "PowerShell"

2. **Navigate to Backend Directory**
   ```powershell
   cd C:\Myproject\Hotel_Reservation\restaurant-reservation-api
   ```

3. **Run the Application**
   ```powershell
   mvn clean install
   mvn spring-boot:run
   ```

4. **Wait for Startup**
   - You'll see lots of output
   - Look for this message:
   ```
   Started RestaurantReservationApiApplication in X.XXX seconds
   ```
   - ✅ Backend is running on **http://localhost:8080**

5. **Keep Terminal Open**
   - Leave this terminal window open (do NOT close it)
   - The backend runs as long as this terminal is open

---

### Step 4: Start the Frontend

1. **Open a NEW PowerShell/Command Prompt** (second terminal)
   - Don't close the first one with backend!
   - Open another terminal window

2. **Navigate to Frontend Directory**
   ```powershell
   cd C:\Myproject\Hotel_Reservation\restaurant-reservation-ui
   ```

3. **Start Frontend Server**
   ```powershell
   python -m http.server 3000
   ```

4. **You'll See**
   ```
   Serving HTTP on 0.0.0.0 port 3000 (http://0.0.0.0:3000/) ...
   ```

5. **Keep Terminal Open**
   - Leave this terminal running

---

### Step 5: Open Application in Browser

1. **Open Your Web Browser**
   - Chrome, Firefox, Edge, or Safari

2. **Go to URL**
   ```
   http://localhost:3000
   ```

3. **You Should See**
   - Restaurant Reservation System homepage
   - Login/Register section
   - ✅ Application is running!

---

## 🧪 Test the Application

### Create Account
1. Click: **"Sign Up"** tab
2. Enter:
   - Email: `test@example.com`
   - Password: `Test@123`
   - Full Name: `Test User`
   - Phone: `1234567890`
3. Click: **"Register"**
4. You'll see: "User registered successfully"

### Login
1. Click: **"Login"** tab
2. Enter your credentials
3. Click: **"Login"**
4. ✅ Main app appears!

### Browse Restaurants
- See 3 sample restaurants: Pizza Palace, Sushi Delight, Burger House
- Click on any restaurant to see details

### Make Reservation
1. Select a restaurant
2. Choose date/time
3. Enter number of guests
4. Click "Check Availability"
5. Select a table
6. Click "Book"
7. ✅ Reservation created!

### View Your Reservations
- Click "My Reservations" section
- See all your bookings with status
- Click "Cancel" to cancel any reservation

---

## 📊 Verify Everything Works

### Check Database in MySQL Workbench

**After creating a reservation, verify it in MySQL Workbench:**

1. Open MySQL Workbench
2. Click your connection
3. Expand `restaurant_db` → `Tables` → `reservations`
4. Right-click `reservations`
5. Select: **Select Rows - Limit 1000**
6. ✅ You should see your reservation!

---

## ✅ Troubleshooting

### Issue: "Cannot connect to database"

**Solution:**
1. Make sure MySQL is running (check Windows Services)
2. Verify password in `application.properties` matches your MySQL password
3. Restart backend: Stop terminal → Run `mvn spring-boot:run` again

### Issue: "Connection refused on port 8080"

**Solution:**
1. Backend not started or crashed
2. Check first terminal - look for error messages
3. Scroll up to see if there's an error
4. Re-run: `mvn spring-boot:run`

### Issue: "Cannot find init-database.sql"

**Solution:**
1. In MySQL Workbench, go to: File → Open SQL Script
2. Navigate to: `c:\Myproject\Hotel_Reservation\restaurant-reservation-api\src\main\resources\`
3. Make sure you can see the file
4. Select and open it

### Issue: Frontend shows "Cannot reach API"

**Solution:**
1. Check backend is running (first terminal should show no errors)
2. Verify both backend (port 8080) and frontend (port 3000) running
3. Check `http://localhost:8080` directly in browser
4. If backend URL works, frontend should too

---

## 📝 Important Files

| File | Purpose | Location |
|------|---------|----------|
| `init-database.sql` | Creates database & sample data | `restaurant-reservation-api/src/main/resources/` |
| `application.properties` | Backend configuration | `restaurant-reservation-api/src/main/resources/` |
| `index.html` | Frontend homepage | `restaurant-reservation-ui/` |
| `script.js` | Frontend logic | `restaurant-reservation-ui/` |

---

## 🔄 Daily Usage

After setup, to run the application daily:

**Terminal 1 - Backend:**
```powershell
cd C:\Myproject\Hotel_Reservation\restaurant-reservation-api
mvn spring-boot:run
# Keep this open
```

**Terminal 2 - Frontend:**
```powershell
cd C:\Myproject\Hotel_Reservation\restaurant-reservation-ui
python -m http.server 3000
# Keep this open
```

**Browser:**
```
http://localhost:3000
```

---

## 🎯 Next Steps

1. ✅ Follow the 5-minute setup above
2. ✅ Test with sample restaurants
3. ✅ Read `README.md` for full API documentation
4. ✅ Read `AWS_DEPLOYMENT_GUIDE.md` when ready to deploy to cloud

---

## 💡 Tips

- **MySQL Workbench Passwords:** If you forget, you can reset in Windows → Services → MySQL80
- **Port Already in Use:** If port 3000 or 8080 in use, change in respective config files
- **Database Issues:** Always check MySQL is running first
- **Keep Terminals Open:** Application stops when you close the terminal

---

**Questions?** Check README.md or API_DOCUMENTATION.md

**Ready to go! 🚀**
