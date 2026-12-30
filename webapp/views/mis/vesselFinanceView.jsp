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
			<div class="row m-t-sm">
				<div class="col-sm-12">
					<fieldset>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Vessel </label> <label
								class="col-md-7 control-label text-left">{{vslFin.vesselName}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Country Of Build </label>
							<label class="col-md-7 control-label text-left">{{vslFin.countryBuild}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Homogeneous Intake
								at 14T: </label> <label class="col-md-7 control-label text-left">{{vslFin.homogeneoudIntake14t}}</label>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Sector </label> <label
								class="col-md-7 control-label text-left">{{vslFin.sector}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Yard Tier </label> <label
								class="col-md-7 control-label text-left">{{vslFin.yardTier}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Eco</label> <label
								class="col-md-7 control-label text-left">{{vslFin.eco}}</label>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset ng-disabled="viewDisable">
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Size </label> <label
								class="col-md-7 control-label text-left">{{vslFin.size}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Gear </label> <label
								class="col-md-7 control-label text-left">{{vslFin.gear}}</label>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Efficiency </label> <label
								class="col-md-7 control-label text-left">{{vslFin.efficiency}}</label>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset ng-disabled="viewDisable">
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label padding-top-10">
								Year Of Build </label> <label class="col-md-7 control-label text-left">{{vslFin.yearOfBuild}}</label>
						</div>

						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label padding-top-10"> DWT
								Capacity </label> <label class="col-md-7 control-label text-left">{{vslFin.dwtCapacity}}</label>
						</div>

						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label padding-top-10">
								Scrubber Fitted </label> <label class="col-md-7 control-label text-left">{{vslFin.scrubberFitted}}</label>
						</div>

					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset ng-disabled="viewDisable">
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Ice Class </label> <label
								class="col-md-7 control-label text-left">{{vslFin.iceClass}}</label>
						</div>

						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Reefer Capacity</label> <label
								class="col-md-7 control-label text-left">{{vslFin.rfCapacity}}</label>
						</div>
						<!-- 						<div class="form-group col-md-5 col-lg-4"> -->
						<!-- 							<label class="col-md-5 control-label">Arrival Draft FWD</label> -->
						<!-- 							<label -->
						<!-- 								class="col-md-7 control-label text-left">{{vslFin.forward}}</label> -->
						<!-- 						</div> -->

					</fieldset>
				</div>
				<!-- 				<div class="col-sm-12"> -->
				<!-- 					<fieldset ng-disabled="viewDisable"> -->
				<!-- 					<div class="form-group col-md-5 col-lg-4"> -->
				<!-- 							<label class="col-md-5 control-label">Arrival Draft AFT</label> -->
				<!-- 							<label -->
				<!-- 								class="col-md-7 control-label text-left">{{vslFin.after}}</label> -->
				<!-- 						</div> -->

				<!-- 						<div class="form-group col-md-5 col-lg-4"> -->
				<!-- 							<label class="col-md-5 control-label"> Expected Time of -->
				<!-- 								Departure </label> -->
				<!-- 							<label -->
				<!-- 								class="col-md-7 control-label text-left">{{vslFin.expectDepartDate}}</label> -->
				<!-- 						</div> -->
				<!-- 						<div class="form-group col-md-5 col-lg-4"> -->
				<!-- 							<label class="col-md-5 control-label"> Berthing Delay </label> -->

				<!-- 								<label -->
				<!-- 								class="col-md-7 control-label text-left">{{vslFin.berthingDelay}}</label> -->
				<!-- 						</div> -->




				<!-- 						</fieldset> -->
				<!-- 						</div> -->
				<!-- 					<div class="col-sm-12"> -->
				<!-- 					<fieldset ng-disabled="viewDisable"> -->
				<!-- 					<div class="form-group col-md-5 col-lg-4 padding-top-10"> -->
				<!-- 							<label class="col-md-5 control-label"> No.of Tugs </label> -->
				<!-- 							<label -->
				<!-- 								class="col-md-7 control-label text-left">{{vslFin.noOfTugs}}</label> -->
				<!-- 						</div> -->

				<!-- 						<div class="form-group col-md-5 col-lg-4 padding-top-10"> -->
				<!-- 							<label class="col-md-5 control-label"> Tug-1 </label> -->
				<!-- 							<label -->
				<!-- 								class="col-md-7 control-label text-left">{{vslFin.tug1}}</label> -->
				<!-- 						</div> -->
				<!-- 						<div class="form-group col-md-5 col-lg-4 padding-top-10"> -->
				<!-- 							<label class="col-md-5 control-label"> Tug-2 </label> -->
				<!-- 							<label -->
				<!-- 								class="col-md-7 control-label text-left">{{vslFin.tug2}}</label> -->
				<!-- 						</div> -->

				<!-- 					</fieldset> -->
				<!-- 				</div> -->
				<!-- 				<div class="col-sm-12"> -->
				<!-- 					<fieldset ng-disabled="viewDisable"> -->
				<!-- 						<div class="form-group col-md-5 col-lg-4 padding-top-10"> -->
				<!-- 							<label class="col-md-5 control-label"> Tug-3 </label> <label -->
				<!-- 								class="col-md-7 control-label text-left">{{vslFin.tug3}}</label> -->
				<!-- 						</div> -->

				<!-- 						<div class="form-group col-md-5 col-lg-4 padding-top-10"> -->
				<!-- 							<label class="col-md-5 control-label"> Tug-4 </label> <label -->
				<!-- 								class="col-md-7 control-label text-left">{{vslFin.tug4}}</label> -->
				<!-- 						</div> -->
				<!-- 						<div class="form-group col-md-5 col-lg-4 padding-top-10"> -->
				<!-- 							<label class="col-md-5 control-label"> Total Tug-Berthing -->
				<!-- 								Time </label> <label class="col-md-7 control-label text-left">{{vslFin.tugBirthTime}}</label> -->
				<!-- 						</div> -->

				<!-- 						<div class="form-group col-md-5 col-lg-4 padding-top-10" -->
				<!-- 							ng-if="vslFin.port.indexOf('KRPUS') > -1"> -->
				<!-- 							<label class="col-md-5 control-label"> Tug-1-Hp</label> <label -->
				<!-- 								class="col-md-7 control-label text-left">{{vslFin.tug1hp}}</label> -->
				<!-- 						</div> -->
				<!-- 						<div class="form-group col-md-5 col-lg-4 padding-top-10" -->
				<!-- 							ng-if="vslFin.port.indexOf('KRPUS') > -1"> -->
				<!-- 							<label class="col-md-5 control-label"> Tug-2-Hp </label> <label -->
				<!-- 								class="col-md-7 control-label text-left">{{vslFin.tug2hp}}</label> -->
				<!-- 						</div> -->
				<!-- 						<div class="form-group col-md-5 col-lg-4 padding-top-10" -->
				<!-- 							ng-if="vslFin.port.indexOf('KRPUS') > -1"> -->
				<!-- 							<label class="col-md-5 control-label"> Tug-3-Hp </label> <label -->
				<!-- 								class="col-md-7 control-label text-left">{{vslFin.tug3hp}}</label> -->
				<!-- 						</div> -->
				<!-- 						<div class="form-group col-md-5 col-lg-4 padding-top-10" -->
				<!-- 							ng-if="vslFin.port.indexOf('KRPUS') > -1"> -->
				<!-- 							<label class="col-md-5 control-label"> Tug-4-Hp </label> <label -->
				<!-- 								class="col-md-7 control-label text-left">{{vslFin.tug4hp}}</label> -->
				<!-- 						</div> -->
				<!-- 						<div class="form-group col-md-5 col-lg-4"> -->
				<!-- 							<label class="col-md-5 control-label"> Comments </label> <label -->
				<!-- 								class="col-md-7 control-label text-left">{{vslFin.comments}}</label> -->
				<!-- 						</div> -->


				<!-- 						<div class="form-group col-md-5 col-lg-4"> -->
				<!-- 							<div class="control-label" -->
				<!-- 								ng-if="vslFin.port.indexOf('EGSOK') > -1"> -->
				<!-- 								<label class="col-md-5 control-label"> Tug Usage -->
				<!-- 									Overtime </label> -->
				<!-- 								<div class="col-md-6 control-label"> -->
				<!-- 									<div class="radio radio-inline"> -->
				<!-- 										<label class="i-checks"> <input type="radio" -->
				<!-- 											ng-disabled="viewDisable" class="radiobox style-0" -->
				<!-- 											ng_model="vslFin.tugOvertime" value="YES" name="tugOvertime"> -->
				<!-- 											<i></i> yes -->
				<!-- 										</label> -->
				<!-- 									</div> -->
				<!-- 									<div class="radio radio-inline"> -->
				<!-- 										<label class="i-checks"> <input type="radio" -->
				<!-- 											ng-disabled="viewDisable" class="radiobox style-0" -->
				<!-- 											ng_model="vslFin.tugOvertime" value="NO" name="tugOvertime"> -->
				<!-- 											<i></i> No -->
				<!-- 										</label> -->
				<!-- 									</div> -->
				<!-- 								</div> -->

				<!-- 							</div> -->
				<!-- 						</div> -->


				<!-- 						<div class="form-group col-md-5 col-lg-4"> -->
				<!-- 							<div class="control-label" -->
				<!-- 								ng-if="vslFin.portCode==='CNSHA' || vslFin.portCode==='CNNGB' || vslFin.portCode==='CNDCB' -->
				<!-- 						|| vslFin.portCode==='CNTAO' || vslFin.portCode==='CNXMN'"> -->
				<!-- 								<label class="col-md-5 control-label"> Holiday </label> -->

				<!-- 								<div class="col-md-5 control-label" style="text-align: left;">{{vslFin.holiday}}</div> -->
				<!-- 							</div> -->
				<!-- 						</div> -->
				<!-- 					</fieldset> -->
				<!-- 				</div> -->

				<!-- 				<div class="col-sm-12 control-label">Note: To Calculate Total -->
				<!-- 					Tug-Berthing Time, Each Tug mins is rounded-off to 15 mins.</div> -->
				<div class="panel-body float-left padding-0">
					<div class="table-responsive ">
						<table class="table table-striped table-hover dataTable no-footer">
							<thead class="dataTables-Main-Head">
								<tr>
									<th class="width_5 text-center" 
										style="background-color: #E3969B !important;">Year</th>
									<th class="width_10 text-center" 
										style="background-color: #E3969B !important;">New Build
										Contract Price</th>
									<th class="width_10 text-center"  
										style="background-color: #E3969B !important;">0Yr. Old
										Price</th>
									<th class="width_5 text-center" 
										style="background-color: #E3969B !important;">5Yr. Old
										Price</th>
									<th class="width_5 text-center"  
										style="background-color: #E3969B !important;">10Yr. Old
										Price</th>
									<th class="width_5 text-center"  
										style="background-color: #E3969B !important;">15Yr. Old
										Price</th>
									<th class="width_5 text-center" 
										style="background-color: #E3969B !important;">20Yr. Old
										Price</th>
									<th class="width_5 text-center" 
										style="background-color: #E3969B !important;">Scrap Price</th>
									<th class="width_5 text-center"  
										style="background-color: #E3969B !important;">1Yr. TC
										Rate</th>
									<th class="width_5 text-center"  
										style="background-color: #E3969B !important;">Operating
										costs</th>
									<th class="width_5 text-center" 
										style="background-color: #E3969B !important;">Age</th>
									<th class="width_5 text-center" 
										style="background-color: #E3969B !important;">Fair Mrkt.
										Value</th>
									<th class="width_5 text-center"  
										style="background-color: #E3969B !important;">1Yr. TC
										Rate</th>
									<th class="width_5 text-center"  
										style="background-color: #E3969B !important;">Operating
										costs</th>
								</tr>
							</thead>
							<tbody class="dataTables-Main-Body">
								<tr bgcolor="#eee"
									ng-repeat="dtl in annDtls">
									<td class="text-center" bgcolor="#eee">{{dtl.annYear}}</td>
									<td class="text-center" bgcolor="#eee">{{dtl.newBildCntrctPrice}}</td>
									<td class="text-center" bgcolor="#eee">{{dtl.yr0OldPrice}}</td>
									<td class="text-center" bgcolor="#eee">{{dtl.yr5OldPrice}}</td>
									<td class="text-center" bgcolor="#eee">{{dtl.yr10OldPrice}}</td>
									<td class="text-center" bgcolor="#eee">{{dtl.yr15OldPrice}}</td>
									<td class="text-center" bgcolor="#eee">{{dtl.yr20OldPrice}}</td>
									<td class="text-center" bgcolor="#eee">{{dtl.scrapPrice}}</td>
									<td class="text-center" bgcolor="#eee">{{dtl.yr1TcRate}}</td>
									<td class="text-center" bgcolor="#eee">{{dtl.operatingCosts}}</td>
									<td class="text-center" bgcolor="#eee">{{dtl.age}}</td>
									<td class="text-center" bgcolor="#eee">{{dtl.fairMrktValue}}</td>
									<td class="text-center" bgcolor="#eee">{{dtl.yr1TcRateVp}}</td>
									<td class="text-center" bgcolor="#eee">{{dtl.operatingCostsVp}}</td>
								</tr>
							</tbody>
						</table>
<!-- 						<footer class="panel-footer panel-footer-list"> -->
<%-- 							<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%> --%>
<!-- 						</footer> -->
					</div>
				</div>
				<!-- 				<div class="col-sm-12"> -->
				<!-- 					<div class="panel-body"> -->
				<!-- 						<div class="widget-body no-padding "> -->
				<!-- 							<div class="table-responsive "> -->
				<!-- 								<table class="table b-t b-light dataTable no-footer"> -->
				<!-- 									<thead class="dataTables-Main-Head"> -->
				<!-- 										<tr> -->
				<!-- 											<th class="width_30 text-center">Bunker</th> -->
				<!-- 											<th class="text-center" -->
				<!-- 												ng-repeat="bunkerType in bunkerTypeList track by $index">{{bunkerType.bunkerDescription}}</th> -->
				<!-- 										</tr> -->
				<!-- 									</thead> -->
				<!-- 									<tbody> -->
				<!-- 										<tr> -->
				<!-- 											<td class="width_30 text-center">ROB</td> -->
				<!-- 											<td class="text-center" -->
				<!-- 												ng-repeat="bunkerType in bunkerTypeList track by $index"> -->
				<!-- 												<input type="text" class="form-control input-sm" -->
				<!-- 												ng-model="bunkerType.quantityRate" -->
				<!-- 												value="{{bunkerType.quantityRate}}" -->
				<!-- 												ng-disabled="viewDisable"> -->
				<!-- 											</td> -->
				<!-- 										</tr> -->
				<!-- 									</tbody> -->
				<!-- 								</table> -->
				<!-- 							</div> -->
				<!-- 						</div> -->
				<!-- 					</div> -->
				<!-- 				</div> -->
				<!-- 				<div class="col-sm-12"> -->
				<!-- 					<div class="panel-body"> -->
				<!-- 						<div class="widget-body no-padding "> -->
				<!-- 							<div class="table-responsive "> -->
				<!-- 								<table class="table b-t b-light dataTable no-footer"> -->
				<!-- 									<thead class="dataTables-Main-Head"> -->
				<!-- 										<tr> -->
				<!-- 											<th class="width_30 text-center">Containters</th> -->
				<!-- 											<th class="width_30 text-center">Total20 -->
				<!-- 											</td> -->
				<!-- 											<th class="width_30 text-center">Total40 -->
				<!-- 											</td> -->
				<!-- 										</tr> -->
				<!-- 									</thead> -->
				<!-- 									<tbody> -->
				<!-- 										<tr> -->
				<!-- 											<td class="width_30 text-center">Containers To Be -->
				<!-- 												Discharged</td> -->
				<!-- 											<td class="width_30 text-center" -->
				<!-- 												ng-repeat="container in containerList track by $index"> -->
				<!-- 												{{container}}</td> -->
				<!-- 										</tr> -->
				<!-- 									</tbody> -->
				<!-- 								</table> -->
				<!-- 							</div> -->
				<!-- 						</div> -->
				<!-- 					</div> -->
				<!-- 				</div> -->
			</div>
			<div class="row form-actions">
				<div class="col-md-12 text-center">
					<button class="btn btn-danger" type="button" class="btn btn-success"
						ng-click="cancel()">
						<i class="fa fa-arrow-left"></i> Back
					</button>
				</div>
			</div>
		</div>
	</div>
</div>
