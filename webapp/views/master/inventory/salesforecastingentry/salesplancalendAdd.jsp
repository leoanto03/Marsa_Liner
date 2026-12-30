<style>
.field_set {
	border-color: #606060;
	border-style: solid;
}

.setBorder {
	border-style: solid;
	border-width: 1px;
}

 
a:visited {
	text-decoration: none;
}

.displaynone {
	display: none;
}

.displayblock {
	display: inline-block;
}
 
a:hover {
	text-decoration: underline;
}

  
div#dependVisa1>ul {
	margin-left: -43% !important;
}

div#dependVisa>ul {
	margin-top: -75% !important;
}
</style>
<div class="breadcrumb-wrapper ng-scope">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			
			<form class="form-horizontal" name="salesPlanForm" id="profileForm"
				novalidate method="post" ng-init="setForm(this);">
				<div class="row" style="padding-bottom: 5%;">
					<div class="col-sm-12 col-md-12 col-lg-12 padding-top-10">
						<div class="col-sm-4 col-md-4 col-lg-4">
							
							<div class="form-group ">
									<label class="col-md-3 control-label">Region 
									</label>
									<div class="col-md-5">
										<selectivity list="regionlist"property="salescalen.region"ng-model="salescalen.region"
											friendly-name="region" name="region"
											form-name="salesPlanForm" validation="required" disabled="TCFlag || LCFlag || CCFlag || ACFlag"></selectivity>
                                   </div>               
								</div>
							
							<div class="form-group">
								<label class="col-md-3 control-label">Territory Code </label>
								<div class="col-md-5 inputGroupContainer">
									<selectivity list="territoryList" property="salescalen.territoryCode"
										id="country" ng-model="salescalen.territoryCode" data-toggle="tooltip""
										form-name="salesPlanForm" validation="required"
										name="territoryCode"   disabled="TCFlag"	
										></selectivity> 
								</div>
								<!-- <div class="col-md-5 inputGroupContainer" ng-if="isEdit">
									<input type="text" class="form-control input-sm"
										ng-model="territory.territoryCode" name="territoryCode"
										data-message-id="territoryCode" 
										friendly-name="Territory Code " maxlength="40" validation="required" disabled="true">
								</div> -->
							</div>
							
							<!-- <div class="form-group">
							  <label class="col-md-3 control-label">Week</label>
								<div class="col-md-5">
								  <selectivity list="weekList" property="salescalen.week"
										id="week" ng-model="salescalen.week" data-toggle="tooltip""
										name="week"	
										></selectivity> 								
								</div>
							</div> -->
						<!-- 	<div class="form-group">
                                <label class="col-md-3 control-label" style="padding-top: 7px;">Type</label>
                                  <div class="col-md-5">
       		                         <selectivity list="typeList" property="salescalen.type" id="type"
										ng-model="salescalen.type"  name="type"
									friendly-name="type"></selectivity>
                                 </div>
                              </div> -->
						</div>
						
						<div class="col-sm-4 col-md-4 col-lg-4">

							<fieldset>
							
							<div class="form-group" ng-if="!CCFlag">
								 <label class="col-md-3 control-label" style="    padding-top: 7px;"> Country</label>
								<div class="col-md-5 inputGroupContainer">
									<selectivity list="countryList" property="salescalen.country"
										id="country" ng-model="salescalen.country" data-toggle="tooltip" title="Please Enter Country"
										form-name="salesPlanForm" validation="required" 
										name="country"	disabled="TCFlag || LCFlag  || ACFlag" 
										></selectivity> 
								</div>
							</div>
						
						<div class="form-group" ng-if="CCFlag">
								 <label class="col-md-3 control-label" style="    padding-top: 7px;"> Country</label>
								<div class="col-md-5 inputGroupContainer">
									<selectivity list="countryList" property="salescalen.country"
										id="country" ng-model="salescalen.country" data-toggle="tooltip" title="Please Enter Country"
										name="country"	 form-name="salesPlanForm" validation="required" 
										></selectivity> 
								</div>
							</div>
						
						  <div class="form-group">
                             <label class="col-md-3 control-label" style="padding-top: 7px;">Year</label>
                               <div class="col-md-5">
       	                    	  <selectivity list="yrList" property="salescalen.year" id="year"
										ng-model="salescalen.year"  name="year"
									friendly-name="year"></selectivity>
                              </div>
                             </div>
                             
                             
							</fieldset>
						</div>
						
						<div class="col-sm-4 col-md-4 col-lg-4">

							<fieldset>
						     
						   <div class="form-group" ng-if="!ACFlag">
                             <label class="col-md-3 control-label" style="padding-top: 7px;">Port</label>
                               <div class="col-md-5">
       		                    <selectivity list="portList" property="salescalen.location" id="location"
								form-name="salesPlanForm" validation="required" 	ng-model="salescalen.location"  name="location"  
									friendly-name="location"></selectivity>
                                  </div>
                               </div>
                               
                               <div class="form-group" ng-if="ACFlag">
                             <label class="col-md-3 control-label" style="padding-top: 7px;">Port</label>
                               <div class="col-md-5">
       		                    <selectivity list="agentPortList" property="salescalen.location" id="location"
									form-name="salesPlanForm" validation="required"	ng-model="salescalen.location"  name="location"   
									friendly-name="location"></selectivity>
                                  </div>
                               </div>
							
							<div class="form-group">
                              <label class="col-md-3 control-label">Month</label>
                                 <div class="col-md-5">
       		                         <selectivity list="modifiedMonthList" property="salescalen.month" id="month"
										form-name="salesPlanForm" validation="required" ng-model="salescalen.month"  name="month" 
									friendly-name="month"></selectivity>
  								 </div>
                               </div>	
							</fieldset>
						</div>
					</div>
				</div>
 		 	<div class="table-responsive">
					<div class="panel-body" style="width: 150%;">
						<div class="row" id="items">
							<table class="table table-striped b-t b-light">
							
						<thead>
							<tr>
								<th colspan=1 class="width_1">Select</th>
								
								<th colspan=1 class="width_6 text-center">  <span
									style="color: red;">*</span>Call Date </th>
								
								<th colspan=1 class="width_6 text-center">Week </th>
							
								<th colspan=1 class="width_5 text-center">Territory Code </th>
								
								<th colspan=1 class="width_5 text-center">Customer</th> 
								
								<th colspan=1 class="width_5 text-center">Cap Code </th>
                                
								<th colspan=1 class="width_5 text-center">New/Existing</th> 
								
				                <th colspan=1 class="width_5 text-center">Customer Type</th> 
				                
								<!-- <th colspan=1 class="width_5 text-center">Area Location</th>  -->
								
								<th colspan=1 class="width_5 text-center">Objective</th> 
								
								<th colspan=1 class="width_5 text-center">Call Mode</th> 
								
								<th colspan=1 class="width_5 text-center">Appointment/Walk in</th> 
								
								<th colspan=1 class="width_6 text-center">Time Slot</th> 
								
								
                           </tr>
						</thead>
						<tbody ng-repeat="(trIndex,row) in salescalen.salescalenDtl" ng-controller="tableCtrlIN">
							<tr>
								<td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.select" id="section{{trIndex}}"><i></i></label></td>

							<td class="width_6" >
									<div class="row">
										<div class="col-xs-12">
                                         <ng-bs3-datepicker data-ng-model="row.meetDate" ng-change = "calTotalTues(row.meetDate,trIndex);"
										    id="meetDate{{trIndex}}" name="meetDate{{trIndex}}" 
										     friendly-name="{{ 'Row' + $index + '(Call Date)'}}"  validation="required"/>
										</div>
									</div>
								</td>
									
								<td class="width_6" >
									<div class="row">
										<div class="col-xs-12">
                                          <input type="text" class="form-control input-sm"
												maxlength=255 data-ng-model="row.week"
												name="week{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(week)'}}" disabled="true"/>
										</div>
									</div>
								</td>
								
									<td class="width_5" >
									<div class="row">
										<div class="col-xs-12">
                                           <input type="text" class="form-control input-sm"
												maxlength=255 data-ng-model="row.territoryCodeDtl"
												name="territoryCodeDtl{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(territoryCodeDtl)'}}" disabled="true"/>

										</div>
									</div>
								</td>
								<td class="width_5" >
									<div class="row">
										<div class="col-xs-12">

 									    <input type="text" class="form-control input-sm" autocomplete="disabled"
										data-ng-model="row.customerName" 
										 validation="required"
										friendly-name="{{ 'Row' + $index + '(customerName)'}}"  name="customerName{{trIndex}}"
										typeahead-min-length='1'
										typeahead="r.customerName as r.customerName for r in customerDropList1 | filter:$viewValue | limitTo:10"
										id="customerName{{trIndex}}"  />
								</div>

					 					</div>
									</div>
								</td>
								<td class="width_5" >
									<div class="row">
										<div class="col-xs-12">
										
										<input type="text" class="form-control input-sm"
												maxlength=255 data-ng-model="row.customer"
												name="customer{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(customer)'}}" disabled="true"/>

										</div>
									</div>
								</td>
									<td class="width_5" >
									<div class="row">
										<div class="col-xs-12">

										<selectivity list="newList"
												property="row.customerType" id="customerType{{trIndex}}"
												data-ng-model="row.customerType"
												name="customerType{{trIndex}}" disabled="true"
											></selectivity>

										</div>
									</div>
								</td>
								<td class="width_5" >
									<div class="row">
										<div class="col-xs-12">

										<selectivity list="actvityList"
												property="row.activity" id="activity{{trIndex}}"
												data-ng-model="row.activity"
												name="activity{{trIndex}}"
											></selectivity>


										</div>
									</div>
								</td>
							<!-- 	<td class="width_5" >
									<div class="row">
										<div class="col-xs-12">
									       <input type="text" class="form-control input-sm"
												maxlength=255 data-ng-model="row.locationDtl"
												name="locationDtl{{trIndex}}" autocomplete="off"
												friendly-name="{{ 'Row' + $index + '(locationDtl)'}}" />

										</div>
									</div>
								</td> -->
							   <td class="width_5" >
									<div class="row">
										<div class="col-xs-12">

									    <selectivity list="objectiveList"
												property="row.objective" id="objective{{trIndex}}"
												data-ng-model="row.objective"
												name="objective{{trIndex}}"
											></selectivity>

										</div>
									</div>
								</td>
								<td class="width_5" >
									<div class="row">
										<div class="col-xs-12">

									<selectivity list="modeList"  autocomplete="false"
												property="row.mode" id="mode{{trIndex}}"
												data-ng-model="row.mode"
												name="mode{{trIndex}}"
											></selectivity>

										</div>
									</div>
								</td>
								<td class="width_5" >
									<div class="row">
										<div class="col-xs-12">

									<selectivity list="appoinmentList"
												property="row.appointment" id="appoinment{{trIndex}}"
												data-ng-model="row.appoinment"
												name="appoinment{{trIndex}}"
											></selectivity>

										</div>
									</div>
								</td>
								<td class="width_6" >
									<div class="row">
										<div class="col-xs-12">

									<selectivity list="timeList"
												property="row.planTimeSlot" id="planTimeSlot{{trIndex}}"
												data-ng-model="row.planTimeSlot"
												name="planTimeSlot{{trIndex}}"
											></selectivity>

										</div>
									</div>
								</td>
								
								
							</tr>
						

						</tbody>
					</table>
					<div class="padding-right-5" id="AddOrRmvebtn">
						<button ng-click="addCalenRow(trIndex)" class="btn btn-sm btn-info"
							tooltip="Add Row" ng-disabled="" type="button">
							<i class="fa fa-plus"></i>
						</button>
						<button class="btn btn-sm btn-info" ng-click="addCalenRow()"
							style="display: none;" tooltip="ssssss Row" id="buttontemp"
							type="button">
							<i class="fa fa-plus"></i>
						</button>
						<button ng-click="removeCalenRow()" class="btn btn-sm btn-danger"
							type="button" tooltip="Delete">
							<i class="fa  fa-trash-o"></i>
						</button>
					</div>
					<br> <br> <br>
				</div>
								</div>
				
								</div>
				
 			
			
			
				<div class="form-actions-tab">
					<div class="row" align="center">
						<div class="col-md-12">
							<button class="btn btn-success" ng-if="!isEdit" type="button"
								ng-click="saveCalen(salesPlanForm,salescalen)">
								<i class="fa fa-save"></i> Save
							</button>
							
							<!-- <button class="btn btn-info" type="button"
								data-ng-click="resetcalen(salesPlanForm)">
								<i class="fa fa-undo"></i> Reset
							</button> -->
							<button class="btn btn-danger" type="button"
								data-ng-click="cancel();">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>
			</form>
			
</div>
</div>
</div>



		