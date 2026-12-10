<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>User Registration Form</title>
  <style>
    body {
      font-family: Arial, sans-serif;
      background-color: #f4f6f9;
      display: flex;
      justify-content: center;
      padding: 40px 16px;
    }
    .form-container {
      background: #ffffff;
      padding: 24px 28px;
      border-radius: 8px;
      box-shadow: 0 2px 10px rgba(0, 0, 0, 0.08);
      width: 100%;
      max-width: 440px;
    }
    h2 {
      margin-top: 0;
      margin-bottom: 20px;
      font-size: 22px;
    }
    .field {
      margin-bottom: 16px;
    }
    label {
      display: block;
      font-weight: bold;
      margin-bottom: 6px;
    }
    .radio-group label {
      display: inline-block;
      font-weight: normal;
      margin-right: 14px;
    }
    input[type="text"],
    input[type="email"],
    input[type="tel"],
    textarea {
      width: 100%;
      padding: 9px 10px;
      border: 1px solid #ccc;
      border-radius: 4px;
      font-size: 14px;
      box-sizing: border-box;
    }
    textarea {
      resize: vertical;
      min-height: 75px;
    }
    .error {
      color: #c62828;
      font-size: 12px;
      margin-top: 4px;
      min-height: 16px;
    }
    button {
      width: 100%;
      padding: 10px;
      background-color: #1976d2;
      color: #fff;
      border: none;
      border-radius: 4px;
      font-size: 15px;
      cursor: pointer;
    }
    button:hover {
      background-color: #1565c0;
    }
  </style>
</head>
<body>
  <div class="form-container">
    <h2>User Details Form</h2>
    <form id="userForm" novalidate>
      <div class="field">
        <label for="name">Name</label>
        <input type="text" id="name" name="name" placeholder="Enter your full name" />
        <div class="error" id="nameError"></div>
      </div>

      <div class="field">
        <label>Gender</label>
        <div class="radio-group">
          <label><input type="radio" name="gender" value="Male" /> Male</label>
          <label><input type="radio" name="gender" value="Female" /> Female</label>
          <label><input type="radio" name="gender" value="Other" /> Other</label>
        </div>
        <div class="error" id="genderError"></div>
      </div>

      <div class="field">
        <label for="address">Address</label>
        <textarea id="address" name="address" placeholder="Enter your address"></textarea>
        <div class="error" id="addressError"></div>
      </div>

      <div class="field">
        <label for="email">Email ID</label>
        <input type="email" id="email" name="email" placeholder="example@domain.com" />
        <div class="error" id="emailError"></div>
      </div>

      <div class="field">
        <label for="phone">Phone Number</label>
        <input type="tel" id="phone" name="phone" placeholder="10-digit phone number" />
        <div class="error" id="phoneError"></div>
      </div>

      <button type="submit">Submit</button>
    </form>
  </div>

  <script>
    const form = document.getElementById("userForm");

    form.addEventListener("submit", function (event) {
      event.preventDefault(); // Stop submission until all checks pass

      // Clear previous error messages
      document.querySelectorAll(".error").forEach((el) => (el.textContent = ""));

      const name = document.getElementById("name").value.trim();
      const genderEl = document.querySelector('input[name="gender"]:checked');
      const address = document.getElementById("address").value.trim();
      const email = document.getElementById("email").value.trim();
      const phone = document.getElementById("phone").value.trim();

      let isValid = true;

      // 1. Validate Name (at least 2 characters, letters and spaces)
      const namePattern = /^[A-Za-z\s]{2,}$/;
      if (name === "") {
        document.getElementById("nameError").textContent = "Name is required.";
        isValid = false;
      } else if (!namePattern.test(name)) {
        document.getElementById("nameError").textContent =
          "Enter a valid name (letters and spaces only, min 2 characters).";
        isValid = false;
      }

      // 2. Validate Gender
      if (!genderEl) {
        document.getElementById("genderError").textContent = "Please select a gender.";
        isValid = false;
      }

      // 3. Validate Address (at least 5 characters)
      if (address === "") {
        document.getElementById("addressError").textContent = "Address is required.";
        isValid = false;
      } else if (address.length < 5) {
        document.getElementById("addressError").textContent =
          "Address must be at least 5 characters long.";
        isValid = false;
      }

      // 4. Validate Email ID
      const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]{2,}$/;
      if (email === "") {
        document.getElementById("emailError").textContent = "Email ID is required.";
        isValid = false;
      } else if (!emailPattern.test(email)) {
        document.getElementById("emailError").textContent = "Enter a valid email address.";
        isValid = false;
      }

      // 5. Validate Phone Number (10 digits; strips optional spaces or hyphens first)
      const cleanedPhone = phone.replace(/[\s-]/g, "");
      const phonePattern = /^\d{10}$/;
      if (phone === "") {
        document.getElementById("phoneError").textContent = "Phone number is required.";
        isValid = false;
      } else if (!phonePattern.test(cleanedPhone)) {
        document.getElementById("phoneError").textContent =
          "Enter a valid 10-digit phone number.";
        isValid = false;
      }

      // If all fields are valid, proceed with submission logic
      if (isValid) {
        alert(
          "Form validated successfully!\n\n" +
            "Name: " + name + "\n" +
            "Gender: " + genderEl.value + "\n" +
            "Address: " + address + "\n" +
            "Email: " + email + "\n" +
            "Phone: " + cleanedPhone
        );
        form.reset();
        // To send data to a server, replace the alert above with form.submit() or fetch().
      }
    });
  </script>
</body>
</html>