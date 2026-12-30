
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
					
					<div class="col-sm-12 col-md-12 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-4 control-label"><b>Customer</b></label>
								<div class="col-md-6">
									
									<label class="control-label">{{salescallAdd.customer}}</label>
									
									<!-- <input type="text" class="form-control input-sm"
										name="customer" id="customer" form-name="salescallForm"
										ng-model="salescallAdd.customer"
										typeahead="ac.text as ac.text for ac in customerList| filter:$viewValue |limitTo:50 "  
										typeahead-min-length='1' typeahead-input-formatter="fetchSelectedCustomerName($model,salescallAdd)"
										friendly-name="Customer" disabled="true"/> -->
								</div>
							</div>
						</fieldset>
					</div>
					
					<div class="col-sm-12 col-md-12 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-4 control-label"><b>Region</b></label>
								<div class="col-md-5">
									
									<label class="control-label">{{salescallAdd.region}}</label>
									
									<!-- <input type="text" class="form-control input-sm"
										name="customer" id="customer" form-name="salescallForm"
										ng-model="salescallAdd.customer"
										typeahead="ac.text as ac.text for ac in customerList| filter:$viewValue |limitTo:50 "  
										typeahead-min-length='1' typeahead-input-formatter="fetchSelectedCustomerName($model,salescallAdd)"
										friendly-name="Customer" disabled="true"/> -->
								</div>
							</div>
						</fieldset>
					</div>
					
					<div class="col-sm-12 col-md-12 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-4 control-label"><b>Territory Code</b></label>
								<div class="col-md-5">
									
									<label class="control-label">{{salescallAdd.executive}}</label>
									
									<!-- <input type="text" class="form-control input-sm"
										name="customer" id="customer" form-name="salescallForm"
										ng-model="salescallAdd.customer"
										typeahead="ac.text as ac.text for ac in customerList| filter:$viewValue |limitTo:50 "  
										typeahead-min-length='1' typeahead-input-formatter="fetchSelectedCustomerName($model,salescallAdd)"
										friendly-name="Customer" disabled="true"/> -->
								</div>
							</div>
						</fieldset>
					</div>
					
						<div class="col-sm-12 col-md-12 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-4 control-label"><b>Customer Type</b></label>
								<div class="col-md-5">
									
									<label class="control-label">{{salescallAdd.customerType}}</label>
									
									<!-- <input type="text" class="form-control input-sm"
										name="customer" id="customer" form-name="salescallForm"
										ng-model="salescallAdd.customer"
										typeahead="ac.text as ac.text for ac in customerList| filter:$viewValue |limitTo:50 "  
										typeahead-min-length='1' typeahead-input-formatter="fetchSelectedCustomerName($model,salescallAdd)"
										friendly-name="Customer" disabled="true"/> -->
								</div>
							</div>
						</fieldset>
					</div>
					
					<div class="col-sm-12 col-md-12 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-4 control-label"><b>Country</label>
								<div class="col-md-5">
									
									<label class="control-label">{{salescallAdd.country}}</label>
									
									<!-- <input type="text" class="form-control input-sm"
										name="customer" id="customer" form-name="salescallForm"
										ng-model="salescallAdd.customer"
										typeahead="ac.text as ac.text for ac in customerList| filter:$viewValue |limitTo:50 "  
										typeahead-min-length='1' typeahead-input-formatter="fetchSelectedCustomerName($model,salescallAdd)"
										friendly-name="Customer" disabled="true"/> -->
								</div>
							</div>
						</fieldset>
					</div>
					
					<div class="col-sm-12 col-md-12 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-4 control-label"><b>Contact Person</b></label>
								<div class="col-md-5">
									
									<label class="control-label">{{salescallAdd.personMet}}</label>
									
									<!-- <input type="text" class="form-control input-sm"
										name="customer" id="customer" form-name="salescallForm"
										ng-model="salescallAdd.customer"
										typeahead="ac.text as ac.text for ac in customerList| filter:$viewValue |limitTo:50 "  
										typeahead-min-length='1' typeahead-input-formatter="fetchSelectedCustomerName($model,salescallAdd)"
										friendly-name="Customer" disabled="true"/> -->
								</div>
							</div>
						</fieldset>
					</div>
					
					<div class="col-sm-12 col-md-12 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-4 control-label"><b>New/Existing</b></label>
								<div class="col-md-5">
									
									<label class="control-label">{{salescallAdd.customerType1}}</label>
									
									<!-- <input type="text" class="form-control input-sm"
										name="customer" id="customer" form-name="salescallForm"
										ng-model="salescallAdd.customer"
										typeahead="ac.text as ac.text for ac in customerList| filter:$viewValue |limitTo:50 "  
										typeahead-min-length='1' typeahead-input-formatter="fetchSelectedCustomerName($model,salescallAdd)"
										friendly-name="Customer" disabled="true"/> -->
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-12 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-4 control-label"><b>Location</b></label>
								<div class="col-md-5">
									
									<label class="control-label">{{salescallAdd.location}}</label>
									
									<!-- <input type="text" class="form-control input-sm"
										name="customer" id="customer" form-name="salescallForm"
										ng-model="salescallAdd.customer"
										typeahead="ac.text as ac.text for ac in customerList| filter:$viewValue |limitTo:50 "  
										typeahead-min-length='1' typeahead-input-formatter="fetchSelectedCustomerName($model,salescallAdd)"
										friendly-name="Customer" disabled="true"/> -->
								</div>
							</div>
						</fieldset>
					</div>
					
					<div class="col-sm-12 col-md-12 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-4 control-label"><b>Designation</b></label>
								<div class="col-md-5">
									
									<label class="control-label">{{salescallAdd.designation}}</label>
									
									<!-- <input type="text" class="form-control input-sm"
										name="customer" id="customer" form-name="salescallForm"
										ng-model="salescallAdd.customer"
										typeahead="ac.text as ac.text for ac in customerList| filter:$viewValue |limitTo:50 "  
										typeahead-min-length='1' typeahead-input-formatter="fetchSelectedCustomerName($model,salescallAdd)"
										friendly-name="Customer" disabled="true"/> -->
								</div>
							</div>
						</fieldset>
					</div>
					
					<!-- <div class="col-sm-12 col-md-12 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-4 control-label"><b>Assign To</b><span
									style="color: red;"></span></label>
								<div class="col-md-5">
									<label class="control-label">{{salescallAdd.executiveName}}</label>
									
									<selectivity list="executive"
										property="salescallAdd.executive" id="executive"
										ng-model="salescallAdd.executive" name="executive"
										validation="required" friendly-name="Executive"
										form-name="salescallForm" disabled="true"></selectivity>
								</div>
							</div>
						</fieldset>
					</div> -->
					
				<!-- 	<div class="col-sm-12 col-md-12 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-4 control-label"><b>Type of Call</b><span
									style="color: red;"></span></label>
								<div class="col-md-5">
									
									<label class="control-label">{{salescallAdd.typeOfCall}}</label>
									
									<selectivity list="typeOfCallList"
										property="salescallAdd.typeOfCall" id="typeOfCall"
										ng-model="salescallAdd.typeOfCall" name="typeOfCall"
										validation="required" friendly-name="Type of Call"
										form-name="salescallForm" disabled="true"></selectivity>
								</div>
							</div>
						</fieldset>
					</div> -->
					<div class="col-sm-12 col-md-12 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label"><b>Mode of Contact</b></label>
								<div class="col-md-5">
									
									<label class="control-label">{{salescallAdd.modeOfContact}}</label>
									
									<!-- <selectivity list="modeOfContactList"
										property="salescallAdd.modeOfContact" id="modeOfContact"
										ng-model="salescallAdd.modeOfContact" name="modeOfContact"
										friendly-name="Mode of Contact"
										form-name="salescallForm" disabled="true"></selectivity> -->
								</div>
							</div>
						</fieldset>
					</div>
					
					<div class="col-sm-12 col-md-12 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label"><b>Year</b></label>
								<div class="col-md-5">
									
									<label class="control-label">{{salescallAdd.year}}</label>
									
									<!-- <selectivity list="modeOfContactList"
										property="salescallAdd.modeOfContact" id="modeOfContact"
										ng-model="salescallAdd.modeOfContact" name="modeOfContact"
										friendly-name="Mode of Contact"
										form-name="salescallForm" disabled="true"></selectivity> -->
								</div>
							</div>
						</fieldset>
					</div>
					
					<div class="col-sm-12 col-md-12 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label"><b>Email Id</b></label>
								<div class="col-md-5">
									
									<label class="control-label">{{salescallAdd.emailId}}</label>
									
									<!-- <selectivity list="modeOfContactList"
										property="salescallAdd.modeOfContact" id="modeOfContact"
										ng-model="salescallAdd.modeOfContact" name="modeOfContact"
										friendly-name="Mode of Contact"
										form-name="salescallForm" disabled="true"></selectivity> -->
								</div>
							</div>
						</fieldset>
					</div>
					
					<div class="col-sm-12 col-md-12 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-4 control-label"><b>Time Slot</b></label>
								<div class="col-md-5">
								<label class="control-label">{{salescallAdd.planTimeSlot}}</label>
								
									<!-- <input type="text" class="form-control input-sm"
										name="personMet" id="personMet" form-name="salescallForm"
										ng-model="salescallAdd.personMet"
										friendly-name="Person Met" disabled="true"/> -->
								</div>
							</div>
						</fieldset>
					</div>
					
					<div class="col-sm-12 col-md-12 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-4 control-label"><b>Month</b></label>
								<div class="col-md-5">
								<label class="control-label">{{salescallAdd.month}}</label>
								
									<!-- <input type="text" class="form-control input-sm"
										name="personMet" id="personMet" form-name="salescallForm"
										ng-model="salescallAdd.personMet"
										friendly-name="Person Met" disabled="true"/> -->
								</div>
							</div>
						</fieldset>
					</div>
					
					<div class="col-sm-12 col-md-12 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-4 control-label"><b>Phone Number</b></label>
								<div class="col-md-5">
								<label class="control-label">{{salescallAdd.phoneNo}}</label>
								
									<!-- <input type="text" class="form-control input-sm"
										name="personMet" id="personMet" form-name="salescallForm"
										ng-model="salescallAdd.personMet"
										friendly-name="Person Met" disabled="true"/> -->
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-12 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-4 control-label"><b>Appointment/Walk in</b></label>
								<div class="col-md-5">
								<label class="control-label">{{salescallAdd.appointment}}</label>
								
									<!-- <input type="text" class="form-control input-sm"
										name="personMet" id="personMet" form-name="salescallForm"
										ng-model="salescallAdd.personMet"
										friendly-name="Person Met" disabled="true"/> -->
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-12 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-4 control-label"><b>Week</b></label>
								<div class="col-md-5">
								<label class="control-label">{{salescallAdd.week}}</label>
								
									<!-- <input type="text" class="form-control input-sm"
										name="personMet" id="personMet" form-name="salescallForm"
										ng-model="salescallAdd.personMet"
										friendly-name="Person Met" disabled="true"/> -->
								</div>
							</div>
						</fieldset>
					</div>
					
					<div class="col-sm-12 col-md-12 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-4 control-label"><b>Visit Date</b></label>
								<div class="col-md-5">
								<label class="control-label">{{salescallAdd.visitDate}}</label>
								
									<!-- <input type="text" class="form-control input-sm"
										name="personMet" id="personMet" form-name="salescallForm"
										ng-model="salescallAdd.personMet"
										friendly-name="Person Met" disabled="true"/> -->
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-12 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-4 control-label"><b>Area Location</b></label>
								<div class="col-md-5">
								<label class="control-label">{{salescallAdd.locationDtl}}</label>
								
									<!-- <input type="text" class="form-control input-sm"
										name="personMet" id="personMet" form-name="salescallForm"
										ng-model="salescallAdd.personMet"
										friendly-name="Person Met" disabled="true"/> -->
								</div>
							</div>
						</fieldset>
					</div>
				
				
				</div>
				<br>
				<div class="table-responsive clear">
					<table class="table table-striped b-t b-light">
						<thead>
							<tr>
								
								<th colspan=1 class="width_8">Objective</th>
								<!-- <th colspan=1 class="width_10 ">Commodity</th> -->
								<th colspan=1 class="width_8 text-center">Cargo Type</th>
								<th colspan=1 class="width_8 text-center">Update on Discussion </th>
								<th colspan=1 class="width_8 text-center">Support PODs</th>
								<th colspan=1 class="width_8 text-center">Remarks</th>
								<!-- <th colspan=1 class="width_10 text-center">Commodity</th> -->
								<!-- <th colspan=1 class="width_10 text-center">Date</th> -->
								<th colspan=1 class="width_8 text-center">Next Call Date</th>
							</tr>
						</thead>
						<tbody ng-repeat="(trIndex,row) in salescallAdd.objdetailList">
							<tr>
								
								<td class="width_8">
									<div class="row">
										<div class="col-xs-12">
										<label class="control-label" style="text-align: left;">{{row.objective}}</label>		
											<!-- <selectivity list="objectiveList"
										property="row.objective" id="objective{{trIndex}}"
										data-ng-model="row.objective" name="objective{{trIndex}}"
										friendly-name="{{ 'Row' + $trindex + '(objective)'}}"
										form-name="salescallForm" disabled="true"></selectivity> -->
										</div>
									</div>
								</td>	
								
								<td class="width_8">
									<div class="row">
										<div class="col-xs-12">
										<label class="control-label">{{row.cargoType}}</label>
											<!-- <ng-bs3-datepicker data-ng-model="row.nextCallDate"
											id="nextCallDate" name="nextCallDate{{trIndex}}"
											form-name="salescallForm"
											friendly-name="{{ 'Row' + $index + 'nextCallDate'}}" disabled="true"/> -->
										</div>
									</div>
								</td>
								<td class="width_8">
									<div class="row">
										<div class="col-xs-12">
										<label class="control-label">{{row.objdiscussionUpd}}</label>
											<!-- <ng-bs3-datepicker data-ng-model="row.nextCallDate"
											id="nextCallDate" name="nextCallDate{{trIndex}}"
											form-name="salescallForm"
											friendly-name="{{ 'Row' + $index + 'nextCallDate'}}" disabled="true"/> -->
										</div>
									</div>
								</td>
								<td class="width_8">
									<div class="row">
										<div class="col-xs-12">
										<label class="control-label" style="text-align: left;">{{row.conditions}}</label>
										<!-- <textarea type="text" class="form-control input-sm"
												data-ng-model="row.conditions"
												name="conditions{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(conditions)'}}" disabled="true"/> -->
										</div>
									</div>
								</td>
								
								<td class="width_8">
									<div class="row">
										<div class="col-xs-12">
										<label class="control-label" style="text-align: left;">{{row.objRemarks}}</label>
										<!-- <textarea type="text" class="form-control input-sm"
												 data-ng-model="row.objRemarks"
												name="objRemarks{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(objRemarks)'}}" disabled="true"/> -->
										</div>
									</div>
								</td>
									<!-- <td class="width_10">
									<div class="row">
										<div class="col-xs-12">
										<label class="control-label" style="text-align: left;">{{row.commodityName}}</label>
										
										<selectivity list="listCommodity"
										property="row.commodity" id="commodity{{trIndex}}"
										data-ng-model="row.commodity" name="commodity{{trIndex}}"
										friendly-name="{{ 'Row' + $trindex + '(commodity)'}}"
										form-name="salescallForm" disabled="true"></selectivity>
										</div>
									</div>
								</td>		 -->					
								<!-- <td class="width_15">
									<div class="row">
										<div class="col-xs-12">
										
										<label class="control-label" style="text-align: center;">{{row.salescallObjDate}}</label>
										
										<ng-bs3-datepicker data-ng-model="row.salescallObjDate"
											id="salescallObjDate" name="salescallObjDate{{trIndex}}"
											form-name="salescallForm"
											friendly-name="{{ 'Row' + $index + 'salescallObjDate'}}" disabled="true"/>
										</div>
									</div>
								</td> -->
								<td class="width_8">
									<div class="row">
										<div class="col-xs-12">
										<label class="control-label">{{row.nextCallDate}}</label>
											<!-- <ng-bs3-datepicker data-ng-model="row.nextCallDate"
											id="nextCallDate" name="nextCallDate{{trIndex}}"
											form-name="salescallForm"
											friendly-name="{{ 'Row' + $index + 'nextCallDate'}}" disabled="true"/> -->
										</div>
									</div>
								</td>
								<!-- <td class="width_10">
									<div class="row">
										<div class="col-xs-12">
										<label class="control-label">{{row.status}}</label>	
											
											<selectivity list="statusList"
										property="row.status" id="status{{trIndex}}"
										data-ng-model="row.status" name="status{{trIndex}}"
										friendly-name="{{ 'Row' + $trindex + '(status)'}}"
										form-name="salescallForm" disabled="true"></selectivity>
										</div>
									</div>
								</td> -->
								
								
								
								<!-- <td class="width_15">
									<div class="row">
										<div class="col-xs-12">
										<label class="control-label" style="text-align: left;">{{row.support}}</label>
										<textarea type="text" class="form-control input-sm"
											     data-ng-model="row.support"
												name="support{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(support)'}}" disabled="true"/>
										</div>
									</div>
								</td>
								 -->
								<!-- <td class="width_15">
									<div class="row">
										<div class="col-xs-12">
										<label class="control-label" style="text-align: left;">{{row.notSupport}}</label>
										<textarea type="text" class="form-control input-sm"
												 data-ng-model="row.notSupport"
												name="notSupport{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(notSupport)'}}" disabled="true"/>
										</div>
									</div>
								</td>
								 -->
								
							</tr>
						</tbody>
						<!-- <tbody ng-repeat="(trIndex, row) in cbptable.cbpTblRow"> -->

					</table>
				
					<br> <br> <br>
				</div>
				
				<!-- <div class="table-responsive clear" style="padding-bottom:4%;">
					<table class="table table-striped b-t b-light">
						<thead>
							<tr>
								
								<th colspan=1 class="width_25">POL</th>
								<th colspan=1 class="width_25 ">POD</th>
								<th colspan=1 class="width_15">Container Type</th>
								<th colspan=1 class="width_15">Boxes</th>
								<th colspan=1 class="width_20 ">Expected On</th>
							</tr>
						</thead>
						<tbody ng-repeat="(trIndex,row) in salescallAdd.expctddetailList">
							<tr>
								
								<td class="width_20">
									<div class="row">
										<div class="col-xs-12">
											
										<label class="control-label" style="text-align: left;">{{row.polName}}</label>	
										<selectivity list="pol"
										property="row.pol" id="pol{{trIndex}}"
										data-ng-model="row.pol" name="pol{{trIndex}}"
										friendly-name="{{ 'Row' + $trindex + '(pol)'}}"
										form-name="salescallForm" disabled="true"></selectivity>
										</div>
									</div>
								</td>								
								<td class="width_15">
								<div class="row">
										<div class="col-xs-12">
										<label class="control-label" style="text-align: left;">{{row.podName}}</label>
										<selectivity list="pod"
										property="row.pod" id="pod{{trIndex}}"
										data-ng-model="row.pod" name="pod{{trIndex}}"
										friendly-name="{{ 'Row' + $trindex + '(pod)'}}"
										form-name="salescallForm" disabled="true"></selectivity>
										</div>
									</div>
								</td>
								<td class="width_20">
									<div class="row">
										<div class="col-xs-12">
										<label class="control-label">{{row.containerType}}</label>
										<selectivity list="containerType"
										property="row.containerType" id="containerType{{trIndex}}"
										data-ng-model="row.containerType" name="containerType{{trIndex}}"
										friendly-name="{{ 'Row' + $trindex + '(containerType)'}}"
										form-name="salescallForm" disabled="true"></selectivity>
										</div>
									</div>
								</td>
								<td class="width_20">
									<div class="row">
										<div class="col-xs-12">
										<label class="control-label">{{row.boxes}}</label>
										
										<input type="text" class="form-control input-sm"
												maxlength=255 data-ng-model="row.boxes"
												name="boxes{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(boxes)'}}" disabled="true"/>
										</div>
									</div>
								</td>
								<td class="width_15">
								<div class="row">
										<div class="col-xs-12">
											<label class="control-label">{{row.expectedOn}}</label>
											
											<ng-bs3-datepicker data-ng-model="row.expectedOn"
											id="expectedOn" name="expectedOn{{trIndex}}"
											form-name="salescallForm"
											friendly-name="{{ 'Row' + $index + 'expectedOn'}} " disabled="true"/>
										</div>
									</div>
								</td>
							</tr>
						</tbody>
						<tbody ng-repeat="(trIndex, row) in cbptable.cbpTblRow">

					</table>
					
					<br> <br> <br>
				</div> -->
				
				
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							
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