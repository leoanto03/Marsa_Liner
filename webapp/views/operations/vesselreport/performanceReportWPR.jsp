<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
	.performance-wpr-form .filter-row {
		display: flex;
		flex-wrap: wrap;
		align-items: flex-end;
		margin-left: -8px;
		margin-right: -8px;
	}

	.performance-wpr-form .filter-field {
		padding-left: 8px;
		padding-right: 8px;
		margin-bottom: 14px;
	}

	/* Neutralise form-horizontal's negative margins inside this filter only. */
	.performance-wpr-form .filter-field .form-group {
		margin: 0;
	}

	.performance-wpr-form selectivity {
		display: block;
		width: 100%;
	}

	.performance-wpr-form .filter-field .selectivityId,
	.performance-wpr-form .filter-field .input-group {
		width: 100%;
	}

	/* Keep the Selectivity and date controls on the same 30px grid. */
	.performance-wpr-form .filter-field .selectivity-single-select {
		box-sizing: border-box;
		height: 30px !important;
		min-height: 30px !important;
		padding: 5px 10px;
	}

	@media (min-width: 992px) {
		.performance-wpr-form .filter-row > .filter-field:nth-child(2) {
			padding-right: 16px;
		}

		.performance-wpr-form .filter-row > .filter-field:nth-child(3) {
			padding-left: 16px;
		}
	}

	.performance-wpr-form .filter-label,
	.performance-wpr-form .filter-options-label {
		display: block;
		margin: 0 0 6px;
		font-weight: 600;
		text-align: left;
	}

	.performance-wpr-form .period-fields {
		display: flex;
		gap: 12px;
	}

	.performance-wpr-form .period-field {
		flex: 1;
		min-width: 0;
	}

	.performance-wpr-form .filter-options {
		min-height: 64px;
		padding: 9px 12px;
		background: #f7f9fc;
		border: 1px solid #d8e0e9;
		border-radius: 4px;
	}

	.performance-wpr-form .filter-options .radio-inline {
		margin: 0 18px 0 0;
	}

	.performance-wpr-actions {
		margin: 4px -15px -15px;
		padding: 16px 15px 11px;
		background: #f7f9fc;
		border-top: 1px solid #d8e0e9;
		text-align: center;
	}

	.performance-wpr-actions .btn {
		min-width: 92px;
		margin: 0 3px 5px;
	}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%-- <%@include file="/views/layout/panel-header-form.jsp"%> --%>
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>MIS</a></li>
				<li><a>Management</a></li>
				<li><a>Performance WPR Report</a></li>
			</ol>
		</div>
		<div class="panel-body">
			<form class="form-horizontal performance-wpr-form" name="agencyTariffAddForm" role="form">
				<div class="row book-widget-row filter-row">
					<div class="col-sm-12 col-md-4 filter-field">
						<div class="form-group">
							<label class="filter-label" for="companyCode">Company Location</label>
							<selectivity list="companyList"
								property="weeklyPerformanceReport.companyCode"
								id="companyCode" object="tempDropDownObj"></selectivity>
						</div>
					</div>

					<div class="col-sm-6 col-md-4 filter-field">
						<div class="form-group">
							<label class="filter-label" for="fromDate">From Date</label>
							<div class="input-group input-append date" id="tb_fromDate">
								<input type="text" class="form-control input-sm"
									placeholder="dd/mm/yyyy"
									ng-model="weeklyPerformanceReport.fromDate" name="fromDate"
									id="fromDate"> <span class="input-group-addon add-on">
									<span class="glyphicon glyphicon-calendar"></span>
								</span>
							</div>
						</div>
					</div>

					<div class="col-sm-6 col-md-4 filter-field">
						<div class="form-group">
							<label class="filter-label" for="toDate">To Date</label>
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

					<div class="col-sm-12 col-md-4 filter-field">
						<div class="period-fields">
							<div class="period-field">
								<label class="filter-label" for="year">Year</label>
								<selectivity list="yearList"
									property="weeklyPerformanceReport.year" id="year"></selectivity>
							</div>
							<div class="period-field">
								<label class="filter-label" for="week">Week</label>
								<selectivity list="weekList"
									property="weeklyPerformanceReport.week" id="week"></selectivity>
							</div>
						</div>
					</div>

					<div class="col-sm-12 col-md-4 filter-field">
						<div class="form-group">
							<label class="filter-label" for="sector">Service</label>
							<selectivity list="sectorList"
								property="weeklyPerformanceReport.sector" id="sector"
								object="tempSectorObj"></selectivity>
						</div>
					</div>

					<div class="col-sm-12 col-md-4 filter-field">
						<div class="filter-options">
							<span class="filter-options-label">Third Party View</span>
							<div class="radio radio-inline">
								<label class="i-checks"> <input type="radio"
									class="radiobox style-0" ng_model="tpFlag" value="V"
									name="tpWise"> <i></i> Voyage wise
								</label>
							</div>
							<div class="radio radio-inline">
								<label class="i-checks"> <input type="radio"
									class="radiobox style-0" ng_model="tpFlag" value="P"
									name="tpWise"> <i></i> Pol wise
								</label>
							</div>
						</div>
					</div>

					<div class="col-sm-12 col-md-8 filter-field">
						<div class="filter-options">
							<span class="filter-options-label">Voyage Type</span>
							<div class="radio radio-inline">
								<label class="i-checks"> <input type="radio"
									class="radiobox style-0" ng_model="voyagesFlag" value="A"
									name="voyageType"> <i></i> All Voyages
								</label>
							</div>
							<div class="radio radio-inline">
								<label class="i-checks"> <input type="radio"
									class="radiobox style-0" ng_model="voyagesFlag" value="S"
									name="voyageType"> <i></i> Own Voyages
								</label>
							</div>
							<div class="radio radio-inline">
								<label class="i-checks"> <input type="radio"
									class="radiobox style-0" ng_model="voyagesFlag" value="T"
									name="voyageType"> <i></i> Third Party
								</label>
							</div>
						</div>
					</div>
				</div>
			</form>
			<div class="form-actions performance-wpr-actions">
			<div class="row" id ="exportMWPR" >
				<div class="col-sm-12 col-md-12 col-lg-12">
				<a id="wprExcelExport"  href={{wprFilePath}} download={{wprFileName}}></a>
					<security:authorize access="hasRole('${form_code}_${view}')">
						<button class="btn btn-success" type="submit"
							ng-click="viewWeekReport()">
							<i class="fa fa-search"></i>View
						</button>
					</security:authorize>
					<!-- TP consolidated is temporarily unavailable. -->
					<!-- <button class="btn btn-success" type="submit"
						ng-click="viewWeekReportConsolidated()">
						<i class="fa fa-search"></i>TP consolidated
					</button> -->
					<button class="btn btn-primary" type="button" id="exportXl"
						ng-click="excelReport()">Export Excel</button>
					<!-- The operations export and PDF export are temporarily unavailable. -->
					<!-- <button class="btn btn-primary" type="button" id="exportXl" ng-if="userDetails.userId =='M001'||userDetails.userId =='E046'||userDetails.userId =='E1060'"
						ng-click="excelReportopr('N')" style="background-color: #ffb7c5;border-color: #00cdc9;">Export Consolidated Excel (Operations)</button> -->
					<!-- <button class="btn btn-success" type="submit" id="exportPdf"
						ng-click="pdfReport('N')">
						<i class="fa fa-save"></i> Export Consolidated Pdf
					</button> -->
					<button class="btn btn-info" type="reset" ng-click="reset()">
						<i class="fa fa-undo"></i> Reset
					</button>
				</div>
			</div>
		</div>
		</div>

		
		<div class="panel-body" ng-if="false">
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
</div>
