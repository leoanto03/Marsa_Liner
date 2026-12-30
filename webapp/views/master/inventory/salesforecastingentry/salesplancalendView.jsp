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
									<label class="col-md-3 control-label">Region  :</label>
									<div class="col-md-5">
										 <label class="col-md-1 control-label"
									           disabled="true">{{salescalen.region}}</label>
                                   </div>               
								</div>
							
							<div class="form-group">
								<label class="col-md-3 control-label">Territory Code  :</label>
								<div class="col-md-5">
										 <label class="col-md-1 control-label"
									           disabled="true">{{TerritoryCode}}</label>
                                   </div> 
								
							</div>
							
							<!-- <div class="form-group">
							  <label class="col-md-3 control-label">Week  :</label>
								<div class="col-md-5">
								<label class="col-md-1 control-label"
									           disabled="true">{{salescalen.week}}</label>
								 							
								</div>
							</div> -->
							
							 <!-- <div class="form-group">
                                <label class="col-md-3 control-label" style="padding-top: 7px;">Type  :</label>
                                  <div class="col-md-5">
                                  <label class="col-md-1 control-label"
									           disabled="true">{{salescalen.type}}</label>
       		                        
                                 </div>
                              </div> -->
						</div>
						
						<div class="col-sm-4 col-md-4 col-lg-4">

							<fieldset>
							
							<div class="form-group">
								 <label class="col-md-3 control-label" style="    padding-top: 7px;"> Country  :</label>
								<div class="col-md-5 inputGroupContainer">
								<label class="col-md-1 control-label"
									           disabled="true">{{salescalen.country}}</label>
									 
								</div>
							</div>
						
						  <div class="form-group">
                             <label class="col-md-3 control-label" style="padding-top: 7px;">Year  :</label>
                               <div class="col-md-5">
       	                    	  <label class="col-md-1 control-label"
									           disabled="true">{{salescalen.year}}</label>
       	                    	 
                              </div>
                             </div>
                             
                            
							</fieldset>
						</div>
						
						<div class="col-sm-4 col-md-4 col-lg-4">

							<fieldset>
						     
						    <div class="form-group">
                             <label class="col-md-3 control-label" style="padding-top: 7px;">Location  :</label>
                               <div class="col-md-5">
                                <label class="col-md-1 control-label"
									           disabled="true">{{salescalen.location}}</label>
       		                  
                                  </div>
                               </div>
							
							<div class="form-group">
                              <label class="col-md-3 control-label">Month  :</label>
                                 <div class="col-md-5">
                                 <label class="col-md-1 control-label"
									           disabled="true">{{salescalen.month}}</label>
       		                         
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
								<th colspan=1 class="width_2">Sl No</th>
								
								<th colspan=1 class="width_6 text-center">Date </th>
								
								<th colspan=1 class="width_6 text-center">Week </th>
							
								<th colspan=1 class="width_5 text-center">Territory Code </th>
								
								<th colspan=1 class="width_5 text-center">Customer</th> 
								
								<th colspan=1 class="width_5 text-center">Cap Code </th>
                                
								<th colspan=1 class="width_5 text-center">New/Existing</th> 
								
				                <th colspan=1 class="width_5 text-center">Customer Type</th> 
				                
								<th colspan=1 class="width_5 text-center">Area Location</th> 
								
								<th colspan=1 class="width_5 text-center">Objective</th>
								
								<th colspan=1 class="width_5 text-center">Mode</th> 
								
								<th colspan=1 class="width_5 text-center">Appointment/Walk in</th> 
								
								<th colspan=1 class="width_6 text-center">Time Slot</th> 
								
								
                           </tr>
						</thead>
						<tbody ng-repeat="(trIndex,row) in salescalen.salescalenDtl" ng-controller="tableCtrlIN">
							<tr>
							<td class="width_2" style="text-align: center">{{$index+1}}</td>
							   <td class="width_6" style="text-align: center">{{row.meetDate}}</td>
							   <td class="width_6" style="text-align: center">{{row.week}}</td>
							   <td class="width_5" style="text-align: center">{{row.territoryCodeDtl}}</td>
								<td class="width_10" style="text-align: center">{{row.customerName}}</td>
								<td class="width_6" style="text-align: center">{{row.customer}}</td>
								<td class="width_6" style="text-align: center">{{row.customerType}}</td>
								<td class="width_6" style="text-align: center">{{row.activity}}</td>
								<td class="width_6" style="text-align: center">{{row.locationDtl}}</td>
								<td class="width_6" style="text-align: center">{{row.objective}}</td>
								<td class="width_6" style="text-align: center">{{row.mode}}</td>
								<td class="width_6" style="text-align: center">{{row.appointment}}</td>
								<td class="width_6" style="text-align: center">{{row.planTimeSlot}}</td>
								
							</tr>
						

						</tbody>
					</table>
					<!-- <div class="padding-right-5" id="AddOrRmvebtn">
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
					</div> -->
					<br> <br> <br>
				</div>
								</div>
				
								</div>
								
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
<!-- 								<th class="width_5 text-center">Total TEUS</th>
 -->								</tr>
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
										       ng-change="validateInput(row, type.text, row.territorycode, trIndex)"disabled="true" />
										    
										  </div>
										</td>
										
											
											<!-- <td style="min-width: 110px; max-width: 130px; text-align: center; vertical-align: middle;">
											  <input type="text"
											    class="form-control text-center"
											    style="width: 90%; height: 28px; padding: 2px 4px; margin: 0 auto; font-size: 13px;"
											    data-ng-model="row.totalteus"
											    name="totalteus{{trIndex}}"
											    disabled />
											</td> -->
													
								</tr>
								
								<!-- <tr style="background: #1c0669; color: white;">
									  <td class="width_5 first-col" style="background: #1c0669; color: white;">
									    <div class="row" style="text-align: center;">
									      <div class="col-xs-12">
									        <label class="control-label" align="left" style="color: white;">
									          Allocation Total (TEUS)
									        </label>
									      </div>
									    </div> 
									  </td>
									
									  <td ng-repeat="type in containerTypelist" class="text-center" style="color: white;">
									    {{totalTeusTA[type.text] || 0}}
									  </td>
									
									  <td class="text-center" style="color: white;">
									    {{totalteusAmtTA}}
									  </td>
									</tr> -->
	
							</tbody>
							
						</table>
					</div>
				</div>
		</div>
		<br>
				
 			
			
			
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
		