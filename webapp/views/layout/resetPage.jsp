<%@ taglib uri='http://java.sun.com/jsp/jstl/core' prefix='c'%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib uri="http://www.springframework.org/security/tags"
	prefix="security"%>
<jsp:useBean id="date" class="java.util.Date" />
<html lang="en" data-ng-app="app" class="ng-scope">
<head>
<style>
#login-box {
	position: absolute;
	width: 350px;
	margin: 0 auto;
	margin-top: 5%;
	left: 50%;
	border: 1px solid #fdfdfe;
	background: #fdfdfe;
	padding: 0px 22px 0px 24px;
	border-radius: 20px 0 0 0;
	-webkit-border-radius: 20px 0 0 0;
	-moz-border-radius: 20px 0 0 0;
	border-radius: 20px 0 0 0;
	-webkit-box-shadow: 0px 1px 0px #ad392d, inset 0px 1px 0px white;
	-moz-box-shadow: 0px 1px 0px #ad392d, inset 0px 1px 0px white;
	box-shadow: 0px 1px 0px #ad392d, inset 0px 1px 0px white;
	/* box-shadow: 20px 20px 20px; */
	box-shadow: 18px 20px 56px;
	transform: translateX(-50%);
	min-height: 250px;
}

#login-box .logo .logo-caption {
	font-family: 'Poiret One', cursive;
	/* color: white; */
	text-align: center;
	margin-bottom: 0px;
}

#login-box .logo .tweak {
	color: #ff5252;
}

#login-box .controls {
	padding-top: 6px;
}

#login-box .controls input {
	border-radius: 0px;
	background: rgb(98, 96, 96);
	border: 0px;
	color: white;
	font-family: 'Nunito', sans-serif;
}

#login-box .controls input:focus {
	box-shadow: none;
}

#login-box .controls input:first-child {
	border-top-left-radius: 2px;
	border-top-right-radius: 2px;
}

#login-box .controls input:last-child {
	border-bottom-left-radius: 2px;
	border-bottom-right-radius: 2px;
}

#login-box button.btn-custom {
	border-radius: 2px;
	margin-top: 8px;
	/* background:#7b7b7b; */
	background: #ff5252;
	border-color: rgba(48, 46, 45, 1);
	color: white;
	font-family: 'Nunito', sans-serif;
}

#login-box button.btn-custom:hover {
	-webkit-transition: all 500ms ease;
	-moz-transition: all 500ms ease;
	-ms-transition: all 500ms ease;
	-o-transition: all 500ms ease;
	transition: all 500ms ease;
	background: rgba(48, 46, 45, 1);
	/* border-color: #424242; */
	border-color: #ff5252;
}

.btn-facebook {
	color: #fff;
	background-color: #3b5998;
	border-color: rgba(0, 0, 0, 0.2);
}

.btn-facebook-disabled {
	color: #fff;
	background-color: #ccc;
	border-color: rgba(0, 0, 0, 0.2);
}

#imagerepeat {
	background-image: url(/img/);
	background-repeat: repeat-x;
}

#909aa0
.up {
	text-align: right;
}

.sign div {
	display: inline-block;
	width: 50%;
	line-height: 50px;
	color: #ccc;
	font-size: 14px;
}

* {
	margin: 0;
	padding: 0;
}

.up a {
	display: block;
	background: #1f7bb6;
	text-align: center;
	height: 35px;
	line-height: 35px;
	width: 50%;
	font-size: 16px;
	text-decoration: none;
	color: #eee;
	border-bottom: solid 3px #1f7bb6;
	border-radius: 3px;
	font-weight: bold;
	margin-left: 50%;
}

.sign {
	width: 100%;
	padding: 0 5%;
	height: 50px;
	display: table;
	background: #556b8d;
}

.btn-google {
	color: #fff;
	background-color: #dd4b39;
	border-color: rgba(0, 0, 0, 0.2);
}

.btn-google-disabled {
	color: #fff;
	background-color: #ccc;
	border-color: rgba(0, 0, 0, 0.2);
}

.btn-social {
	position: relative;
	padding-left: 44px;
	text-align: left;
	white-space: nowrap;
	overflow: hidden;
	text-overflow: ellipsis;
}

.btn {
	display: inline-block;
	padding: 6px 12px;
	margin-bottom: 0;
	font-size: 14px;
	font-weight: normal;
	line-height: 1.42857143;
	text-align: center;
	white-space: nowrap;
	vertical-align: middle;
	-ms-touch-action: manipulation;
	touch-action: manipulation;
	cursor: pointer;
	-webkit-user-select: none;
	-moz-user-select: none;
	-ms-user-select: none;
	user-select: none;
	background-image: none;
	border: 1px solid transparent;
	border-radius: 4px;
}

a {
	color: #337ab7;
	text-decoration: none;
}

a {
	background-color: transparent;
}

* {
	-webkit-box-sizing: border-box;
	-moz-box-sizing: border-box;
	box-sizing: border-box;
}

.panel>.panel-heading {
	padding: 14px 10px;
}

.w3-animate-fading {
	animation: fading 5s infinite;
}
</style>
<meta charset="utf-8">
<title>WAVES</title>
<meta name="description"
	content="app, web app, responsive, responsive layout, admin, admin panel, admin dashboard, flat, flat ui, ui kit, AngularJS, ui route, charts, widgets, components">
<meta name="viewport"
	content="width=device-width, initial-scale=1, maximum-scale=1">
<link rel="icon" type="image/png" sizes="32x32" href="img/favicon.png">
<!-- <link rel="stylesheet" href="css/loginstyles.min.css" type="text/css"> -->
<%-- <%@include file="loginstyles.jsp"%> --%>
<link rel="stylesheet" href="../css/bootstrap.css" type="text/css">
<link rel="stylesheet" href="../css/font-awesome.min.css" type="text/css">
<link rel="stylesheet" href="../css/simple-line-icons.css" type="text/css">
<link rel="stylesheet" href="../css/app.css" type="text/css">
<link rel="stylesheet" href="../css/main.css" type="text/css">
<link rel="stylesheet" href="/MARSALINER/css/login-theme.css" type="text/css">
</head>

<body data-ng-controller="demoController" class="body-login-bg"
	onload="setImageSrc()">
	<section class="container animated fadeInUp">
		<div class="row" style="padding-top: 7%;">
			<div class="col-md-12 col-md-offset-3">
				<div id="login-wrapper">
					<header>
						<div style="text-align: center;">
							<strong> <c:if
									test="${not empty errMsg &&  errMsg ne 'a' }">
									<div>
										<span class="text-danger">${errMsg}</span>
									</div>
								</c:if>
							</strong>
						</div>
					</header>

					<form class="form-horizontal" role="form" action="/MARSALINER/pswdUpdate"
						method="post" id="formreset">
						<input type="hidden" name="domaininfo" id="domain_info"> <input
							type="hidden" name="macAddress" id="macAddress"> <input
							type="hidden" name="userIDN" id="userIDN" value="${userIDN}">
						<input type="hidden" name="errMsg" id="errMsg" value="${errMsg}"><input
							type="hidden" name="reTime" id="reTime" value="${reTime}">
						<div id="login-box">
							<div class="logo" align="center">
								<img height="100" width="200" class="img-responsive img-portfolio img-hover" src="/MARSALINER/img/marsalogo.png" />
							</div>

							<header>
								<div style="text-align: center;">
									<h5>
										<span style="color: black;">Enter your new password </span>
									</h5>
								</div>
							</header>
							<div class="controls">
								<input type="password" placeholder="New Password"
									class="form-control" id="newPassword" name="newPassword"
									ng-model="oldPassword" required />
								<input type="password" style="margin-top: 5px;" placeholder="Re-Type Password"
									class="form-control" id="rePassword" name="rePassword"
									ng-model="rePassword" required />
									
								<button type="submit"
									class="btn btn-default btn-block btn-custom" name="btn">Reset</button>
							</div>
							<br>
							<div class="text-center">
								<p>
									MARSALINER &copy;
									<fmt:formatDate value="${date}" pattern="yyyy" />
								</p>
							</div>
						</div>
						<div class="row" style="margin-top: -9px;"></div>

					</form>


				</div>
			</div>
		</div>
	</section>
	<!--  <script src="js/loginscripts.js"></script> -->
	<div class="backstretch "
		style="left: 0px; top: 0px; overflow: hidden; margin: 0px; padding: 0px; height: 104px; width: 100%; z-index: -999999; position: fixed;">
		<img class="w3-animate-fading" id="img1"
			style="left: 0px; top: 0px; overflow: hidden; margin: 0px; padding: 0px; height: 100%; width: 100%; z-index: -999999; position: fixed;"
			src="">
	</div>
	<!-- <script src="build/loginjs.js"></script> -->
<script src="../../../js/vendor/jquery/dist/jquery.min.js"></script>
<script src="../../../js/vendor/bootstrap/dist/js/bootstrap.min.js"></script>
<script src="../../../js/vendor/jquery-ui/jquery-ui-1.10.0.custom.min.js"></script>
<script src="../../../js/vendor/angular/angular.js"></script>
<script src="../../../js/vendor/angular/angular.ui.min.js"></script>
<script src="../../../js/vendor/ng-backstretch/ng-backstretch.js"></script>
<script src="../../../js/app/login/login.js"></script>
<%-- 	<%@include file="loginscripts.jsp"%> --%>
	<script type="text/javascript">
        var images = [];
        images[0] = "/MARSALINER/img/landing-bg.jpg";
        images[1] = "/MARSALINER/img/landing-bg.jpg";
        images[2] = "/MARSALINER/img/landing-bg.jpg";

        var tenantId = '';
        var count = 3;
        var i = 0;
        $(function() {
        });

        function startTimer() {
            setInterval(setImageSrc, 5000);
        }

        startTimer()

        function setImageSrc() {
            var img1 = document.getElementById('img1');
            if (count == 3) {
                i = 0;
                count = 2;
            } else if (count == 2) {
                i = 1;
                count = 1;
            } else if (count == 1) {
                i = 2;
                count = 3;
            }
            img1.src = images[i];
        }
    </script>
</body>
</html>