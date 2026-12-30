<style>
.ui-select-bootstrap .pull-left {
	float: left !important;
}

.ngdialog-content {
	width: 50% !important;
	bottom: 160px !important;
	margin: 0 auto !important;
}

.handsontable {
    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; /* Example: Change font */
    font-size: 14px; /* Example: Change default font size */
    border: 1px solid #0f4c5c; /* Example: Change the main outer border */
}

/* Customize the Header Cells (Column and Row Headers) */
.handsontable thead th, .handsontable .htRowHeaders td {
    background-color: #0f4c5c; /* Example: Primary/Blue background */
    color: white; /* Example: White text */
    font-weight: 600; /* Example: Slightly bolder */
    border-color: #0f4c5c !important; /* Example: Darker border for contrast */
    text-transform: uppercase;
}

/* Customize the regular Data Cells */
.handsontable td {
    padding: 6px 10px; /* Example: Adjust cell padding */
    line-height: 1.4;
}

/* Style for cells that are read-only or dimmed */
.handsontable .htDimmed {
    background-color: #f7f7f7; /* Example: Very light gray background */
    color: #6c757d; /* Example: Slightly muted text color */
}

/* Change the selection border color */
.handsontable .area-selection, .handsontable .border, .handsontable .current {
    /* The border that appears when a cell or selection is active */
    border-color: #ffc107 !important; /* Example: Yellow/Orange color */
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="breadcrumb-wrapper ng-scope">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>

		<div class="panel-body" ng-controller="mrgAddCtrl">
		
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>

							<div class="form-group row" ng-if="edit">
							    <label class="col-md-5 col-form-label text-right">
							        MRG No <span style="color: red">*</span>
							    </label>
							    <div class="col-md-7 d-flex align-items-center">
							        <span>{{$stateParams.quotationNo}}</span>
							    </div>
							</div>

							

						

						</fieldset>
					</div>

					</div>
					

			<form name="quotationForm" class="form-horizontal" novalidate>
				<div class="" ng-repeat="(tIndex, table) in quotation.charges">
					<table class="table table-striped table-hover dataTable no-footer">
					<thead>
						<tr>
							<th colspan=1 class="width_1 text-center"></th>
<!-- 							<th colspan=1 class="width_10 text-center">Terms Of Shipment</th> -->
<!-- 							<th colspan=1 class="width_10 text-center">SERVICE</th> -->
							<th colspan=1 class="width_9 text-center">POL</th>
							<th colspan=1 class=" width_9 text-center">POD</th>
<!-- 							<th colspan=1 class=" width_10 text-center">PAYER</th> -->
<!-- 							<th colspan=1 class="width_9 text-center">PAYMENT CENTER</th> -->
							<th colspan=1 class="width_13 text-center">VALID FROM</th>
							<th colspan=1 class="width_13 text-center">VALID TILL</th>
<!-- 							<th colspan=1 class="width_1 text-center" ng-if="companydetails.text!='C0001'">T/S</th> -->
							<!-- 	<th colspan=1 class="width_10 text-center">SLOTLOSS(%)</th> -->
							<!-- <th colspan=1 class="width_12 text-center">Remarks</th> -->
							<th colspan=1 class="width_1"></th>
							<th colspan=1 class="width_1"></th>
						</tr>
						</thead>
						<br>
						<tbody ng-repeat="(trIndex, row) in table.chargesDetails"
						 ng-init="trIndex = trIndex">
						
							<tr>
							
								<td>
								<br>
								<label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.select" id="section{{trIndex}}"
										ng-disabled="row.disabled"> <i></i>
								</label></td>
								<td class=" width_9">
								<br>
								<selectivity list="portList"
										property="row.pol" id="pol{{trIndex}}" ng-model="row.pol"
										validation="required" name="pol{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(Pol)'}}"
										form-name="quotationForm" disabled="row.disabled"></selectivity></td>
								<td class=" width_9">
								<br>
								<selectivity list="portList"
										property="row.pod" id="pod{{trIndex}}" ng-model="row.pod"
										validation="required" name="pod{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(Pod)'}}"
										form-name="quotationForm" disabled="row.disabled"></selectivity></td>
								<td class=" width_10">
								<br>
									<div class="input-group input-append date"
										id="subValidfromDate{{trIndex}}">
										<input type="text" class="form-control input-sm"
											name="subValidfrom{{trIndex}}" id="subValidfrom{{trIndex}}" friendly-name="{{ 'Row' + ($index+1) + '(VALID FROM)'}}"
											ng-model="row.subValidfroms" placeholder='dd/mm/yyyy' validation="date_picker"
											ng-disabled="row.disabled" /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</td>
								<td class=" width_10">
								<br>
									<div class="input-group input-append date"
										id="subValidToDate{{trIndex}}">
										<input type="text" class="form-control input-sm"
											name="subValidTo{{trIndex}}" id="subValidTo{{trIndex}}" friendly-name="{{ 'Row' + ($index+1) + '(VALID TILL)'}}"
											ng-model="row.subValidTos" placeholder='dd/mm/yyyy'  validation="date_picker"/> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</td>
								<td class=" width_1" >
								<br>
									<button ng-click="doubleshowTable(trIndex,row)"
										class="btn btn-sm  btn-primary" type="button"
										data-toggle="tooltip" title="Charges">
										<i class="fa fa-bolt"></i>
									</button>
								</td>
								<!-- <td class=" width_1">
								<br>
									<button ng-click="copyQuot(trIndex,row)" ng-if="trIndex!=0"
										class="btn btn-sm  btn-primary" type="button"
										data-toggle="tooltip" title="Copy" ng-disabled="row.disabled">
										<i class="fa fa-copyright"></i>
									</button>
								</td> -->
							</tr>
							<tr>
	
          
          
             
          
          
							</tr>
							
							
							<tr>
	
          
							</tr>

							<tr>
								<td colspan="12">
								
								<div class="col-sm-3 col-md-3 col-lg-3">
								</div>
								<div class="col-sm-6 col-md-6 col-lg-6">
								
								<div id="handsondiv{{trIndex}}" style="display: none"
										ng-show="addindex==trIndex">
										<div
											style="width: 100%; height: 200px; overflow: inherit; z-index: 9999999-trIndex;">
											<div id="handson{{trIndex}}" class="handsontable"></div>
										</div>
									</div>
								</div>
								<div class="col-sm-3 col-md-3 col-lg-3">
								</div>
									
								</td>
								<!-- <td colspan="5">
									<div id="handsonprevdiv{{trIndex}}" style="display: none"
										ng-show="addindex==trIndex">
										<div
											style="width: 100%; height: 200px; overflow: inherit; z-index: 9999999-trIndex;">
											<div id="handsonPrev{{trIndex}}" class="handsontable"></div>
										</div>
									</div>
								</td> -->
							</tr>
						</tbody>
					</table>
					<button ng-click="addRow(table)" class="btn btn-sm btn-info"
						ng-disabled="subForm.$invalid" type="button">
						<i class="fa fa-plus"></i>
					</button>
					<button ng-click="removeRow(table)" class="btn btn-sm btn-danger"
						ng-disabled="userForm{{$index}}.$invalid" type="button">
						<i class="fa  fa-trash-o"></i>
					</button>
				</div>
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content">
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
										<button class="btn btn-success" type="button" ng-if="!edit"
											ng-click="submit(quotationForm,quotation)" id="quotationsave">
											<i class="fa fa-save"></i> Save
										</button>
										<button class="btn btn-success" type="button" ng-if="edit"
											ng-click="submitupdate(quotationForm,quotation)">
											<i class="fa fa-save"></i> Update
										</button>
										<button class="btn btn-danger" ng-click="cancel()"
											type="button">
											<i class="fa fa-close"></i> Back
										</button>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</form>
	



				</div>
								<br>
								<br>
				<br>
				<div>
				
					 <!-- <tabset justified="true" class="tab-container"
							>
							<tab  heading="Feeder Cost" style="background:#228B22;font-weight: bold;">
						
						
					<div>
				<div class="panel-body" style="width: 50%;float: center; position:relative; left: 1%;">
							<div class="table-responsive">
								

									<div st-table="displayedCollection10" st-safe-src="rowCollection10">
										<table class="table table-striped table-hover dataTable no-footer">
											<thead>
											<tr>
					<th  class="borderclass">Charge Type</th>
						
					<th  class="borderclass">Container Type</th>
						<th  class="borderclass">Hazardous</th>
					
					<th  class="borderclass">Is OOG</th>
					<th  class="borderclass">Currency</th>
					<th  class="borderclass">Rate</th>
		
					
				
				</tr>
										
											</thead>
											<tbody ng-repeat="blCharge in feederRateList">
												<tr>
												  <td  class="borderclass"><b>{{blCharge.chargeTypeName}}</b></td>
												   
													<td  class="borderclass"><b>{{blCharge.conType}}</b></td>
													<td  class="borderclass"><b>{{blCharge.hazardous}}</b></td>
												 	<td  class="borderclass" ><b>{{blCharge.oog}}</b></td>
													
												<td  class="borderclass"  ><b>{{blCharge.localCurrency}}</b></td>
										<td  class="borderclass"  ><b>{{blCharge.quotedRate}}</b></td>
										
														
												</tr>
											
											</tbody>
										</table>
									</div>
									<br>
								
							</div>
						</div>
					</div>
					</tab></tabset>  -->
					
				</div>
				
				<div>
					
					
				</div>
				
			
		</div>

	</div>
</div>



