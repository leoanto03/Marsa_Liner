<style>
 table.dataTable thead .sorting:after { 
   content: ""; 
 } 
 select{ 
 -webkit-appearance: none; 
   padding: 0; 
  text-indent: 8px; 
   padding : 0 !important; 
 } 
 .input-group-addon{ 
 display:none !important; 
 }
 .form-control[disabled], .form-control[readonly], fieldset[disabled] .form-control 


 { 
  background-color:white !important; 
  border:0px !important; 
 } 
 .b-grey{ 
 border:0px !important;
}
</style>

<div class="wrapper-md">
	<div class="panel panel-default panel-default-form"
		style="border: 0px solid Red">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body" style="border: 0px solid Red">


			<form class="form-horizontal" name="bunkerRequestAddForm" role="form"
				novalidate>
				<div class="row" style="border: 0px solid Red">
					<div class=" col-lg-12" style="border: 0px solid Red">
						<fieldset ng-disabled="true">
							<div class="col-lg-4" style="border: 0px solid Red">

								<!--  label for  RequisitionDate -->

								<div class="form-group" style="border: 0px solid Red">
									<div class="col-md-4"
										style="border: 0px solid Red; text-align: right">
										<label class="control-label"
											style="border: 0px solid Red; text-align: right">
											Requisition Date 
										</label>
									</div>
									<div class="col-md-6">
										<!-- <input type="date" class="form-control" name="requisitionDate" ng-model="bunkerRequestData.requisitionDate" ng-change="dateFromFunction(bunkerRequestData.requisitionDate)"/> -->
										<div class='input-group date datetimepick'>
											<input type="text" class="form-control"
												ng-model="bunkerRequestData.requestDate" id="requestDate"
												value="{{bunkerRequestData.requestDate}}" /> <span
												class="input-group-addon"> <span
												class="glyphicon glyphicon-calendar"> </span>
											</span>
										</div>
									</div>
								</div>

								<!--  label for  Vessel -->
								<div class="form-group" style="border: 0px solid Red">
									<div class="col-md-4"
										style="border: 0px solid Red; text-align: right">

										<label class="control-label"> Vessel </label>
									</div>
									<div class="col-md-6 inputGroupContainer">
										<input class="form-control input-sm" id="txtVesselCode" 
										data-ng-model="bunkerRequestData.vessel" ng-disabled="true" />
										<!-- <select class="form-control input-sm" id="txtVesselCode"
											data-ng-model="bunkerRequestData.vesselCode"
											data-ng-options="ac.id as ac.text for ac in vesselList">
										</select> -->
										
									</div>
								</div>
								<!--  label for   Port of Supply-->

								<div class="form-group">
									<div class="col-md-4"
										style="border: 0px solid Red; text-align: right">
										<label class="control-label"> Port of Supply 
										</label>

									</div>
									<div class="col-md-6">
										<select class="form-control input-sm" id="portofSupply"
											ng-model="bunkerRequestData.portofSupply"
											ng-options="port.id as port.text for port in portofSupplyList">
										</select>
										<!-- <select class="form-control input-sm" name="portofSupply" ng-model="bunkerRequestData.portofSupply" ng-options="d.portofSupply  as d.portofSupply for d in portofSupplyList" required>
              <option value="">--Select--</option>
             </select> -->
									</div>
								</div>



								<!--  label for   Current Vessel Position-->
								<div class="form-group">
									<div class="col-md-4"
										style="border: 0px solid Red; text-align: right">
										<label class="control-label"> Current Vessel Position
										</label>
									</div>
									<div class="col-md-6">
										<input type="text" class="text-left form-control input-sm"
											ng-model="bunkerRequestData.currentVesselPosition"
											name="currentVesselPosition" required>
									</div>
								</div>

							</div>

							<!-- 2ndDivvvvvvv -->

							<div class="col-lg-4" style="border: 0px solid Green;">


								<!--  label for   Required Date -->
								<div class="form-group">
									<div class="col-md-4"
										style="border: 0px solid Red; text-align: right">
										<label class="control-label"> Required Date 
										</label>
									</div>
									<div class="col-md-6">
										<!-- <input type="date" class="form-control" name="requiredDate" ng-model="bunkerRequestData.requiredDate" ng-change="dateFromFunction(bunkerRequestData.requiredDate)"/> -->
										<div class='input-group date datetimepick'>
											<input type="text" class="form-control"
												ng-model="bunkerRequestData.requiredDate"
												id="requiredDate"
												value="{{bunkerRequestData.requiredDate}}" /> <span
												class="input-group-addon"> <span
												class="glyphicon glyphicon-calendar"> </span>
											</span>
										</div>
									</div>
								</div>

								<!--  label for  Vessel Type-->
								<div class="form-group">
									<div class="col-md-4"
										style="border: 0px solid Red; text-align: right">
										<label class="control-label">Vessel Type </label>
									</div>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm"
											name="vesselType" ng-model="bunkerRequestData.vesselType"
											readonly>

									</div>
								</div>


								<!--  label for  2-->
								<div class="form-group">
									<div class="col-md-4"
										style="border: 0px solid Red; text-align: right">
										<label class="control-label">Supply 2 </label>
									</div>
									<div class="col-md-6">
										<select class="form-control input-sm" id="portofSupply1"
											ng-model="bunkerRequestData.portofSupply1"
											ng-options="port1.id as port1.text for port1 in portofSupplyList">
										</select>
									</div>
								</div>

								<!--  label for  no of sailingdays-->

								<div class="form-group">
									<div class="col-md-4"
										style="border: 0px solid Red; text-align: right">
										<label>No of Sailing Days Prior Supply </label>
									</div>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm"
											name="noofSailingDaysPriorSupply"
											ng-model="bunkerRequestData.noofSailingDaysPriorSupply">

									</div>
								</div>

							</div>

							<!-- End 2div -->


							<!-- Start 3rd DIV -->

							<div class="col-lg-4" style="border: 0px solid Green;">

								<!--  label for  To-->
								<div class="form-group">
									<div class="col-md-4"
										style="border: 0px solid Red; text-align: right">
										<label class="control-label">Required Date To </label>
									</div>
									<div class="col-md-6">
										<div class='input-group date datetimepick'>
											<input type="text" class="form-control"
												ng-model="bunkerRequestData.requiredDateTo"
												id="requiredDateTo"
												value="{{bunkerRequestData.requiredDateTo}}" /> <span
												class="input-group-addon"> <span
												class="glyphicon glyphicon-calendar"> </span>
											</span>
										</div>
									</div>
								</div>

								<!--  label for  Voyage -->
								<div class="form-group">
									<div class="col-md-4"
										style="border: 0px solid Red; text-align: right">
										<label class="control-label"> Voyage 
										</label>
									</div>
									<div class="col-md-6">

										<select class="form-control input-sm" id="voyage"
											ng-model="bunkerRequestData.voyage"
											ng-options="voy.id as voy.text for voy in voyageList">
										</select>
									</div>
								</div>


								<!--  label for  Remarks-->

								<div class="form-group">
									<div class="col-md-4"
										style="border: 0px solid Red; text-align: right">
										<label class="control-label"> Remarks </label>
									</div>
									<div class="col-md-6">
										<textarea class="text-left form-control input-sm" rows="3"
											ng-model="bunkerRequestData.remarks" name="remarks"
											style="resize: none"></textarea>
									</div>
								</div>

							</div>

						</fieldset>
					</div>
					<!-- roww -->

				</div>


				<div class="table-responsive"
					style="border: 0px solid Red">
					<table class="table table-striped b-t b-light">
						<thead>
							<tr>

								<th colspan=1 class="width_13 text-center">Type</th>
								<th colspan=1 class=" width_10 text-center">ISO Standard</th>
								<th colspan=1 class="width_10 text-right">Quantity (MT)</th>

								<th colspan=1 class=" width_10 text-right">ROB at the time
									of Requisition (MT)</th>

							</tr>
						</thead>
						<tr>
						<tbody ng-repeat="(trIndex, row) in bunkerRequestData.breqtables"
							style="border: 0px solid red">


							<tr>
								<td style="text-align: center; vertical-align: middle;">{{row.type}}
									<div class="row" style="border: 0px solid red">
										<input type="hidden" class="form-control input-sm" name="type"
											data-ng-model="row.type" ng-disabled="true">
									</div>
								</td>
								<td style="text-align: center; vertical-align: middle;">
									<div class="row" style="border: 0px solid red">
										<div class="col-xs-12">
											<input type="text" class="text-center form-control input-sm" name="grade"
												data-ng-model="row.grade" ng-disabled="true" required />
										</div>
									</div>
								</td>
								<td class="width_10" style="border: 0px solid red;">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="text-right form-control input-sm"
												name="qty" data-ng-model="row.qty"
												ng-disabled="true" />
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12" style="border: 0px solid red">
											<input type="text" class="text-right form-control input-sm"
												ng-disabled="true" name="rob"
												data-ng-model="row.rob" required />
										</div>
									</div>
								</td>

							</tr>
						</tbody>
					</table>

				</div>
				<!-- /table-responsive -->


				<!--Button div start-->
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-danger" ng-click="cancel()" type="button">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>

