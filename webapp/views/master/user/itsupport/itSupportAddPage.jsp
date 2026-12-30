<style>
/* ============= MARSALINER IT SUPPORT - EDIT / ADD (Premium) ============= */
.its3-wrap {
	background: radial-gradient(1200px 600px at 10% -10%, #e7edf8 0%, transparent 60%),
				radial-gradient(1000px 500px at 110% 10%, #eefaf4 0%, transparent 55%),
				linear-gradient(180deg, #f3f6fc 0%, #eef2f8 100%);
	padding: 16px 18px 30px 18px;
	min-height: 100vh;
	font-family: "Segoe UI", -apple-system, BlinkMacSystemFont, Roboto, sans-serif;
}

.its3-card {
	background: #ffffff;
	border-radius: 16px;
	box-shadow: 0 10px 30px rgba(27,46,94,0.10);
	border: 1px solid rgba(230,236,244,0.7);
	overflow: hidden;
}

/* ---- Hero Header ---- */
.its3-hero {
	background: linear-gradient(120deg, #1e2a4a 0%, #2c3e67 50%, #3b5998 100%);
	color: #fff;
	padding: 22px 26px;
	position: relative;
	overflow: hidden;
}
.its3-hero::before {
	content: "";
	position: absolute; right: -60px; top: -60px;
	width: 220px; height: 220px;
	background: radial-gradient(circle, rgba(255,255,255,0.15) 0%, transparent 70%);
	border-radius: 50%;
}
.its3-hero::after {
	content: "";
	position: absolute; left: 30%; bottom: -80px;
	width: 280px; height: 280px;
	background: radial-gradient(circle, rgba(108,127,216,0.25) 0%, transparent 70%);
	border-radius: 50%;
}
.its3-hero-inner {
	position: relative; z-index: 2;
	display: flex; align-items: center; justify-content: space-between;
	flex-wrap: wrap; gap: 14px;
}
.its3-hero-title {
	display: flex; align-items: center; gap: 16px;
}
.its3-hero-icon {
	width: 54px; height: 54px; border-radius: 14px;
	background: rgba(255,255,255,0.18);
	display: inline-flex; align-items: center; justify-content: center;
	font-size: 22px;
	backdrop-filter: blur(10px);
	box-shadow: 0 6px 18px rgba(0,0,0,0.2);
}
.its3-hero-title h2 { margin: 0; font-size: 20px; font-weight: 700; letter-spacing: 0.4px; }
.its3-hero-title p  { margin: 3px 0 0 0; font-size: 12.5px; opacity: 0.85; font-weight: 500; }

.its3-hero-badges { display: flex; gap: 8px; flex-wrap: wrap; }
.its3-hero-badge {
	background: rgba(255,255,255,0.18);
	padding: 7px 14px; border-radius: 20px;
	font-size: 11.5px; font-weight: 600; letter-spacing: 0.5px;
	backdrop-filter: blur(8px);
	border: 1px solid rgba(255,255,255,0.22);
}
.its3-hero-badge.urgent {
	background: linear-gradient(135deg, #eb3349, #f45c43);
	border: none;
	box-shadow: 0 4px 12px rgba(235,51,73,0.4);
}
.its3-hero-badge.normal {
	background: linear-gradient(135deg, #11998e, #38ef7d);
	border: none;
	box-shadow: 0 4px 12px rgba(17,153,142,0.35);
}

/* ---- Sections ---- */
.its3-body { padding: 22px 26px; }

.its3-section {
	background: #fff;
	border: 1px solid #eef2f8;
	border-radius: 12px;
	margin-bottom: 18px;
	/* overflow: visible so selectivity/select2 popups are not clipped */
	overflow: visible;
	transition: box-shadow 0.25s ease;
}
.its3-section:hover { box-shadow: 0 6px 18px rgba(27,46,94,0.06); }

.its3-section-head {
	display: flex; align-items: center; justify-content: space-between;
	padding: 12px 18px;
	background: linear-gradient(135deg, #f6f8fd 0%, #eef2f8 100%);
	border-bottom: 1px solid #e6ecf4;
	border-top-left-radius: 12px;
	border-top-right-radius: 12px;
}
.its3-section-title {
	font-size: 12.5px; font-weight: 700;
	color: #2c3e67;
	text-transform: uppercase;
	letter-spacing: 1.4px;
	display: flex; align-items: center; gap: 10px;
	margin: 0;
}
.its3-section-title .its3-sec-icon {
	width: 30px; height: 30px; border-radius: 8px;
	background: linear-gradient(135deg, #6c7fd8, #3b5998);
	color: #fff;
	display: inline-flex; align-items: center; justify-content: center;
	font-size: 12px;
	box-shadow: 0 4px 10px rgba(108,127,216,0.35);
}
.its3-section-body { padding: 20px 22px 10px 22px; }

/* ---- Form styling ---- */
.its3-form .form-group { margin-bottom: 16px; }
.its3-form .control-label {
	font-size: 12px !important;
	font-weight: 700 !important;
	color: #4b5a74 !important;
	text-transform: uppercase;
	letter-spacing: 0.5px;
	padding-top: 8px !important;
}
/* scope styling to plain text-like inputs & textareas only — avoid clobbering
   selectivity / select2 / ng-bs3-datepicker internals */
.its3-form input[type="text"].form-control,
.its3-form input[type="email"].form-control,
.its3-form input[type="number"].form-control,
.its3-form textarea.form-control,
.its3-form input[type="file"].form-control {
	border-radius: 8px !important;
	border: 1.5px solid #e1e7f0 !important;
	box-shadow: none !important;
	font-size: 13px;
	background: #fafbfe;
	transition: border 0.2s ease, box-shadow 0.2s ease;
}
.its3-form input[type="text"].form-control:focus,
.its3-form input[type="email"].form-control:focus,
.its3-form input[type="number"].form-control:focus,
.its3-form textarea.form-control:focus {
	border-color: #6c7fd8 !important;
	background: #fff;
	box-shadow: 0 0 0 3px rgba(108,127,216,0.12) !important;
}
/* give selectivity / select2 / datepicker a little breathing room but do not
   fight their internal layout */
.its3-form .selectivity-single-select,
.its3-form .selectivity-multiple-input-container,
.its3-form .ui-select-container.select2,
.its3-form .input-group.date .form-control {
	font-size: 13px !important;
}
/* === premium native <select> styling === */
.its3-select {
	display: block;
	width: 100%;
	height: 36px;
	padding: 7px 32px 7px 12px;
	font-size: 13px;
	font-weight: 600;
	color: #2c3e67;
	background-color: #fafbfe;
	background-image: url("data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' width='12' height='8' viewBox='0 0 12 8'%3E%3Cpath fill='%236c7fd8' d='M6 8L0 0h12z'/%3E%3C/svg%3E");
	background-repeat: no-repeat;
	background-position: right 12px center;
	background-size: 10px 7px;
	border: 1.5px solid #e1e7f0;
	border-radius: 8px;
	-webkit-appearance: none;
	-moz-appearance: none;
	appearance: none;
	cursor: pointer;
	transition: border 0.2s ease, box-shadow 0.2s ease, background 0.2s ease;
}
.its3-select:hover { border-color: #6c7fd8; background-color: #fff; }
.its3-select:focus {
	outline: none;
	border-color: #6c7fd8;
	background-color: #fff;
	box-shadow: 0 0 0 3px rgba(108,127,216,0.15);
}
.its3-select:disabled {
	background-color: #f3f6fb;
	color: #8a94a8;
	cursor: not-allowed;
}
.its3-select option { color: #2c3e67; padding: 6px 10px; }
.its3-select option:disabled { color: #a8b1c5; }

/* === selectivity widget visibility (guaranteed in both pre/post-init states) === */
.its3-form .selectivityId {
	display: block !important;
	width: 100% !important;
	min-height: 36px !important;
	height: auto !important;
	border: 1px solid #d9e0ed !important;
	background: #fafbfe !important;
	border-radius: 8px !important;
	padding: 0 !important;
	box-sizing: border-box !important;
	position: relative;
	cursor: pointer;
	transition: border 0.2s ease, box-shadow 0.2s ease;
}
.its3-form .selectivityId:hover {
	border-color: #6c7fd8 !important;
	background: #fff !important;
}
.its3-form .selectivity-single-select {
	background: transparent !important;
	border: none !important;
	border-radius: 0 !important;
	min-height: 34px !important;
	height: 34px !important;
	padding: 7px 30px 7px 12px !important;
	box-sizing: border-box !important;
}
.its3-form .selectivity-single-result-container {
	top: 9px !important; left: 12px !important; right: 30px !important;
}
.its3-form .selectivity-caret {
	top: 13px !important; right: 12px !important;
	color: #6c7fd8 !important;
}
.its3-form .selectivityId > div > input.selectivity-single-select-input { display: none; }
.its3-form .selectivity-placeholder {
	display: block;
	min-height: 22px;
	padding: 7px 12px;
	color: #8a94a8;
	font-size: 13px;
}

/* make sure dropdown popups never get clipped */
.its3-form, .its3-body, .its3-section-body { overflow: visible !important; }
/* ui-select pill tags */
.its3-form .ui-select-bootstrap > .ui-select-match > .btn {
	min-height: 34px !important;
	text-align: left;
}
/* dropdown popup above everything (default is 1000000) */
.selectivity-dropdown,
.selectivity-backdrop { z-index: 9999999 !important; }

.its3-readonly {
	display: inline-flex;
	align-items: center;
	gap: 6px;
	padding: 7px 14px;
	background: linear-gradient(135deg, #eef2ff, #dde5ff);
	border-radius: 8px;
	color: #3b5998;
	font-weight: 700;
	font-size: 13px;
	border: 1px solid #c8d4f5;
}
.its3-readonly i { opacity: 0.7; }

.its3-required { color: #eb3349; font-weight: 700; }

/* Priority radio */
.its3-priority-group {
	display: inline-flex;
	gap: 8px;
	padding: 4px;
	background: #f3f6fb;
	border-radius: 10px;
	border: 1px solid #e1e7f0;
}
.its3-priority-group label {
	margin: 0 !important;
	padding: 6px 14px !important;
	border-radius: 7px !important;
	font-weight: 700 !important;
	font-size: 11.5px !important;
	color: #4b5a74 !important;
	letter-spacing: 0.4px;
	cursor: pointer;
	transition: all 0.2s ease;
}

/* ---- Footer / Actions ---- */
.its3-footer {
	padding: 16px 26px;
	background: linear-gradient(180deg, #f8fafc 0%, #f3f6fc 100%);
	border-top: 1px solid #eef2f8;
	display: flex; justify-content: flex-end; gap: 10px;
	flex-wrap: wrap;
}
.its3-btn {
	border-radius: 10px !important;
	padding: 9px 24px !important;
	font-weight: 700 !important;
	letter-spacing: 0.4px;
	font-size: 12.5px !important;
	border: none !important;
	transition: all 0.25s ease;
	box-shadow: 0 4px 12px rgba(0,0,0,0.12);
}
.its3-btn:hover {
	transform: translateY(-2px);
	box-shadow: 0 8px 18px rgba(0,0,0,0.18);
	filter: brightness(1.05);
}
.its3-btn i { margin-right: 6px; }
.its3-btn-success { background: linear-gradient(135deg, #11998e, #38ef7d) !important; color:#fff !important; }
.its3-btn-danger  { background: linear-gradient(135deg, #eb3349, #f45c43) !important; color:#fff !important; }

/* ---- Attachment styling ---- */
.its3-attach-box {
	background: #fafbfe;
	border: 2px dashed #c8d4f5;
	border-radius: 10px;
	padding: 14px;
}
.its3-attach-list { display: flex; flex-wrap: wrap; gap: 8px; margin-top: 10px; }
.its3-attach-item {
	background: #fff;
	border: 1px solid #e1e7f0;
	border-radius: 8px;
	padding: 6px 12px;
	display: inline-flex;
	align-items: center;
	gap: 8px;
	font-size: 12px;
	color: #2c3e67;
	transition: all 0.2s ease;
}
.its3-attach-item:hover { box-shadow: 0 4px 10px rgba(27,46,94,0.1); transform: translateY(-1px); }
.its3-attach-item a { color: #11998e; font-weight: 700; text-decoration: none; }
.its3-attach-item i { color: #6c7fd8; }
.its3-attach-del {
	background: #fde7e7 !important;
	border: none !important;
	color: #eb3349 !important;
	border-radius: 5px !important;
	padding: 2px 6px !important;
	transition: all 0.2s ease;
}
.its3-attach-del:hover { background: #f9cece !important; transform: scale(1.1); }

/* ---- Remarks history ---- */
.its3-remarks-history {
	background: linear-gradient(180deg, #fafbfe 0%, #f3f6fc 100%);
	border: 1px solid #e6ecf4;
	border-left: 4px solid #6c7fd8;
	border-radius: 10px;
	padding: 12px 16px;
	max-height: 180px;
	overflow-y: auto;
	margin-bottom: 10px;
	font-size: 12.5px;
	color: #2c3e67;
	line-height: 1.6;
}

/* ---- Issue popup tooltip ---- */
.multiselect { width: 244px !important; }
.issue-relative { position: relative; }
.issue-tooltip-box {
	position: absolute;
	top: -8px;
	left: 100%;
	margin-left: 15px;
	width: 350px;
	background: #ffffff;
	border: 2px solid #eb3349;
	border-radius: 10px;
	padding: 15px;
	box-shadow: 0 10px 25px rgba(0,0,0,0.2);
	z-index: 9999;
}
.issue-tooltip-box::before {
	content: "";
	position: absolute;
	top: 15px; left: -10px;
	border-width: 10px; border-style: solid;
	border-color: transparent #eb3349 transparent transparent;
}
.tooltip-header {
	font-weight: 700; color: #eb3349;
	margin-bottom: 10px; position: relative;
	font-size: 13px; letter-spacing: 0.3px;
}
.close-btn {
	position: absolute; right: 0; top: 0;
	cursor: pointer; font-weight: bold;
}
.tooltip-body ul { padding-left: 18px; margin: 0; }
.tooltip-body li { margin-bottom: 6px; font-size: 12.5px; color: #2c3e67; }

/* Responsive */
@media (max-width: 768px) {
	.its3-body { padding: 16px 14px; }
	.its3-section-body { padding: 14px; }
}

/* Fade-in entrance */
@keyframes its3FadeIn {
	from { opacity: 0; transform: translateY(8px); }
	to   { opacity: 1; transform: translateY(0); }
}
.its3-card, .its3-section { animation: its3FadeIn 0.35s ease; }


.access-modal-overlay { position:fixed; top:0; left:0; right:0; bottom:0; background:rgba(15,23,32,.55); z-index:10000; display:flex; align-items:flex-start; justify-content:center; padding:40px 15px; overflow-y:auto; }
.access-modal-content { background:#fff; border-radius:10px; box-shadow:0 20px 60px rgba(0,0,0,.35); width:480px; max-width:95%; }
.worklog-modal { width:92%; max-width:1000px; padding:0; }
.worklog-modal .modal-title-custom { padding:20px 28px 16px; border-bottom:1px solid #edf0f3; }
.worklog-modal .modal-title-custom h3 { margin:0; font-size:21px; font-weight:600; color:#2f3b47; }
.worklog-modal .wl-body { padding:18px 28px 6px; max-height:62vh; overflow-y:auto; }
.worklog-modal .wl-add { background:#27ae60; border:none; color:#fff; font-weight:600; padding:9px 18px; border-radius:6px; font-size:13px; }
.worklog-modal .wl-add:hover { background:#229954; }
.worklog-modal table.wl-table { width:100%; border-collapse:separate; border-spacing:0; margin-top:14px; border:1px solid #e6eaef; border-radius:8px; overflow:hidden; }
.worklog-modal .wl-table th { background:#f6f8fa; color:#64748b; font-weight:600; font-size:11.5px; text-transform:uppercase; letter-spacing:.4px; padding:11px 12px; border-bottom:1px solid #e6eaef; text-align:left; }
.worklog-modal .wl-table td { padding:9px 12px; border-bottom:1px solid #f0f2f5; vertical-align:middle; font-size:13px; }
.worklog-modal .wl-table tbody tr:hover { background:#fbfcfd; }
.worklog-modal .wl-table input, .worklog-modal .wl-table select, .worklog-modal .wl-table textarea { width:100%; box-sizing:border-box; font-size:13px; height:36px; padding:6px 10px; border:1px solid #d7dde4; border-radius:6px; background:#fff; color:#2f3b47; }
.worklog-modal .wl-table textarea { height:auto; min-height:54px; resize:vertical; }
.worklog-modal .wl-table .input-group, .worklog-modal .wl-table .input-group .form-control { width:100%; }
.worklog-modal .wl-srno { text-align:center; font-weight:600; color:#64748b; }
.worklog-modal .wl-num input { text-align:center; }
.worklog-modal .wl-del { background:#ef5350; border:none; color:#fff; width:34px; height:34px; border-radius:6px; }
.worklog-modal .wl-del:hover { background:#e53935; }
.worklog-modal .wl-table tfoot th { background:#f6f8fa; font-size:14px; font-weight:700; color:#2f3b47; padding:13px 12px; border-top:2px solid #e6eaef; }
.worklog-modal .wl-total-label { text-align:right; }
.worklog-modal .modal-footer-btns { padding:16px 28px 22px; border-top:1px solid #edf0f3; text-align:center; margin-top:8px; }
.worklog-modal .modal-footer-btns .btn { padding:9px 22px; font-weight:600; border-radius:6px; }


.rca-modal { width:94%; max-width:1050px; padding:0; }
.rca-modal .modal-title-custom { padding:20px 28px 16px; border-bottom:1px solid #edf0f3; }
.rca-modal .modal-title-custom h3 { margin:0; font-size:20px; font-weight:600; color:#2f3b47; }
.rca-modal .rca-body { padding:18px 28px 6px; max-height:68vh; overflow-y:auto; }
.rca-modal .rca-hint { font-size:12px; color:#8a6d3b; background:#fcf8e3; border:1px solid #faebcc; border-radius:6px; padding:8px 12px; margin-bottom:14px; }
.rca-grid { display:grid; grid-template-columns:1fr 1fr; gap:12px 22px; }
.rca-grid .rca-full { grid-column:1 / -1; }
.rca-field label { display:block; font-size:11.5px; font-weight:600; color:#64748b; margin-bottom:4px; text-transform:uppercase; letter-spacing:.3px; }
.rca-field input[type=text], .rca-field input[type=number], .rca-field select, .rca-field textarea { width:100%; box-sizing:border-box; font-size:13px; padding:7px 10px; border:1px solid #d7dde4; border-radius:6px; background:#fff; color:#2f3b47; }
.rca-field textarea { resize:vertical; font-family:inherit; }
.rca-modal .modal-footer-btns { padding:16px 28px 22px; border-top:1px solid #edf0f3; text-align:center; margin-top:8px; }
.rca-modal .modal-footer-btns .btn { padding:9px 22px; font-weight:600; border-radius:6px; }

</style>

<html>
<head>
	<script type="text/javascript" src="js/vendor/ng-ckeditor/ckeditor.js"></script>
	<script src="js/app/general/directives/smartCkEditor.js"></script>
	<script>
		CKEDITOR.replace('editor1');
	</script>
</head>

<body>

<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<security:authentication var="user" property="principal" />

<div class="wrapper-md its3-wrap">
	<div class="panel panel-default panel-default-form its3-card">

		<!-- retain system breadcrumb/back -->
		<%@include file="/views/layout/panel-header-form.jsp"%>

		<input type="hidden" id="userId" value="${user.userId}">
		<input type="hidden" id="userName" value="${user.username}">

		<!-- Hero header -->
		<div class="its3-hero">
			<div class="its3-hero-inner">
				<div class="its3-hero-title">
					<div class="its3-hero-icon">
						<i class="fa fa-ticket" ng-if="!edit"></i>
						<i class="fa fa-pencil-square-o" ng-if="edit"></i>
					</div>
					<div>
						<h2 ng-if="!edit">Raise a New IT Support Ticket</h2>
						<h2 ng-if="edit">Edit IT Support Ticket</h2>
						<p ng-if="!edit">Provide clear issue details so the support team can act quickly.</p>
						<p ng-if="edit">Update ticket information, status or remarks.</p>
					</div>
				</div>
				<div class="its3-hero-badges">
					<div class="its3-hero-badge" ng-if="!edit">
						<i class="fa fa-plus-circle"></i> New Ticket
					</div>
					<div class="its3-hero-badge" ng-if="edit">
						<i class="fa fa-hashtag"></i> {{itSupport.ticketNumber}}
					</div>
					<div class="its3-hero-badge normal" ng-if="itSupport.issueFlag === 'NORMAL'">
						<i class="fa fa-circle"></i> Normal
					</div>
					<div class="its3-hero-badge urgent" ng-if="itSupport.issueFlag === 'URGENT'">
						<i class="fa fa-exclamation-triangle"></i> Urgent
					</div>
				</div>
			</div>
		</div>

		<div role="content">
			<div class="widget-body">
				<form class="form-horizontal its3-form" name="ITSupportForm">

					<div class="its3-body">

						<!-- ===== Requester Info ===== -->
						<div class="its3-section">
							<div class="its3-section-head">
								<h4 class="its3-section-title">
									<span class="its3-sec-icon"><i class="fa fa-user"></i></span>
									Requester Information
								</h4>
							</div>
							<div class="its3-section-body">
								<div class="row">
									<div class="col-md-6">
										<div class="form-group" ng-if="userId != 'M001'">
											<label class="col-md-5 control-label">Raised By</label>
											<div class="col-md-7" ng-if="!edit">
												<span class="its3-readonly"><i class="fa fa-user-circle-o"></i>{{userId}} - {{userName}}</span>
											</div>
											<div class="col-md-7" ng-if="edit">
												<span class="its3-readonly"><i class="fa fa-user-circle-o"></i>{{itSupport.raisedByDisplay || formatEmployee(itSupport.raisedBy) || itSupport.raisedBy}}</span>
											</div>
										</div>

										<div class="form-group" ng-if="userId == 'M001'">
											<div ng-if="!edit">
												<label class="col-md-5 control-label">Raised By <span class="its3-required">*</span></label>
												<div class="col-md-7">
													<select
														class="its3-select"
														ng-model="itSupport.raisedBy"
														name="raisedBy"
														id="raisedBy"
														friendly-name="Raised By"
														form-name="ITSupportForm"
														ng-options="emp.id as emp.text for emp in employeeMasterList"
														validation="required"
														required
													>
														<option value="">-- Select Employee --</option>
													</select>
												</div>
											</div>
											<div ng-if="edit">
												<label class="col-md-5 control-label">Raised By</label>
												<div class="col-md-7">
													<span class="its3-readonly"><i class="fa fa-user-circle-o"></i>{{itSupport.raisedByDisplay || formatEmployee(itSupport.raisedBy) || itSupport.raisedBy}}</span>
												</div>
											</div>
										</div>

										<div class="form-group" ng-if="edit">
											<label class="col-md-5 control-label">Ticket Number</label>
											<div class="col-md-7">
												<span class="its3-readonly"><i class="fa fa-hashtag"></i>{{itSupport.ticketNumber}}</span>
											</div>
										</div>
									</div>

									<div class="col-md-6">
										<div class="form-group">
											<label class="col-md-5 control-label">Request Date</label>
											<div class="col-md-7">
												<input type="text" class="form-control input-sm"
													name="requestDate" id="date"
													ng-model="itSupport.requestDate" disabled="disabled">
											</div>
										</div>

										<div class="form-group">
											<label class="col-md-5 control-label">Priority</label>
											<div class="col-md-7">
												<div class="its3-priority-group">
													<div class="radio radio-inline" style="margin:0;">
														<label class="i-checks">
															<input type="radio" class="radiobox style-0" id="normal"
																data-ng-model="itSupport.issueFlag" value="NORMAL"
																property="itSupport.issueFlag" name="normal">
															<i></i> NORMAL
														</label>
													</div>
													<div class="radio radio-inline" style="margin:0;">
														<label class="i-checks">
															<input type="radio" class="radiobox style-0" id="urgent"
																property="itSupport.issueFlag" name="urgent"
																data-ng-model="itSupport.issueFlag" value="URGENT">
															<i></i> URGENT
														</label>
													</div>
												</div>
											</div>
										</div>

										<div class="form-group">
											<label class="col-md-5 control-label">Required Completion <span class="its3-required"> *</span></label>
											<div class="col-md-7">
												<ng-bs3-datepicker data-ng-model="itSupport.timelineDateComplete"
													date-format="DD/MM/YYYY " form-name="ITSupportForm"
													name="Date" id="timelineDateComplete" validation="required"
													friendly-name="Required Completion" form-name="TenderCalenderForm" />
											</div>
										</div>
									</div>
								</div>

								<div class="row">
									<div class="col-md-12">
										<div class="form-group">
											<label class="col-md-2 control-label" style="padding-left:15px;">Additional CC Email</label>
											<div class="col-md-10">
												<ui-select multiple
													   ng-model="itSupport.addCCEmails"
													   tagging="tagTransform"
													   tagging-label="(new email)"
													   search-enabled="searchEnabled"
													   form-name="ITSupportForm"
													   id="addCCEmails"
													   friendly-name="Additional CC Email"
													   on-select="onCCSelect($item)"
													   theme="select2"
													   name="Additional CC Email"
													   style="width: 100%; max-width: 600px;">
													<ui-select-match placeholder="Select or type email...">
														{{$item.id}}
													</ui-select-match>
													<ui-select-choices repeat="r.id as r in additionalCCMailList | filter: $select.search">
														<div ng-bind-html="r.id | highlight: $select.search"></div>
													</ui-select-choices>
												</ui-select>
											</div>
										</div>
									</div>
								</div>
							</div>
						</div>

						<!-- ===== Issue Details ===== -->
						<div class="its3-section">
							<div class="its3-section-head">
								<h4 class="its3-section-title">
									<span class="its3-sec-icon"><i class="fa fa-bug"></i></span>
									Issue Details
								</h4>
							</div>
							<div class="its3-section-body">
								<div class="row">
									<div class="col-md-6">
										<div class="form-group">
											<label class="col-md-5 control-label">Module <span class="its3-required">*</span></label>
											<div class="col-md-7">
												<select
													class="its3-select"
													ng-model="itSupport.module"
													name="Module"
													ng-options="opt.id as opt.text for opt in moduleList"
											friendly-name="Module"
											form-name="ITSupportForm"
											validation="required"
													required
												>
													<option value="">-- Select Module --</option>
												</select>
											</div>
										</div>

										<div class="form-group issue-type-wrapper">
											<label class="col-md-5 control-label">Issue Type <span class="its3-required">*</span></label>
											<div class="col-md-7 issue-relative">
												<select
													class="its3-select"
													ng-model="itSupport.issueType"
													name="Issue Type"
													ng-options="opt.id as opt.text for opt in issueTypeList"
											friendly-name="Issue Type"
											form-name="ITSupportForm"
											validation="required"
													required
												>
													<option value="">-- Select Issue Type --</option>
												</select>

												<div class="issue-tooltip-box" ng-show="showIssuePopup">
													<div class="tooltip-header">
														This will comprise services like below
														<span class="close-btn" ng-click="showIssuePopup=false"><b>X</b></span>
													</div>
													<div class="tooltip-body">
														<ul>
															<li ng-repeat="item in popupItems">{{item}}</li>
														</ul>
													</div>
												</div>
											</div>
										</div>
									</div>

									<div class="col-md-6">
										<div class="form-group">
											<label class="col-md-5 control-label">Ticket Type <span class="its3-required">*</span></label>
											<div class="col-md-7">
												<select
													class="its3-select"
													ng-model="itSupport.modeofReq"
													name="Ticket Type"
													ng-options="opt.id as opt.text for opt in ticketTypeList"
											friendly-name="Ticket Type"
											form-name="ITSupportForm"
											validation="required"
													required
												>
													<option value="">-- Select Ticket Type --</option>
												</select>
											</div>
										</div>
									</div>
								</div>

								<div class="row">
									<div class="col-md-12">
										<div class="form-group">
											<label class="col-md-2 control-label" style="padding-left:15px;">Subject <span class="its3-required">*</span></label>
											<div class="col-md-10">
												<input type="text" class="form-control input-sm" friendly-name="Subject" form-name="ITSupportForm"
													name="Subject" message-id="Subject"
													id="subject" ng-model="itSupport.subject" validation="required"
													placeholder="Enter a concise subject for this ticket...">
											</div>
										</div>
									</div>
								</div>

								<div class="row">
									<div class="col-md-12">
										<div class="form-group">
											<label class="col-md-2 control-label" style="padding-left:15px;">Description <span class="its3-required">*</span></label>
											<div class="col-md-10">
												<div class="btn-toolbar" data-role="editor-option" data-target="#editor">
													<textarea cols="100" id="editor1" name="editor1" rows="20"
														data-ng-model="itSupport.description" data-message-id="description"></textarea>
												</div>
											</div>
										</div>
									</div>
								</div>
							</div>
						</div>

						<!-- ===== Assignment & Status ===== -->
						<div class="its3-section">
							<div class="its3-section-head">
								<h4 class="its3-section-title">
									<span class="its3-sec-icon"><i class="fa fa-users"></i></span>
									Assignment &amp; Status
								</h4>
							</div>
							<div class="its3-section-body">
								<div class="row">
									<div class="col-md-6">
										<div class="form-group">
											<label class="col-md-5 control-label" ng-if="!superUserFlag">
												Super User <span class="its3-required">*</span>
											</label>
											<label class="col-md-5 control-label" ng-if="superUserFlag">
												Assigned Super User <span class="its3-required">*</span>
											</label>

											<div class="col-md-7" ng-if="!showAssignedSupport">
												<select
													class="its3-select"
													ng-model="itSupport.assignedTo"
													name="AssignedTo"
													ng-options="opt.id as opt.text for opt in teamListNM"
											friendly-name="Super User"
											form-name="ITSupportForm"
											validation="required"
													required
												>
													<option value="">-- Select Super User --</option>
												</select>
											</div>
											<div class="col-md-7" ng-if="showAssignedSupport">
												<select
													class="its3-select"
													ng-model="itSupport.assignedTo"
													name="AssignedTo"
													ng-options="opt.id as opt.text for opt in teamList"
											friendly-name="Super User"
											form-name="ITSupportForm"
											validation="required"
													required
												>
													<option value="">-- Select Super User --</option>
												</select>
											</div>
										</div>

										<div class="form-group">
											<label class="col-md-5 control-label">Assigned to Support</label>
											<div class="col-md-7" ng-if="!showAssignedSupport">
												<select
													class="its3-select"
													ng-model="itSupport.assignedToSupportTeam"
													name="assignedToSupportTeam"
													ng-options="opt.id as opt.text for opt in supportTeamUserList"
													disabled
												>
													<option value="">-- Select Support User --</option>
												</select>
											</div>
											<div class="col-md-7" ng-if="showAssignedSupport">
												<select
													class="its3-select"
													ng-model="itSupport.assignedToSupportTeam"
													name="assignedToSupportTeam"
													ng-options="opt.id as opt.text for opt in supportTeamUserList"
												>
													<option value="">-- Select Support User --</option>
												</select>
											</div>
										</div>
									</div>

									<div class="col-md-6">
										<div class="form-group">
											<label class="col-md-5 control-label">Status</label>
											<div class="col-md-7" ng-if="!edit">
												<select
													class="its3-select"
													ng-model="itSupport.status"
													name="Status"
													ng-options="opt.id as opt.text for opt in statusListNonEditable"
												>
												</select>
											</div>
											<div class="col-md-7" ng-if="!statusenable && edit">
												<select
													class="its3-select"
													ng-model="itSupport.status"
													name="Status"
													ng-options="opt.id as opt.text for opt in statusListEditable"
												>
													<option value="">-- Select Status --</option>
												</select>
											</div>
											<div class="col-md-7" ng-if="edit && statusenable">
												<select
													class="its3-select"
													ng-model="itSupport.status"
													name="Status"
													ng-options="opt.id as opt.text disable when opt.disabled for opt in statusListAgent"
													ng-disabled="isAgent"
												>
													<option value="">-- Select Status --</option>
												</select>
											</div>
										</div>

										<div class="form-group" ng-if="userId == 'M001'">
											<label class="col-md-5 control-label">Time taken to complete</label>
											<div class="col-md-7">
												<div style="display: flex; gap: 8px; align-items: center;">
													<div class="input-group" style="width: 100px;">
														<input type="number" class="form-control input-sm" ng-model="itSupport.timeTakenDays" placeholder="D" disabled />
													</div>
													<div class="input-group" style="width: 100px;">
														<input type="number" class="form-control input-sm" ng-model="itSupport.timeTakenHours" placeholder="Hr" disabled />
													</div>
													<button type="button" class="btn its3-btn its3-btn-success" style="padding:6px 12px !important;" ng-click="openWorklogModal()" title="Add / edit time sheet">
														<i class="fa fa-list"></i> Sheet
													</button>
												</div>
											</div>
										</div>

										<!-- RCA form trigger - shown via isRcaApplicable(): E001 / (Technical Issue | Report an Issue) / Waiting for User Confirmation -->
										<div class="form-group" ng-if="isRcaApplicable()">
											<label class="col-md-5 control-label">Root Cause Analysis (RCA)</label>
											<div class="col-md-7">
												<button type="button" class="btn btn-warning input-sm" ng-click="openRcaModal()" title="Fill / edit RCA form"><i class="fa fa-file-text-o"></i> RCA Form</button>
												<span ng-if="itSupport.rcaForm.rcaId" style="margin-left:10px;color:#27ae60;font-weight:600;"><i class="fa fa-check-circle"></i> Captured</span>
											</div>
										</div>

										<div class="form-group">
											<label class="col-md-5 control-label">First Status Change</label>
											<div class="col-md-7">
												<ng-bs3-datepicker data-ng-model="itSupport.firstStatusDate"
													id="firstStatusDate" name="firstStatusDate"
													friendly-name="firstStatusDate" />
											</div>
										</div>
										<div class="form-group">
											<label class="col-md-5 control-label">Second Status Change</label>
											<div class="col-md-7">
												<ng-bs3-datepicker data-ng-model="itSupport.secondStatusDate"
													id="secondStatusDate" name="secondStatusDate"
													friendly-name="secondStatusDate" />
											</div>
										</div>
										<div class="form-group">
											<label class="col-md-5 control-label">Third Status Change</label>
											<div class="col-md-7">
												<ng-bs3-datepicker data-ng-model="itSupport.thirdStatusDate"
													id="thirdStatusDate" name="thirdStatusDate"
													friendly-name="thirdStatusDate" />
											</div>
										</div>
									</div>
								</div>
							</div>
						</div>

						<!-- ===== Remarks & Resolution ===== -->
						<div class="its3-section">
							<div class="its3-section-head">
								<h4 class="its3-section-title">
									<span class="its3-sec-icon"><i class="fa fa-comments"></i></span>
									Remarks &amp; Resolution
								</h4>
							</div>
							<div class="its3-section-body">
								<div class="row">
									<div class="col-md-12">
										<div class="form-group">
											<label class="col-md-2 control-label" style="padding-left:15px;">Remarks</label>
											<div class="col-md-10" ng-if="edit">
												<div class="its3-remarks-history" contenteditable="false" id="exremark"></div>
												<textarea class="form-control" rows="3" form-name="ITSupportForm"
													ng-model="itSupport.remarks"
													placeholder="Add a new remark..."></textarea>
											</div>
											<div class="col-md-10" ng-if="!edit">
												<textarea class="form-control" rows="3" form-name="ITSupportForm"
													ng-model="itSupport.remarks"
													placeholder="Enter remarks..."></textarea>
											</div>
										</div>
									</div>
								</div>

								<div class="row" ng-if="edit && statusenable">
									<div class="col-md-12">
										<div class="form-group">
											<label class="col-md-2 control-label" style="padding-left:15px;">Reason &amp; Fix Applied <span class="its3-required">*</span></label>
											<div class="col-md-10">
												<textarea class="form-control" rows="3"
													name="fixreason" form-name="ITSupportForm" friendly-name="Reason and Fix Applied"
													ng-model="itSupport.fixReason" validation="required" maxlength="1000"
													placeholder="Describe the root cause and the fix applied..."></textarea>
											</div>
										</div>
									</div>
								</div>
							</div>
						</div>

						<!-- ===== Attachments ===== -->
						<div class="its3-section">
							<div class="its3-section-head">
								<h4 class="its3-section-title">
									<span class="its3-sec-icon"><i class="fa fa-paperclip"></i></span>
									Attachments
								</h4>
							</div>
							<div class="its3-section-body">
								<div class="row">
									<div class="col-md-12">
										<div class="its3-attach-box">
											<div class="row">
												<div class="col-md-9">
													<input type="file" class="form-control" name="csaLogo"
														id="csaLogo" friendly-name="csaLogo" data-ng-model="itSupport.csaLogo"
														onchange="angular.element(this).scope().uploadFile(this)" multiple />
												</div>
												<div class="col-md-3" style="text-align:right;">
													<button class="btn its3-btn its3-btn-success" type="button" ng-click="addImage()">
														<i class="fa fa-plus"></i>Add
													</button>
												</div>
											</div>

											<div class="its3-attach-list" ng-if="csalogoFiles && csalogoFiles.length">
												<div ng-repeat="(tIndex, filelist) in csalogoFiles">
													<!-- EDIT MODE -->
													<div ng-if="edit && filelist.filename">
														<span class="its3-attach-item" ng-if="!filelist.isNew">
															<i class="fa fa-file-o"></i>
															<a href="asset/{{filelist.filename}}" download="{{filelist.filename}}">
																{{filelist.filename}}
															</a>
														</span>
														<span class="its3-attach-item" ng-if="filelist.isNew">
															<i class="fa fa-file-o"></i>
															<span style="color:#11998e; font-weight:700;">{{filelist.filename}}</span>
															<button class="its3-attach-del" type="button"
																	ng-click="deleteuploadfiles1(filelist.filename)"
																	title="Delete file">
																<i class="fa fa-trash-o"></i>
															</button>
														</span>
													</div>
													<!-- NON-EDIT MODE -->
													<div ng-if="!edit && filelist.filename">
														<span class="its3-attach-item">
															<i class="fa fa-file-o"></i>
															<a href="asset/{{filelist.filename}}" download="{{filelist.filename}}">
																{{filelist.filename}}
															</a>
															<button class="its3-attach-del" type="button"
																	ng-click="deleteuploadfiles(filelist.filename)"
																	title="Delete file">
																<i class="fa fa-trash-o"></i>
															</button>
														</span>
													</div>
												</div>
											</div>
										</div>
									</div>
								</div>
							</div>
						</div>

					</div>

					<!-- Footer -->
					<div class="its3-footer">
						<button class="btn its3-btn its3-btn-danger" type="reset" ng-click="cancel()">
							<i class="fa fa-close"></i>Cancel
						</button>
						<button class="btn its3-btn its3-btn-success" type="button"
								data-ng-click="SaveWithUpload(ITSupportForm)"
								data-ng-if="!edit" ng-disabled="check1">
							<i class="fa fa-save"></i>Save Ticket
						</button>
						<button class="btn its3-btn its3-btn-success" type="button"
								data-ng-click="updateWithUpload(ITSupportForm)" data-ng-if="edit" ng-disabled="check1">
							<i class="fa fa-save"></i>Update Ticket
						</button>
					</div>
				</form>
			</div>
		</div>
	</div>
</div>
<div class="access-modal-overlay" ng-if="userId == 'M001' && showWorklogModal" style="position: fixed; top: 0; left: 0; width: 100%; height: 100%; background: rgba(0,0,0,0.6); z-index: 9999; display: flex; align-items: center; justify-content: center;">
<div class="access-modal-content worklog-modal" style="background: #fff; padding: 25px; border-radius: 12px; width: 1050px; max-height: 90vh; overflow-y: auto; box-shadow: 0 10px 40px rgba(0,0,0,0.35);">
        <div class="modal-title-custom" style="border-bottom: 1px solid #eee; padding-bottom: 10px; margin-bottom: 15px;">
            <h3 style="margin: 0; color:#2c3e67; font-weight:700;"><i class="fa fa-list" style="color:#6c7fd8;"></i> Time Sheet</h3>
        </div>
        <div class="wl-body">
            <button type="button" class="btn its3-btn its3-btn-success" style="margin-bottom: 10px;" ng-click="addWorklogRow()"><i class="fa fa-plus"></i> Add Row</button>
            <table class="table table-bordered" style="font-size:12px;">
                <thead style="background: #f4f4f4;">
                   <tr>
                        <th style="width:50px; text-align:center;">Sr</th>
                        <th style="width:180px;">Date</th>
                        <th style="width:250px;">Developer</th>
                        <th>Task Description</th>
                        <th style="width:90px; text-align:center;">Days</th>
                        <th style="width:90px; text-align:center;">Hours</th>
                        <th style="width:60px; text-align:center;">Act</th>
                    </tr>
                </thead>
                <tbody>
                    <tr ng-repeat="row in itSupport.worklogRows">
                        <td style="vertical-align: middle; text-align:center;">{{$index + 1}}</td>
                        <td><ng-bs3-datepicker data-ng-model="row.workDate" date-format="DD/MM/YYYY" name="wdate{{$index}}" id="wdate{{$index}}" /></td>
                        <td><select class="form-control input-sm" ng-model="row.developer" ng-options="opt.id as opt.text for opt in supportTeamUserList"></select></td>
                        <td><textarea class="form-control input-sm" rows="2" ng-model="row.taskDescription"></textarea></td>
                        <td><input type="number" class="form-control input-sm" min="0" ng-model="row.workDays" /></td>
                        <td><input type="number" class="form-control input-sm" min="0" step="any" ng-model="row.workHours" /></td>
                        <td style="vertical-align: middle; text-align:center;"><button type="button" class="its3-attach-del" ng-click="removeWorklogRow($index)"><i class="fa fa-trash"></i></button></td>
                    </tr>
                </tbody>
                <tfoot>
                    <tr style="font-weight: bold; background: #fafafa;">
                        <td colspan="4" style="text-align: right;">Total</td>
                        <td style="text-align:center; color:#11998e;">{{worklogTotalDays()}}</td>
                        <td style="text-align:center; color:#11998e;">{{worklogTotalHours()}}</td>
                        <td></td>
                    </tr>
                </tfoot>
            </table>
        </div>
        <div style="text-align: right; margin-top: 15px; border-top: 1px solid #eee; padding-top: 15px;">
            <button class="btn its3-btn its3-btn-success" type="button" ng-click="saveWorklog()"><i class="fa fa-save"></i> Save Sheet</button>
            <button class="btn its3-btn its3-btn-danger" type="button" ng-click="closeWorklogModal()" style="margin-left:10px;"><i class="fa fa-close"></i> Close</button>
        </div>
    </div>
</div>

					<!-- RCA MODAL POPUP (E001 / Technical Issue / Waiting for User Confirmation) -->
					<div class="access-modal-overlay" ng-if="userId == 'M001' && showRcaModal">
						<div class="access-modal-content rca-modal">
							<div class="modal-title-custom">
								<h3><i class="fa fa-file-text-o"></i> Root Cause Analysis (RCA) - {{itSupport.ticketNumber}}</h3>
							</div>
							<div class="rca-body">
								<div class="rca-hint"><i class="fa fa-info-circle"></i> Fill the RCA and click <b>Save RCA</b>, then click <b>Update</b> on the ticket to persist the changes.</div>
								<div class="rca-grid">
									<div class="rca-field">
										<label>Date</label>
										<ng-bs3-datepicker data-ng-model="itSupport.rcaForm.rcaDate" date-format="DD/MM/YYYY" name="rcaDate" id="rcaDate" />
									</div>
									<div class="rca-field">
										<label>Issue Reported Date</label>
										<ng-bs3-datepicker data-ng-model="itSupport.rcaForm.issueReportedDate" date-format="DD/MM/YYYY" name="rcaIssueReportedDate" id="rcaIssueReportedDate" />
									</div>
									<div class="rca-field">
										<label>Mode</label>
										<input type="text" ng-model="itSupport.rcaForm.mode" />
									</div>
									<div class="rca-field">
										<label>Ticket Number</label>
										<input type="text" ng-model="itSupport.rcaForm.ticketNumber" readonly />
									</div>
									<div class="rca-field rca-full">
										<label>Issue Description <span style="color:red;">*</span></label>
										<textarea rows="2" ng-model="itSupport.rcaForm.issueDescription"></textarea>
									</div>
									<div class="rca-field">
										<label>Last Code Committed Developer <span style="color:red;">*</span></label>
										<select ng-model="itSupport.rcaForm.lastCommittedDeveloper" ng-options="opt.id as opt.text for opt in supportTeamUserList"><option value="">--Select--</option></select>
									</div>
									<div class="rca-field">
										<label>Last Committed Date <span style="color:red;">*</span></label>
										<ng-bs3-datepicker data-ng-model="itSupport.rcaForm.lastCommittedDate" date-format="DD/MM/YYYY" name="rcaLastCommittedDate" id="rcaLastCommittedDate" />
									</div>
									<div class="rca-field rca-full">
										<label>Root Cause / Reason for the issue <span style="color:red;">*</span></label>
										<textarea rows="3" ng-model="itSupport.rcaForm.rootCause"></textarea>
									</div>
									<div class="rca-field">
										<label>Issue Fixed By <span style="color:red;">*</span></label>
										<select ng-model="itSupport.rcaForm.issueFixedBy" ng-options="opt.id as opt.text for opt in supportTeamUserList" ng-disabled="true" title="Auto-filled from Assigned to Support"><option value="">--Select--</option></select>
									</div>
									<div class="rca-field">
										<label>Issue Fixed Date <span style="color:red;">*</span></label>
										<ng-bs3-datepicker data-ng-model="itSupport.rcaForm.issueFixedDate" date-format="DD/MM/YYYY" name="rcaIssueFixedDate" id="rcaIssueFixedDate" />
									</div>
									<div class="rca-field">
										<label>How many hours effort <span style="color:red;">*</span></label>
										<input type="number" min="0" step="any" ng-model="itSupport.rcaForm.effortHours" readonly title="Taken from Time taken to complete (Time Sheet): days x 8 + hours" />
									</div>
									<div class="rca-field">
										<label>Repeated Issue <span style="color:red;">*</span></label>
										<select ng-model="itSupport.rcaForm.repeatedIssue"><option value="">--Select--</option><option value="Yes">Yes</option><option value="No">No</option></select>
									</div>
									<div class="rca-field">
										<label>No. of records / transactions affected</label>
										<input type="number" min="0" ng-model="itSupport.rcaForm.recordsAffected" />
									</div>
									<div class="rca-field">
										<label>Total amount (Financial Impact) USD</label>
										<input type="number" min="0" step="any" ng-model="itSupport.rcaForm.financialImpactUsd" />
									</div>
									<div class="rca-field rca-full">
										<label>Fix Applied (paste the code piece below) <span style="color:red;">*</span></label>
										<textarea rows="4" ng-model="itSupport.rcaForm.fixApplied"></textarea>
									</div>
									<div class="rca-field rca-full">
										<label>CAPA - Corrective Action / Preventive Action</label>
										<textarea rows="3" ng-model="itSupport.rcaForm.capa"></textarea>
									</div>
									<div class="rca-field">
										<label>No. of Test cases executed</label>
										<input type="number" min="0" ng-model="itSupport.rcaForm.testCasesExecuted" />
									</div>
									<div class="rca-field">
										<label>Test Cases attached <span style="color:red;">*</span></label>
										<select ng-model="itSupport.rcaForm.testCasesAttached"><option value="">--Select--</option><option value="Yes">Yes</option><option value="No">No</option></select>
									</div>
									<div class="rca-field">
										<label>Tester Name <span style="color:red;">*</span></label>
										<select ng-model="itSupport.rcaForm.testerName"><option value="">--Select--</option><option value="Self">Self</option><option value="Manager">Manager</option></select>
									</div>
									<div class="rca-field">
										<label>Moved to UAT or Directly to production? <span style="color:red;">*</span></label>
										<select ng-model="itSupport.rcaForm.movedTo"><option value="">--Select--</option><option value="UAT">Moved to UAT</option><option value="Directly to Production">Directly to Production</option></select>
									</div>
									<div class="rca-field rca-full" ng-if="itSupport.rcaForm.movedTo == 'Directly to Production'">
										<label>Reason for moving directly to production <span style="color:red;">*</span></label>
										<textarea rows="2" ng-model="itSupport.rcaForm.reasonDirectProduction"></textarea>
									</div>
									<div class="rca-field rca-full">
										<label>Attachments <span ng-if="itSupport.rcaForm.testCasesAttached == 'Yes'" style="color:red;">*</span></label>
										<div style="display:flex; gap:10px; align-items:center;">
											<input type="file" class="form-control" id="rcaAttachment" onchange="angular.element(this).scope().uploadRcaFile(this)" />
											<button class="btn btn-primary input-sm" type="button" ng-click="addRcaImage()">Add</button>
										</div>
										<div class="rca-files" style="margin-top:8px;">
											<div ng-repeat="(idx, f) in rcaFiles" style="padding:3px 0;">
												{{$index+1}}) <a href="asset/{{f.filename}}" download="{{f.filename}}" style="color:green">{{f.filename}}</a>
												<button class="btn btn-default input-sm" type="button" ng-click="deleteRcaFile(idx)" title="Delete file"><i class="fa fa-trash"></i></button>
											</div>
										</div>
									</div>
								</div>
							</div>
							<div class="modal-footer-btns">
								<button class="btn btn-success" type="button" ng-click="saveRca()"><i class="fa fa-save"></i> Save RCA</button>
								<button class="btn btn-danger" type="button" ng-click="closeRcaModal()" style="margin-left:10px;"><i class="fa fa-close"></i> Close</button>
							</div>
						</div>
					</div>


</body>
</html>
