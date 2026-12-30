<style>
input.check-box-style {
	margin-left: 90px;
	width: 40px;
	height: 22px;
}
</style>



<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/templates/panel-header-form.jsp"%>
		<div class="panel-body">
			<form name="localForm" class="form-horizontal" novalidate>
				<div class="row">
					
					<div class="col-sm-12 col-md-12 col-lg-6">
						<fieldset>


							<div class="form-group">
								<label class="col-md-4 control-label">Region<span
									style="color: red;"> *</span>
								</label>
								<div class="col-md-5">
									<!-- <input type="text" class="form-control input-sm" name="port"
										id="port" ng-model="containerOnHire.port" friendly-name="PORT" /> -->
									<selectivity list="regionList" property="salesplan.region"
										id="region" ng-model="salesplan.region" validation="required"
										name="region" form-name="localForm" friendly-name="Region"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Country <span
									style="color: red;"> *</span></label>
								<div class="col-md-5">
									<!-- <input type="text" class="form-control input-sm" name="port"
										id="port" ng-model="containerOnHire.port" friendly-name="PORT" /> -->
									<selectivity list="countrylist" property="salesplan.country"
										id="country" ng-model="salesplan.country"
										validation="required" name="country" form-name="localForm"
										friendly-name="Year"></selectivity>
								</div>
							</div>
						 <div class="form-group">
								<label class="col-md-4 control-label">Destination<span
									style="color: red;"></span></label>
								<div class="col-md-5">

									<input type="text" class="form-control input-sm" id="destination" name="destination" ng-model="salesplan.destination"
									form-name="localForm"/>
								</div>
							</div> 

							
					</div>
					<div class="col-sm-12 col-md-12 col-lg-6">
						<fieldset>

							<div class="form-group">
								<label class="col-md-4 control-label">Customer <span
									style="color: red;"> *</span></label>
								<div class="col-md-5">
									<!-- <input type="text" class="form-control input-sm" name="port"
										id="port" ng-model="containerOnHire.port" friendly-name="PORT" /> -->
								<input type="text" class="form-control input-sm"
										name="customerId" id="customer" form-name="localForm"
										ng-model="salesplan.customerId"
										typeahead="ac.text as ac.text for ac in customerList| filter:$viewValue |limitTo:50 "  
										typeahead-min-length='1' typeahead-input-formatter="fetchSelectedCustomerName($model,salesplan)"
										friendly-name="Customer"/>		
										
									<!-- <selectivity list="customerList"
										property="salesplan.customerId" id="region"
										ng-model="salesplan.customerId" validation="required"
										name="customerId" form-name="localForm"
										friendly-name="Cutomer"></selectivity> -->
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-4 control-label">Customer Type<span
									style="color: red;"></span></label>
								<div class="col-md-5">

									<selectivity list="categoryList"
										property="salesplan.customerType" id="region"
										ng-model="salesplan.customerType" validation="required"
										name="customerType" form-name="localForm"
										friendly-name="customerType"></selectivity>
								</div>
							</div> 
							
							<div class="form-group">
								<label class="col-md-4 control-label"> Time/Period<span
									style="color: red;"> *</span> </label>
								<div class="col-md-5">
									<selectivity list="periodList" property="salesplan.period"
										id="period" ng-model="salesplan.period" name="period"
										form-name="localForm" validation="required"
										friendly-name="Period"></selectivity>

								</div>
							</div>


							 


							<!-- <div class="form-group">
								<label class="col-md-4 control-label">Date Of Call<span
									style="color: red;"> *</span></label>
								<div class="col-md-5">

									<ng-bs3-datepicker data-ng-model="salesplan.dateOfCall"
										id="dateOfCall" name="dateOfCall" form-name="localForm" />

								</div>
							</div> -->
							<!-- <div class="form-group">
								<label class="col-md-4 control-label">Assign To<span
									style="color: red;"></span>
								</label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="port"
										id="port" ng-model="containerOnHire.port" friendly-name="PORT" />
									<selectivity list="executiveList"
										property="salesplan.salesPerson" id="salesPerson"
										ng-model="salesplan.salesPerson" 
										name="salesPerson" form-name="localForm"
										friendly-name="Region"></selectivity>
								</div>
							</div> -->

							<!-- <div class="form-group">
								<label class="col-md-4 control-label">Year<span style="color: red;"> *</span> </label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="port"
										id="port" ng-model="containerOnHire.port" friendly-name="PORT" />
									<selectivity list="yearList" property="salesplan.year"
										id="year" ng-model="salesplan.year" validation="required"
										name="year" form-name="localForm" friendly-name="Year"></selectivity>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">Month<span style="color: red;"> *</span></label>
								<div class="col-md-5">
									<selectivity list="monthList" property="salesplan.month"
										id="month" ng-model="salesplan.month" validation="required"
										name="month" form-name="localForm" friendly-name="Month"></selectivity>

								</div>
							</div>
							
							
							<div class="form-group">
								<label class="col-md-4 control-label">Week<span style="color: red;"> *</span></label>
								<div class="col-md-5">
									<selectivity list="weekList" property="salesplan.week"
										id="week" ng-model="salesplan.week" validation="required"
										name="week" form-name="localForm" friendly-name="week"></selectivity>

								</div>
							</div> -->






						</fieldset>
					</div>
					<div></div>
					</fieldset>
				</div>
		</div>
		<label class="control-label"></label>
		<div class="table-responsive clear">
			<table class="table table-striped b-t b-light">
				<thead>
					<tr>
						<th colspan=1 class="width_1">Select</th>
						

						<th colspan=1 class="width_10 text-center">POL<span
							style="color: red;"> </span></th>
						
						<th colspan=1 class="width_10 text-center">POD <span
							style="color: red;"> </span>
						</th>
						<th colspan=1 class="width_10 text-center">Current Rates <span
							style="color: red;"> </span>
						</th>
						<th colspan=1 class="width_10 text-center">Competition <span
							style="color: red;"> </span>
						</th>
						
					</tr>
				</thead>
				<tbody ng-repeat="(trIndex,row) in salesplan.localDtl">
					<tr>
						<td><label class="i-checks m-b-none"> <input
								type="checkbox" ng-model="row.select" id="section{{trIndex}}"><i></i></label></td>


						<td class="width_10">
							<div class="row">
								<div class="col-xs-12">

									<selectivity list="polList" property="row.pol"
										id="pol{{trIndex}}" data-ng-model="row.pol"
										name="pol{{trIndex}}"
										friendly-name="{{ 'Row' + $index + '(POL)'}}"
										form-name="localForm"></selectivity>

								</div>
							</div>
						</td>
						<td class="width_10">
							<div class="row">
								<div class="col-xs-12">

									<selectivity list="podList" property="row.pod"
										id="pod{{trIndex}}" data-ng-model="row.pod"
										name="pod{{trIndex}}"
										friendly-name="{{ 'Row' + $index + '(POD)'}}"
										form-name="localForm"></selectivity>

								</div>
							</div>
						</td>
						
						<td class="width_10">
							<div class="row">
								<div class="col-xs-12">

									<input type="text" class="form-control input-sm"
										data-ng-model="row.currentRates" name="currentRates{{trIndex}}"
										friendly-name="{{ 'Row' + $index + '(currentRates)'}}" />

								</div>
							</div>
						</td>
						
						<td class="width_10">
							<div class="row">
								<div class="col-xs-12">

									<!-- <input type="text" class="form-control input-sm"
										data-ng-model="row.competition" name="competition{{trIndex}}"
										friendly-name="{{ 'Row' + $index + '(competition)'}}" /> -->
										
									<textarea type="text" class="form-control input-sm"
												data-ng-model="row.competition" name="competition{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(competition)'}}" />	

								</div>
							</div>
						</td>
						
						
						
						

					</tr>
					
					
					<tr>
					<th></th>
					<th colspan=1 class="width_10 text-center">Annual Volume <span
							style="color: red;"> </span>
						</th>
						<th colspan=1 class="width_10 text-center">Dry (TEUs)<span
							style="color: red;"> </span></th>
						<th colspan=1 class="width_10 text-center">RF (TEUs)<span
							style="color: red;"> </span></th>
				        <th colspan=1 class="width_15 text-center">General Remarks<span
							style="color: red;"> </span></th>
					</tr>
					<td></td>
					<td class="width_10">
							<div class="row">
								<div class="col-xs-12">

									<input type="text" class="form-control input-sm"
										data-ng-model="row.annualVolume" name="annualVolume{{trIndex}}"
										friendly-name="{{ 'Row' + $index + '(annualVolume)'}}" />

								</div>
							</div>
						</td>
						
						<td class="width_10">
							<div class="row">
								<div class="col-xs-12">

									<input type="text" class="form-control input-sm" maxlength=255
										data-ng-model="row.dfteu" name="dfteu{{trIndex}}"
										friendly-name="{{ 'Row' + $index + '(dfteu)'}}" />

								</div>
							</div>
						</td>
						<td class="width_10">
							<div class="row">
								<div class="col-xs-12">
									<input type="text" class="form-control input-sm" maxlength=255
										data-ng-model="row.rfteu" name="rfteu{{trIndex}}"
										friendly-name="{{ 'Row' + $index + '(rfteu)'}}" />

								</div>
							</div>
						</td>
						
						<td class="width_10">
							<div class="row">
								<div class="col-xs-12">
									<textarea type="text" class="form-control input-sm"
												data-ng-model="row.generalRemarks" name="generalRemarks{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(generalRemarks)'}}" />

								</div>
							</div>
						</td>
					


				</tbody>
			</table>
			<div class="padding-right-5" id="AddOrRmvebtn">
				<button ng-click="addCredRow()" class="btn btn-sm btn-info"
					tooltip="Add Row" ng-disabled="" type="button">
					<i class="fa fa-plus"></i>
				</button>
				<button class="btn btn-sm btn-info" ng-click="addCredRow1()"
					style="display: none;" tooltip="ssssss Row" id="buttontemp"
					type="button">
					<i class="fa fa-plus"></i>
				</button>
				<button ng-click="removeCredRow()" class="btn btn-sm btn-danger"
					type="button" tooltip="Delete">
					<i class="fa  fa-trash-o"></i>
				</button>
			</div>
			<br> <br> <br>
		</div>
		<br>

		<div class="form-actions">
			<div class="row">
				<div class="col-md-12">
					<button class="btn btn-success" type="button" ng-if="!isEdit"
						class="btn btn-success" ng-click="save(localForm,salesplan)">
						<i class="fa fa-save"></i> Save

					</button>
					<button class="btn btn-success" type="button" ng-if="isEdit"
						class="btn btn-success" ng-click="update(localForm,salesplan)">
						<i class="fa fa-save"></i> Update
					</button>
					<!-- <button class="btn btn-info" type="button"
						data-ng-click="reset(localForm)">
						<i class="fa fa-undo"></i> Reset
					</button> -->
					<button class="btn btn-danger" type="reset" class="btn btn-success"
						ng-click="cancel()">
						<i class="fa fa-close"></i> Cancel
					</button>
				</div>
			</div>
		</div>




		</form>
	</div>
</div>
</div>





