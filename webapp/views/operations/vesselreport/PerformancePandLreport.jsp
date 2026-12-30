<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%-- <%@include file="/views/layout/panel-header-form.jsp"%> --%>
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>MIS</a></li>
				<li><a>Management</a></li>
				<li><a>Performance P&L Report</a></li>
			</ol>
		</div>
		
		<div class="panel-body">
			<form class="form-horizontal" name="agencyTariffAddForm" role="form">
				<!-- CHANGED: Grouped fields into proper <div class="row"> containers for perfect grid alignment -->
				
				<!-- ROW 1 -->
				<div class="row book-widget-row">
					<!-- CHANGED: Standardized all labels to col-md-4 and inputs to col-md-8 -->
					<div class="col-sm-4 col-md-4 col-lg-4">
						<div class="form-group">
							<label class="col-md-4 control-label">Company Location</label>
							<div class="col-md-8">
								<selectivity list="companyList" property="weeklyPerformanceReport.companyCode" id="companyCode" object="tempDropDownObj"></selectivity>
							</div>
						</div>
					</div>
					
					<div class="col-sm-4 col-md-4 col-lg-4">
						<div class="form-group">
							<label class="col-md-4 control-label" for="fromDate">From Date</label>
							<div class="col-md-8">
								<div class="input-group input-append date" id="tb_fromDate">
									<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy" ng-model="weeklyPerformanceReport.fromDate" name="fromDate" id="fromDate"> 
									<span class="input-group-addon add-on"> 
										<span class="glyphicon glyphicon-calendar"></span>
									</span>
								</div>
							</div>
						</div>
					</div>

					<div class="col-sm-4 col-md-4 col-lg-4">
						<div class="form-group">
							<label class="col-md-4 control-label" for="toDate">To Date</label>
							<div class="col-md-8">
								<div class="input-group input-append date" id="tb_toDate">
									<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy" ng-model="weeklyPerformanceReport.toDate" name="toDate" id="toDate"> 
									<span class="input-group-addon add-on">
										<span class="glyphicon glyphicon-calendar"></span>
									</span>
								</div>
							</div>
						</div>
					</div>
				</div>

				<!-- ROW 2 -->
				<div class="row book-widget-row">
					<!-- CHANGED: Separated 'Year' and 'Week' into their own columns to prevent them from being squished -->
					<div class="col-sm-4 col-md-4 col-lg-4">
						<div class="form-group">
							<label class="col-md-4 control-label">Year</label>
							<div class="col-md-8">
								<selectivity list="yearList" property="weeklyPerformanceReport.year" id="year"></selectivity>
							</div>
						</div>
					</div>

					<div class="col-sm-4 col-md-4 col-lg-4">
						<div class="form-group">
							<label class="col-md-4 control-label">Week</label>
							<div class="col-md-8">
								<selectivity list="weekList" property="weeklyPerformanceReport.week" id="week"></selectivity>
							</div>
						</div>
					</div>

					<div class="col-sm-4 col-md-4 col-lg-4">
						<div class="form-group">
							<label class="col-md-4 control-label">Sector</label>
							<div class="col-md-8">
								<selectivity list="sectorList" property="weeklyPerformanceReport.sector" id="sector" object="tempSectorObj"></selectivity>
							</div>
						</div>
					</div>
				</div>

				<!-- ROW 3 -->
				<div class="row book-widget-row">
					<div class="col-sm-4 col-md-4 col-lg-4">
						<div class="form-group">
							<label class="col-md-4 control-label">Voyage Type</label>
							<div class="col-md-8">
								<!-- CHANGED: Fixed typo 'ng_model' to standard 'ng-model' -->
								<div class="radio radio-inline">
									<label class="i-checks"> <input type="radio" class="radiobox style-0" ng-model="voyagesFlag" value="A" name="voyageType"> <i></i> All Voyages </label>
								</div>
								<div class="radio radio-inline">
									<label class="i-checks"> <input type="radio" class="radiobox style-0" ng-model="voyagesFlag" value="S" name="voyageType"> <i></i> Own Voyages </label>
								</div>
								<div class="radio radio-inline">
									<label class="i-checks"> <input type="radio" class="radiobox style-0" ng-model="voyagesFlag" value="T" name="voyageType"> <i></i> Third Party </label>
								</div>
							</div>
						</div>
					</div>

					<div class="col-sm-4 col-md-4 col-lg-4">
						<div class="form-group">
							<label class="col-md-4 control-label">Third Party</label>
							<div class="col-md-8">
								<!-- CHANGED: Fixed typo 'ng_model' to standard 'ng-model' -->
								<div class="radio radio-inline">
									<label class="i-checks"> <input type="radio" class="radiobox style-0" ng-model="tpFlag" value="V" name="tpWise"> <i></i> Voyage wise </label>
								</div>
								<div class="radio radio-inline">
									<label class="i-checks"> <input type="radio" class="radiobox style-0" ng-model="tpFlag" value="P" name="tpWise"> <i></i> Pol wise </label>
								</div>
							</div>
						</div>
					</div>
				</div>
			</form>
			
			<!-- BUTTONS SECTION -->
			<div class="form-actions">
				<div class="row" id="exportMWPR">
					<!-- CHANGED: Added 'text-center' to center the buttons nicely -->
					<div class="col-sm-12 col-md-12 col-lg-12 text-center">
						<!-- CHANGED: Fixed typo 'stype' to 'style' -->
						<a id="wprExcelExport" style="display:none" href="{{wprFilePath}}" download="{{wprFileName}}"></a>
						
						<security:authorize access="hasRole('${form_code}_${view}')">
							<button class="btn btn-success" type="submit" ng-click="viewWeekReport()">
								<i class="fa fa-search"></i> View
							</button>
						</security:authorize>
						
						<!-- <button class="btn btn-success" type="submit" ng-click="viewWeekReportConsolidated()">
							<i class="fa fa-search"></i> TP consolidated
						</button>
						
						<button class="btn btn-primary" type="button" id="exportXl" ng-click="excelReport('N')">
							Export Consolidated Excel
						</button>
						
						CHANGED: Changed duplicate ID 'exportXl' to 'exportXlOpr' to prevent HTML conflicts
						<button class="btn btn-primary" type="button" id="exportXlOpr" ng-if="userDetails.userId =='GE001'||userDetails.userId =='E046'||userDetails.userId =='E1060'" ng-click="excelReportopr('N')" style="background-color: #ffb7c5;border-color: #00cdc9;">
							Export Consolidated Excel (Operations)
						</button>
						
						<button class="btn btn-success" type="submit" id="exportPdf" ng-click="pdfReport('N')">
							<i class="fa fa-save"></i> Export Consolidated Pdf
						</button> -->
						
						<button class="btn btn-info" type="reset" ng-click="reset()">
							<i class="fa fa-undo"></i> Reset
						</button>
					</div>
				</div>
			</div>
		</div>

		<!-- SECOND PANEL BODY -->
		<!-- <div class="panel-body">
			CHANGED: Wrapped in form-horizontal so labels align exactly like the top section
			<form class="form-horizontal" role="form">
				<div class="row">
					CHANGED: Changed col-md-3 to col-md-4 to match the 3-column layout of the top form
					<div class="col-sm-4 col-md-4 col-lg-4">
						<div class="form-group">
							<label class="col-md-4 control-label">Vessel</label>
							<div class="col-md-8">
								<selectivity list="vesselist" property="vessel" name="vessel" object="weeklyPerformanceReport.vessel"></selectivity>
							</div>
						</div>
					</div>

					<div class="col-sm-4 col-md-4 col-lg-4">
						<div class="form-group">
							<label class="col-md-4 control-label">Voyage</label>
							<div class="col-md-8">
								<selectivity list="voyagelist" property="weeklyPerformanceReport.voyage" name="voyage" object="voyage"></selectivity>
							</div>
						</div>
					</div>

					<div class="col-sm-4 col-md-4 col-lg-4">
						<div class="form-group">
							<div class="col-md-12">
								<button class="btn btn-success" type="button" ng-click="exportExcel()">Export Excel</button>
								CHANGED: Fixed typo 'stype' to 'style'
								<a id="newRevCostExcelExport" style="display:none" href="filePath/WeeklyPerformaceReport.xls" download="WeeklyPerfomaceReport.xls"></a>
							</div>
						</div>
					</div>
				</div>
			</form>
		</div> -->
	</div>
</div>