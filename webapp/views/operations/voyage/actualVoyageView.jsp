<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<link href="/css/schedule-voyage-handson.css" rel="stylesheet"
	type="text/css">
<input type="hidden" value="${form_code}" id="form_code_id">
<form class="form-horizontal" name="actualVoyageForm">
	<div class="wrapper-md">
		<div class="panel panel-default">
			<div class="form-header font-bold">Actual Voyage</div>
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
											<th>Distance</th>
											<th>Speed</th>
											<th>Steaming Hrs</th>
											<th>Steaming Min</th>
											<th>Steaming Cont Hrs</th>
											<th>Rotation No</th>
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
											<td>{{actualVoyage.distance}}</td>
											<td>{{actualVoyage.speed}}</td>
											<td>{{actualVoyage.steamingHour}}</td>
											<td>{{actualVoyage.steamingMin}}</td>
											<td>{{actualVoyage.steamingContHour}}</td>
											<td>{{actualVoyage.rotationNo}}</td>
										</tr>
									</tbody>
								</table>
							</div>

						</div>
					</div>
				</div>
				
				<!-- <div class="table-responsive clear ">
							<table class="table table-striped b-t b-light">
				<thead>
									<tr>
				

							        <th colspan=1 class="width_13 text-center">FO Qty</th>
									<th colspan=1 class="width_13 text-center">FO Rate</th>
									<th colspan=1 class="width_13 text-center">GO Qty</th>
                                      <th colspan=1 class="width_13 text-center">GO Rate</th>
                                      <th colspan=1 class="width_13 text-center">LSMGO QTY</th>
                                      <th colspan=1 class="width_13 text-center">LSMGO Rate</th>
                                      <th colspan=1 class="width_13 text-center">VLSFO Qty</th>
                                      <th colspan=1 class="width_13 text-center">VLSFO Rate</th>
									
									</tr>
									</thead>
									
									<tbody ng-repeat="(trIndex, row) in completionDateObj.quantitydetail ">
									
										
								<tr>
								
								<td>
									<div class="row">
										<div class="col-xs-12 ">
											<input type="text" class="form-control input-sm"
												name="bunkerOffHireFromFo"
												ng-model="row.bunkerOffHireFromFo"
												id="bunkerOffHireFromFo">
										</div>
									</div>
									</td>
                                    <td>
									<div class="row">
										
											<div class="col-xs-12 ">
											<input type="text" class="form-control input-sm"
												name="bunkerOffHireFromFoRate"
												ng-model="row.bunkerOffHireFromFoRate"
												id="bunkerOffHireFromFoRate">
										</div>
									</div>
									</td>
									
									
                                   <td>
									<div class="row">
										
										<div class="col-xs-12 ">
											<input type="text" class="form-control input-sm"
												name="bunkerOffHireFromDo"
												ng-model="row.bunkerOffHireFromDo"
												id="bunkerOffHireFromDo">
										</div>
									</div>
									</td>

                                    <td>
									<div class="row">
										
											<div class="col-xs-12 ">
											<input type="text" class="form-control input-sm"
												name="bunkerOffHireFromDoRate"
												ng-model="row.bunkerOffHireFromDoRate"
												id="bunkerOffHireFromDoRate">
										</div>
									</div>
									</td>
						
						           <td>
									<div class="row">
										
										<div class="col-xs-12 ">
											<input type="text" class="form-control input-sm"
												name="bunkerOffHireFromLsmgo"
												ng-model="row.bunkerOffHireFromLsmgo"
												id="bunkerOffHireFromLsmgo">
										</div>
									</div>
									</td>

                                   <td>
									<div class="row">
										
										<div class="col-xs-12 ">
											<input type="text" class="form-control input-sm"
												name="bunkerOffHireFromLsmgoRate"
												ng-model="row.bunkerOffHireFromLsmgoRate"
												id="bunkerOffHireFromlsmgoRate">
										</div>
									</div>
									</td>
									
									<td>

									<div class="row">
										
									<div class="col-xs-12 ">
											<input type="text" class="form-control input-sm"
												name="bunkerOffHireFromVlsfo"
												ng-model="row.bunkerOffHireFromVlsfo"
												id="bunkerOffHireFromVlsf">
										</div>
									</div>
									</td>

                                   <td>
									<div class="row">
										
										<div class="col-xs-12 ">
											<input type="text" class="form-control input-sm"
												name="bunkerOffHireFromVlsfoRate"
												ng-model="row.bunkerOffHireFromVlsfoRate"
												id="bunkerOffHireFromVlsfoRate">
										</div>
									</div>
									</td>
									</tr>		
									</tbody>
</table>
</div> -->
								
				<div class="form-actions">
				
					
 <div class="row m-t-sm">
    
    <div class="col-sm-24 col-md-10 col-lg-8">
						<fieldset>

							<div class="form-group">
								
								<div class="col-md-8">
									<div class="col-md-3 nopadding">
										<label class="col-md-6 nopadding equi-align">FO Qty</label>
										<div class="col-md-6 nopadding"></div>
									</div>

									<div class="col-md-3 nopadding">
										<label class="col-md-6 nopadding equi-align">FO Rate</label>
										<div class="col-md-6 nopadding"></div>
									</div>

									<div class="col-md-3 nopadding">
										<label class="col-md-6 nopadding equi-align">GO Qty</label>
										<div class="col-md-6 nopadding"></div>
									</div>

									<div class="col-md-3 nopadding">
										<label class="col-md-6 nopadding equi-align">GO Rate</label>
										<div class="col-md-6 nopadding"></div>
									</div>
								
								</div>
							</div>

							<div class="form-group">
								<div class="col-md-8">
									<div class="col-md-3 nopadding " data-ng-if="completionDateObj.completionStatus === 'Close'">		
										<div class="col-md-6 nopadding " >
										<label class="col-md-5 control-label">{{completionDateObj.bunkerOffHireFromFo}}</label>
										</div>
									</div>
									<div class="col-md-3 nopadding" data-ng-if="completionDateObj.completionStatus === 'Open'" >
										<div class="col-md-6 nopadding ">
											<input type="text" class="form-control input-sm"
												name="bunkerOffHireFromFo"
												ng-model="completionDateObj.bunkerOffHireFromFo"
												id="bunkerOffHireFromFo" ng-pattern-restrict="^[0-9\.]+$">
										</div>
									</div>
									
									
									<div class="col-md-3 nopadding " data-ng-if="completionDateObj.completionStatus === 'Close'">		
										<div class="col-md-6 nopadding " >
										<label class="col-md-5 control-label">{{completionDateObj.bunkerOffHireFromFoRate}}</label>
										</div>
									</div>
									

									<div class="col-md-3 nopadding" data-ng-if="completionDateObj.completionStatus === 'Open'">
										
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerOffHireFromFoRate"
												ng-model="completionDateObj.bunkerOffHireFromFoRate"
												id="bunkerOffHireFromFoRate" ng-pattern-restrict="^[0-9\.]+$">
										</div>
									</div>
									
									<div class="col-md-3 nopadding " data-ng-if="completionDateObj.completionStatus === 'Close'">		
										<div class="col-md-6 nopadding " >
										<label class="col-md-5 control-label">{{completionDateObj.bunkerOffHireFromDo}}</label>
										</div>
									</div>

									<div class="col-md-3 nopadding" data-ng-if="completionDateObj.completionStatus === 'Open'">
										
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerOffHireFromDo"
												ng-model="completionDateObj.bunkerOffHireFromDo"
												id="bunkerOffHireFromDo" ng-pattern-restrict="^[0-9\.]+$">
										</div>
									</div>

                               <div class="col-md-3 nopadding " data-ng-if="completionDateObj.completionStatus === 'Close'">		
										<div class="col-md-6 nopadding " >
										<label class="col-md-5 control-label">{{completionDateObj.bunkerOffHireFromDoRate}}</label>
										</div>
									</div>

									<div class="col-md-3 nopadding" data-ng-if="completionDateObj.completionStatus === 'Open'">
										
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerOffHireFromDoRate"
												ng-model="completionDateObj.bunkerOffHireFromDoRate"
												id="bunkerOffHireFromDoRate" ng-pattern-restrict="^[0-9\.]+$">
										</div>
									</div>
								</div>
							</div>
							<div class="form-group" style="display: flex;flex-direction: row-reverse;flex-wrap: wrap;margin-top: -3%;">
							<div class="col-md-8 nopadding">
										<label class="col-md-6 nopadding equi-align">Last Updated By : </label>
										<div class="col-md-9 nopadding" style="margin-left: 55%;margin-top: -12%;">{{voyageHeader.lastModifiedDt}}</div>
										<div class="col-md-9 nopadding" style="margin-left: 125%;margin-top: -12%;">{{voyageHeader.lastModifiedBy}}</div>
										
									</div>
							</div>
							</div>

							
							
						</fieldset>
					</div>
					
					<div class="row">
					<div class="col-sm-24 col-md-10 col-lg-8">
						<fieldset>

							<div class="form-group">
								
								<div class="col-md-8">
								
								<div class="col-md-3 nopadding">
										<label class="col-md-6 nopadding equi-align">LSMGO QTY</label>
										<div class="col-md-6 nopadding"></div>
									</div>
									
									<div class="col-md-3 nopadding">
										<label class="col-md-6 nopadding equi-align">LSMGO Rate</label>
										<div class="col-md-6 nopadding"></div>
									</div>
									
									<div class="col-md-3 nopadding">
										<label class="col-md-6 nopadding equi-align">VLSFO Qty</label>
										<div class="col-md-6 nopadding"></div>
									</div>
									
									<div class="col-md-3 nopadding">
										<label class="col-md-6 nopadding equi-align">VLSFO Rate</label>
										<div class="col-md-6 nopadding"></div>
									</div>
								</div>
							</div>
							
							<div class="form-group" style="display: flex;flex-direction: row-reverse;flex-wrap: wrap;margin-top: -3%;padding-left: 4%;">
							<div class="col-md-8 nopadding">
										<label class="col-md-6 nopadding equi-align">Closed By : </label>
										<div class="col-md-9 nopadding" style="margin-left: 55%;margin-top: -14%;">{{voyageHeader.closedBy}}</div>
									</div>
							</div>
							
							<div class="form-group">
							
								
								<div class="col-md-8">
								
								 <div class="col-md-3 nopadding " data-ng-if="completionDateObj.completionStatus === 'Close'">		
										<div class="col-md-6 nopadding " >
										<label class="col-md-5 control-label">{{completionDateObj.bunkerOffHireFromLsmgo}}</label>
										</div>
									</div>
									<div class="col-md-3 nopadding" data-ng-if="completionDateObj.completionStatus === 'Open'">
										
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerOffHireFromLsmgo"
												ng-model="completionDateObj.bunkerOffHireFromLsmgo"
												id="bunkerOffHireFromLsmgo" ng-pattern-restrict="^[0-9\.]+$">
										</div>
									</div>

                          <div class="col-md-3 nopadding " data-ng-if="completionDateObj.completionStatus === 'Close'">		
										<div class="col-md-6 nopadding " >
										<label class="col-md-5 control-label">{{completionDateObj.bunkerOffHireFromLsmgoRate}}</label>
										</div>
									</div>

									<div class="col-md-3 nopadding" data-ng-if="completionDateObj.completionStatus === 'Open'">
										
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerOffHireFromLsmgoRate"
												ng-model="completionDateObj.bunkerOffHireFromLsmgoRate"
												id="bunkerOffHireFromlsmgoRate" ng-pattern-restrict="^[0-9\.]+$">
										</div>
									</div>
									
									  <div class="col-md-3 nopadding " data-ng-if="completionDateObj.completionStatus === 'Close'">		
										<div class="col-md-6 nopadding " >
										<label class="col-md-5 control-label">{{completionDateObj.bunkerOffHireFromVlsfo}}</label>
										</div>
									</div>

									<div class="col-md-3 nopadding" data-ng-if="completionDateObj.completionStatus === 'Open'">
										
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerOffHireFromVlsfo"
												ng-model="completionDateObj.bunkerOffHireFromVlsfo"
												id="bunkerOffHireFromVlsfo" ng-pattern-restrict="^[0-9\.]+$">
										</div>
									</div>

                               <div class="col-md-3 nopadding " data-ng-if="completionDateObj.completionStatus === 'Close'">		
										<div class="col-md-6 nopadding " >
										<label class="col-md-5 control-label">{{completionDateObj.bunkerOffHireFromVlsfoRate}}</label>
										</div>
									</div>

									<div class="col-md-3 nopadding" data-ng-if="completionDateObj.completionStatus === 'Open'">
										
										<div class="col-md-6 nopadding">
											<input type="text" class="form-control input-sm"
												name="bunkerOffHireFromVlsfoRate"
												ng-model="completionDateObj.bunkerOffHireFromVlsfoRate"
												id="bunkerOffHireFromVlsfoRate" ng-pattern-restrict="^[0-9\.]+$">
										</div>
									</div>
								</div>
							</div>
							</div>

							

						
						</fieldset>
					</div>
					</div>
					<div class="row m-t-sm">
						<div class="col-sm-12 col-md-4 col-lg-4">
							<div class="form-group hidden-group">
								<label class="col-md-5 control-label">Voyage Completion
									Date</label>
								<div class="col-md-5"
									data-ng-if="completionDateObj.completionStatus === 'Close'">
									<label class="control-label">{{completionDateObj.completionDate}}</label>
								</div>
								<div class="col-md-5"
									data-ng-if="completionDateObj.completionStatus === 'Open'">
									<bootstrapdatetimepicker
										property="completionDateObj.completionDate"
										id="completion_date"></bootstrapdatetimepicker>
								</div>
							</div>
						</div>
						<div class="col-sm-12 col-md-4 col-lg-4 ">
							<button class="btn btn-danger " type="button" id="cancel"
								ng-model="cancel" ng-click="cancel();">
								<i class="fa fa-close"></i> Cancel
							</button>
							<a id="tbPdfExport" stype="display:none"
								href="filePath/ActualVoyage.xls" download="ActualVoyage.xls"></a>
							<button class="btn btn-primary" type="button"
								data-ng-click="excel(voyageHeader,displayedCollection,totalPortTime,totalSteamingTime,totalVoyageTime)">
								<i class="fa fa-file-excel-o"></i> Excel Export
							</button>
							<security:authorize access="hasRole('F0106_${modify}')">
							<button class="btn btn-danger btn-sm" type="button"
								id="close_voyage_btn" ng-model="cancel"
								ng-click="closeVoyage(voyageHeader);">
								<i class="fa "></i> Close Voyage
							</button>
							</security:authorize>
							<security:authorize access="hasRole('F0106_${approve}')">

								<button class="btn btn-success" type="button" ng-if="userid == 'E180' || userid == 'E402' || userid == 'E1134' || userid == 'M001'"
									id="review_voyage_btn" ng-click="reviewVoyage(voyageHeader);">
									<i class="fa "></i> Review Voyage
								</button>
							</security:authorize>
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
<script type="text/ng-template" id="close_voyage_popup">  
  <div class="wrapper-md">
    <div class="panel-body padding-1 padding-top-0">
      <div class="row">
        <legend style="text-align: center; margin-top: 7px">Voyage Closing Time Delayed</legend>
		<div style="width: 100%; overflow-x: scroll;">
          <label class="col-12 control-label text-md" style="padding-left: 0; white-space: nowrap;">Actual Closing Time : {{voyageClosingDateStr}}, Current Time : {{currentDateStr}}</label>
        </div>
          <form name="popupForm" ng-submit="popupForm.$valid && popupConfirm()">
            <div class="col-12 control-label">
              <textarea class="ng-pristine ng-untouched ng-valid" data-ng-model="closeVoyageDelayReason" rows="5" name="reason" placeholder='Reason' style="width: 100%;" required></textarea>
              <div ng-show="popupForm.reason.$error.required && popupForm.$submitted" class="text-danger">Reason is required.</div>
            </div>
            <div class="row">
              <div class="col-md-12">
                <span>
                  <button class="btn btn-success btn-m" type="submit">Confirm</button>
                </span>
                <span>
                  <button class="btn btn-danger" type="button" ng-click="popupCancel()">Close</button>
                </span>
              </div>
            </div>
          </form>
      </div>
    </div>
  </div>
</script>