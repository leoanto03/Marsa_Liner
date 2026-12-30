<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%-- <%@include file="/views/layout/panel-header-form.jsp"%> --%>
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>MIS</a></li>
				<li><a>Management</a></li>
				<li><a>Weekly Performance Report</a></li>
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
										property="weeklyPerformanceReport.companyCode"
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
												ng-model="weeklyPerformanceReport.fromDate" name="fromDate"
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
												ng-model="weeklyPerformanceReport.toDate" name="toDate"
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
											property="weeklyPerformanceReport.year" id="year"></selectivity>
									</div>
									<div class="col-md-8 nopadding">
										<label class="col-md-2 control-label"> Week </label>
										<div class="col-md-4 col-sm-push-2 nopadding">
											<selectivity list="weekList"
												property="weeklyPerformanceReport.week" id="week"></selectivity>

										</div>
									</div>
								</div>
							</div>

						</div>

						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="col-md-12">
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng_model="voyagesFlag" value="A"
											name="voyageType"> <i></i> All Voyages
										</label>
									</div>
									<div class="radio  radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng_model="voyagesFlag" value="S"
											name="voyageType"> <i></i> Own Voyages
										</label>
									</div>
									<div class="radio  radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng_model="voyagesFlag" value="T"
											name="voyageType"> <i></i> Third Party
										</label>
									</div>
								</div>
							</fieldset>
						</div>

						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="col-md-12">
									<label> <i></i> Third Party
									</label>
									<div class="radio  radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng_model="tpFlag" value="V"
											name="tpWise"> <i></i> Voyage wise
										</label>
									</div>
									<div class="radio  radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng_model="tpFlag" value="P"
											name="tpWise"> <i></i> Pol wise
										</label>
									</div>
								</div>
							</fieldset>
						</div>
					</div>

				</div>
			</form>
			<div class="form-actions">
			<div class="row" id ="exportMWPR" >
				<div class="col-sm-12 col-md-12 col-lg-12">
				<a id="wprExcelExport"
					stype="display:none" href={{wprFilePath}} download={{wprFileName}}></a>
					<security:authorize access="hasRole('${form_code}_${view}')">
						<button class="btn btn-success" type="submit"
							ng-click="viewWeekReport()">
							<i class="fa fa-search"></i>View
						</button>
					</security:authorize>
					<button class="btn btn-success" type="submit"
						ng-click="viewWeekReportConsolidated()">
						<i class="fa fa-search"></i>TP consolidated
					</button>
					<button class="btn btn-primary" type="button" id="exportXl"
						ng-click="excelReport('N')">Export Consolidated Excel</button>
						<button class="btn btn-primary" type="button" id="exportXl" ng-if="userDetails.userId =='M001'||userDetails.userId =='E046'||userDetails.userId =='E1060'"
						ng-click="excelReportopr('N')" style="background-color: #ffb7c5;border-color: #00cdc9;">Export Consolidated Excel (Operations)</button>
					<button class="btn btn-success" type="submit" id="exportPdf"
						ng-click="pdfReport('N')">
						<i class="fa fa-save"></i> Export Consolidated Pdf
					</button>
					<button class="btn btn-info" type="reset" ng-click="reset()">
						<i class="fa fa-undo"></i> Reset
					</button>
				</div>
			</div>
		</div>
		</div>

		
		<div class="panel-body">
			<div class="col-sm-12 col-md-3 col-lg-3">
				<fieldset>

					<div class="form-group">
						<label class="col-md-5 control-label"> Vessel </label>
						<div class="col-md-7">

							<selectivity list="vesselist" property="vessel" name="vessel"
								object="weeklyPerformanceReport.vessel"></selectivity>
						</div>
					</div>
				</fieldset>
			</div>

			<div class="col-sm-12 col-md-3 col-lg-3">
				<fieldset>

					<div class="form-group">
						<label class="col-md-5 control-label"> Voyage </label>
						<div class="col-md-7">
							<selectivity list="voyagelist"
								property="weeklyPerformanceReport.voyage" name="voyage"
								object="voyage"></selectivity>
						</div>
					</div>
				</fieldset>
			</div>

			<div class="col-sm-12 col-md-3 col-lg-3">
				<fieldset>

					<div class="form-group">

						<div class="col-md-7">
							<button class="btn btn-success" type="button"
								ng-click="exportExcel()">Export Excel</button>
						</div>
					</div>
					<a id="newRevCostExcelExport" stype="display:none"
						href="filePath/WeeklyPerformaceReport.xls"
						download="WeeklyPerfomaceReport.xls"></a>

				</fieldset>
			</div>
		</div>
	</div>
</div>

