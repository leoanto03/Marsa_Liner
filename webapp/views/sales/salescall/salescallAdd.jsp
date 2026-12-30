
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form name="salescallForm" class="form-horizontal" novalidate>
				<div class="row">

					<!-- <div class="col-sm-12 col-md-12 col-lg-6">
						<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label">Call Number<span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
								<label class="control-label" align="left">{{salescallAdd.callNumber}}
								</label>
									<input type="text" class="form-control input-sm"
										name="callNumber" id="callNumber" form-name="salescallForm"
										ng-model="salescallAdd.callNumber" validation="required"
										friendly-name="Call Number" disabled/>
								</div>
							</div>
						</fieldset>
					</div> -->
					<div class="col-sm-12 col-md-3 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">Customer<span
									style="color: red;">*</span></label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										name="customer" id="customer" form-name="salescallForm"
										ng-model="salescallAdd.customer"
										typeahead="ac.text as ac.text for ac in customerList| filter:$viewValue |limitTo:50 "
										typeahead-min-length='1' friendly-name="Customer" validation="required" />
									<!--	typeahead-input-formatter="fetchSelectedCustomerName($model,salescallAdd)"  -->
										
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label">Customer Type<span
									style="color: red;">*</span></label>
								<div class="col-md-6">

									<selectivity list="categoryList"
										property="salescallAdd.customerType" id="customerType"
										ng-model="salescallAdd.customerType" validation="required"
										name="customerType" form-name="salescallForm"
										friendly-name="CustomerType"></selectivity>
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-5 control-label">New/Existing</label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm" name="customerType1"
										id="customerType1" form-name="salescallForm"
										ng-model="salescallAdd.customerType1"
										friendly-name="New/Existing"  disabled="true"/>
								</div>
							</div>   

							<div class="form-group" ng-if = "isEdit != true">
								<label class="col-md-5 control-label">Type of Call<span
									style="color: red;">*</span></label>
								<div class="col-md-6">
									<selectivity list="typeOfCallList"
										property="salescallAdd.typeOfCall" id="typeOfCall"
										ng-model="salescallAdd.typeOfCall" name="typeOfCall"
										validation="required" friendly-name="Type of Call"
										form-name="salescallForm"></selectivity>
								</div>
							</div>
							
							<!-- <div class="form-group">
						  <label class="col-md-5 control-label">Type</label>
							<div class="col-md-6">
							    <input type="text" class="form-control input-sm"
										name="type" id="type" form-name="salescallForm"
										ng-model="salescallAdd.type" friendly-name="Type"  disabled="true"/>
							</div>
						</div> -->

							<div class="form-group">
								<label class="col-md-5 control-label">Mode of Contact</label>
								<div class="col-md-6">
									<selectivity list="modeOfContactList"
										property="salescallAdd.modeOfContact" id="modeOfContact"
										ng-model="salescallAdd.modeOfContact" name="modeOfContact"
										friendly-name="Mode of Contact" form-name="salescallForm"></selectivity>
								</div>
							</div>
						<div class="form-group">
						  <label class="col-md-5 control-label">Time Slot</label>
							<div class="col-md-6">
							    <input type="text" class="form-control input-sm"
										name="planTimeSlot" id="planTimeSlot" form-name="salescallForm"
										ng-model="salescallAdd.planTimeSlot" friendly-name="Time Slot"  disabled="true"/>
							</div>
						</div>
						
						<div class="form-group">
								<label class="col-md-5 control-label">Appointment/Walk in</label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm" name="appointment"
										id="appointment" form-name="salescallForm"
										ng-model="salescallAdd.appointment"
										friendly-name="Appointment/Walk in"  disabled="true"/>
								</div>
							</div>  
						</fieldset>

					</div>
                    
                <div class="col-sm-12 col-md-3 col-lg-4">
				   <fieldset>

						<div class="form-group">
						  <label class="col-md-5 control-label">Region</label>
							<div class="col-md-6">
							    <selectivity list="regionlist"property="salescallAdd.region"ng-model="salescallAdd.region"
											friendly-name="region" name="region"
											form-name="salescallForm" disabled="true"></selectivity>
							</div>
							</div>
							
                           <div class="form-group">
								<label class="col-md-5 control-label">Country</label>
								<div class="col-md-6">
									 <selectivity list="countrylist"property="salescallAdd.country"ng-model="salescallAdd.country"
											friendly-name="country" name="country"
											form-name="salescallForm" disabled="true"></selectivity>
								</div>
							</div>
                            
                            
                        <div class="form-group">
						  <label class="col-md-5 control-label">Location</label>
							<div class="col-md-6">
							    <selectivity list="locationlist"property="salescallAdd.location"ng-model="salescallAdd.location"
											friendly-name="location" name="location"
											form-name="salescallForm" disabled="true"></selectivity>
							</div>
						</div>

                         <div class="form-group">
								<label class="col-md-5 control-label">Year</label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm" name="year"
										id="year" form-name="salescallForm"
										ng-model="salescallAdd.year"
										friendly-name="Year"  disabled="true"/>
								</div>
							</div> 
							
							   <div class="form-group">
						  <label class="col-md-5 control-label">Month</label>
							<div class="col-md-6">
							    <input type="text" class="form-control input-sm"
										name="month" id="month" form-name="salescallForm"
										ng-model="salescallAdd.month" friendly-name="Month"  disabled="true"/>
							</div>
						</div>
						
						<div class="form-group">
								<label class="col-md-5 control-label">Week</label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm" name="week"
										id="week" form-name="salescallForm"
										ng-model="salescallAdd.week"
										friendly-name="Week"  disabled="true"/>
								</div>
							</div> 
							
							    
                         
						</fieldset>

					</div>
                    
					<div class="col-sm-12 col-md-3 col-lg-4">
						<fieldset>
                        
                        <div class="form-group">
								
								<label class="col-md-5 control-label">Territory Code<span
									style="color: red;"></span></label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										name="executiveName" id="executiveName" form-name="salescallForm"
										ng-model="salescallAdd.executiveName" friendly-name="Executive Name" />
									
							
							</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-5 control-label">Contact Person</label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										name="personMet" id="personMet" form-name="salescallForm"
										ng-model="salescallAdd.personMet" friendly-name="Person Met" />
								</div>
							</div>
                            
                            <div class="form-group">
								<label class="col-md-5 control-label">Designation</label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										name="designation" id="designation" form-name="salescallForm"
										ng-model="salescallAdd.designation"
										friendly-name="Designation" />
								</div>
							</div>
							
                          <div class="form-group">
								<label class="col-md-5 control-label">Email ID</label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm" name="emailId"
										id="emailId" form-name="salescallForm"
										ng-model="salescallAdd.emailId"
										ng-blur="validateEmail(salescallAdd.emailId)"
										friendly-name="Designation" placeholder='your@email.com' />
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-5 control-label">Phone Number</label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm" name="phoneNo"
										id="phoneNo" form-name="salescallForm"
										ng-model="salescallAdd.phoneNo"
										friendly-name="phoneNo" />
								</div>
							</div>
							
							
							<div class="form-group">
								<label class="col-md-5 control-label">Visit Date</label>
								<div class="col-md-6">
							<ng-bs3-datepicker data-ng-model="salescallAdd.visitDate" 
										id="visitDate" 
										name="visitDate"    friendly-name="Visit Date"
										form-name="salescallForm"  /> 
							</div>
							</div>
							
                         <!--   <div class="form-group">
						  <label class="col-md-5 control-label">Area Location</label>
							<div class="col-md-6">
							    <input type="text" class="form-control input-sm"
										name="locationDtl" id="locationDtl" form-name="salescallForm"
										ng-model="salescallAdd.locationDtl" friendly-name="Area Location"  disabled="true"/>
							</div>
						</div> -->
						
						
							   
						</fieldset>
					</div>

				</div>
				<br>
				<div class="table-responsive ">
				<div class="panel-body" style="width: 150%;">
						<div class="row" id="items">
					<table class="table table-striped b-t b-light">
						<thead>
							<tr>
								<th colspan=1 class="width_1" hidden>Select</th>
								<th colspan=1 class="width_8 text-center">Objective</th>
<!-- 								<th colspan=1 class="width_8 text-center">Cargo Type</th>
 -->								<th colspan=1 class="width_8 text-center">Update on Discussion </th>
								<th colspan=1 class="width_8 text-center">Support PODs</th>
								<th colspan=1 class="width_8 text-center">Remarks</th>
								<!-- <th colspan=1 class="width_10 text-center">Commodity</th> -->
								<!-- <th colspan=1 class="width_10 text-center">Date</th> -->
								<th colspan=1 class="width_8 text-center">Assign To</th>
								<th colspan=1 class="width_8 text-center">Next Call Date</th>
								<!-- <th colspan=1 class="width_10 text-center">Status</th> -->
							</tr>
							

						</thead>
						<tbody ng-repeat="(trIndex,row) in salescallAdd.objdetailList">
							<tr>
								<td hidden><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.select" id="section{{trIndex}}"><i></i></label></td>
								<td class="width_8">
									<div class="row">
										<div class="col-xs-12">
											<selectivity list="objectiveList" property="row.objective"
												id="objective{{trIndex}}" data-ng-model="row.objective"
												name="objective{{trIndex}}"
												friendly-name="{{ 'Row' + $trindex + '(objective)'}}"
												form-name="salescallForm"></selectivity>
										</div>
									</div>
								</td>
							<!-- 	<td class="width_8">
									<div class="row">
										<div class="col-xs-12">
											<selectivity list="commodityList"
												property="row.cargoType" id="cargoType{{trIndex}}"
												data-ng-model="row.cargoType"
												name="cargoType{{trIndex}}"
												friendly-name="{{ 'Row' + $trindex + '(cargoType)'}}"
												form-name="salescallForm"></selectivity>
										</div>
									</div>
								</td> -->
								 <td class="width_8">
									<div class="row">
										<div class="col-xs-12">
											<textarea type="text" class="form-control input-sm"
												data-ng-model="row.objdiscussionUpd" name="objdiscussionUpd{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(objdiscussionUpd)'}}" />
										</div>
									</div>
								</td>
								<td class="width_8">
									<div class="row">
										<div class="col-xs-12">
											<textarea type="text" class="form-control input-sm"
												data-ng-model="row.conditions" name="conditions{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(conditions)'}}" />
										</div>
									</div>
								</td>
								<td class="width_8">
									<div class="row">
										<div class="col-xs-12">
											<textarea type="text" class="form-control input-sm"
												data-ng-model="row.objRemarks" name="objRemarks{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(objRemarks)'}}" />
										</div>
									</div>
								</td>
								
								<td class="width_8">
									<div class="row">
										<div class="col-xs-12">
											<selectivity list="assigntoList" property="row.assignto"
												id="assignto{{trIndex}}" data-ng-model="row.assignto"
												name="assignto{{trIndex}}"
												friendly-name="{{ 'Row' + $trindex + '(objective)'}}"
												form-name="salescallForm"></selectivity>
										</div>
									</div>
								</td>
								
								<td class="width_8">
									<div class="row">
										<div class="col-xs-12">
											<ng-bs3-datepicker data-ng-model="row.nextCallDate"
												id="nextCallDate" name="nextCallDate{{trIndex}}"
												form-name="salescallForm"
												friendly-name="{{ 'Row' + $index + 'nextCallDate'}}" />
										</div>
									</div>
								</td>
								<!-- <td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<selectivity list="statusList" property="row.status"
												id="status{{trIndex}}" data-ng-model="row.status"
												name="status{{trIndex}}"
												friendly-name="{{ 'Row' + $trindex + '(status)'}}"
												form-name="salescallForm"></selectivity>
										</div>
									</div>
								</td>
 --><!-- <td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<selectivity list="listCommodity" property="row.commodity"
												id="commodity{{trIndex}}" data-ng-model="row.commodity"
												name="commodity{{trIndex}}"
												friendly-name="{{ 'Row' + $trindex + '(commodity)'}}"
												form-name="salescallForm"></selectivity>
										</div>
									</div>
								</td> -->
								<!-- <td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<ng-bs3-datepicker data-ng-model="row.salescallObjDate"
												id="salescallObjDate" name="salescallObjDate{{trIndex}}"
												form-name="salescallForm"
												friendly-name="{{ 'Row' + $index + 'salescallObjDate'}}" />
										</div>
									</div>
								</td> -->

							</tr>
							   <!--   <th colspan=1></th>
								<th colspan=1 class="width_15 text-center">Conditions for
									Support</th>
								<th colspan=1 class="width_15 text-center">Reasons for
									Supporting</th>
								<th colspan=1 class="width_15 text-center">Reasons for Not
									Supporting</th>
									
								<th colspan=1 class="width_15 text-center">Update on Discussion </th>
								<th colspan=1 class="width_15 text-center">Remarks</th> -->
							<!-- <tr>
							
							<td></td>
							
								<td class="width_15">
									<div class="row">
										<div class="col-xs-12">
											<textarea type="text" class="form-control input-sm"
												data-ng-model="row.conditions" name="conditions{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(conditions)'}}" />
										</div>
									</div>
								</td>

								<td class="width_15">
									<div class="row">
										<div class="col-xs-12">
											<textarea type="text" class="form-control input-sm"
												data-ng-model="row.support" name="support{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(support)'}}" />
										</div>
									</div>
								</td>
								<td class="width_15">
									<div class="row">
										<div class="col-xs-12">
											<textarea type="text" class="form-control input-sm"
												data-ng-model="row.notSupport" name="notSupport{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(notSupport)'}}" />
										</div>
									</div>
								</td>
                                <td class="width_15">
									<div class="row">
										<div class="col-xs-12">
											<textarea type="text" class="form-control input-sm"
												data-ng-model="row.objdiscussionUpd" name="objdiscussionUpd{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(objdiscussionUpd)'}}" />
										</div>
									</div>
								</td>
								<td class="width_15">
									<div class="row">
										<div class="col-xs-12">
											<textarea type="text" class="form-control input-sm"
												data-ng-model="row.objRemarks" name="objRemarks{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(objRemarks)'}}" />
										</div>
									</div>
								</td>
							</tr>
							 -->
						</tbody>
						<!-- <tbody ng-repeat="(trIndex, row) in cbptable.cbpTblRow"> -->

					</table>
					<div class="padding-right-5" id="AddOrRmvebtn" hidden>
						<button ng-click="addCredRow()" class="btn btn-sm btn-info"
							tooltip="Add Row" ng-disabled="" type="button">
							<i class="fa fa-plus"></i>
						</button>
						<button ng-click="removeCredRow()" class="btn btn-sm btn-danger"
							type="button" tooltip="Delete">
							<i class="fa  fa-trash-o"></i>
						</button>
					</div>
					<br> <br> <br>
				</div>
				</div>
				</div>

				<!-- <div class="table-responsive clear" style="padding-bottom: 4%;">
					<table class="table table-striped b-t b-light">
						<thead>
							<tr>
								<th colspan=1 class="width_1">Select</th>
								<th colspan=1 class="width_15 text-center">POL</th>
								<th colspan=1 class="width_15 text-center">POD</th>
								<th colspan=1 class="width_15 text-center">Container Type</th>
								<th colspan=1 class="width_15 text-center">Cargo Type</th>
								<th colspan=1 class="width_15 text-center">Boxes</th>
								<th colspan=1 class="width_15 text-center">Expected On</th>
							</tr>
						</thead>
						<tbody ng-repeat="(trIndex,row) in salescallAdd.expctddetailList">
							<tr>
								<td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.select" id="section{{trIndex}}"><i></i></label></td>
								<td class="width_15">
									<div class="row">
										<div class="col-xs-12">
											<selectivity list="pol" property="row.pol"
												id="pol{{trIndex}}" data-ng-model="row.pol"
												name="pol{{trIndex}}"
												friendly-name="{{ 'Row' + $trindex + '(pol)'}}"
												form-name="salescallForm"></selectivity>
										</div>
									</div>
								</td>
								<td class="width_15">
									<div class="row">
										<div class="col-xs-12">
											<selectivity list="pod" property="row.pod"
												id="pod{{trIndex}}" data-ng-model="row.pod"
												name="pod{{trIndex}}"
												friendly-name="{{ 'Row' + $trindex + '(pod)'}}"
												form-name="salescallForm"></selectivity>
										</div>
									</div>
								</td>
								<td class="width_15">
									<div class="row">
										<div class="col-xs-12">
											<selectivity list="containerType"
												property="row.containerType" id="containerType{{trIndex}}"
												data-ng-model="row.containerType"
												name="containerType{{trIndex}}"
												friendly-name="{{ 'Row' + $trindex + '(containerType)'}}"
												form-name="salescallForm"></selectivity>
										</div>
									</div>
								</td>
								<td class="width_15">
									<div class="row">
										<div class="col-xs-12">
											<selectivity list="commodityList"
												property="row.cargoType" id="cargoType{{trIndex}}"
												data-ng-model="row.cargoType"
												name="cargoType{{trIndex}}"
												friendly-name="{{ 'Row' + $trindex + '(cargoType)'}}"
												form-name="salescallForm"></selectivity>
										</div>
									</div>
								</td>
								<td class=width_15>
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="form-control input-sm"
												maxlength=255 data-ng-model="row.boxes"
												name="boxes{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(boxes)'}}" />
										</div>
									</div>
								</td>
								<td class="width_15">
									<div class="row">
										<div class="col-xs-12">
											<ng-bs3-datepicker data-ng-model="row.expectedOn"
												id="expectedOn" name="expectedOn{{trIndex}}"
												form-name="salescallForm"
												friendly-name="{{ 'Row' + $index + 'expectedOn'}}" />
										</div>
									</div>
								</td>
							</tr>
						</tbody>
						<tbody ng-repeat="(trIndex, row) in cbptable.cbpTblRow">

					</table>
					<div class="padding-right-5" id="AddOrRmvebtn">
						<button ng-click="addCredRow1()" class="btn btn-sm btn-info"
							tooltip="Add Row" ng-disabled="" type="button">
							<i class="fa fa-plus"></i>
						</button>
						<button ng-click="removeCredRow1()" class="btn btn-sm btn-danger"
							type="button" tooltip="Delete">
							<i class="fa  fa-trash-o"></i>
						</button>
					</div>
					<br> <br> <br>
				</div> -->

<br>
<div class="table-responsive tableFixed" style="border: 1px solid #CCC;" >
		  <div class="panel-body" style="width: 100%;">
				<div class="row" id="items">
						<table class="table table-striped b-t b-light" >
							
						 <thead Style="z-index: 10;top: 0;position: sticky;">
							<tr>
								<th colspan=1 class="width_5 text-center first-col"></th>
								<th colspan=13 class="width_5 text-center">Quantity</th>
								<!-- <th colspan=3 class="width_5 text-center">USD</th> -->
								<!-- <th colspan=1 class="width_5 text-center first-col"></th> -->

							</tr>

							<tr>
								<th colspan=1 class="width_5 text-center first-col">Territory Code - Sales Person </th>
								
								
								<th ng-repeat="type in containerTypelist" class="width_5 text-center">
								  {{type.text}}
								</th>
								<th class="width_5 text-center">Total TEUS</th>
																
								
								</tr>
								<tr>
								
								<th colspan=1 class="width_5 text-center first-col"></th>
								
									<th class="width_1" ng-repeat="type in containerTypelist" style="padding: 0px; vertical-align: middle;">
										<table style="width: 100%" border="0">
										
											<tr>
											<td colspan=4 style="border: 0px; border-right: 1px solid #dddd; padding-right: 4px;width: 28%" class="text-center"> Allocated    
											
											</td>
											
											<td colspan=4 style="border: 0px; border-right: 1px solid #dddd; padding-right: 4px;width: 36%" class="text-center">  Actual  
											
											</td>
										
											</tr>
										</table>
									</th>
									<th class="width_1"  style="padding: 0px; vertical-align: middle;">
										<table style="width: 100%" border="0">
										
											<tr>
											<td colspan=4 style="border: 0px; border-right: 1px solid #dddd; padding-right: 4px;width: 28%" class="text-center">     Allocated       
											
											</td>
											
											<td colspan=4 style="border: 0px; border-right: 1px solid #dddd; padding-right: 4px;width: 36%" class="text-center">      Actual     
											
											</td>
										
											</tr>
										</table>
									</th>
									</tr>
									
								
							
						</thead>
						
							 <tbody class="dataTables-Main-Body">
								<tr ng-repeat="(trIndex,row) in outLookMap" class="doi">
									<td class = "first-col" style="z-index: 1;left: 0;  background: #1c0669;  color :white;" >
										<div class="row">
											<div class="col-xs-18" style="text-align: center;">
												
												 <label class="text-center"  style="width: 400px;"
												data-ng-model="row.territorycode" name="territorycode{{trIndex}}">&nbsp;{{row.territoryName}}
											</label> 
													
											</div>
										</div>
									
									</td>
									
									
											
										<!-- 	<td ng-repeat="type in containerTypelist" style="width: 100px">
											  <input type="text" class="form-control" style="width: 100%;"
											    data-ng-model="row[type.text]"
											    name="{{type.text}}{{trIndex}}"
											    ng-change="calTotalTues(row.territorycode, trIndex, type.text)" disabled="true"/>
											     <input type="text" class="form-control" style="width: 100%;"
											    />
											</td> -->
											
										<td ng-repeat="type in containerTypelist" style="width: 200px;">
										  <div style="display: flex; gap: 5px;">
										    
										    <!-- Allocated (reference) value -->
										    <input type="text" class="form-control"
										           style="width: 100px;"
										           data-ng-model="row[type.text]"
										           name="{{type.text}}_allocated{{trIndex}}"
										           disabled="true"/>
										
										    <!-- User input -->
										    <input type="number" class="form-control"
										       style="width: 100px;"
										       data-ng-model="row[type.text + '_entered']"
										       name="{{type.text}}_entered{{trIndex}}"
										       ng-change="validateInput(row, type.text, row.territorycode, trIndex)" />
										    
										  </div>
										</td>
										
											
											<td style="min-width: 110px; max-width: 130px; text-align: center; vertical-align: middle;">
											<div style="display: flex; gap: 5px;">
											  <input type="text"
											    class="form-control text-center"
											    style="width: 90%; height: 28px; padding: 2px 4px; margin: 0 auto; font-size: 13px;"
											    data-ng-model="row.totalteus"
											    name="totalteus{{trIndex}}"
											    disabled />
											
											
											
											  <input type="text"
											    class="form-control text-center"
											    style="width: 90%; height: 28px; padding: 2px 4px; margin: 0 auto; font-size: 13px;"
											    ng-value="totalEnteredGrandTotalTA  ||  0"
											    disabled />
											    </div>
											</td>
											
											
											
													
								</tr>
								
								<tr style="background: #1c0669; color: white;">
									  <td class="width_5 first-col" style="background: #1c0669; color: white;">
									    <div class="row" style="text-align: center;">
									      <div class="col-xs-12">
									        <label class="control-label" align="left" style="color: white;">
									          Allocation Total (TEUS)
									        </label>
									      </div>
									    </div> 
									  </td>
									
									<!--   <td ng-repeat="type in containerTypelist" class="text-center" style="color: white;">
									    {{totalTeusTA[type.text] || 0}}
									  </td> -->
									
									<td ng-repeat="type in containerTypelist" style="padding: 0; color: white;">
									    <table style="width: 100%; border: 0;">
									        <tr>
									            <!-- Allocated Total -->
									            <td class="text-center" style="width: 50%; border-right: 1px solid #ddd; padding: 2px;">
									                {{ totalTeusTA[type.text] || 0 }}
									            </td>
									
									            <!-- Actual Entered Total -->
									            <td class="text-center" style="width: 50%; padding: 2px;">
									                {{ totalEnteredTA[type.text] || 0 }}
									            </td>
									        </tr>
									    </table>
									</td>
									
									 <td style="padding: 0; color: white;">
									  <table style="width: 100%; border: 0;">
									    <tr>
									      <!-- Allocated Total -->
									      <td class="text-center" style="width: 50%; border-right: 1px solid #ddd; padding: 2px;">
									        {{ totalteusAmtTA }}
									      </td>
									
									      <!-- Actual Total -->
									      <td class="text-center" style="width: 50%; padding: 2px;">
									        {{ totalEnteredGrandTotalTA || 0 }}
									      </td>
									    </tr>
									  </table>
									</td>
									 
									  
									</tr>
	
							</tbody>
							
						</table>
					</div>
				</div>
		</div>
		<br>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" type="button" ng-if="!isEdit"
								class="btn btn-success"
								ng-click="save(salescallForm,salescallAdd,outLookMap)">
								<i class="fa fa-save"></i> Save

							</button>
							<button class="btn btn-success" type="button" ng-if="isEdit"
								class="btn btn-success"
								ng-click="updateSales(salescallForm,salescallAdd,outLookMap)">
								<i class="fa fa-save"></i> Update
							</button>
							<!-- <button class="btn btn-primary" type="button"
								data-ng-click="sendMail(salescallAdd)">
								<i class="fa fa-envelope"></i> Send Mail
							</button> -->

							<button class="btn btn-info" type="button"
								data-ng-click="reset(salescallAdd)">
								<i class="fa fa-undo"></i> Reset
							</button>
							<button class="btn btn-danger" type="reset"
								class="btn btn-success" ng-click="cancel()">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>




			</form>
		</div>
	</div>
</div>