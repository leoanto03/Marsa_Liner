<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
.table>tbody>tr>td, .table>tfoot>tr>td {
	padding: 4px 12px;
	font-size: 14px;
	vertical-align: middle;
}

.table>thead>tr>th {
	padding: 0px 14px 0px 14px;
	font-size: 12px;
}
/*  .tempColor>th {
  background: #4caf50 !important;
}	 */
.tempColor>th {
	padding: 0px 14px 0px 14px !important;
	font-size: 12px !important;
	background: #42a5f5 !important;
	vertical-align: bottom !important;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Operations</a></li>
				<li><a>OPS Reports</a></li>
				<li><a>Voyage Wise C/H Report</a></li>
			</ol>
		</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="wrapper-md">
			<div class="panel panel-default panel-default-form">
				<div class="panel-body">
					<form name="summaryObjensesForm" class="form-horizontal">
						<div class="row">
							<div class="col-xs-4 col-md-4">
								<fieldset>
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-4">From Date  <span style="color: red;">*</span> </label> 
										<div class="col-md-7"> <ng-bs3-datepicker data-ng-model="robreport.fromDate" date-format="DD/MM/YYYY" id="sch_start_date" /> </div>
									</div>
								</fieldset>
							</div>
							<div class="col-xs-4 col-md-4" style="margin-left: -60px;">
								<fieldset>
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-4">To Date  <span style="color: red;">*</span>  </label>
										<div class="col-md-7"> <ng-bs3-datepicker data-ng-model="robreport.toDate" date-format="DD/MM/YYYY" id="sch_start_date" /> </div>
									</div>
								</fieldset>
							</div>
							<div class="col-xs-4 col-md-4" style="margin-left: -60px;">
								<fieldset>
									<div class="form-group">
										<label class="col-md-4 control-label">Service</label>
										<div class="col-md-8">
											<select id="txtGroupCode" multiple="multiple"
												name="multiselect[]" ng-model="robreport.objSectorCodes"
												ng-options="option.text for option in sectorList"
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
						</div>
					</form>
					<div class="form-actions"
						style="display: flex; justify-content: center;">

						<div class="row">
							<div>
								<div class="col-md-3" style="margin-top: 25px;margin-left: 15px;">
									<button style="border-radius: 5px;" id="exportXl" type="button"
										class="btn btn-primary btn-m"
										ng-click="exportVoyageCosting(robreport)">
										<i class="fa fa-print"></i>Export To Excel
									</button>
								</div>
								<div class="col-md-2 " style="margin-top: 25px;margin-left: 60px;">
									<button style="border-radius: 5px;" type="button"
										class="btn btn-success btn-m" ng-click="reset()">
										<i class="fa fa-refresh"></i>Refresh
									</button>
								</div>
							</div>
							<div class="excel"></div>
						</div>
					</div>

				</div>
			</div>
		</div>
	</div>
</div>
