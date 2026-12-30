<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%-- <%@include file="/views/layout/panel-header-form.jsp"%> --%>
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>MIS</a></li>
				<li><a>Management</a></li>
				<li><a>Weekly Performance Report Utilization</a></li>
			</ol>
		</div>
		<div class="panel-body">
			<form class="form-horizontal" name="agencyTariffAddForm" role="form">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-12 col-lg-12">

						<div class="col-sm-4 col-md-4 col-lg-4">
							<div class="form-group">
								<label class="col-md-4 control-label"> Company Location</label>
								<div class="col-md-6">
									<selectivity list="companyList"
										property="weeklyPerformanUtilRpt.companyCode" id="companyCode"
										object="tempDropDownObj"></selectivity>
								</div>
							</div>
						</div>
						<div class="col-sm-4 col-md-4 col-lg-4">
							<div class="form-group">
								<label class="col-md-4 control-label"> Year </label>
								<div class="col-md-8">
									<div class="col-md-3 nopadding">
										<selectivity list="yearList"
											property="weeklyPerformanUtilRpt.year" id="year"></selectivity>
									</div>
									<div class="col-md-8 nopadding">
										<label class="col-md-2 control-label"> Week </label>
										<div class="col-md-4 col-sm-push-2 nopadding">
											<selectivity list="weekList"
												property="weeklyPerformanUtilRpt.week" id="week"></selectivity>
										</div>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</form>
			</div>
			<div class="form-actions">
				<security:authorize access="hasRole('${form_code}_${export}')">
					<div class="row">
						<a id="wprExcelExport" stype="display:none" href={{wprFilePath}}
							download={{wprFileName}}></a>
					</div>

					<div class="col-md-12" id="divLikId">
						<div class="row" id="exportMWPR">
							<button class="btn btn-primary" type="button" id="exportXl"
								ng-click="excelutilizationReport()">Export Utilization</button>
						</div>
					</div>
				</security:authorize>
			</div>

		</div>

<div  class="LoadingIndicator" style="display:none;">
  <div id="loading-bar-spinner">
  <div class="cg-busy-default-sign">
  <div class="cg-busy-default-spinner">
  <div class="bar1"></div>
  <div class="bar2"></div>
  <div class="bar3"></div>
  <div class="bar4"></div>
  <div class="bar5"></div>
  <div class="bar6"></div>
  <div class="bar7"></div>
  <div class="bar8"></div>
  <div class="bar9"></div>
  <div class="bar10"></div>
  <div class="bar11"></div>
  <div class="bar12"></div>
  </div><div class="cg-busy-default-text ng-binding">Loading...</div></div></div>
  </div>




	</div>