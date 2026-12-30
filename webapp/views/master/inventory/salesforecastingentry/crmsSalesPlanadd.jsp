<div class="wrapper-md trCal">
	<div class="panel panel-default panel-default-form">
		<!-- <div class="panel-heading panel-heading-form font-bold"> -->
		<div class="panel panel-default panel-default-form ptCalHdRem ">
			<%@include file="/views/layout/panel-header-form.jsp"%>
		</div>
		<div class="panel-body">
			<form class="form-horizontal" name="salesPlanForm" novalidate
				method="POST">



				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-6 col-md-6 col-lg-6 trWidth">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label">Customer</label>
									<div class="col-md-5 inputGroupContainer">
										<selectivity list="customerList" id="customer_id" name="customer_id"
											property="salesPlan.customer_id" ng-model="salesPlan.customer_id"
											
											friendly-name="Customer" form-name="salesPlanForm"></selectivity>
									</div>
								</div>


								<div class="form-group">
									<label class="col-md-4 control-label">Activity</label>
									<div class="col-md-5 inputGroupContainer">
										<input type="text" class="form-control"
											ng-model="salesPlan.activity" name="Remarks"
											validation="required" form-name='salesPlanForm'
											friendly-name="Activity">
									</div>
								</div>

								<div class="form-group">
									<label class="col-md-4 control-label">Location</label>
									<div class="col-md-5">
									
									<input type="text" class="form-control"
											ng-model="salesPlan.cntry_id" name="cntry_id"
											validation="required" form-name='salesPlanForm'
											friendly-name="Location">
											
										<!-- <selectivity list="locationList" id="cntry_id"
											name="cntry_id" property="salesPlan.cntry_id"
											ng-model="salesPlan.cntry_id" 
											 friendly-name="Location"
											form-name="salesPlanForm"></selectivity> -->
									</div>
									<!-- <div class="col-md-3" style="margin-top: 7px;"
										ng-if="transportType == 'L'">
										<a style="color: #006400;"
											ng-click="changeTrailerMapping(trip.truckTrailerMappingId)">Change
											Trailer Mapping</a>
									</div> -->
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Mode </label>
									<div class="col-md-5">
										<selectivity list="modeList" property="salesPlan.mode"
											 id="mode"
											name="mode" form-name="salesPlanForm"
											ng-model="salesPlan.mode" 
											friendly-name="Mode"></selectivity>

									</div>
								</div>

								<div class="form-group">
									<label class="col-md-4 control-label "> Assigned By </label>
									<div class="col-md-5">
									<selectivity list="empList" id="assigned_by"
											name="assigned_by" property="salesPlan.assigned_by"
											ng-model="salesPlan.assigned_by" 
											 friendly-name="AssignedBy"
											form-name="salesPlanForm"></selectivity>
									
										
									</div>

								</div>

								<div class="form-group">
									<label class="col-md-4 control-label ">Remarks </label>
									<div class="col-md-5">
										<input type="text" class="form-control"
											ng-model="salesPlan.remarks" name="Remarks"
											validation="required" form-name='salesPlanForm'
											friendly-name="Remarks">
									</div>

								</div>

							</fieldset>
						</div>
						<!-- <div class="col-sm-6 col-md-6 col-lg-6 trWidth">
							<fieldset>

								<div class="form-group">
									<label class="col-md-4 control-label">Trip No<span
										style="color: red;">*</span><span style="color: red;"></span></label>
									<div class="col-md-5">
										<input type="text" class="form-control input-sm" id="tripNo"
											name="Trip No" ng-model="trip.tripNo" disabled="disabled"
											validation="required" friendly-name="Trip No"
											form-name="TripForm" />
									</div>
								</div>

								<div class="form-group">
									<label for="inputPassword" class="control-label col-md-4">Driver<span
										style="color: red;">*</span></label>
									<div class="col-md-5">
									<select  id="driverListSelect" multiple="multiple" name="multiselect[]" ng-model="trip.driverId"  property="trip.driverId"
											 ng-options="option.id as option.text for option in driverList" data-dropdownmultiselect>    
											   <option data-ng-repeat="option in driverList" value="{{getOptionId(option)}}" 
											   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option>
											</select>
											
											
											<select class="drvSelStyl" id="driverListSelect" multiple="multiple" name="multiselect[]" ng-model="trip.driverId" 
											 ng-options="option.id as option.text for option in driverList" friendly-name="Driver" validation="required">    
											</select>
											
											
										<selectivity list="driverList" property="trip.driverId"
											id="driverId" name="driverId" form-name="TripForm"
											ng-model="trip.driverId" friendly-name="Driver"></selectivity>
									</div>
								</div>

								<div class="form-group">
									<label for="inputPassword" class="control-label col-md-4">To
										Location<span style="color: red;">*</span>
									</label>
									<div class="col-md-5">
										<selectivity list="portList" property="trip.toLocation" disabled="tripReallocate"
											id="toLocation" name="toLocation" form-name="TripForm"
											ng-model="trip.toLocation" validation="required"
											friendly-name="To Location"></selectivity>
									</div>
								</div>

									<div class="form-group">
										<label class="col-md-4 control-label "> ETA
										(To Location) <span
											style="color: red;">*</span>
										</label>
										<div class="col-md-5">
										<ng-bs3-datepicker property="trip.eta"  ng-model="trip.eta" validation="required" name="eta"
											id="eta"  />
									</div>
										
									</div>
									
										
								</div>
 -->
						</fieldset>
					</div>
				</div>
		</div>
		<!-- /row -->
		<br>



		<div class="form-actions">
			<div class="row">
				<div class="col-md-12">
					<button class="btn btn-success" ng-if="!isEdit" type="button"
						ng-click="save(salesPlan,salesPlanForm)">
						<i class="fa fa-save"></i> Save
					</button>
					<button class="btn btn-success" ng-if="isEdit" type="button"
						ng-click="update(trip,salesPlanForm)" ng-if="accountHeadData.edit"
						type="submit">
						<i class="fa fa-save"></i> Update
					</button>

					<!-- <button class="btn btn-info" ng-if="!accountHeadData.edit" type="button"
						ng-click="reset()">
						<i class="fa fa-undo"></i> Reset
					</button>


					<button class="btn btn-danger" class="btn btn-success" type="button"
						ng-click="cancel()">
						<i class="fa fa-close"></i> Cancel
					</button> -->


				</div>
			</div>
		</div>


		</form>
	</div>
</div>

<!-- <div class="panel panel-default panel-default-form pln-hisy" ng-if="!isEdit">
		<div class="panel-heading panel-heading-form font-bold">
			<label style="color: white; font-size: 17px; margin-left: 47%;">Trip
				History</label>
		</div>
		<div class="row">
			<div class="col-sm-12 col-md-12 col-lg-12">
				<div class="col-md-6"></div>
				<div class="wrapper-md">
					<div class="panel panel-default panel-default-list"
						st-table="displayedCollection" st-safe-src="rowCollection">
						<div class="panel-body float-left padding-0" style="width: 100%;">
							<div class="table-responsive ">
								<table
									class="table table-striped table-hover dataTable no-footer">
									<thead class="dataTables-Main-Head">
									<thead>
										<tr>
											<th>Truck No</th>
											<th>Trip No</th>
											<th>Trailer No</th>
											<th>Driver</th>
											<th>From Location</th>
											<th>To Location</th>
											<th>ETD (From Location)</th>
											<th>ETA (To Location)</th>

										</tr>
									</thead>
									<tbody class="dataTables-Main-Body">
										<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
											ng-repeat="trip in trip1 track by $index">
											<td>{{trip.truckRegNo}}</td>
											<td>{{trip.tripNo}}</td>
											<td>{{trip.trailerNo}}</td>
											<td>{{trip.driversName}}</td>
											<td>{{trip.fromLocation}}</td>
											<td>{{trip.toLocation}}</td>
											<td>{{trip.etd}}</td>
											<td>{{trip.eta}}</td>

										</tr>
									</tbody>

								</table>
							</div>
						</div>

					</div>
				</div>


			</div>
		</div>
	</div> -->


<!-- <div class="panel panel-default panel-default-form" ng-if="isEdit">
		<div class="panel-heading panel-heading-form font-bold">
			<label style="color: white; font-size: 17px; margin-left: 47%;">Allotted
				Booking</label>
		</div>
		<div class="row">
			<div class="col-sm-12 col-md-12 col-lg-12">
				<div class="col-md-6"></div>
				<div class="wrapper-md">
					<div class="panel panel-default panel-default-list"
						st-table="displayedCollection" st-safe-src="rowCollection">
						<div class="panel-body float-left padding-0" style="width: 100%;">
							<div class="table-responsive ">
								<table
									class="table table-striped table-hover dataTable no-footer">
									<thead class="dataTables-Main-Head">
										<tr>
											<th class="sorting" st-sort="bookingNo">Booking No</th>
											<th class="sorting" st-sort="bookingDate">Booking Date</th>
											<th class="sorting" st-sort="mloName">Customer</th>
											<th class="sorting" st-sort="lolName">LOL</th>
											<th class="sorting" st-sort="lodName">LOD</th>
											<th class="sorting" st-sort="conType">Con.Quantity</th>
										</tr>
									</thead>
									<tbody class="dataTables-Main-Body">
										<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
											ng-repeat="booking in bookingList">
											<td class=""><label class="i-checks m-b-none"> <input
									type="checkbox" name="post[]" data-ng-model="objItem.isSelect">
									<i></i>
							</label></td>

											<td>{{booking.bookingNo}}</td>
											<td>{{booking.bookingDate}}</td>
											<td>{{booking.mloName}}</td>
											<td>{{booking.lolName}}</td>
											<td>{{booking.lodName}}</td>
											<td>{{booking.conType}}</td>
										</tr>
										<tr x-ng-show="showEmptyLabel">
											<td colspan="6" class="text-center">No Records Found</td>
										</tr>
									</tbody>
								</table>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div> -->
</div>
