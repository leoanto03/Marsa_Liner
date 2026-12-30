<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<link href="/css/schedule-voyage-handson.css" rel="stylesheet"
	type="text/css">
<input type="hidden" value="${form_code}" id="form_code_id">
<form class="form-horizontal" name="actualVoyageForm">
	<div class="wrapper-md">
		<div class="panel panel-default">
			<div class="form-header font-bold">OPS Remarks Add</div>
			<div class="form-body form-horizontal">
				<div class="row m-t-sm">
					<div class="col-sm-12 col-md-4 col-lg-4 ">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label  vessel-text font-bold">Vessel</label>
								<div class="col-md-4">
									<label class="control-label">{{voyageHeader.vesselName}}</label>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label font-bold">Actual
									End Date</label>
								<div class="col-md-4">
									<label class="control-label">{{voyageHeader.actualEndDate}}</label>
								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4 ">
						<fieldset>
							<div class="form-group hidden-group">
								<label class="col-md-5 control-label font-bold">Voyage</label>
								<div class="col-md-5">
									<label class="control-label">{{voyageHeader.voyageId}}</label>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label font-bold">Service</label>
								<div class="col-md-5 inputGroupContainer">
									<label class="control-label">{{voyageHeader.sectorName}}</label>
								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<div class="form-group">
							<label class="col-md-5 control-label font-bold">Actual
								Start Date</label>
							<div class="col-md-4">
								<label class="control-label">{{voyageHeader.actualStartDate}}</label>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-5 control-label font-bold">Activity
								Type</label>
							<div class="col-md-4">
								<label class="control-label">{{voyageHeader.activityType}}</label>
							</div>
						</div>
					</div>
				</div>
				<div class="">
					<div class="panel panel-default panel-default-list"
						st-table="displayedCollection" st-safe-src="viewRowCollection">

						<div class="">
							<div class="table-responsive ">
								<table
									class="table table-striped table-hover dataTable no-footer">
									<thead class="dataTables-Main-Head">
										<tr>

											<th>Sequence</th>
											<th>From Port</th>
											<th>Actual Arrival</th>
											<th>Actual Berthing</th>
											<th>Port Stay Hrs</th>
											<th>PortStay Min</th>
											<th>PortStay Cont Hour</th>
											<th>Actual Departure</th>
											<th>To Port</th>
<!-- 											<th>Distance</th> -->
<!-- 											<th>Speed</th> -->
<!-- 											<th>Steaming Hrs</th> -->
<!-- 											<th>Steaming Min</th> -->
<!-- 											<th>Steaming Cont Hrs</th> -->
<!-- 											<th>Rotation No</th> -->
											<th>Remarks</th>					
										</tr>
									</thead>
									<tbody class="dataTables-Main-Body">
										<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
											ng-repeat="actualVoyage in displayedCollection">
											<td>{{actualVoyage.portSequence}}</td>
											<td>{{actualVoyage.fromPort}}</td>
											<td>{{actualVoyage.eta}}</td>
											<td>{{actualVoyage.berth}}</td>
											<td>{{actualVoyage.portStayHour}}</td>
											<td>{{actualVoyage.portStayMin}}</td>
											<td>{{actualVoyage.portStayContHour}}</td>
											<td>{{actualVoyage.etd}}</td>
											<td>{{actualVoyage.toPort}}</td>
<!-- 											<td>{{actualVoyage.distance}}</td> -->
<!-- 											<td>{{actualVoyage.speed}}</td> -->
<!-- 											<td>{{actualVoyage.steamingHour}}</td> -->
<!-- 											<td>{{actualVoyage.steamingMin}}</td> -->
<!-- 											<td>{{actualVoyage.steamingContHour}}</td> -->
<!-- 											<td>{{actualVoyage.rotationNo}}</td> -->
											<td>
									
											
											<textarea ng-model="actualVoyage.remarks"
									id="remarks" name="remarks"
									class="form-control custom-scroll width_300 textareath"
									rows="1" maxlength="1000" friendly-name="remarks" style="margin-top: 0px; margin-bottom: 0px; margin-right: 150px;height: 250px;"
									 >
			            </textarea>
											</td>
										</tr>
									</tbody>
								</table>
							</div>

						</div>
					</div>
				</div>
				<div class="form-actions">
					<div class="row m-t-sm">
						<div class="col-sm-12 col-md-4 col-lg-4">
							<div class="form-group hidden-group">
								<label class="col-md-5 control-label">Voyage Completion
									Date</label>
								<div class="col-md-5" >
									<label class="control-label">{{completionDateObj.completionDate}}</label>
								</div>
<!-- 								<div class="col-md-5" -->
<!-- 									data-ng-if="completionDateObj.completionStatus === 'Open'"> -->
<!-- 									<bootstrapdatetimepicker -->
<!-- 										property="completionDateObj.completionDate" -->
<!-- 										id="completion_date"></bootstrapdatetimepicker> -->
<!-- 								</div> -->
							</div>
						</div>
						<div class="col-sm-12 col-md-4 col-lg-4 ">
							<button class="btn btn-danger " type="button" id="cancel"
								ng-model="cancel" ng-click="cancel();">
								<i class="fa fa-close"></i> Cancel
							</button>
								<button class="btn btn-save" type="button" id="save" style="background-color: green;color:white;"
								ng-model="save" ng-click="save(displayedCollection,voyageHeader);">
								<i class="fa fa-save"></i> Save
							</button>
							<%-- <a id="tbPdfExport" stype="display:none"
								href="filePath/ActualVoyage.xls" download="ActualVoyage.xls"></a>
							<button class="btn btn-primary" type="button"
								data-ng-click="excel(voyageHeader,displayedCollection,totalPortTime,totalSteamingTime,totalVoyageTime)">
								<i class="fa fa-file-excel-o"></i> Excel Export
							</button>
							<button class="btn btn-danger btn-sm" type="button"
								id="close_voyage_btn" ng-model="cancel"
								ng-click="closeVoyage(voyageHeader);">
								<i class="fa "></i> Close Voyage
							</button>
							<security:authorize access="hasRole('F0106_${approve}')">

								<button class="btn btn-success" type="button" ng-if="userid == 'E180' || userid == 'E402' || userid == 'E1134' || userid == 'M001'"
									id="review_voyage_btn" ng-click="reviewVoyage(voyageHeader);">
									<i class="fa "></i> Review Voyage
								</button>
							</security:authorize> --%>
						</div>
						<div class="col-sm-12 col-md-4 col-lg-4 "></div>
					</div>
					<div class="row m-t-sm">
						<div class="col-sm-12 col-md-4 col-lg-4">
							<div class="form-group hidden-group">
								<label class="col-md-5 control-label">Total Port Stay
									Time</label>
								<div class="col-md-5">
									<label class="control-label">{{totalPortTime}}</label>
								</div>
							</div>
						</div>
						<div class="col-sm-12 col-md-4 col-lg-4">
							<div class="form-group hidden-group">
								<label class="col-md-6 control-label">Total Steaming
									Time</label>
								<div class="col-md-5">
									<label class="control-label">{{totalSteamingTime}}</label>
								</div>
							</div>
						</div>
						<div class="col-sm-12 col-md-4 col-lg-4">
							<div class="form-group hidden-group">
								<label class="col-md-5 control-label">Average Speed</label>
								<div class="col-md-3">
									<label class="control-label">{{averageSpeed}}</label>
								</div>
							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-sm-12 col-md-4 col-lg-4"></div>
						<div class="col-sm-12 col-md-4 col-lg-4">
							<div class="form-group hidden-group">
								<label class="col-md-4 control-label">Total Voyage Time</label>
								<div class="col-md-5">
									<label class="control-label">{{totalVoyageTime}}</label>
								</div>
							</div>
						</div>
					</div>
				</div>

			</div>
		</div>

	</div>
</form>
