<!-- =========================================================
FILE : createMarksheet.jsp
FULL FIXED UNIVERSITY STYLE MARKSHEET FORM
========================================================= -->

<%@page import="java.sql.*"%>
<%@page import="com.university.util.DBConnection"%>

<!DOCTYPE html>
<html>
<head>

<title>Create Marksheet</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:Arial;
}

body{

    background:url('images/university.jpeg');
    background-size:cover;
    background-position:center;
    min-height:100vh;

    display:flex;
    justify-content:center;
    align-items:center;

    padding:40px;
}

.container{

    width:900px;

    background:rgba(255,255,255,0.15);

    backdrop-filter:blur(12px);

    border-radius:20px;

    padding:40px;

    box-shadow:0 0 20px rgba(0,0,0,0.4);

    position:relative;

    overflow:hidden;
}

.watermark{

    position:absolute;

    width:400px;

    top:150px;

    left:240px;

    opacity:0.07;
}

.header{

    text-align:center;

    margin-bottom:30px;
}

.logo{

    width:110px;
}

.header h1{

    color:white;

    margin-top:10px;

    font-size:35px;
}

.header h2{

    color:#f1f1f1;

    margin-top:5px;

    font-size:20px;
}

.form-grid{

    display:grid;

    grid-template-columns:1fr 1fr;

    gap:20px;
}

.input-box{

    display:flex;

    flex-direction:column;
}

.input-box label{

    color:white;

    margin-bottom:8px;

    font-size:16px;

    font-weight:bold;
}

.input-box input,
.input-box select{

    padding:14px;

    border:none;

    border-radius:10px;

    font-size:16px;

    outline:none;

    background:rgba(255,255,255,0.9);
}

.subject-title{

    color:white;

    margin-top:30px;

    margin-bottom:20px;

    text-align:center;

    font-size:28px;
}

.button-box{

    margin-top:30px;

    text-align:center;
}

button{

    padding:15px 40px;

    border:none;

    border-radius:10px;

    font-size:20px;

    background:#003366;

    color:white;

    cursor:pointer;

    transition:0.3s;
}

button:hover{

    background:#001f4d;
}

.note{

    margin-top:20px;

    color:white;

    text-align:center;

    font-size:15px;
}

</style>

</head>

<body>

<div class="container">

<img src="images/logo3.png" class="watermark">

<div class="header">

<img src="images/logo3.png" class="logo">

<h1>BAREILLY UNIVERSITY</h1>

<h2>UNIVERSITY MARKSHEET GENERATION SYSTEM</h2>

</div>

<form action="CreateMarksheetServlet" method="post">

<div class="form-grid">

<div class="input-box">

<label>Student Roll Number</label>

<input type="text"
       name="rollNumber"
       placeholder="Enter Roll Number"
       required>

</div>

<div class="input-box">

<label>Select Semester</label>

<select name="semester" required>

<option value="">Choose Semester</option>

<option>Semester 1</option>
<option>Semester 2</option>
<option>Semester 3</option>
<option>Semester 4</option>
<option>Semester 5</option>
<option>Semester 6</option>
<option>Semester 7</option>
<option>Semester 8</option>

</select>

</div>

</div>

<div class="subject-title">

ENTER SUBJECT MARKS

</div>

<div class="form-grid">

<div class="input-box">

<label>Subject 1 Marks</label>

<input type="number"
       name="marks1"
       min="0"
       max="100"
       placeholder="Enter Marks"
       required>

</div>

<div class="input-box">

<label>Subject 2 Marks</label>

<input type="number"
       name="marks2"
       min="0"
       max="100"
       placeholder="Enter Marks"
       required>

</div>

<div class="input-box">

<label>Subject 3 Marks</label>

<input type="number"
       name="marks3"
       min="0"
       max="100"
       placeholder="Enter Marks"
       required>

</div>

<div class="input-box">

<label>Subject 4 Marks</label>

<input type="number"
       name="marks4"
       min="0"
       max="100"
       placeholder="Enter Marks"
       required>

</div>

<div class="input-box">

<label>Subject 5 Marks</label>

<input type="number"
       name="marks5"
       min="0"
       max="100"
       placeholder="Enter Marks"
       required>

</div>

</div>

<div class="button-box">

<button type="submit">

GENERATE UNIVERSITY MARKSHEET

</button>

</div>

<div class="note">

CGPA ? Grade ? Result ? Student Photo ? Watermark ? Auto Result
?? ???? ?? Generate ????

</div>

</form>

</div>

</body>
</html>