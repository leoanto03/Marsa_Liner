<div class="wrapper-md">
	<div class="panel panel-default panel-default-form"
		style="border: 0px solid Red">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body" style="border: 0px solid Red">


			<form class="form-horizontal" name="bunkerRequestAddForm" novalidate>
				<div class="row" style="border: 0px solid Red">
					<div class=" col-lg-12" style="border: 0px solid Red">
						<div class="col-lg-4" style="border: 0px solid Red">

							<!--  label for  RequisitionDate -->

							<div class="form-group" style="border: 0px solid Red">
								<div class="col-md-4"
									style="border: 0px solid Red; text-align: right">
									<label class="control-label"
										style="border: 0px solid Red; text-align: right">
										Requisition Date <span style="color: red;">*</span>
									</label>
								</div>
								<div class="col-md-6">
									<!-- <input type="date" class="form-control" name="requisitionDate" ng-model="bunkerRequestData.requisitionDate" ng-change="dateFromFunction(bunkerRequestData.requisitionDate)"/> -->
									<ng-bs3-datepicker
										data-ng-model="bunkerRequestData.requestDate"
										id="requestDate" name="Requisition Date"
										form-name="bunkerRequestAddForm" disabled="edit"
										friendly-name="Requisition Date"
										validation="date_picker|required" />

									<!-- 				<div class='input-group date datetimepick' id="requisitionDatePick"> -->
									<!-- 		         <input type="text" class="form-control" placeholder="dd/mm/yyyy" id="requestDate" name="Requisition Date"  -->
									<!-- 		         ng-model="bunkerRequestData.requestDate" value="{{bunkerRequestData.requestDate}}" ng-blur -->
									<!-- 		         validation="date_picker" friendly-name="Requisition Date"  /> <span class="input-group-addon"> <span -->
									<!-- 		          class="glyphicon glyphicon-calendar"> </span> -->
									<!-- 		         </span> -->
									<!-- 		        </div>										  -->
								</div>
							</div>

							<!--  label for  Vessel -->
							<div class="form-group" style="border: 0px solid Red"  ng-if="!edit">
								<div class="col-md-4"
									style="border: 0px solid Red; text-align: right">
									<label class="control-label"> Vessel </label> <span
										style="color: red;">*</span>
								</div>
								<div class="col-md-6 inputGroupContainer">
									<selectivity list="vesselList" id="vesselCode" name="Vessel"
										property="bunkerRequestData.vesselCode"
										ng-model="bunkerRequestData.vesselCode" validation="required"
										friendly-name="Vessel" form-name="bunkerRequestAddForm"></selectivity>
								</div>
							</div>
							<div class="form-group" style="border: 0px solid Red"  ng-if="edit">
								<div class="col-md-4"
									style="border: 0px solid Red; text-align: right">
									<label class="control-label"> Vessel </label> <span
										style="color: red;">*</span>
								</div>
								<div class="col-md-6 inputGroupContainer">
									<selectivity list="vesselList" id="vesselCode" name="Vessel"
										property="bunkerRequestData.vesselCode"
										ng-model="bunkerRequestData.vesselCode" validation="required"
										friendly-name="Vessel" form-name="bunkerRequestAddForm" disabled="edit"></selectivity>
								</div>
							</div>
							<!--  label for   Port of Supply-->

							<div class="form-group">
								<div class="col-md-4"
									style="border: 0px solid Red; text-align: right">
									<label class="control-label"> Port of Supply <span
										style="color: red;">*</span>
									</label>

								</div>
								<div class="col-md-6">
									<selectivity list="portofSupplyList" id="portofSupply"
										name="Port Of Supply"
										property="bunkerRequestData.portofSupply"
										ng-model="bunkerRequestData.portofSupply"
										validation="required" friendly-name="Port Of Supply"
										form-name="bunkerRequestAddForm"></selectivity>
									<!-- <select class="form-control input-sm" name="portofSupply" ng-model="bunkerRequestData.portofSupply" ng-options="d.portofSupply  as d.portofSupply for d in portofSupplyList" required>
              <option value="">--Select--</option>
             </select> -->
								</div>
							</div>



							<!--  label for   Current Vessel Position-->
							<div class="form-group">
								<div class="col-md-4"
									style="border: 0px solid Red; text-align: right">
									<label class="control-label"> Current Vessel Position <span
										style="color: red;">*</span>
									</label>
								</div>
								<div class="col-md-6">
									<input type="text" class="text-left form-control input-sm"
										ng-model="bunkerRequestData.currentVesselPosition"
										name="Current Vessel Position" validation="required"
										friendly-name="Current Vessel Position" />
								</div>
							</div>
						</div>

						<div class="col-lg-4" style="border: 0px solid Green;">
							<div class="form-group">
								<div class="col-md-4"
									style="border: 0px solid Red; text-align: right">
									<label class="control-label"> Required Date From<span
										style="color: red;">*</span>
									</label>
								</div>
								<div class="col-md-6">
									<ng-bs3-datepicker
										data-ng-model="bunkerRequestData.requiredDate"
										id="requiredDate" name="Required Date"
										form-name="bunkerRequestAddForm" friendly-name="Required Date"
										validation="date_picker|required" />

									<!-- 			<div class='input-group date datetimepick' id="requiredDatePick"> -->
									<!-- 		         <input type="text" class="form-control" id="requiredDate" name="Required Date" -->
									<!-- 		         ng-model="bunkerRequestData.requiredDate" placeholder="dd/mm/yyyy"  -->
									<!-- 		          value="{{bunkerRequestData.requiredDate}}" validation="date_picker" -->
									<!-- 		          friendly-name="Required Date" /> <span class="input-group-addon"> <span -->
									<!-- 		          class="glyphicon glyphicon-calendar"> </span> -->
									<!-- 	         	</span> -->
									<!-- 	        </div>	 -->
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
									<selectivity list="portofSupplyList"
										property="bunkerRequestData.portofSupply1" id="portofSupply1"></selectivity>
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
						<div class="col-lg-4" style="border: 0px solid Green;">
							<div class="form-group">
								<div class="col-md-4"
									style="border: 0px solid Red; text-align: right">
									<label class="control-label">Required Date To </label>
								</div>
								<div class="col-md-6">
									<!-- <input type="date" class="form-control" name="requiredDateTo" ng-model="bunkerRequestData.requiredDateTo" ng-change="dateFromFunction(bunkerRequestData.requiredDateTo)"/> -->
									<ng-bs3-datepicker
										data-ng-model="bunkerRequestData.requiredDateTo"
										id="requiredDateTo" name="Required Date To"
										form-name="bunkerRequestAddForm"
										friendly-name="Required Date To"
										validation="date_picker|required" />

									<!-- 					<div class='input-group date datetimepick' name="Required Date To" id="requiredDateToPick"> -->
									<!-- 			         <input type="text" class="form-control" ng-model="bunkerRequestData.requiredDateTo" placeholder="dd/mm/yyyy" id="requiredDateTo" -->
									<!-- 			          value="{{bunkerRequestData.requiredDateTo}}"/> <span class="input-group-addon"> <span -->
									<!-- 			          class="glyphicon glyphicon-calendar"> </span> -->
									<!-- 			         </span> -->
									<!-- 			        </div>										  -->
								</div>
							</div>
							<div class="form-group">
								<div class="col-md-4"
									style="border: 0px solid Red; text-align: right">
									<label class="control-label"> Voyage <span
										style="color: red;">*</span>
									</label>
								</div>
								<div class="col-md-6">
									<selectivity list="voyageList" id="voyage" name="Voyage"
										property="bunkerRequestData.voyage"
										ng-model="bunkerRequestData.voyage" validation="required"
										friendly-name="Voyage" form-name="bunkerRequestAddForm"></selectivity>
								</div>
							</div>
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
					</div>
				</div>
				<div class="table-responsive"
					style="border: 0px solid Red; min-height: 208px;">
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
						<tbody ng-repeat="(trIndex, row) in bunkerRequestData.breqtables">

							<tr>
								<td>
									<div class="row" style="border: 0px solid red">
										<input type="text" class="text-center form-control input-sm" name="type"
											data-ng-model="row.type">
									</div>
								</td>
								<td>
									<div class="row" style="border: 0px solid red">
										<div class="col-xs-12">
											<!-- <selectivity list="isoStandardList" property="row.grade" id="txtGrade"></selectivity> -->
											<input type="text" class="text-center form-control input-sm" name="type"
												data-ng-model="row.grade">
										</div>
									</div>
								</td>
								<td class="width_10" style="border: 0px solid red">
									<div class="row">
										<div class="col-xs-12">
											<input type="text" class="text-right form-control input-sm"
												placeholder="0.0000" name="qty" data-ng-model="row.qty"
												ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" />
										</div>
									</div>
								</td>
								<td>
									<div class="row">
										<div class="col-xs-12" style="border: 0px solid red">
											<input type="text" class="text-right form-control input-sm"
												placeholder="0.0000" name="rob" data-ng-model="row.rob"
												ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" />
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
							<button class="btn btn-success" ng-if="!edit" type="submit"
								ng-click="validate(bunkerRequestAddForm,bunkerRequestData)">
								<i class="fa fa-save"></i> Save
							</button>

							<button class="btn btn-success" ng-if="edit" type="submit"
								ng-click="validate(bunkerRequestAddForm,bunkerRequestData)">
								<i class="fa fa-save"></i> Update
							</button>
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

