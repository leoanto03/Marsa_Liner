<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%-- <%@include file="/views/layout/panel-header-form.jsp"%> --%>
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>MIS</a></li>
				<li><a>Management</a></li>
				<li><a>RVC Daily Report</a></li>
			</ol>
		</div>
		<div class="panel-body">
			<form class="form-horizontal" name="agencyTariffAddForm" role="form">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-12 col-lg-12">

						<div class="col-sm-4 col-md-4 col-lg-4">
							<div class="form-group">
								<label class="col-md-4 control-label"> Company Location
									<!-- 	<span style="color: red;">*</span> -->
								</label>
								<div class="col-md-6">
									<selectivity list="companyList"
										property="rvcDailyReport.companyCode"
										id="companyCode" object="tempDropDownObj"></selectivity>

								</div>
							</div>
						</div>
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
									<label for="inputPassword" class="control-label col-md-5">From
										Date <!-- <span style="color: red;">*</span> -->
									</label>
									<div class="col-md-7">
										<div class="input-group input-append date" id="tb_fromDate">
											<input type="text" class="form-control input-sm"
												placeholder="dd/mm/yyyy"
												ng-model="rvcDailyReport.fromDate" name="fromDate"
												id="fromDate"> <span
												class="input-group-addon add-on"> <span
												class="glyphicon glyphicon-calendar"></span>
											</span>
										</div>
									</div>
								</div>
							</fieldset>
						</div>

						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
									<label for="inputPassword" class="control-label col-md-5">To
										Date </label>
									<div class="col-md-7">
										<div class="input-group input-append date" id="tb_toDate">
											<input type="text" class="form-control input-sm"
												placeholder="dd/mm/yyyy"
												ng-model="rvcDailyReport.toDate" name="toDate"
												id="toDate"> <span class="input-group-addon add-on">
												<span class="glyphicon glyphicon-calendar"></span>
											</span>
										</div>
									</div>
								</div>
							</fieldset>
						</div>


						<div class="col-sm-4 col-md-4 col-lg-4">
							<div class="form-group">
								<label class="col-md-4 control-label"> Year </label>
								<div class="col-md-8">
									<div class="col-md-3 nopadding">
										<selectivity list="yearList"
											property="rvcDailyReport.year" id="year"></selectivity>
									</div>
									<div class="col-md-8 nopadding">
										<label class="col-md-2 control-label"> Week </label>
										<div class="col-md-4 col-sm-push-2 nopadding">
											<selectivity list="weekList"
												property="rvcDailyReport.week" id="week"></selectivity>

										</div>
									</div>
								</div>
							</div>

						</div>
						
					</div>

				</div>
			</form>
			<div class="form-actions">
			<div class="row">
				<div class="col-sm-12 col-md-12 col-lg-12">
						 <security:authorize access="hasRole('${form_code}_${export}')">
							<button class="btn btn-primary"
								ng-click="exportRVCreport(rvcDailyReport)">
								<i class="fa fa-search"></i>Export RVC Daily Report Excel
							</button>
						 </security:authorize> 
						<button class="btn btn-info" type="reset" class="btn btn-success"
							ng-click="reset()">
							<i class="fa fa-undo"> </i>Reset
						</button>
						<a id="excelExportCompdate" style="display: none"
							href=filePath/RVC_Daily_Report.xlsx
							download=RVC_Daily_Report.xlsx></a>
					</div>
			</div>
		</div>
		</div>

	</div>
</div>
</div>
