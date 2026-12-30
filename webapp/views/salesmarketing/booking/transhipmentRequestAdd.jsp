
<!-- <link href="//vjs.zencdn.net/4.12/video-js.css" rel="stylesheet">
<script src="//vjs.zencdn.net/4.12/video.js"></script> -->

<style>

.booking-request-video-player {
	width: 100%;
	height: 480px;
	margin: 0 auto;
}

#container {
	height: 100%;
	width: 100%;
}

.padding-number-align {
	padding: 1px 3px !important;
}

.metaplayer {
	width: 1024px;
	height: 500px;
	/* outline: 1px solid red; */
}

#transcript {
	margin-top: 10px;
	/* outline: 1px solid black; */
	width: 600px;
	height: 100px;
}

#searchbar {
	/* outline: 1px solid black; */
	width: 600px;
}
</style>

<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="transbookingForm" role="form"
				 novalidate>
				<div class="row book-widget-row">
					<div class="col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label">Booking Dt</label>
								<div class="col-md-7">
									<div class='input-group date datetimepick'>
										<input type="text" class="form-control"
											ng-model="transBooking.bookReqDt" placeholder="dd/mm/yyyy"
											id="bookReqDt" value="{{transBooking.bookReqDt}}" /> <span
											class="input-group-addon"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-md-4">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label">Vessel</label>
								<div class="col-md-6 inputGroupContainer">
									<selectivity list="vesselList" property="transBooking.vesselId"
										id="vesselId" object="vessel" disabled="true"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-md-4">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label">Voyage</label>
								<div class="col-md-6">
									<selectivity list="voyageList" property="transBooking.voyageNo"
										id="voyageNo" disabled="true"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
				</div>
				<div class="row book-widget-row">
					<div class="col-md-3 ">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-4  control-label">Service</label>
								<div class="col-md-8">
									<label class="control-label text-left">{{transBooking.sectorName}}</label>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-md-4">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label">Slot</label>
								<div class="col-md-6 ">
								<!-- 	<selectivity list="slotList" property="transBooking.slot"
										id="slot" ></selectivity> -->
										<label class="col-md-4 col-md-offset-1 control-label text-left">MARSALINER</label>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-md-4 ">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label">Transhipment</label>
								<div class="col-md-6 ">
									<select class="form-control"
										ng-model="transBooking.transhipmentSelect"
										id="transhipmentSelect"
										ng-change="onchangeTransSelect(transBooking.transhipmentSelect)">
										<option value="1">1</option>
										<option value="2">2</option>
										<option value="3">3</option>
										<option value="4">4</option>
									</select>
								</div>
							</div>
						</fieldset>
					</div>

				</div>
				<div class="well book-widget-well">
					<div class="row">
						<div class="col-sm-12 col-md-12 col-lg-12">
							<div
								style="overflow: scroll; height: 400px; width: 100%; overflow-x: hidden; overflow-y: hidden;">
								<div id="transbookingHandson" class="handsontable"></div>
							</div>
						</div>
					</div>
					<div class="row">
						<!--   <div class=" col-md-2">
       <button class="btn btn-primary btn-sm" type="button" id="addRow" style="margin-top: 9px;">
        <i class="fa fa-plus"></i> Add row
       </button>
       <button class="btn btn-danger btn-sm" type="button" id="deleteRow" style="margin-top: 9px;">
        <i class="fa fa-trash-o"></i> Delete Row
       </button>
      </div>  -->
						<div class="col-md-10">
							<div class="row">
								<div class="col-md-7"></div>
								<div class="col-md-12" style="margin-left: 80px">
									<div class="table-responsive" style="margin-top: 9px;">
										<table>
											<thead>
												<tr>
													<th class=" subTable-brs"
														style="text-align: center; padding: 5px;">M20</th>
													<th class="width_6 subTable-brs"
														style="text-align: center; padding: 5px;">M40</th>
													<th class=" width_6 subTable-brs"
														style="text-align: center; padding: 5px;">M45</th>
													<th class=" width_6 subTable-brs"
														style="text-align: center; padding: 5px;">D20</th>
													<th class=" width_6 subTable-brs "
														style="text-align: center; padding: 5px;">D40</th>
													<th class=" width_6 subTable-brs"
														style="text-align: center; padding: 5px;">D45</th>
													<th class=" width_6 subTable-brs"
														style="text-align: center; padding: 5px;">R20</th>
													<th class="  width_6  subTable-brs"
														style="text-align: center; padding: 5px;">R40</th>
													<th class="width_5 subTable-brs"
														style="text-align: center; padding: 5px;">OOG20</th>
													<th class="width_5 subTable-brs"
														style="text-align: center; padding: 5px;">OOG40</th>
													<th class="width_5 subTable-brs"
														style="text-align: center; padding: 5px;">RI20</th>
													<th class="width_5 subTable-brs"
														style="text-align: center; padding: 5px;">RI40</th>
													<th class="width_5 subTable-brs"
														style="text-align: center; padding: 5px;">MH40</th>
													<th class="width_5 subTable-brs"
														style="text-align: center; padding: 5px;">DH40</th>
													<th class="width_5 subTable-brs"
														style="text-align: center; padding: 5px;">RH40</th>
													<th class="width_5 subTable-brs"
														style="text-align: center; padding: 5px;">DI20</th>
													<th class="width_5 subTable-brs"
														style="text-align: center; padding: 5px;">DI40</th>
													<th class="width_5 subTable-brs"
														style="text-align: center; padding: 5px;">MI20</th>
													<th class="width_5 subTable-brs"
														style="text-align: center; padding: 5px;">MI40</th>
													<th class="width_6 subTable-brs"
														style="text-align: center; padding: 5px;">FL20</th>
													<th class="width_6 subTable-brs"
														style="text-align: center; padding: 5px;">FL40</th>
													<th class="width_6 subTable-brs"
														style="text-align: center; padding: 5px;">51_20</th>
													<th class="width_6 subTable-brs"
														style="text-align: center; padding: 5px;">51_40</th>
													
												</tr>
											</thead>
											<tbody>
												<tr>

													<td
														class="width_6 subTable-brs  padding-number-align text-right"><span
														ng-if="transBooking.tm20">{{transBooking.tm20}}</span><span
														ng-if="!transBooking.tm20">0</span></td>
													<td
														class="width_6 subTable-brs  padding-number-align text-right"><span
														ng-if="transBooking.tm40">{{transBooking.tm40}}</span><span
														ng-if="!transBooking.tm40">0</span></td>
													<td
														class="width_6 subTable-brs  padding-number-align text-right"><span
														ng-if="transBooking.tm45">{{transBooking.tm45}}</span><span
														ng-if="!transBooking.tm45">0</span></td>
													<td
														class="width_6 subTable-brs  padding-number-align text-right"><span
														ng-if="transBooking.td20">{{transBooking.td20}}</span><span
														ng-if="!transBooking.td20">0</span></td>
													<td
														class="width_6 subTable-brs padding-number-align text-right"><span
														ng-if="transBooking.td40">{{transBooking.td40}}</span><span
														ng-if="!transBooking.td40">0</span></td>
													<td
														class="width_6 subTable-brs padding-number-align text-right"><span
														ng-if="transBooking.td45">{{transBooking.td45}}</span><span
														ng-if="!transBooking.td45">0</span></td>
													<td
														class="width_6 subTable-brs  padding-number-align text-right"><span
														ng-if="transBooking.tr20">{{transBooking.tr20}}</span><span
														ng-if="!transBooking.tr20">0</span></td>
													<td
														class="width_6 subTable-brs  padding-number-align text-right"><span
														ng-if="transBooking.tr40">{{transBooking.tr40}}</span><span
														ng-if="!transBooking.tr40">0</span></td>
													<td
														class="width_5 subTable-brs  padding-number-align text-right"><span
														ng-if="transBooking.toog20">{{transBooking.toog20}}</span><span
														ng-if="!transBooking.toog20">0</span></td>
													<td
														class="width_5 subTable-brs  padding-number-align text-right"><span
														ng-if="transBooking.toog40">{{transBooking.toog40}}</span><span
														ng-if="!transBooking.toog40">0</span></td>
													<td
														class="width_5 subTable-brs  padding-number-align text-right"><span
														ng-if="transBooking.tri20">{{transBooking.tri20}}</span><span
														ng-if="!transBooking.tri20">0</span></td>
													<td
														class="width_5 subTable-brs  padding-number-align text-right"><span
														ng-if="transBooking.tri40">{{transBooking.tri40}}</span><span
														ng-if="!transBooking.tri40">0</span></td>
													<td
														class="width_5 subTable-brs  padding-number-align text-right"><span
														ng-if="transBooking.tmh40">{{transBooking.tmh40}}</span><span
														ng-if="!transBooking.tmh40">0</span></td>
													<td
														class="width_5 subTable-brs  padding-number-align text-right"><span
														ng-if="transBooking.tdh40">{{transBooking.tdh40}}</span><span
														ng-if="!transBooking.tdh40">0</span></td>
													<td
														class="width_5 subTable-brs  padding-number-align text-right"><span
														ng-if="transBooking.trh40">{{transBooking.trh40}}</span><span
														ng-if="!transBooking.trh40">0</span></td>
													<td
														class="width_5 subTable-brs  padding-number-align text-right"><span
														ng-if="transBooking.tdi20">{{transBooking.tdi20}}</span><span
														ng-if="!transBooking.tdi20">0</span></td>
													<td
														class="width_5 subTable-brs  padding-number-align text-right"><span
														ng-if="transBooking.tdi40">{{transBooking.tdi40}}</span><span
														ng-if="!transBooking.tdi40">0</span></td>
													<td
														class="width_5 subTable-brs  padding-number-align text-right"><span
														ng-if="transBooking.tmi20">{{transBooking.tmi20}}</span><span
														ng-if="!transBooking.tmi20">0</span></td>
													<td
														class="width_5 subTable-brs  padding-number-align text-right"><span
														ng-if="transBooking.tmi40">{{transBooking.tmi40}}</span><span
														ng-if="!transBooking.tmi40">0</span></td>
													<td
														class="width_6 subTable-brs  padding-number-align text-right"><span
														ng-if="transBooking.tflexi20">{{transBooking.tflexi20}}</span><span
														ng-if="!transBooking.tflexi20">0</span></td>
													<td
														class="width_6 subTable-brs  padding-number-align text-right"><span
														ng-if="transBooking.tflexi40">{{transBooking.tflexi40}}</span><span
														ng-if="!transBooking.tflexi40">0</span></td>
													<td
														class="width_6 subTable-brs  padding-number-align text-right"><span
														ng-if="transBooking.tim51_20">{{transBooking.tim51_20}}</span><span
														ng-if="!transBooking.tim51_20">0</span></td>
													<td
														class="width_6 subTable-brs  padding-number-align text-right"><span
														ng-if="transBooking.tim51_40">{{transBooking.tim51_40}}</span><span
														ng-if="!transBooking.tim51_40">0</span></td>
													
												</tr>
											</tbody>
										</table>
									</div>
								</div>
							</div>
						</div>
						<!-- 	<div class="col-md-4">* To Remove a row , please select the
							respective row right click and click on "Remove row"</div> -->
						<div class="col-md-8">
							<div class="row">
								<div class="col-md-12">
									<div class="table-responsive"
										style="margin-top: 9px; margin-left: 212px;">
										<table class="table-bordered ">
											<thead>
												<tr>
													<th class="width_5 subTable-brs">TOTAL CONT'S</th>
													<th class="width_5 subTable-brs">TOTAL 20'S</th>
													<th class="width_5 subTable-brs">TOTAL 40'S</th>
													<th class="width_5 subTable-brs">TOTAL OOGSL</th>
													<th class="width_5 subTable-brs">TOTAL TEUS</th>
													<th class="width_5 subTable-brs">TOTAL LADEN</th>
													<th class="width_5 subTable-brs">EMPTY CONT'S</th>
												</tr>
											</thead>
											<tbody>
												<tr>
													<td
														class="width_6 subTable-brs padding-number-align text-right">{{totcont}}</td>
													<td
														class="width_6 subTable-brs padding-number-align text-right">{{twenty}}</td>
													<td
														class="width_6 subTable-brs padding-number-align text-right">{{fourty}}</td>
													<td
														class="width_6 subTable-brs  padding-number-align text-right">{{toogsl}}</td>
													<td
														class="width_6 subTable-brs padding-number-align text-right">{{totals}}</td>
													<td
														class="width_6 subTable-brs padding-number-align text-right">{{laden}}</td>
													<td
														class="width_6 subTable-brs padding-number-align text-right">{{mdcont}}</td>
												</tr>
											</tbody>
										</table>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
<button class="btn btn-success btn-sm" type="submit"
								ng-click="saveBooking()" type="submit" ng-if="!edit">
								<i class="fa fa-save"></i> Save
							</button>
							<button class="btn btn-success btn-sm" type="submit"
								ng-click="saveBooking()" type="submit" ng-if="edit">
								<i class="fa fa-save"></i> Update
							</button>
							<button class="btn btn-danger btn-sm" type="button" id="cancel"
								ng-click="cancel();">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-6 col-md-6 col-lg-6">
							<div class="table-responsive width_80 padding-top-20 m-n-auto"
								st-table="displayedCollection" st-safe-src="allocationList">
								<table class="table table-striped table-hover">
									<tbody>
										<tr>
											<th class="subTable-brs text-center" colspan=10>Vessel
												Allocation({{transBooking.sectorId}}) - {{vesselcapacity}} ,
												Weight - {{initailweight}}</th>
										</tr>
										<tr>
											<th rowspan=2 colspan=1 class="subTable-brs text-center">JV
												Share</th>
											<th rowspan=2 colspan=1 class="subTable-brs text-center">Slot</th>
											<th colspan=2 class="subTable-brs text-center">Allocation</th>
											<th colspan=2 class="subTable-brs text-center">Loadings</th>
											<th colspan=2 class="subTable-brs text-center">Utilization
												%</th>
										</tr>
										<tr>
											<th class="width_2 subTable-brs text-center">Teus</th>
											<th class="width_2 subTable-brs text-center">Tons</th>
											<th class="width_2 subTable-brs text-center">Teus</th>
											<th class="width_2 subTable-brs text-center">Tons</th>
											<th class="width_2 subTable-brs text-center">Teus</th>
											<th class="width_2 subTable-brs text-center">Tons</th>
										</tr>
										<tr>
										<tr
											ng-repeat="objallocation in displayedCollection track by $index">
											<td class="width_2 subTable-brs" colspan=1>{{objallocation.slotallocpercentage}}</td>
											<td class="width_2 subTable-brs" colspan=1>{{objallocation.slotName}}</td>
											<td class="width_2 subTable-brs">{{objallocation.slotallocteus}}</td>
											<td class="width_2 subTable-brs">{{objallocation.slotallocweight}}</td>
											<td class="width_2 subTable-brs">{{objallocation.slotutilteus}}</td>
											<td class="width_2 subTable-brs">{{objallocation.slotutilweight}}</td>
											<td class="width_2 subTable-brs">{{objallocation.slotutilpercentage}}</td>
											<td class="width_2 subTable-brs">{{objallocation.slotweightpercentage}}</td>
										</tr>
										</tr>


										<!-- 	<tr>
											<th class="subTable-brs " colspan=8>Priority Loading</th>
										</tr>
										<tr>
											<th class="width_2 subTable-brs text-center">Customer
											</td>
											<th class="width_2 subTable-brs text-center">POL
											</td>
											<th class="width_2 subTable-brs text-center">Teus</th>
											<th class="width_2 subTable-brs text-center">Weight</th>
											<th class="width_2 subTable-brs text-center">%</th>
											<th class="width_2 subTable-brs text-center">Teus</th>
											<th class="width_2 subTable-brs text-center">Weight</th>
											<th class="width_2 subTable-brs text-center">%</th>

										</tr>
										<tr
											ng-repeat="objpriority in displayedCollection track by $index">
											<td class="width_2 subTable-brs">{{objpriority.customer}}</td>
											<td class="width_2 subTable-brs">{{objpriority.pol}}</td>
											<td class="width_2 subTable-brs">{{objpriority.priorityallocteus}}</td>
											<td class="width_2 subTable-brs">{{objpriority.priorityallocweight}}</td>
											<td class="width_2 subTable-brs">{{objpriority.priorityallocpercentage}}</td>
											<td class="width_2 subTable-brs">{{objpriority.priorityutilteus}}</td>
											<td class="width_2 subTable-brs">{{objpriority.priorityutilweight}}</td>
											<td class="width_2 subTable-brs">{{objpriority.priorityutilpercentage}}</td>
										</tr>
										<tr>
											<th class="subTable-brs text-center" colspan=2>Total
												Teus</th>
											<td class="width_2 subTable-brs text-center" colspan=3>{{totalallocation}}</td>
											<td class="width_2 subTable-brs text-center" colspan=3>{{totalutilized}}</td>
										</tr> -->
									</tbody>
								</table>
							</div>
						</div>
						<!-- //6 -->
						<div class="col-sm-6 col-md-6 col-lg-6">
							<div id="container"></div>


						</div>
					</div>
					<!-- //12 -->
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div id="container"></div>


					</div>
				</div>
				
			</form>
		</div>
	</div>
</div>
