<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
.level_class2 {
	background: #6ca5ee;
	color: #fff;
	font-size: 15px;
	font-weight: bold;
}

.level_class1, .level_class1:hover {
	background: #e58b90;
	color: #fff;
	font-size: 15px;
	font-weight: bold;
}

.level_class3 {
	background: #79c07c;
	color: #fff;
	font-size: 15px;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">

		<div class="wrapper-md">
			<div class="panel panel-default panel-default-form">
				<%@include file="/views/layout/panel-header-form.jsp"%>
				<input type="hidden" value="${form_code}" id="form_code_id">
				<div class="panel-body">
					<form name="operatingExpensesForm" class="form-horizontal">
						<div class="row">
							<div class="col-sm-12 col-md-4 col-lg-6">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label">Selection Based
											On</label>
										<div class="col-md-7">
											<div class="radio radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0" ng_model="operatingExp.type"
													value="VSL" name="intercompgroup"> <i></i> Vessel
												</label>
											</div>
											<div class="radio  radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0" ng_model="operatingExp.type"
													value="SER" name="intercompgroup"> <i></i> Service
												</label>
											</div>
											<div class="radio  radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0" ng_model="operatingExp.type"
													value="VOY" name="intercompgroup"> <i></i> Voyage
												</label>
											</div>
										</div>
									</div>
								</fieldset>
							</div>

							<div class="col-sm-12 col-md-4 col-lg-6">
								<fieldset>
									<div class="form-group" ng-if="operatingExp.type === 'VSL'">
										<label class="col-md-5 control-label"> Vessel </label>
										<div class="col-md-7">
											<selectivity list="vesselList"
												property="operatingExp.vesselCode" id="vesselCode"></selectivity>
												
												
										</div>
									</div>
									<div class="form-group" ng-if="operatingExp.type === 'SER'">
										<label class="col-md-5 control-label"> Service </label>
										<div class="col-md-7">
											<selectivity list="serviceList"
												property="operatingExp.serviceCode" id="serviceCode"></selectivity>
										</div>
									</div>
									<div class="form-group" ng-if="operatingExp.type === 'VOY'">
										<label class="col-md-5 control-label"> Voyage </label>
										<div class="col-md-7">
											<selectivity list=voyageList property="operatingExp.voyageId"
												id="voyageId"></selectivity>
										</div>
									</div>
									
									
										<div class="form-group" ng-if="companyCode === 'C0001'">
										<label class="col-md-5 control-label">ThirdParty Voyage </label>
										<div class="col-md-7">
										<selectivity list=thirdVoyageList property="operatingExp.thirdpartyvoyageId" ng-model="operatingExp.thirdpartyvoyageId"
												id="thirdparty"></selectivity>
										 
										</div>
									</div>
									
								</fieldset>
							</div>
							<div class="col-sm-12 col-md-4 col-lg-6">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label"> Account</label>
										<div class="col-md-7">
											<selectivity list="accoundHeadList"
												property="operatingExp.accountCode" id="accountCode"></selectivity>
										</div>
									</div>
								</fieldset>
							</div>
							<div class="col-sm-12 col-md-4 col-lg-6">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label"> Company <span style="color: red;">*</span>
										</label>
										<div class="col-md-7">
										<!-- 	<selectivity list="companyList"
												property="operatingExp.companyCode" id="companyCode"
												object="companyCode"></selectivity> -->
												
													<select id="txtCompanyCode" multiple="multiple"
												name="multiselect[]" ng-model="operatingExp.objCompCodes"
												ng-options="option.text for option in companyList"
												data-dropdownmultiselect>
												<option data-ng-repeat="option in companyList"
													value="{{getOptionId(option)}}"
													ng-selected="isOptionSelected(option)"
													data-ng-bind-template="{{option.text}}"></option>
											</select>
										</div>
										<!-- 		<div class="col-md-7">
											<selectivity list="companyList"
												property="operatingExp.companyCode" id="companyCode"
												object="companyCode"></selectivity>
										</div> -->
									</div>
								</fieldset>
							</div>


							<div class="col-sm-12 col-md-4 col-lg-6">
								<fieldset>
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-5">From
											Date </label>
										<div class="col-md-7">
											<ng-bs3-datepicker data-ng-model="operatingExp.fromDate"
												date-format="DD/MM/YYYY" id="sch_start_date" />
										</div>
									</div>
								</fieldset>
							</div>

							<div class="col-sm-12 col-md-4 col-lg-6">
								<fieldset>
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-5">To
											Date </label>
										<div class="col-md-7">
											<ng-bs3-datepicker data-ng-model="operatingExp.toDate"
												date-format="DD/MM/YYYY" id="sch_start_date" />
										</div>
									</div>
								</fieldset>
							</div>
							<div class="col-sm-12 col-md-4 col-lg-6">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label"> Group Code </label>
										<div class="col-md-7">
											<select id="txtGroupCode" multiple="multiple"
												name="multiselect[]" ng-model="operatingExp.objGroupCodes"
												ng-options="option.text for option in groupHeadList"
												data-dropdownmultiselect>
												<option data-ng-repeat="option in companyList"
													value="{{getOptionId(option)}}"
													ng-selected="isOptionSelected(option)"
													data-ng-bind-template="{{option.text}}"></option>
											</select>
										</div>
									</div>
								</fieldset>
							</div>
							<div class="col-sm-12 col-md-4 col-lg-6">
								<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">POL</label>
								<div class="col-md-7">

									<select id="pol" multiple="multiple" name="pol"
										ng-model="operatingExp.lpol"
										ng-options="option.id for option in polList"
										data-dropdownmultiselect ng-change="clearSequence()">
										<option data-ng-repeat="option in polList"
											value="{{getpolId(option.id)}}"
											data-ng-bind-template="{{option.id}}"></option>
									</select>
								</div>
							</div>
							</fieldset>
							</div>
							<div class="col-sm-12 col-md-4 col-lg-6">
								<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">POL Sequence</label>
								<div class="col-md-7">

									<selectivity list=polSeqList property="operatingExp.polSeq"
												id="polSeq" ng-model="operatingExp.polSeq"></selectivity>
								</div>
							</div>
							</fieldset>
							</div>
							<div class="col-sm-12 col-md-4 col-lg-6">
								<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">POD</label>
								<div class="col-md-7">

									<select id="pod" multiple="multiple" name="pod"
										ng-model="operatingExp.lpod"
										ng-options="option.portCode for option in podList"
										data-dropdownmultiselect ng-change="clearSequence()">
										<option data-ng-repeat="option in podList"
											value="{{getpodId(option)}}"
											data-ng-bind-template="{{option.pod}}"></option>
									</select>
								</div>
							</div>
							</fieldset>
							</div>
							<div class="col-sm-12 col-md-4 col-lg-6">
								<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">POD Sequence</label>
								<div class="col-md-7">

									<selectivity list=podSeqList property="operatingExp.podSeq"
												id="podSeq" ng-model="operatingExp.podSeq" ></selectivity>
								</div>
							</div>
							</fieldset>
							</div>
						</div>
						<a id="TBExport" style="display: none"
							href="filePath/operatingExpenses.xlsx"
							download="operatingExpenses.xlsx"></a>
						<!-- Form Action -->
						<div class="form-actions">
							<div class="row">
								<div class="col-md-12 ">
									<security:authorize access="hasRole('${form_code}_${view}')">
										<button class="btn btn-success" type="button"
											ng-click="search()" ng-disabled="operatingExp.analcheck">
											<i class="fa fa-search"> </i>View Report
										</button>
									</security:authorize>
									<%-- <security:authorize access="hasRole('${form_code}_${export}')"> --%>
									<button type="button" class="btn btn-primary"
										ng-click="exportExcel()" ng-disabled="operatingExp.analexpcheck">
										<i class="fa fa-download"> </i>Export Excel
									</button>
									
								<!-- 		<button type="button" class="btn btn-primary"
										ng-click="monthlyPerformanceExcel()" ng-disabled="operatingExp.analmexpcheck">
										<i class="fa fa-download"> </i>Monthly Performance Report
									</button> -->
									<%-- </security:authorize> --%>
									<button class="btn btn-info" type="reset" type="button"
										class="btn btn-success" ng-click="formreset()">
										<i class="fa fa-undo"> </i>Reset
									</button>
									<div class="excelexportoption"></div>
								</div>
							</div>
						</div>
						<br>
						<div class="row">
							<div class="col-xs-12">
								<div id="jqgrid">
									<table id="opExpensesGrid"></table>
									<div id="opExpensesPage"></div>
								</div>
							</div>
						</div>


					</form>
				</div>
				<!-- /panel-body -->
			</div>
			<!-- /panel-default -->
		</div>
	</div>
</div>