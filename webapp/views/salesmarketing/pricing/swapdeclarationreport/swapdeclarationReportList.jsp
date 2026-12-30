<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="swapDeclarationReportForm">
				<div class="row" style="padding-right: 51px">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="control-label col-md-5"> Month <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-7">
										<selectivity list="monthList"
											property="swapDeclareReport.month"
											ng-model="swapDeclareReport.month" id="month" name="month"
											validation="required" friendly-name="Month"
											form-name="swapDeclarationReportForm"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="control-label col-md-5"> Year <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-7">
										<selectivity list="yearList" property="swapDeclareReport.year"
											ng-model="swapDeclareReport.year" id="year" name="year"
											validation="required" friendly-name="year"
											form-name="swapDeclarationReportForm"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>
					</div>
				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12 ">
							<security:authorize access="hasRole('${form_code}_${export}')">
							<button class="btn btn-primary" id="swapDeclarationExport"
									ng-click="exportSwapReport(swapDeclareReport)">
									<span class="fa fa-search">Export Excel</span>
								</button>
							</security:authorize>
							<button class="btn btn-info" type="reset" class="btn btn-success"
								ng-click="formreset()">
								<i class="fa fa-undo"> </i>Reset
							</button>
							<a id="tbnewExport" style="display: none"
								href="filePath/SwapDeclaration_Report.txt"
								download="SwapDeclaration_Report.txt"></a>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>