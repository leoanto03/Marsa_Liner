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
								<label class="col-md-4 control-label"><b>Region</b><span
									style="color: red;"> </span>
								</label>
								<div class="col-md-5">
									<!-- <input type="text" class="form-control input-sm" name="port"
										id="port" ng-model="containerOnHire.port" friendly-name="PORT" /> -->
										
									<label class="control-label">{{salesplan.regionName}}</label>	
									<!-- <selectivity list="regionList" property="salesplan.region"
										id="region" ng-model="salesplan.region" validation="required"
										name="region" form-name="localForm" friendly-name="Region" disabled="true"></selectivity> -->
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"><b>Country</b> <span
									style="color: red;"> </span></label>
								<div class="col-md-5">
									<!-- <input type="text" class="form-control input-sm" name="port"
										id="port" ng-model="containerOnHire.port" friendly-name="PORT" /> -->
									
									<label class="control-label">{{salesplan.countryName}}</label>	
									
									<!-- <selectivity list="countrylist" property="salesplan.country"
										id="country" ng-model="salesplan.country"
										validation="required" name="country" form-name="localForm"
										friendly-name="Year" disabled="true"></selectivity> -->
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"><b>Destination</b> <span
									style="color: red;"> </span></label>
								<div class="col-md-5">
									<!-- <input type="text" class="form-control input-sm" name="port"
										id="port" ng-model="containerOnHire.port" friendly-name="PORT" /> -->
								
								<label class="control-label">{{salesplan.destination}}</label>
								
								</div>
							</div>
							<!-- <div class="form-group">
								<label class="col-md-4 control-label"><b>Objective</b><span
									style="color: red;"> </span></label>
								<div class="col-md-5">

                                 <label class="control-label">{{salesplan.objective}}</label>
                                 
                                 
									<selectivity list="objectiveList"
										property="salesplan.objective" id="objective"
										ng-model="salesplan.objective" validation="required"
										name="objective" form-name="localForm"
										friendly-name="objective" disabled="true"></selectivity>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"><b> Time/Period</b> </label>
								<div class="col-md-5">
								
								<label class="control-label">{{salesplan.period}}</label>
									<selectivity list="periodList" property="salesplan.period"
										id="period" ng-model="salesplan.period" name="period"
										form-name="localForm" validation="required"
										friendly-name="Period" disabled="true"></selectivity>

								</div>
							</div> -->
					</div>
					<div class="col-sm-12 col-md-12 col-lg-6">
						<fieldset>

							<div class="form-group">
								<label class="col-md-4 control-label"><b>Customer</b> <span
									style="color: red;"> </span></label>
								<div class="col-md-5">
									<!-- <input type="text" class="form-control input-sm" name="port"
										id="port" ng-model="containerOnHire.port" friendly-name="PORT" /> -->
								
								<label class="control-label">{{salesplan.customerId}}</label>
								
								
								<!-- <input type="text" class="form-control input-sm"
										name="customerId" id="customerId" form-name="localForm"
										ng-model="salesplan.customerId"
										typeahead="ac.text as ac.text for ac in customerList| filter:$viewValue |limitTo:50 "  
										typeahead-min-length='1' typeahead-input-formatter="fetchSelectedCustomerName($model,salesplan)"
										friendly-name="Customer" disabled="true"/> -->		
										
									<!-- <selectivity list="customerList"
										property="salesplan.customerId" id="region"
										ng-model="salesplan.customerId" validation="required"
										name="customerId" form-name="localForm"
										friendly-name="Cutomer"></selectivity> -->
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-4 control-label"><b>Customer Type</b> <span
									style="color: red;"> </span></label>
								<div class="col-md-5">
									<!-- <input type="text" class="form-control input-sm" name="port"
										id="port" ng-model="containerOnHire.port" friendly-name="PORT" /> -->
								
								<label class="control-label">{{salesplan.customerType}}</label>
								
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-4 control-label"><b> Time/Period</b> </label>
								<div class="col-md-5">
								
								<label class="control-label">{{salesplan.period}}</label>
									<!-- <selectivity list="periodList" property="salesplan.period"
										id="period" ng-model="salesplan.period" name="period"
										form-name="localForm" validation="required"
										friendly-name="Period" disabled="true"></selectivity> -->

								</div>
							</div>


							<!-- <div class="form-group">
								<label class="col-md-4 control-label"><b>Customer Type</b><span
									style="color: red;"> </span></label>
								<div class="col-md-5">

                                 <label class="control-label">{{salesplan.customerType}}</label>
									<selectivity list="categoryList"
										property="salesplan.customerType" id="region"
										ng-model="salesplan.customerType" validation="required"
										name="customerType" form-name="localForm"
										friendly-name="customerType" disabled="true"></selectivity>
								</div>
							</div>


							<div class="form-group">
								<label class="col-md-4 control-label"><b>Date Of Call</b><span
									style="color: red;"> </span></label>
								<div class="col-md-5">
                                   <label class="control-label">{{salesplan.dateOfCall}}</label>
									
									<ng-bs3-datepicker data-ng-model="salesplan.dateOfCall"
										id="dateOfCall" name="dateOfCall" form-name="localForm" disabled="true"/>

								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"><b>Assign To</b><span
									style="color: red;"> </span>
								</label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="port"
										id="port" ng-model="containerOnHire.port" friendly-name="PORT" />
										
									<label class="control-label">{{salesplan.salesPersonName}}</label>		
										
									<selectivity list="executiveList"
										property="salesplan.salesPerson" id="salesPerson"
										ng-model="salesplan.salesPerson" validation="required"
										name="salesPerson" form-name="localForm"
										friendly-name="Region" disabled="true"></selectivity>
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
						
						<th colspan=1 class="width_10">POL<span
							style="color: red;"> </span></th>
						
						<th colspan=1 class="width_10">POD <span
							style="color: red;"> </span>
						</th>
						<th colspan=1 class="width_10">Current Rates <span
							style="color: red;"> </span>
						</th>
						<th colspan=1 class="width_10">Competition <span
							style="color: red;"> </span>
						</th>
						
                        <th colspan=1 class="width_10">Annual Volume <span
							style="color: red;"> </span>
						</th>
						<th colspan=1 class="width_10">Dry (TEUs)<span
							style="color: red;"> </span></th>
						<th colspan=1 class="width_10">RF (TEUs)<span
							style="color: red;"> </span></th>
				        <th colspan=1 class="width_15">General Remarks<span
							style="color: red;"> </span></th>

					</tr>
				</thead>
				<tbody ng-repeat="(trIndex,row) in salesplan.localDtl">
					<tr>
						
						<td class="width_10">
							<div class="row">
								<div class="col-xs-12">
                                     <label class="control-label">{{row.polName}}</label>

									<!-- <selectivity list="polList" property="row.pol"
										id="pol{{trIndex}}" data-ng-model="row.pol"
										name="pol{{trIndex}}"
										friendly-name="{{ 'Row' + $index + '(POL)'}}"
										form-name="localForm" disabled="true"></selectivity> -->

								</div>
							</div>
						</td>
						<td class="width_10">
							<div class="row">
								<div class="col-xs-12">
                                    <label class="control-label">{{row.podName}}</label>
									
									<!-- <selectivity list="podList" property="row.pod"
										id="pod{{trIndex}}" data-ng-model="row.pod"
										name="pod{{trIndex}}"
										friendly-name="{{ 'Row' + $index + '(POD)'}}"
										form-name="localForm" disabled="true"></selectivity> -->

								</div>
							</div>
						</td>
						<td class="width_10">
							<div class="row">
								<div class="col-xs-12">
                                     <label class="control-label">{{row.currentRates}}</label>

									<!-- <selectivity list="polList" property="row.pol"
										id="pol{{trIndex}}" data-ng-model="row.pol"
										name="pol{{trIndex}}"
										friendly-name="{{ 'Row' + $index + '(POL)'}}"
										form-name="localForm" disabled="true"></selectivity> -->

								</div>
							</div>
						</td>
						<td class="width_10">
							<div class="row">
								<div class="col-xs-12">
                                     <label class="control-label" style="text-align: left;">{{row.competition}}</label>

									<!-- <selectivity list="polList" property="row.pol"
										id="pol{{trIndex}}" data-ng-model="row.pol"
										name="pol{{trIndex}}"
										friendly-name="{{ 'Row' + $index + '(POL)'}}"
										form-name="localForm" disabled="true"></selectivity> -->

								</div>
							</div>
						</td>
						
						<td class="width_10">
							<div class="row">
								<div class="col-xs-12">
                                     <label class="control-label">{{row.annualVolume}}</label>

									<!-- <selectivity list="polList" property="row.pol"
										id="pol{{trIndex}}" data-ng-model="row.pol"
										name="pol{{trIndex}}"
										friendly-name="{{ 'Row' + $index + '(POL)'}}"
										form-name="localForm" disabled="true"></selectivity> -->

								</div>
							</div>
						</td>
						
						<td class="width_10">
							<div class="row">
								<div class="col-xs-12">
                                    <label class="control-label">{{row.dfteu}}</label>
									
									<!-- <input type="text" class="form-control input-sm" maxlength=255
										data-ng-model="row.dfteu" name="dfteu{{trIndex}}"
										friendly-name="{{ 'Row' + $index + '(dfteu)'}}" disabled/> -->

								</div>
							</div>
						</td>
						<td class="width_10">
							<div class="row">
								<div class="col-xs-12">
								<label class="control-label">{{row.rfteu}}</label>
								
									<!-- <input type="text" class="form-control input-sm" maxlength=255
										data-ng-model="row.rfteu" name="rfteu{{trIndex}}"
										friendly-name="{{ 'Row' + $index + '(rfteu)'}}" disabled/> -->

								</div>
							</div>
						</td>
						
						<td class="width_10">
							<div class="row">
								<div class="col-xs-12">
                                     <label class="control-label" style="text-align: left;">{{row.generalRemarks}}</label>

									<!-- <selectivity list="polList" property="row.pol"
										id="pol{{trIndex}}" data-ng-model="row.pol"
										name="pol{{trIndex}}"
										friendly-name="{{ 'Row' + $index + '(POL)'}}"
										form-name="localForm" disabled="true"></selectivity> -->

								</div>
							</div>
						</td>

					</tr>


				</tbody>
			</table>
			
			<br> <br> <br>
		</div>
		<br>

		<div class="form-actions">
			<div class="row">
				<div class="col-md-12">
					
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





