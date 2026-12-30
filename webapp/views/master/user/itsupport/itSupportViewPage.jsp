<style>
.itsv-wrap {
	background: radial-gradient(1200px 600px at 10% -10%, #e7edf8 0%, transparent 60%),
				radial-gradient(1000px 500px at 110% 10%, #eefaf4 0%, transparent 55%),
				linear-gradient(180deg, #f3f6fc 0%, #eef2f8 100%);
	padding: 16px 18px 30px 18px;
	min-height: 100vh;
	font-family: "Segoe UI", -apple-system, BlinkMacSystemFont, Roboto, sans-serif;
}
.itsv-card {
	background: #ffffff;
	border-radius: 16px;
	box-shadow: 0 10px 30px rgba(27,46,94,0.10);
	border: 1px solid rgba(230,236,244,0.7);
	overflow: hidden;
}
.itsv-hero {
	background: linear-gradient(120deg, #1e2a4a 0%, #2c3e67 50%, #3b5998 100%);
	color: #fff;
	padding: 22px 26px;
	position: relative;
	overflow: hidden;
}
.itsv-hero::before {
	content: "";
	position: absolute; right: -60px; top: -60px;
	width: 220px; height: 220px;
	background: radial-gradient(circle, rgba(255,255,255,0.15) 0%, transparent 70%);
	border-radius: 50%;
}
.itsv-hero-inner {
	position: relative; z-index: 2;
	display: flex; align-items: center; justify-content: space-between;
	flex-wrap: wrap; gap: 14px;
}
.itsv-hero-title { display: flex; align-items: center; gap: 16px; }
.itsv-hero-icon {
	width: 54px; height: 54px; border-radius: 14px;
	background: rgba(255,255,255,0.18);
	display: inline-flex; align-items: center; justify-content: center;
	font-size: 22px; backdrop-filter: blur(10px);
	box-shadow: 0 6px 18px rgba(0,0,0,0.2);
}
.itsv-hero-title h2 { margin: 0; font-size: 20px; font-weight: 700; letter-spacing: 0.4px; }
.itsv-hero-title p { margin: 3px 0 0 0; font-size: 12.5px; opacity: 0.85; font-weight: 500; }
.itsv-hero-badge {
	background: rgba(255,255,255,0.18);
	padding: 7px 14px; border-radius: 20px;
	font-size: 11.5px; font-weight: 600; letter-spacing: 0.5px;
	backdrop-filter: blur(8px);
	border: 1px solid rgba(255,255,255,0.22);
}

.itsv-body { padding: 24px 26px; }
.itsv-grid {
	display: grid;
	grid-template-columns: repeat(2, 1fr);
	gap: 14px 24px;
}
.itsv-item {
	background: linear-gradient(180deg, #fafbfe 0%, #f3f6fc 100%);
	border: 1px solid #e6ecf4;
	border-left: 4px solid #6c7fd8;
	border-radius: 10px;
	padding: 14px 18px;
	transition: all 0.2s ease;
}
.itsv-item:hover { box-shadow: 0 6px 18px rgba(27,46,94,0.08); transform: translateY(-1px); }
.itsv-item-label {
	font-size: 10.5px;
	font-weight: 800;
	color: #6c7fd8;
	text-transform: uppercase;
	letter-spacing: 1.1px;
	margin-bottom: 5px;
	display: flex; align-items: center; gap: 6px;
}
.itsv-item-label i { font-size: 11px; }
.itsv-item-value {
	font-size: 13.5px;
	color: #2c3e67;
	font-weight: 700;
	word-break: break-word;
	line-height: 1.5;
}
.itsv-item.wide { grid-column: 1 / span 2; }
.itsv-item.desc .itsv-item-value { font-weight: 500; line-height: 1.7; }

.itsv-chip {
	display: inline-block;
	padding: 4px 14px;
	border-radius: 14px;
	font-size: 11.5px;
	font-weight: 800;
	text-transform: uppercase;
	letter-spacing: 0.5px;
	background: linear-gradient(135deg,#e0f2ff,#cce5ff);
	color: #0c5aa6;
	border: 1px solid #b6d9f6;
}

.itsv-attach {
	display: inline-flex;
	align-items: center;
	gap: 8px;
	background: #fff;
	border: 1px solid #e1e7f0;
	border-radius: 8px;
	padding: 6px 12px;
	margin: 3px 4px 3px 0;
	font-size: 12px;
}
.itsv-attach a { color: #11998e; font-weight: 700; text-decoration: none; }
.itsv-attach i { color: #6c7fd8; }

.itsv-footer {
	padding: 16px 26px;
	background: linear-gradient(180deg, #f8fafc 0%, #f3f6fc 100%);
	border-top: 1px solid #eef2f8;
	text-align: right;
}
.itsv-btn {
	border-radius: 10px !important;
	padding: 9px 24px !important;
	font-weight: 700 !important;
	letter-spacing: 0.4px;
	font-size: 12.5px !important;
	border: none !important;
	transition: all 0.25s ease;
	box-shadow: 0 4px 12px rgba(0,0,0,0.12);
}
.itsv-btn:hover { transform: translateY(-2px); box-shadow: 0 8px 18px rgba(0,0,0,0.18); filter: brightness(1.05); }
.itsv-btn i { margin-right: 6px; }
.itsv-btn-danger { background: linear-gradient(135deg, #eb3349, #f45c43) !important; color:#fff !important; }

@media (max-width: 768px) {
	.itsv-grid { grid-template-columns: 1fr; }
	.itsv-item.wide { grid-column: 1; }
}
</style>

<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<security:authentication var="user" property="principal" />
<input type="hidden" id="userId" value="${user.userId}">
<input type="hidden" id="userName" value="${user.username}">

<div class="breadcrumb-wrapper ng-scope itsv-wrap">
	<div class="itsv-card">

		<div class="itsv-hero">
			<div class="itsv-hero-inner">
				<div class="itsv-hero-title">
					<div class="itsv-hero-icon"><i class="fa fa-eye"></i></div>
					<div>
						<h2>Ticket Details</h2>
						<p>View full details of the selected IT support ticket.</p>
					</div>
				</div>
				<div class="itsv-hero-badge">
					<i class="fa fa-hashtag"></i> {{itSupport.ticketNumber}}
				</div>
			</div>
		</div>

		<div class="itsv-body">
			<form class="form-horizontal" name="ITSupportForm" novalidate method="POST">
				<div class="itsv-grid">
					<div class="itsv-item">
						<div class="itsv-item-label"><i class="fa fa-ticket"></i> Ticket No</div>
						<div class="itsv-item-value">{{itSupport.ticketNumber}}</div>
					</div>
					<div class="itsv-item">
						<div class="itsv-item-label"><i class="fa fa-user"></i> Raised By</div>
						<div class="itsv-item-value">{{itSupport.raisedByDisplay || formatEmployee(itSupport.raisedBy) || itSupport.raisedBy}}</div>
					</div>
					<div class="itsv-item">
						<div class="itsv-item-label"><i class="fa fa-calendar"></i> Request Date</div>
						<div class="itsv-item-value">{{itSupport.requestDate}}</div>
					</div>
					<div class="itsv-item">
						<div class="itsv-item-label"><i class="fa fa-bug"></i> Issue Type</div>
						<div class="itsv-item-value">{{itSupport.issueType}}</div>
					</div>
					<div class="itsv-item wide">
						<div class="itsv-item-label"><i class="fa fa-file-text-o"></i> Subject</div>
						<div class="itsv-item-value">{{itSupport.subject}}</div>
					</div>
					<div class="itsv-item wide desc">
						<div class="itsv-item-label"><i class="fa fa-align-left"></i> Description</div>
						<div class="itsv-item-value" ng-bind-html="itSupport.description"></div>
					</div>
					<div class="itsv-item">
						<div class="itsv-item-label"><i class="fa fa-users"></i> Assigned To</div>
						<div class="itsv-item-value">{{itSupport.assignedToName}}</div>
					</div>
					<div class="itsv-item">
						<div class="itsv-item-label"><i class="fa fa-flag"></i> Status</div>
						<div class="itsv-item-value">
							<span class="itsv-chip">{{itSupport.status}}</span>
						</div>
					</div>
					<div class="itsv-item" ng-if="userId == 'M001'">
						<div class="itsv-item-label"><i class="fa fa-hourglass-half"></i> Time Taken</div>
						<div class="itsv-item-value">
							<span ng-if="itSupport.timeTakenDays || itSupport.timeTakenHours" style="font-weight: 700; color: #1171ef;">
								{{itSupport.timeTakenDays || 0}} day(s) {{itSupport.timeTakenHours || 0}} hr(s)
							</span>
							<span class="itsv-value empty" ng-if="!(itSupport.timeTakenDays || itSupport.timeTakenHours)" style="color:#a8b1c5;font-style:italic;">Not updated</span>
						</div>
					</div>
					<div class="itsv-item wide">
						<div class="itsv-item-label"><i class="fa fa-comments"></i> Remarks</div>
						<div class="itsv-item-value" id="exremark">{{itSupport.remarks}}</div>
					</div>
					<div class="itsv-item wide" ng-if="csalogoFiles && csalogoFiles.length">
						<div class="itsv-item-label"><i class="fa fa-paperclip"></i> Attachments</div>
						<div class="itsv-item-value">
							<span class="itsv-attach" ng-repeat="(tIndex, filelist) in csalogoFiles" ng-if="filelist.filename">
								<i class="fa fa-file-o"></i>
								<a ng-href="asset/{{filelist.filename}}"
								   download="{{filelist.filename}}"
								   target="_blank"
								   title="Download {{filelist.filename}}">
									{{filelist.filename}}
									<i class="fa fa-download" style="margin-left:6px; opacity:0.7;"></i>
								</a>
							</span>
						</div>
					</div>
				</div>
			</form>
		</div>

		<div class="itsv-footer">
			<button class="btn itsv-btn itsv-btn-danger" type="button" ng-click="closeViewTab()">
				<i class="fa fa-close"></i>Close
			</button>
		</div>
	</div>
</div>
