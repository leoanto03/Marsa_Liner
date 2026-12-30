<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<input type="hidden" value="${form_code}" id="form_code_id">
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel panel-default panel-default-list">
			<%@include file="/views/layout/panel-header-form.jsp"%>
		</div>
		<div class="panel-body">
			<form class="form-horizontal" name="boundWiseUtilizationForm">
				<div class="row">
					<div class="col-sm-12 col-md-10 col-lg-10">
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group form-group-label-left">
									<label class="col-md-4 control-label"> From Date <span
										style="color: red;"> *</span>
									</label>
									<div class="col-md-5">
										<ng-bs3-datepicker data-ng-model="bWise.fromDate"
											date-format="DD/MM/YYYY "
											form-name="boundWiseUtilizationForm" name="fromDate"
											id="fromDate" validation="required" friendly-name="From Date" />
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group form-group-label-left">
									<label class="col-md-4 control-label"> To Date <span
										style="color: red;"> *</span>
									</label>
									<div class="col-md-5">
										<ng-bs3-datepicker data-ng-model="bWise.toDate"
											date-format="DD/MM/YYYY "
											form-name="boundWiseUtilizationForm" name="toDate"
											id="toDate" validation="required" friendly-name="To Date" />
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label">Sector<span
										style="color: red;"> *</span></label>
									<div class="col-md-7 inputGroupContainer">
										<select id="sectorId" multiple="multiple" name="sectorId"
											ng-model="bWise.lsector"
											ng-options="option.id for option in serviceList"
											data-dropdownmultiselect>
											<option data-ng-repeat="option in serviceList"
												value="{{getsectorId(option)}}"
												data-ng-bind-template="{{option.sectorId}}"></option>
										</select>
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
								<button class="btn btn-primary" ng-click="excelExport(bWise)">
									<i class="fa fa-search"></i>Export Excel
								</button>
							</security:authorize>
							<a id="excelExportBwiseUtil" style="display: none"
								ng-href={{bWise.filePath}} download={{bWise.fileName}}></a>
						</div>
					</div>
				</div>
			</form>
		</div>
		<!-- /panel-body -->
	</div>
	<!-- /panel-default -->
</div>
<!-- /wrapper-md -->



