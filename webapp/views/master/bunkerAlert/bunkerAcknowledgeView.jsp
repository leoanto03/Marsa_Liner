<%@ taglib uri='http://java.sun.com/jsp/jstl/core' prefix='c'%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="security"%>
<script type="text/javascript" src="js/vendor/crypto-js.js"></script>
<jsp:useBean id="date" class="java.util.Date" />
<html lang="en" data-ng-app="app" class="ng-scope">
<head>
<meta charset="utf-8">
<title>WAVES</title>
<link rel="icon" type="image/jpg" sizes="32x32" href="https://80.227.247.14:8041/MARSALINER/img/MARSALINER/favicon.jpg">
<meta name="description"
 content="app, web app, responsive, responsive layout, admin, admin panel, admin dashboard, flat, flat ui, ui kit, AngularJS, ui route, charts, widgets, components">
<meta name="viewport" content="width=device-width, initial-scale=1, maximum-scale=1">
<style>
* {
	margin: 0;
	padding: 0;
	box-sizing: border-box;
}

body {
	width: 100vw;
	height: 100vh;
	background-color: white;
	display: flex;
	align-items: center;
	justify-content: center;
	background-image:
		url('/MARSALINER/img/vessel_modification.jpg');
	background-repeat: no-repeat;
	background-size: cover;
}

.wrapper {
	width: 850px;
	padding: 45px;
	background-color: rgb(255, 255, 255, 0.65);
	display: flex;
	flex-direction: column;
	align-items: center;
	justify-content: flex-start;
	position: relative;
	bottom: 30px;
	box-shadow: 0px 0px 30px rgba(0, 0, 0, .35);
	border-radius: 5px;
}

.img-holder {
	width: 200px;
	margin-bottom: 25px;
}

.img-holder .marsa-logo {
	width: 200px;
}

.wrapper .msg-holder h1 {
	font-size: 35px;
	text-align: center;
	color: green;
	margin-bottom: 20px;
}

.wrapper .msg-holder table {
	border: 2px solid #0d9488;
	margin: auto;
	border-collapse: collapse;
}

.wrapper .msg-holder table td {
	border: 2px solid #0d9488;
}

.wrapper .msg-holder table thead tr {
	background-color: #0d9488;
}

.wrapper .msg-holder table thead td {
	font-size: 22px;
	font-weight: bold;
	color: white;
	padding: 10px 20px 10px 20px;
	text-align: center;
}

.wrapper .msg-holder table tbody tr {
	background-color: #d1d8e0;
}

.wrapper .msg-holder table tbody td {
	font-size: 18px;
	text-align: center;
	color: black;
	padding: 10px;
}
</style>
</head>
<body>
    <div class="wrapper">
        <div class="img-holder">
            <img class="marsa-logo" src="/MARSALINER/img/marsalogo.png" />
        </div>
        <div class="msg-holder">
            <h1>${msg}</h1>
            <table>
                <thead>
                    <tr>
                        <td>Sector</td>
                        <td>Voyage</td>
                        <td>Port</td>
                        <td>Arrival Date</td>
                        <td>Acknowledged Date</td>
                    </tr>
                </thead>
                <tbody>
                    <tr>
                        <td>${sectorId}</td>
                        <td>${voyageId}</td>
                        <td>${port}</td>
                        <td>${arrivalDate}</td>
                        <td>${acknowledgeDate}</td>
                    </tr>
                </tbody>
            </table>
        </div>
    </div>
</body>
</html>