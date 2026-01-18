const express = require("express");
const cors = require("cors");
require("dotenv").config();

const app = express();
const PORT = 5000;

// Middleware
app.use(cors());
app.use(express.json());

// Health check (TEST)
app.get("/api/health", (req, res) => {
  res.json({
    status: "ok",
    message: "Blood Beacon API is running"
  });
});

// LOGIN API (TEMP)
app.post("/api/auth/login", (req, res) => {
  const { email, password } = req.body;

  if (email === "test@gmail.com" && password === "123456") {
    return res.json({
      success: true,
      token: "fake-jwt-token",
      user: {
        id: 1,
        name: "Test User",
        email
      }
    });
  }

  res.status(401).json({
    success: false,
    message: "Invalid credentials"
  });
});

app.listen(PORT, () => {
  console.log(`🚀 Backend running on port ${PORT}`);
});
app.post("/api/request-blood", (req, res) => {
  const { bloodType, quantity, urgency, location } = req.body;

  if (!bloodType || !quantity || !urgency || !location) {
    return res.status(400).json({
      success: false,
      message: "All fields required"
    });
  }

  console.log("🩸 Blood request received:", req.body);

  res.json({
    success: true,
    message: "Blood request submitted successfully"
  });
});
