

<%@page import="com.university.model.Student"%>

<%
Student s = (Student) request.getAttribute("student");
%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Update Student</title>

<meta name="viewport"
content="width=device-width, initial-scale=1.0">

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:Arial;
}

body{

    min-height:100vh;

    background:
    linear-gradient(rgba(0,0,0,0.6),
    rgba(0,0,0,0.6)),

    url('images/university.jpeg');

    background-size:cover;
    background-position:center;
    background-repeat:no-repeat;

    display:flex;
}

/* =========================
SIDEBAR
========================= */

.sidebar{

    width:260px;
    background:#001f3f;
    color:white;

    padding:20px;

    position:fixed;

    top:0;
    left:0;

    height:100vh;
}

/* LOGO SECTION */

.logo-box{

    display:flex;
    align-items:center;
    gap:10px;

    margin-bottom:40px;
}

.logo-box img{

    width:55px;
    height:55px;

    border-radius:50%;
}

.logo-text{

    font-size:24px;
    font-weight:bold;
}

.logo-text span{

    color:#00d9ff;
}

/* MENU */

.menu{

    margin-top:30px;
}

.menu a{

    display:block;

    padding:14px;

    margin-top:15px;

    text-decoration:none;

    color:white;

    border-radius:10px;

    background:rgba(255,255,255,0.1);

    transition:0.3s;
}

.menu a:hover{

    background:#00bcd4;
    transform:scale(1.03);
}

/* =========================
MAIN CONTENT
========================= */

.main{

    margin-left:260px;

    width:100%;

    display:flex;
    justify-content:center;
    align-items:center;

    padding:20px;
}

/* =========================
FORM BOX
========================= */

.container{

    width:100%;
    max-width:600px;

    background:rgba(255,255,255,0.12);

    backdrop-filter:blur(12px);

    border-radius:20px;

    padding:35px;

    position:relative;

    overflow:hidden;

    box-shadow:0 0 20px rgba(0,0,0,0.4);
}

/* WATERMARK */

.watermark{

    position:absolute;

    top:50%;
    left:50%;

    transform:translate(-50%,-50%);

    opacity:0.08;

    width:300px;
}

/* TITLE */

.title{

    text-align:center;

    color:white;

    margin-bottom:30px;

    font-size:32px;

    position:relative;

    z-index:2;
}

/* FORM */

form{

    position:relative;
    z-index:2;
}

label{

    color:white;

    font-size:16px;
}

input{

    width:100%;

    padding:14px;

    border:none;

    outline:none;

    margin-top:8px;
    margin-bottom:18px;

    border-radius:10px;

    background:rgba(255,255,255,0.9);

    font-size:15px;
}

/* BUTTON */

button{

    width:100%;

    padding:15px;

    border:none;

    border-radius:12px;

    background:#00bcd4;

    color:white;

    font-size:18px;

    cursor:pointer;

    transition:0.3s;
}

button:hover{

    background:#0097a7;

    transform:scale(1.02);
}

/* =========================
RESPONSIVE
========================= */

@media(max-width:900px){

    .sidebar{

        width:100%;
        height:auto;

        position:relative;
    }

    .main{

        margin-left:0;

        padding-top:20px;
    }

    body{

        flex-direction:column;
    }
}

@media(max-width:600px){

    .container{

        padding:20px;
    }

    .title{

        font-size:24px;
    }

    .logo-text{

        font-size:20px;
    }
}

</style>

</head>

<body>

<!-- =========================
SIDEBAR
========================= -->

<div class="sidebar">

    <div class="logo-box">

        <img src="images/logo3.png">

        <div class="logo-text">

            <span>My</span> Bareilly University

        </div>

    </div>

    <div class="menu">

        <a href="dashboard.jsp">
            Dashboard
        </a>

        <a href="viewStudent.jsp">
            View Students
        </a>

        <a href="register.jsp">
            Register Student
        </a>

        <a href="StudentLogoutServlet">
            Logout
        </a>

    </div>

</div>

<!-- =========================
MAIN CONTENT
========================= -->

<div class="main">

<div class="container">

    <!-- WATERMARK -->

    <img src="images/logo3.png"
    class="watermark">

    <h2 class="title">
        Update Student
    </h2>

<form action="UpdateStudentServlet"
method="post">

<input type="hidden"
name="id"
value="<%= s.getId() %>">

<label>Name</label>

<input type="text"
name="name"
value="<%= s.getName() %>">

<label>Email</label>

<input type="email"
name="email"
value="<%= s.getEmail() %>">

<label>Phone</label>

<input type="text"
name="phone"
value="<%= s.getPhone() %>">

<label>Department</label>

<input type="text"
name="department"
value="<%= s.getDepartment() %>">

<label>Duration</label>

<input type="text"
name="duration"
value="<%= s.getDuration() %>">

<label>Fees</label>

<input type="text"
name="fees"
value="<%= s.getFees() %>">

<button type="submit">

    Update Student

</button>

</form>

</div>

</div>

</body>
</html>