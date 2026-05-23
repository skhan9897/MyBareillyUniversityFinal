<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%

Integer id =
(Integer)session.getAttribute("receiptId");

String name =
(String)session.getAttribute("receiptName");

String email =
(String)session.getAttribute("receiptEmail");

String phone =
(String)session.getAttribute("receiptPhone");

String department =
(String)session.getAttribute("receiptDepartment");

Double paidAmount =
(Double)session.getAttribute("paidAmount");

Double remainingFees =
(Double)session.getAttribute("remainingFees");

String date =
(String)session.getAttribute("receiptDate");

%>

<!DOCTYPE html>

<html>

<head>

<title>University Fee Receipt</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
}

body{

    font-family:Arial, sans-serif;

    background:url('images/university.jpeg');

    background-size:cover;

    background-position:center;

    min-height:100vh;

    display:flex;

    justify-content:center;

    align-items:center;

    padding:40px;
}

/* MAIN RECEIPT */

.receipt-container{

    width:850px;

    background:white;

    border-radius:20px;

    overflow:hidden;

    position:relative;

    box-shadow:0 0 40px rgba(0,0,0,0.5);
}

/* WATERMARK LOGO */

.receipt-container::before{

    content:"";

    position:absolute;

    top:50%;
    left:50%;

    transform:translate(-50%, -50%);

    width:450px;
    height:450px;

    background:url('images/logo3.png');

    background-repeat:no-repeat;

    background-position:center;

    background-size:contain;

    opacity:0.08;

    z-index:1;
}

/* HEADER */

.header{

    background:linear-gradient(
        135deg,
        #001f4d,
        #003366,
        #004080
    );

    color:white;

    padding:30px;

    display:flex;

    align-items:center;

    justify-content:space-between;

    position:relative;

    z-index:2;
}

.logo-section{

    display:flex;

    align-items:center;
}

.logo-section img{

    width:90px;
    height:90px;

    object-fit:contain;

    margin-right:20px;
}

.university-name h1{

    font-size:34px;

    letter-spacing:1px;
}

.university-name p{

    font-size:15px;

    margin-top:5px;

    opacity:0.9;
}

.receipt-title{

    text-align:right;
}

.receipt-title h2{

    font-size:32px;
}

.receipt-title p{

    margin-top:5px;

    font-size:15px;
}

/* BODY */

.receipt-body{

    padding:40px;

    position:relative;

    z-index:2;
}

/* INFO TABLE */

.info-table{

    width:100%;

    border-collapse:collapse;

    margin-top:20px;
}

.info-table td{

    padding:16px;

    border:1px solid #ddd;

    font-size:18px;
}

.label{

    background:#f5f5f5;

    font-weight:bold;

    width:35%;
}

/* PAYMENT BOX */

.payment-box{

    margin-top:40px;

    border:2px solid #004080;

    border-radius:15px;

    overflow:hidden;
}

.payment-header{

    background:#004080;

    color:white;

    padding:15px;

    font-size:24px;

    text-align:center;

    font-weight:bold;
}

.payment-body{

    padding:20px;

    background:#fafafa;
}

.payment-row{

    display:flex;

    justify-content:space-between;

    padding:15px 0;

    border-bottom:1px solid #ddd;

    font-size:20px;
}

.amount{

    color:green;

    font-weight:bold;
}

.remaining{

    color:red;

    font-weight:bold;
}

/* FOOTER */

.footer{

    background:#f5f5f5;

    padding:25px;

    text-align:center;

    position:relative;

    z-index:2;
}

.footer p{

    font-size:16px;

    color:#444;

    margin-top:8px;
}

/* BUTTONS */

.button-box{

    margin-top:30px;

    text-align:center;
}

.btn{

    padding:14px 35px;

    border:none;

    border-radius:10px;

    background:#00bcd4;

    color:white;

    font-size:18px;

    cursor:pointer;

    margin:10px;

    transition:0.3s;
}

.btn:hover{

    background:#0097a7;
}

/* PRINT */

@media print{

    body{

        background:none;
    }

    .button-box{

        display:none;
    }

    .receipt-container{

        box-shadow:none;
    }
}

</style>

</head>

<body>

<div class="receipt-container">

    <!-- HEADER -->

    <div class="header">

        <div class="logo-section">

            <img src="images/logo3.png">

            <div class="university-name">

                <h1>Bareilly University</h1>

                <p>
                    Official University Fee Department
                </p>

            </div>

        </div>

        <div class="receipt-title">

            <h2>FEE RECEIPT</h2>

            <p>Official Payment Slip</p>

        </div>

    </div>

    <!-- BODY -->

    <div class="receipt-body">

        <table class="info-table">

            <tr>
                <td class="label">
                    Receipt Number
                </td>

                <td>
                    REC-<%=id%>
                </td>
            </tr>

            <tr>
                <td class="label">
                    Student ID
                </td>

                <td>
                    <%=id%>
                </td>
            </tr>

            <tr>
                <td class="label">
                    Student Name
                </td>

                <td>
                    <%=name%>
                </td>
            </tr>

            <tr>
                <td class="label">
                    Email Address
                </td>

                <td>
                    <%=email%>
                </td>
            </tr>

            <tr>
                <td class="label">
                    Phone Number
                </td>

                <td>
                    <%=phone%>
                </td>
            </tr>

            <tr>
                <td class="label">
                    Department
                </td>

                <td>
                    <%=department%>
                </td>
            </tr>

            <tr>
                <td class="label">
                    Payment Date
                </td>

                <td>
                    <%=date%>
                </td>
            </tr>

        </table>

        <!-- PAYMENT DETAILS -->

        <div class="payment-box">

            <div class="payment-header">

                PAYMENT DETAILS

            </div>

            <div class="payment-body">

                <div class="payment-row">

                    <span>
                        Paid Amount
                    </span>

                    <span class="amount">

                        ₹ <%=paidAmount%>

                    </span>

                </div>

                <div class="payment-row">

                    <span>
                        Remaining Fees
                    </span>

                    <span class="remaining">

                        ₹ <%=remainingFees%>

                    </span>

                </div>

                <div class="payment-row">

                    <span>
                        Payment Status
                    </span>

                    <span style="color:green;font-weight:bold;">

                        SUCCESSFUL

                    </span>

                </div>

            </div>

        </div>

        <!-- BUTTONS -->

        <div class="button-box">

            <button
                class="btn"
                onclick="window.print()">

                Download Receipt

            </button>

            <a href="studentDashboard.jsp">

                <button class="btn">

                    Back Dashboard

                </button>

            </a>

        </div>

    </div>

    <!-- FOOTER -->

    <div class="footer">

        <p>
            This is a computer generated official university receipt.
        </p>

        <p>
            Bareilly University © 2026
        </p>

    </div>

</div>

</body>

</html>