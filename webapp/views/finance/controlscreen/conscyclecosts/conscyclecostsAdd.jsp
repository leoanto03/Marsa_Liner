<style>
.ui-select-bootstrap .pull-left {
	float: left !important;
}

.ngdialog-content {
	width: 50% !important;
	bottom: 160px !important;
	margin: 0 auto !important;
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form name="cyclevoyageForm" class="form-horizontal" novalidate>
			<div class="row book-widget-row">
					<div class="col-sm-12 col-md-6 col-lg-6">
					<div class="form-group ">
								<label class="col-md-5 control-label">Service</label>
								<div class="col-md-7">
 										<selectivity list="sectorList" property="cycle.service"
											id="service_id" ng-model="cycle.service" name="service_id"
											validation="required" friendly-name="SERVICE"
											form-name="cyclevoyageForm"></selectivity>
								</div>
							</div>
								<div class="form-group ">
								<label class="col-md-5 control-label">CYCLE NUMBER</label>
								<div class="col-md-7">
 										<selectivity list="cycleList" property="cycle.number"
											id="number_id" ng-model="cycle.number" name="number_id"
											validation="required" friendly-name="CYCLE NUMBER"
											form-name="cyclevoyageForm"></selectivity>
								</div>
							</div>
								<div class="form-group ">
								<label class="col-md-5 control-label">CYCLE COMMENCEMENT DATE</label>
							<div class="col-md-7 inputGroupContainer">
									<div class="input-group input-append date" id="commenceDate">
										<input type="text" class="form-control input-sm"
											name="commenceMent" id="commenceMent"
											ng-model="cycle.commenceMent" placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
							
								<div class="form-group ">
								<label class="col-md-5 control-label">Allocated DATE</label>
							<div class="col-md-7 inputGroupContainer">
									<div class="input-group input-append date" id="allocatedDate">
										<input type="text" class="form-control input-sm"
											name="allocatedDt" id="allocatedDt"
											ng-model="cycle.allocatedDt" placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
								 
							<div class="form-group ">
								<label class="col-md-5 control-label">SHARING VESSEL_VOYAGE (SSF-SIN) </label>
							<div class="col-md-7">
							<selectivity list="voyageList" property="cycle.mainvoyage"
											id="mainvoyage_id" ng-model="cycle.mainvoyage" name="mainvoyage_id"
											validation="required" friendly-name="MAIN VESSEL VOYAGE"
											form-name="cyclevoyageForm"></selectivity>
								</div>
							</div>
							
							
							
								<div class="form-group ">
								<label for="inputPassword" class="col-md-5 control-label">Narration</label>
								<div class="col-md-7 ">
									<textarea ng-model="cycle.narration"
										nextvalue="termsofshipment0"
										style="height: 70px; width: 320px;" id="narration" rows="2"
										class="form-control"></textarea>
								</div>
							</div>
							
							</div>
								<div class="col-sm-12 col-md-6 col-lg-6">
								<div class="form-group ">
								<label class="col-md-5 control-label">COSTS TO BE SHARED - CHARTER HIRE</label>
							<div class="col-md-7">
								<input type="text" ng-model="cycle.charterhire"
										class="form-control input-sm text-right">
								</div>
							</div>
							
							
								<div class="form-group ">
								<label class="col-md-5 control-label">COSTS TO BE SHARED - BUNKER</label>
							<div class="col-md-7">
								<input type="text" ng-model="cycle.bunker"
										class="form-control input-sm text-right">
								</div>
							</div>
							
							<div class="form-group ">
								<label class="col-md-5 control-label">COSTS TO BE SHARED - PORT CHARGES</label>
							<div class="col-md-7">
								<input type="text" ng-model="cycle.portcharges"
										class="form-control input-sm text-right">
								</div>
							</div>
							
								
							<div class="form-group ">
								<label class="col-md-5 control-label">TOTAL COSTS</label>
							<div class="col-md-7">
							{{(cycle.bunker|numfloat)+(cycle.charterhire|numfloat)+(cycle.portcharges|numfloat)}}
								</div>
							</div>
							
							<div class="form-group ">
								<label class="col-md-5 control-label">NUMBER OF SHARING VESSELS</label>
							<div class="col-md-7">
						{{cycle.allocation.length}}
								</div>
							</div>
							
					</div>
					</div>
					
				<div class="" >
					<table class="table table-striped b-t b-light">
						<tr>
							<th colspan=1 class="width_1 text-center"></th>
							<th colspan=1 class="width_10 text-center">VESSEL OPTR</th>
							<th colspan=1 class="width_10 text-center">VESSEL</th>
							<th colspan=1 class="width_9 text-center">VOYAGE</th>
							<th colspan=1 class=" width_9 text-center">PERCENTAGE</th>
						  
							<th colspan=1 class="width_1"></th>
						</tr>
						<tbody ng-repeat="(trIndex, row) in cycle.allocation"
							ng-controller="cyclecosttableCtrl" >
							<tr>
								<td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.select" id="section{{trIndex}}"
										ng-disabled="row.disabled"> <i></i>
								</label></td>
								<td class=" width_10">
									<div class="row">
										<div class="col-xs-12">
										<input type="text"
									ng-model="row.vesselOptr" id="vesselptr{{trIndex}}" 
									class="form-control input-sm " disabled>
									 
										</div>
									</div>
								</td>
								<td class=" width_10">	<selectivity list="vesselList" property="row.vessel"
											id="vessel_id" ng-model="row.vessel" name="vessel_id"
											validation="required" friendly-name="VESSEL"
											form-name="cyclevoyageForm"></selectivity></td>
								<td class=" width_9">	<selectivity list="row.voyageList" property="row.voyage"
											id="voyage_id" ng-model="row.voyage" name="voyage_id"
											validation="required" friendly-name="VOYAGE"
											form-name="cyclevoyageForm"></selectivity></td>
								<td class=" width_9"><input type="text"
									ng-model="row.percentage" id="percentage{{trIndex}}" 
									class="form-control input-sm"></td>
								 <td></td>
							</tr>
						 

	 
					 
						</tbody>
					</table>
					 <button ng-click="addRow(cycle)" class="btn btn-sm btn-info"
						ng-disabled="subForm.$invalid" type="button">
						<i class="fa fa-plus"></i>
					</button>
					<button ng-click="removeRow(cycle)" class="btn btn-sm btn-danger"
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
										<button class="btn btn-success" type="button"  
											ng-click="submit('Partial','Pending')">
											<i class="fa fa-save"></i> SAVE PARTIAL
										</button>
										<button class="btn btn-info" type="button" 
											ng-click="submit('Completed','Pending')">
											<i class="fa fa-save"></i> SAVE COMPLETE
										</button>
									<button class="btn btn-primary" type="button" 
											ng-click="submit('Completed','Completed')">
											<i class="fa fa-save"></i> PROCESS ALLOCATION
										</button>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>

</div>
