<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Unsubscribe</title>
    <style>
        body { 
            font-family: Arial, sans-serif; 
            background-color: #f4f4f4; 
            padding: 40px; 
            display: flex; 
            justify-content: center; 
        }
        .container { 
            background: #fff; 
            padding: 40px; 
            border-radius: 8px; 
            width: 100%; 
            max-width: 600px; 
            box-shadow: 0 4px 10px rgba(0,0,0,0.1); 
            text-align: center; 
        }
        .email-display { 
            font-size: 24px; 
            font-weight: bold; 
            color: #000; 
            margin-bottom: 5px; 
        }
        .sub-text { 
            font-size: 14px; 
            color: #333; 
            margin-bottom: 30px; 
        }
        hr { 
            border: 0; 
            border-top: 1px solid #ddd; 
            margin-bottom: 30px; 
        }
        h1 { 
            color: #ff4500; /* Orange-red color matching your image */
            font-size: 32px; 
            margin-bottom: 15px; 
        }
        .prompt-text { 
            font-size: 16px; 
            color: #333; 
            margin-bottom: 20px; 
        }
        select, textarea { 
            width: 100%; 
            padding: 10px; 
            border: 1px solid #ccc; 
            border-radius: 4px; 
            font-size: 14px; 
            margin-bottom: 15px; 
            box-sizing: border-box; 
        }
        textarea { 
            height: 80px; 
            display: none; /* Hidden by default */
            resize: vertical; 
        }
        .btn-submit { 
            padding: 10px 30px; 
            border: none; 
            border-radius: 4px; 
            cursor: pointer; 
            color: #fff; 
            background-color: #007bff; 
            font-size: 16px; 
            font-weight: bold; 
        }
        .btn-submit:hover { 
            background-color: #0056b3; 
        }
    </style>
    
    <script type="text/javascript">
        // JavaScript to show/hide the remarks text box
        function checkReason() {
            var reasonSelect = document.getElementById("reasonSelect");
            var otherRemarks = document.getElementById("otherRemarks");
            
            if (reasonSelect.value === "Others") {
                otherRemarks.style.display = "block"; // Show text box
                otherRemarks.required = true;         // Make it mandatory
            } else {
                otherRemarks.style.display = "none";  // Hide text box
                otherRemarks.required = false;        // Remove mandatory
                otherRemarks.value = "";              // Clear old text
            }
        }
    </script>
</head>
<body>

<div class="container">
    <!-- Top Section -->
    <div class="email-display">${email}</div>
    <div class="sub-text">is subscribed to our mailing list(s).</div>
    
    <hr>
    
    <!-- Form Section -->
    <h1>Unsubscribe from our mailing list</h1>
    <div class="prompt-text">To help us improve our services, we would be grateful if you could tell us why:</div>
    
    <form action="${pageContext.request.contextPath}/app/unsubscribe/submit" method="POST">
        
        <!-- Hidden fields for backend -->
        <input type="hidden" name="email" value="${email}">
        <input type="hidden" name="subject" value="${subject}">

        <!-- Dropdown -->
        <select name="reason" id="reasonSelect" onchange="checkReason()" required>
            <option value="" disabled selected>Please select reason</option>
            <option value="Your emails are not relevant to me">Your emails are not relevant to me</option>
            <option value="Your emails are too frequent">Your emails are too frequent</option>
            <option value="I don't remember signing up for this">I don't remember signing up for this</option>
            <option value="I no longer wish to receive these emails">I no longer wish to receive these emails</option>
            <option value="The emails are spam and should be reported">The emails are spam and should be reported</option>
            <option value="Others">Others</option>
        </select>

        <!-- Hidden Text Box for 'Others' -->
        <textarea name="otherRemarks" id="otherRemarks" placeholder="Please specify your reason here..."></textarea>

        <div>
            <button type="submit" class="btn-submit">Submit</button>
        </div>
    </form>
</div>

</body>
</html>