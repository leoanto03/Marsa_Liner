<style>
table.dataTable thead .sorting:after {
	content: "";
}

select {
	-webkit-appearance: none;
	padding: 0;
	text-indent: 8px;
	padding: 0 !important;
}

.input-group-addon {
	display: none !important;
}

.form-control[disabled], .form-control[readonly], fieldset[disabled] .form-control
	{
	background-color: white !important;
	border: 0px !important;
}

.b-grey {
	border: 0px !important;
}
</style>

<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body form-horizontal">
			<div class="col-md-12 text-center">
				<button class="btn btn-info" type="reset" class="btn btn-success"
					style="margin-top: 1%;" ng-click="toggleBlocknew('new')"">New</button>
			</div>
			<div id="new">
				<div class="panel-body form-horizontal">
					<div class="row m-t-sm">
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4" ng-if="change">
									<label class="col-md-5 control-label" style="color: tomato;">
										Correction Arrival id </label> <label
										class="col-md-7 control-label text-left">{{correctionReqId}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!change">
									<label class="col-md-5 control-label"> Correction
										Arrival id </label> <label class="col-md-7 control-label text-left">{{correctionReqId}}</label>
								</div>

							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset>
								<div class="form-group col-md-5 col-lg-4" ng-if="changevesselName">
									<label class="col-md-5 control-label" style="color: tomato;">
										Vessel </label> <label class="col-md-7 control-label text-left">{{newarrivalReport.vesselName}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!changevesselName">
									<label class="col-md-5 control-label"> Vessel </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.vesselName}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="changevoyageId">
									<label class="col-md-5 control-label" style="color: tomato;">
										Voyage </label> <label class="col-md-7 control-label text-left">{{newarrivalReport.voyageId}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!changevoyageId">
									<label class="col-md-5 control-label"> Voyage </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.voyageId}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="changeport">
									<label class="col-md-5 control-label" style="color: tomato;">
										Port </label> <label class="col-md-7 control-label text-left">{{newarrivalReport.port}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="!changeport">
									<label class="col-md-5 control-label"> Port </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.port}}</label>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset>
								<div class="form-group col-md-5 col-lg-4" ng-if="changecallSign">
									<label class="col-md-5 control-label" style="color: tomato;">
										Call Sign </label> <label class="col-md-7 control-label text-left">{{newarrivalReport.callSign}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!changecallSign">
									<label class="col-md-5 control-label"> Call Sign </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.callSign}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="changevesselFlag">
									<label class="col-md-5 control-label" style="color: tomato;">
										Vessel Flag </label> <label class="col-md-7 control-label text-left">{{newarrivalReport.vesselFlag}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!changevesselFlag">
									<label class="col-md-5 control-label"> Vessel Flag </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.vesselFlag}}</label>
								</div>
								<!-- <div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> TUG BERTHING HRS </label>
							<div class="col-md-7">
         <timepicker ng-model="mytime" show-meridian='showMeridian'/></div>
							<div class="col-md-5 control-label">
								<div class='input-group date timepick'>
									<input type='text' class="form-control" placeholder="hh:mm"
										id="tug_birthing_id" ng-model="newarrivalReport.tugBirthTime"
										value="{{newarrivalReport.tugBirthTime}}" /> <span
										class="input-group-addon"> <span
										class="glyphicon glyphicon-calendar"></span>
									</span>
								</div>
							</div>
						</div> -->
							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4" ng-if="changeharbourDate">
									<label class="col-md-5 control-label" style="color: tomato;">
										Vessel Arrived Outer Harbour(EOSP) ON </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.harbourDate}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!changeharbourDate">
									<label class="col-md-5 control-label"> Vessel Arrived
										Outer Harbour(EOSP) ON </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.harbourDate}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="changepilotStationDate">
									<label class="col-md-5 control-label" style="color: tomato;">
										Vessel Arrived Pilot Station ON </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.pilotStationDate}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!changepilotStationDate">
									<label class="col-md-5 control-label"> Vessel Arrived
										Pilot Station ON </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.pilotStationDate}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="changeanchoredDate">
									<label class="col-md-5 control-label" style="color: tomato;">
										Anchored ON </label> <label class="col-md-7 control-label text-left">{{newarrivalReport.anchoredDate}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!changeanchoredDate">
									<label class="col-md-5 control-label"> Anchored ON </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.anchoredDate}}</label>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4" ng-if="changeanchoredAwayDate">
									<label class="col-md-5 control-label padding-top-10"
										style="color: tomato;"> Anchor Aweigh </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.anchoredAwayDate}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!changeanchoredAwayDate">
									<label class="col-md-5 control-label padding-top-10">
										Anchor Aweigh </label> <label class="col-md-7 control-label text-left">{{newarrivalReport.anchoredAwayDate}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="changepilotOnBoardDate">
									<label class="col-md-5 control-label padding-top-10"
										style="color: tomato;"> Pilot On Board ON </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.pilotOnBoardDate}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="!changepilotOnBoardDate">
									<label class="col-md-5 control-label padding-top-10">
										Pilot On Board ON </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.pilotOnBoardDate}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="changepilotAway">
									<label class="col-md-5 control-label padding-top-10"
										style="color: tomato;"> Pilot Away/FWE </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.pilotAway}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="!changepilotAway">
									<label class="col-md-5 control-label padding-top-10">
										Pilot Away/FWE </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.pilotAway}}</label>
								</div>

							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4" ng-if="changebirthedOnDate">
									<label class="col-md-5 control-label" style="color: tomato;">
										Berthed ON </label> <label class="col-md-7 control-label text-left">{{newarrivalReport.birthedOnDate}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!changebirthedOnDate">
									<label class="col-md-5 control-label"> Berthed ON </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.birthedOnDate}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="changebirthNo">
									<label class="col-md-5 control-label" style="color: tomato;">Berth
										Number</label> <label class="col-md-7 control-label text-left">{{newarrivalReport.birthNo}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!changebirthNo">
									<label class="col-md-5 control-label">Berth Number</label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.birthNo}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="changeforward">
									<label class="col-md-5 control-label" style="color: tomato;">Arrival
										Draft FWD</label> <label class="col-md-7 control-label text-left">{{newarrivalReport.forward}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="!changeforward">
									<label class="col-md-5 control-label">Arrival Draft FWD</label>
									<label class="col-md-7 control-label text-left">{{newarrivalReport.forward}}</label>
								</div>

							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4" ng-if="changeafter">
									<label class="col-md-5 control-label" style="color: tomato;">Arrival
										Draft AFT</label> <label class="col-md-7 control-label text-left">{{newarrivalReport.after}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!changeafter">
									<label class="col-md-5 control-label">Arrival Draft AFT</label>
									<label class="col-md-7 control-label text-left">{{newarrivalReport.after}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="changeexpectDepartDate">
									<label class="col-md-5 control-label" style="color: tomato;">
										Expected Time of Departure </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.expectDepartDate}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!changeexpectDepartDate">
									<label class="col-md-5 control-label"> Expected Time of
										Departure </label> <label class="col-md-7 control-label text-left">{{newarrivalReport.expectDepartDate}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="changeberthingDelay">
									<label class="col-md-5 control-label" style="color: tomato;">
										Berthing Delay </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.berthingDelay}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!changeberthingDelay">
									<label class="col-md-5 control-label"> Berthing Delay </label>

									<label class="col-md-7 control-label text-left">{{newarrivalReport.berthingDelay}}</label>
								</div>

							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="changenoOfTugs">
									<label class="col-md-5 control-label" style="color: tomato;">
										No.of Tugs </label> <label class="col-md-7 control-label text-left">{{newarrivalReport.noOfTugs}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="!changenoOfTugs">
									<label class="col-md-5 control-label"> No.of Tugs </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.noOfTugs}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="changetug1">
									<label class="col-md-5 control-label" style="color: tomato;">
										Tug-1 </label> <label class="col-md-7 control-label text-left">{{newarrivalReport.tug1}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="!changetug1">
									<label class="col-md-5 control-label"> Tug-1 </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.tug1}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="changetug2">
									<label class="col-md-5 control-label" style="color: tomato;">
										Tug-2 </label> <label class="col-md-7 control-label text-left">{{newarrivalReport.tug2}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="!changetug2">
									<label class="col-md-5 control-label"> Tug-2 </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.tug2}}</label>
								</div>

							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="changetug3">
									<label class="col-md-5 control-label" style="color: tomato;">
										Tug-3 </label> <label class="col-md-7 control-label text-left">{{newarrivalReport.tug3}}</label>
								</div>


								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="!changetug3">
									<label class="col-md-5 control-label"> Tug-3 </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.tug3}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="changetug4">
									<label class="col-md-5 control-label" style="color: tomato;">
										Tug-4 </label> <label class="col-md-7 control-label text-left">{{newarrivalReport.tug4}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="!changetug4">
									<label class="col-md-5 control-label"> Tug-4 </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.tug4}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="changetugBirthTime">
									<label class="col-md-5 control-label" style="color: tomato;">
										Total Tug-Berthing Time </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.tugBirthTime}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="!changetugBirthTime">
									<label class="col-md-5 control-label"> Total
										Tug-Berthing Time </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.tugBirthTime}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4">
									<label class="col-md-5 control-label"> Comments </label> <label
										class="col-md-7 control-label text-left">{{newarrivalReport.comments}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="newarrivalReport.portCode==='CNSHA' || newarrivalReport.portCode==='CNNGB' || newarrivalReport.portCode==='CNDCB'
						|| newarrivalReport.portCode==='CNTAO' || newarrivalReport.portCode==='CNXMN'" >
									<label class="col-md-5 control-label" >
										Holiday : </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{newarrivalReport.holiday}}</div>
								</div>
							</fieldset>
						</div>
<div class="col-sm-12">
					<fieldset>



						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Remarks </label>

							<div class="col-md-7">
								<textarea rows="3" cols="20"
									ng-model="arrivalReport.remarks_first_approval"
									class="form-control input-sm"></textarea>
							</div>
						</div>

						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Cost Type</label>
							<div class="col-md-7">
								<selectivity list="cnTypeList" property="arrivalReport.cntype"
									id="cntype" object="cntype"></selectivity>
							</div>
						</div>

						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Cost <span
								style="color: red;">*</span>
							</label>
							<div class="col-md-7 control-label">
								<!-- <select class="form-control input-sm" name="birthNo" ng-model="arrivalReport.birthNo"  ng-options="hrs as hrs for hrs in berthNumberList">
										<option value="">--Select--</option>
									</select> -->
								<input type="text" class="form-control input-sm" name="cost"
									disabled validation="required" friendly-name="Cost"
									ng-model="arrivalReport.cost">
							</div>
						</div>


					</fieldset>
				</div>
						<div class="col-sm-12 control-label">Note: To Calculate
							Total Tug-Berthing Time, Each Tug mins is rounded-off to 15 mins.
						</div>

						
				<div class="col-sm-12">
					<div class="panel-body">
  					 <div class="widget-body no-padding ">
    					<div class="table-responsive ">
								<table
									class="table b-t b-light dataTable no-footer">
									 <thead class="dataTables-Main-Head">
									<tr>
										<th class="width_30 text-center">Bunker
										</th>
										<th class="text-center"
											ng-repeat="bunkerType in bunkerTypeList track by $index">{{bunkerType.bunkerDescription}}</th>
									</tr>
									</thead>
									<tbody>
									<tr>
										<td class="width_30 text-center">ROB
										</td>
										<td class="text-center" ng-if="showfuelquantityRate" >
											<input type="text" class="form-control input-sm"
											ng-model="bunkerTypeList[0].quantityRate" style="color: tomato;"
											readonly>
										</td>
										<td class="text-center" ng-if="!showfuelquantityRate">
											<input type="text" class="form-control input-sm"
											ng-model="bunkerTypeList[0].quantityRate"
											readonly>
										</td>
										<td class="text-center" ng-if="showgasquantityRate" >
											<input type="text" class="form-control input-sm"
											ng-model="bunkerTypeList[1].quantityRate" style="color: tomato;"
											readonly>
										</td>
											<td class="text-center" ng-if="!showgasquantityRate">
											<input type="text" class="form-control input-sm"
											ng-model="bunkerTypeList[1].quantityRate"
											readonly>
										</td>
										<td class="text-center" ng-if="showwaterquantityRate">
											<input type="text" class="form-control input-sm"
											ng-model="bunkerTypeList[2].quantityRate" style="color: tomato;"
											readonly>
										</td>	
										<td class="text-center" ng-if="!showwaterquantityRate">
											<input type="text" class="form-control input-sm"
											ng-model="bunkerTypeList[2].quantityRate"
											readonly>
										</td>	
										<td class="text-center" ng-if="showmiscellaneousquantityRate">
											<input type="text" class="form-control input-sm"
											ng-model="bunkerTypeList[3].quantityRate" style="color: tomato;"
											readonly>
										</td>
										<td class="text-center" ng-if="!showmiscellaneousquantityRate">
											<input type="text" class="form-control input-sm"
											ng-model="bunkerTypeList[3].quantityRate"
											readonly>
										</td>
										<td class="text-center" ng-if="showfobargingquantityrate">
											<input type="text" class="form-control input-sm"
											ng-model="bunkerTypeList[4].quantityRate" style="color: tomato;"
											readonly>
										</td>
										<td class="text-center" ng-if="!showfobargingquantityrate">
											<input type="text" class="form-control input-sm"
											ng-model="bunkerTypeList[4].quantityRate"
											readonly>
										</td>
										<td class="text-center" ng-if="showgobargingquantityrate">
											<input type="text" class="form-control input-sm"
											ng-model="bunkerTypeList[5].quantityRate" style="color: tomato;"
											readonly>
										</td>
										<td class="text-center" ng-if="!showgobargingquantityrate">
											<input type="text" class="form-control input-sm"
											ng-model="bunkerTypeList[5].quantityRate"
											readonly>
										</td>
										<td class="text-center" ng-if="showartilleryquantityRate">
											<input type="text" class="form-control input-sm"
											ng-model="bunkerTypeList[6].quantityRate" style="color: tomato;"
											readonly>
										</td>	
										<td class="text-center" ng-if="!showartilleryquantityRate">
											<input type="text" class="form-control input-sm"
											ng-model="bunkerTypeList[6].quantityRate"
											readonly>
										</td>
										<td class="text-center" ng-if="showindustrialquantityrate">
											<input type="text" class="form-control input-sm"
											ng-model="bunkerTypeList[7].quantityRate"  style="color: tomato;"
											readonly>
										</td>
										<td class="text-center" ng-if="!showindustrialquantityrate">
											<input type="text" class="form-control input-sm"
											ng-model="bunkerTypeList[7].quantityRate"
											readonly>
										</td>
									</tr>
									</tbody>
								</table>
							</div>
						</div>
					</div>
				</div>
						<div class="col-sm-12">
							<div class="panel-body">
								<div class="widget-body no-padding ">
									<div class="table-responsive ">
										<table class="table b-t b-light dataTable no-footer">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="width_30 text-center">Containers</th>
													<th class="width_30 text-center">Total20
													</td>
													<th class="width_30 text-center">Total40
													</td>
												</tr>
											</thead>
											<tbody>
												<tr>
													<td class="width_30 text-center">Containers To Be
														Discharged</td>
													<td class="width_30 text-center"
														ng-repeat="container in newcontainerList track by $index">
														{{container}}</td>
												</tr>
											</tbody>
										</table>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>

	<!-- ########################################################################################################################################################################## -->

	<div class="wrapper-md">
		<div class="panel panel-default panel-default-form">
			<div class="panel-body form-horizontal">
				<div class="col-md-12 text-center">
					<button class="btn btn-info" type="reset" class="btn btn-success"
						ng-click="toggleBlockold('old')">&nbsp;Old&nbsp;</button>
				</div>
				<br> <br>
				<div id="old">


					<div class="row m-t-sm">
						<div class="col-sm-12">
							<fieldset>
								<div class="form-group col-md-5 col-lg-4" ng-if="changevesselName">
									<label class="col-md-5 control-label" style="color: tomato;">
										Vessel </label> <label class="col-md-7 control-label text-left">{{oldarrivalReport.vesselName}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!changevesselName">
									<label class="col-md-5 control-label"> Vessel </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.vesselName}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="changevoyageId">
									<label class="col-md-5 control-label" style="color: tomato;">
										Voyage </label> <label class="col-md-7 control-label text-left">{{oldarrivalReport.voyageId}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!changevoyageId">
									<label class="col-md-5 control-label"> Voyage </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.voyageId}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="changeport">
									<label class="col-md-5 control-label" style="color: tomato;">
										Port </label> <label class="col-md-7 control-label text-left">{{oldarrivalReport.port}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!changeport">
									<label class="col-md-5 control-label"> Port </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.port}}</label>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset>
								<div class="form-group col-md-5 col-lg-4" ng-if="changecallSign">
									<label class="col-md-5 control-label" style="color: tomato;">
										Call Sign </label> <label class="col-md-7 control-label text-left">{{oldarrivalReport.callSign}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!changecallSign">
									<label class="col-md-5 control-label"> Call Sign </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.callSign}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="changevesselFlag">
									<label class="col-md-5 control-label" style="color: tomato;">
										Vessel Flag </label> <label class="col-md-7 control-label text-left">{{oldarrivalReport.vesselFlag}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!changevesselFlag">
									<label class="col-md-5 control-label"> Vessel Flag </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.vesselFlag}}</label>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4" ng-if="changeharbourDate">
									<label class="col-md-5 control-label" style="color: tomato;">
										Vessel Arrived Outer Harbour(EOSP) ON </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.harbourDate}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!changeharbourDate">
									<label class="col-md-5 control-label"> Vessel Arrived
										Outer Harbour(EOSP) ON </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.harbourDate}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="changepilotStationDate">
									<label class="col-md-5 control-label" style="color: tomato;">
										Vessel Arrived Pilot Station ON </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.pilotStationDate}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!changepilotStationDate">
									<label class="col-md-5 control-label"> Vessel Arrived
										Pilot Station ON </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.pilotStationDate}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="changeanchoredDate">
									<label class="col-md-5 control-label" style="color: tomato;">
										Anchored ON </label> <label class="col-md-7 control-label text-left">{{oldarrivalReport.anchoredDate}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!changeanchoredDate">
									<label class="col-md-5 control-label"> Anchored ON </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.anchoredDate}}</label>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4" ng-if="changeanchoredAwayDate">
									<label class="col-md-5 control-label padding-top-10"
										style="color: tomato;"> Anchor Aweigh </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.anchoredAwayDate}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!changeanchoredAwayDate">
									<label class="col-md-5 control-label padding-top-10">
										Anchor Aweigh </label> <label class="col-md-7 control-label text-left">{{oldarrivalReport.anchoredAwayDate}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="changepilotOnBoardDate">
									<label class="col-md-5 control-label padding-top-10"
										style="color: tomato;"> Pilot On Board ON </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.pilotOnBoardDate}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!changepilotOnBoardDate">
									<label class="col-md-5 control-label padding-top-10">
										Pilot On Board ON </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.pilotOnBoardDate}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="changepilotAway">
									<label class="col-md-5 control-label padding-top-10"
										style="color: tomato;"> Pilot Away/FWE </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.pilotAway}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="!changepilotAway">
									<label class="col-md-5 control-label padding-top-10">
										Pilot Away/FWE </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.pilotAway}}</label>
								</div>


							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4" ng-if="changebirthedOnDate">
									<label class="col-md-5 control-label" style="color: tomato;">
										Berthed ON </label> <label class="col-md-7 control-label text-left">{{oldarrivalReport.birthedOnDate}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!changebirthedOnDate">
									<label class="col-md-5 control-label"> Berthed ON </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.birthedOnDate}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="changebirthNo">
									<label class="col-md-5 control-label" style="color: tomato;">Berth
										Number</label> <label class="col-md-7 control-label text-left">{{oldarrivalReport.birthNo}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!changebirthNo">
									<label class="col-md-5 control-label">Berth Number</label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.birthNo}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="changeforward">
									<label class="col-md-5 control-label" style="color: tomato;">Arrival
										Draft FWD</label> <label class="col-md-7 control-label text-left">{{oldarrivalReport.forward}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!changeforward">
									<label class="col-md-5 control-label">Arrival Draft FWD</label>
									<label class="col-md-7 control-label text-left">{{oldarrivalReport.forward}}</label>
								</div>

							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4" ng-if="changeafter">
									<label class="col-md-5 control-label" style="color: tomato;">Arrival
										Draft AFT</label> <label class="col-md-7 control-label text-left">{{oldarrivalReport.after}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!changeafter">
									<label class="col-md-5 control-label">Arrival Draft AFT</label>
									<label class="col-md-7 control-label text-left">{{oldarrivalReport.after}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4" ng-if="changeexpectDepartDate">
									<label class="col-md-5 control-label" style="color: tomato;">
										Expected Time of Departure </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.expectDepartDate}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!changeexpectDepartDate">
									<label class="col-md-5 control-label"> Expected Time of
										Departure </label> <label class="col-md-7 control-label text-left">{{oldarrivalReport.expectDepartDate}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="changeberthingDelay">
									<label class="col-md-5 control-label" style="color: tomato;">
										Berthing Delay </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.berthingDelay}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4" ng-if="!changeberthingDelay">
									<label class="col-md-5 control-label"> Berthing Delay </label>

									<label class="col-md-7 control-label text-left">{{oldarrivalReport.berthingDelay}}</label>
								</div>

							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="changenoOfTugs">
									<label class="col-md-5 control-label" style="color: tomato;">
										No.of Tugs </label> <label class="col-md-7 control-label text-left">{{oldarrivalReport.noOfTugs}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="!changenoOfTugs">
									<label class="col-md-5 control-label"> No.of Tugs </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.noOfTugs}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="changetug1">
									<label class="col-md-5 control-label" style="color: tomato;">
										Tug-1 </label> <label class="col-md-7 control-label text-left">{{oldarrivalReport.tug1}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="!changetug1">
									<label class="col-md-5 control-label"> Tug-1 </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.tug1}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4 padding-top-10" ng-if="changetug2">
									<label class="col-md-5 control-label"  style="color: tomato;"> Tug-2 </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.tug2}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4 padding-top-10" ng-if="!changetug2">
									<label class="col-md-5 control-label"> Tug-2 </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.tug2}}</label>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="changetug3">
									<label class="col-md-5 control-label" style="color: tomato;">
										Tug-3 </label> <label class="col-md-7 control-label text-left">{{oldarrivalReport.tug3}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4 padding-top-10"
									ng-if="!changetug3">
									<label class="col-md-5 control-label"> Tug-3 </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.tug3}}</label>
								</div>

								<div class="form-group col-md-5 col-lg-4 padding-top-10" ng-if="changetug4">
									<label class="col-md-5 control-label" style="color: tomato;"> Tug-4 </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.tug4}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4 padding-top-10" ng-if="!changetug4">
									<label class="col-md-5 control-label"> Tug-4 </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.tug4}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4 padding-top-10"  ng-if="changetugBirthTime">
									<label class="col-md-5 control-label" style="color: tomato;"> Total
										Tug-Berthing Time </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.tugBirthTime}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4 padding-top-10"  ng-if="!changetugBirthTime">
									<label class="col-md-5 control-label"> Total
										Tug-Berthing Time </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.tugBirthTime}}</label>
								</div>
								<div class="form-group col-md-5 col-lg-4">
									<label class="col-md-5 control-label"> Comments </label> <label
										class="col-md-7 control-label text-left">{{oldarrivalReport.comments}}</label>
								</div>
								
								<div class="form-group col-md-5 col-lg-4" ng-if="oldarrivalReport.portCode==='CNSHA' || oldarrivalReport.portCode==='CNNGB' || oldarrivalReport.portCode==='CNDCB'
						|| oldarrivalReport.portCode==='CNTAO' || oldarrivalReport.portCode==='CNXMN'" >
									<label class="col-md-5 control-label" >
										Holiday : </label>
									<div class="col-md-5 control-label" style="text-align: left;">{{oldarrivalReport.holiday}}</div>
								</div>
							</fieldset>
						</div>
						

						<div class="col-sm-12 control-label">Note: To Calculate
							Total Tug-Berthing Time, Each Tug mins is rounded-off to 15 mins.
						</div>

						<div class="col-sm-12">
					<div class="panel-body">
  					 <div class="widget-body no-padding ">
    					<div class="table-responsive ">
								<table
									class="table b-t b-light dataTable no-footer">
									 <thead class="dataTables-Main-Head">
									<tr>
										<th class="width_30 text-center">Bunker
										</th>
										<th class="text-center"
											ng-repeat="bunkerType in bunkerTypeList track by $index">{{bunkerType.bunkerDescription}}</th>
									</tr>
									</thead>
									<tbody>
									<tr>
										<td class="width_30 text-center">ROB
										</td>
										<td class="text-center" ng-if="showfuelquantityRate" >
											<input type="text" class="form-control input-sm"
											ng-model="oldbunkerTypeList[0].quantityRate" style="color: tomato;"
											readonly>
										</td>
										<td class="text-center" ng-if="!showfuelquantityRate">
											<input type="text" class="form-control input-sm"
											ng-model="oldbunkerTypeList[0].quantityRate"
											readonly>
										</td>
										<td class="text-center" ng-if="showgasquantityRate" >
											<input type="text" class="form-control input-sm"
											ng-model="oldbunkerTypeList[1].quantityRate" style="color: tomato;"
											readonly>
										</td>
											<td class="text-center" ng-if="!showgasquantityRate">
											<input type="text" class="form-control input-sm"
											ng-model="oldbunkerTypeList[1].quantityRate"
											readonly>
										</td>
										<td class="text-center" ng-if="showwaterquantityRate">
											<input type="text" class="form-control input-sm"
											ng-model="oldbunkerTypeList[2].quantityRate" style="color: tomato;"
											readonly>
										</td>	
										<td class="text-center" ng-if="!showwaterquantityRate">
											<input type="text" class="form-control input-sm"
											ng-model="oldbunkerTypeList[2].quantityRate"
											readonly>
										</td>	
										<td class="text-center" ng-if="showmiscellaneousquantityRate">
											<input type="text" class="form-control input-sm"
											ng-model="oldbunkerTypeList[3].quantityRate" style="color: tomato;"
											readonly>
										</td>
										<td class="text-center" ng-if="!showmiscellaneousquantityRate">
											<input type="text" class="form-control input-sm"
											ng-model="oldbunkerTypeList[3].quantityRate"
											readonly>
										</td>
										<td class="text-center" ng-if="showfobargingquantityrate">
											<input type="text" class="form-control input-sm"
											ng-model="oldbunkerTypeList[4].quantityRate" style="color: tomato;"
											readonly>
										</td>
										<td class="text-center" ng-if="!showfobargingquantityrate">
											<input type="text" class="form-control input-sm"
											ng-model="oldbunkerTypeList[4].quantityRate"
											readonly>
										</td>
										<td class="text-center" ng-if="showgobargingquantityrate">
											<input type="text" class="form-control input-sm"
											ng-model="oldbunkerTypeList[5].quantityRate" style="color: tomato;"
											readonly>
										</td>
										<td class="text-center" ng-if="!showgobargingquantityrate">
											<input type="text" class="form-control input-sm"
											ng-model="oldbunkerTypeList[5].quantityRate"
											readonly>
										</td>
										<td class="text-center" ng-if="showartilleryquantityRate">
											<input type="text" class="form-control input-sm"
											ng-model="oldbunkerTypeList[6].quantityRate" style="color: tomato;"
											readonly>
										</td>	
										<td class="text-center" ng-if="!showartilleryquantityRate">
											<input type="text" class="form-control input-sm"
											ng-model="oldbunkerTypeList[6].quantityRate"
											readonly>
										</td>
										<td class="text-center" ng-if="showindustrialquantityrate">
											<input type="text" class="form-control input-sm"
											ng-model="oldbunkerTypeList[7].quantityRate"  style="color: tomato;"
											readonly>
										</td>
										<td class="text-center" ng-if="!showindustrialquantityrate">
											<input type="text" class="form-control input-sm"
											ng-model="oldbunkerTypeList[7].quantityRate"
											readonly>
										</td>
									</tr>
									</tbody>
								</table>
							</div>
						</div>
					</div>
				</div>
						<div class="col-sm-12">
							<div class="panel-body">
								<div class="widget-body no-padding ">
									<div class="table-responsive ">
										<table class="table b-t b-light dataTable no-footer">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="width_30 text-center">Containers</th>
													<th class="width_30 text-center">Total20
													</td>
													<th class="width_30 text-center">Total40
													</td>
												</tr>
											</thead>
											<tbody>
												<tr>
													<td class="width_30 text-center">Containers To Be
														Discharged</td>
													<td class="width_30 text-center"
														ng-repeat="container in oldcontainerList track by $index">
														{{container}}</td>
												</tr>
											</tbody>
										</table>
									</div>
								</div>
							</div>
						</div>
					</div>
						<div class="row form-actions">
				<div class="col-md-12 text-center">
					<button class="btn btn-success"
						ng-click="secondapprove(newarrivalReport)" type="button">Approve</button>

					<button class="btn btn-success"
						ng-click="firstreject(newarrivalReport)" type="button">Reject</button>

					<button class="btn btn-danger" type="reset" class="btn btn-success"
						ng-click="cancel()">
						<i class="fa fa-arrow-left"></i> Back
					</button>
				</div>
			</div>
				</div>
			</div>
		</div>
	</div>