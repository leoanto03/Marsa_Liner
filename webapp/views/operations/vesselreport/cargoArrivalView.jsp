
<style>
.custom-color-1 .table-striped>tbody>tr>td {
	border: 1px solid rgba(8, 8, 8, 0.15);
	border-bottom: none;
	color: #1a1a1a;
}

.table>tbody>tr>td, .table>tfoot>tr>td {
	padding: 4px 10px;
	font-size: 12px;
}

.table>thead>tr>th {
	padding: 0px 10px 0px 10px;
	font-size: 12px;
}

.icon-autoscroll-disabled {
	/*   display: inline-block; */
	background-color: rgba(255, 0, 0, 0.57) !important;
}

.strike {
	text-decoration: line-through;
}

.bold {
	font-weight: bold;
}

.red {
	color: red;
}

.has-error {
	color: red;
	background-color: yellow;
}

.orange {
	color: orange;
}

.sticky-col {
	position: sticky;
	position: -webkit-sticky;
	background-color: white;
}

.first-col {
	width: 100px;
	min-width: 100px;
	max-width: 100px;
	left: 0px;
}

.sec-col {
	width: 100px;
	min-width: 100px;
	max-width: 100px;
	left: 85px;
}

.third-col {
	width: 100px;
	min-width: 100px;
	max-width: 100px;
	left: 170px;
}

.fourth-col {
	width: 100px;
	min-width: 100px;
	max-width: 100px;
	left: 255px;
}

.fifth-col {
	width: 100px;
	min-width: 100px;
	max-width: 100px;
	left: 340px;
}

.sixth-col {
	width: 100px;
	min-width: 100px;
	max-width: 100px;
	left: 425px;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>

		<!--  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb padding-left-0">
    <li>
     <a> Operations </a>
    </li>
    <li>
     <a>Vessel Report</a>
    </li>
    <li>
     <a>Cargo Arrival Notice</a>
    </li>
   </ol> -->
	</div>
	<div class="panel panel-default">
		<form class="form-horizontal" novalidate>
			<div class="row book-widget-row">
				<div class="col-sm-12 col-md-6 col-lg-6">
					<fieldset>

						<div class="form-group">
							<label class="col-md-6 control-label"> VOYAGE </label>
							<div class="col-md-6">
								<input type="text" class="form-control input-sm"
									ng-model="cargoArrivalReportBean.voyageWithDir"
									name="voyageWithDir" friendly-name="voyageWithDir">
							</div>
						</div>



						<div class="form-group">
							<label class="col-md-6 control-label"> VESSEL </label>
							<div class="col-md-6">
								<input type="text" class="form-control input-sm" readonly
									ng-model="cargoArrivalReportBean.vesselCode" name="vesselCode"
									friendly-name="vesselCode">
							</div>
						</div>


						<div class="form-group">
							<label class="col-md-6 control-label"> PORT (POD) </label>
							<div class="col-md-6">
								<input type="text" class="form-control input-sm"
									ng-model="cargoArrivalReportBean.port" name="port"
									friendly-name="port">
							</div>
						</div>

						<div class="form-group">
							<label class="col-md-6 control-label"> ETA </label>


							<div class="input-group input-append date" id="etaDate">

								<input type="text" class="form-control input-sm" name="eta"
									id="eta" ng-model="cargoArrivalReportBean.eta"
									placeholder='dd/mm/yyyy' /> <span
									class="input-group-addon add-on"> <span
									class="glyphicon glyphicon-calendar"></span>
								</span>
							</div>
						</div>

						<div class="form-group">
							<label class="col-md-6 control-label"> POL </label>
							<div class="col-md-6">

								<input type="text" class="form-control input-sm"
									ng-model="cargoArrivalReportBean.etaPort" name="etaPort"
									friendly-name="eta Port">


							</div>
						</div>

						<div class="form-group">
							<label class="col-md-6 control-label"> ROTATION NO </label>
							<div class="col-md-6">
								<input type="text" class="form-control input-sm"
									ng-model="cargoArrivalReportBean.rotationNo" name="rotationNo"
									friendly-name="rotationNo">
							</div>
						</div>


						<div class="form-group">
							<label class="col-md-6 control-label"> NEXT VOYAGE </label>
							<div class="col-md-6">
								<input type="text" class="form-control input-sm"
									ng-model="cargoArrivalReportBean.nextVoyage" name="nextVoyage"
									friendly-name="nextVoyage">
							</div>
						</div>

					</fieldset>
				</div>
			</div>

		</form>
	</div>
</div>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>

		<!-- <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb padding-left-0">
    <li>
     <a>Cargo Arrival Notice</a>
    </li>
   </ol> -->
	</div>
	<div class="row">
		<div class="panel-body jarvis-content col-sm-12 col-md-12 col-lg-12"
			data-st-table="displayedCollection"
			data-st-safe-src="cargoAriivalReportBeanDtl" id="cargoArrivalNotice">
			<div class="col-sm-9 col-md-9 col-lg-9"></div>
			<div class="col-sm-3 col-md-3 col-lg-3 pull-right">
				<input type="text" st-search=""
					class="form-control input-sm p-tb-5 bg-white rounded padder"
					placeholder="Search">
			</div>
			<div class="col-sm-12 col-md-12 col-lg-12">


				<div class="widget-body no-padding ">
					<div class="table-responsive ">

						<table id="dt_basic" border=1 cellspacing=0 cellpadding=0
							bordercolor="#808080"
							class="table table-striped table-bordered table-hover dataTable no-footer">
							<thead class="dataTables-Main-Head">
								<tr>
									<th class="width_10 sticky-col first-col" rowspan="2">Booking
										Dtl Id</th>
									<th class="width_35 sticky-col sec-col" rowspan="2">MLO</th>
									<th class="width_4 sticky-col third-col" rowspan="2">POL</th>
									<th class="width_4 sticky-col fourth-col" rowspan="2">FPOD</th>
									<th class="width_4 sticky-col fifth-col" rowspan="2">SLOT</th>
									<th class="width_4 sticky-col sixth-col" rowspan="2">SUB
										SLOT</th>
									<th class="width_7 text-center" colspan="17">NO OF
										CONTAINERS</th>
									<th class="width_7 text-center" colspan="3">TOTAL</th>
									<th class="width_3" rowspan="2">MAIL</th>
									<th class="width_3" rowspan="2">CONTAINER DETAILS</th>
									<th class="width_9" rowspan="2">REMARKS</th>
									<th class="width_3" rowspan="2">STACK</th>
									<th class="width_3" rowspan="2">SPECIAL</th>
									<th class="width_15" rowspan="2">EMAIL_ID'S</th>
								</tr>
								<tr>
									<th class="width_1">M20</th>
									<th class="width_1">M40</th>
									<th class="width_1">M45</th>
									<th class="width_1">D20</th>
									<th class="width_1">D40</th>
									<th class="width_1">D45</th>
									<th class="width_1">R20</th>
									<th class="width_1">R40</th>
									<th class="width_1">OOG20</th>
									<th class="width_1">OOG40</th>
									<th class="width_1">RI20</th>
									<th class="width_1">RI40</th>
									<th class="width_1">IM51-20</th>
									<th class="width_1">IM51-40</th>
									<th class="width_1">FLEXI-20</th>
									<th class="width_1">FLEXI-40</th>
									<th class="width_1">Slot Loss</th>
									<th class="width_1">20'S</th>
									<th class="width_1">40"S</th>
									<th class="width_1">Total Teus</th>
								</tr>
							</thead>

							<tbody>

								<tr
									data-ng-repeat="(trIndex, objcargoAriivalReportBeanDtl) in displayedCollection"
									ng-class="objcargoAriivalReportBeanDtl.mloemail!=null  ? 'icon-autoscroll' : 'icon-autoscroll-disabled'">

									<td class="sticky-col first-col"><b
										data-ng-if="objcargoAriivalReportBeanDtl.original==false && objcargoAriivalReportBeanDtl.copy==true ">Copy
											- </b>{{objcargoAriivalReportBeanDtl.book_dtl_id}}<span
										data-ng-if="objcargoAriivalReportBeanDtl.original==true || objcargoAriivalReportBeanDtl.original!=false"
										class="ng-scope"><i
											data-ng-class="!objCorrection.isSubList ? 'glyphicon glyphicon-plus' : 'glyphicon glyphicon-minus' "
											data-ng-click="loadSubList($index,objcargoAriivalReportBeanDtl)"
											class="glyphicon glyphicon-plus"></i></span></td>
									<td class="width_35 sticky-col sec-col">{{objcargoAriivalReportBeanDtl.mlo}}</td>
									<td class="sticky-col third-col">{{objcargoAriivalReportBeanDtl.pol}}</td>
									<td class="sticky-col fourth-col">{{objcargoAriivalReportBeanDtl.fpod}}</td>
									<td class="sticky-col fifth-col">{{objcargoAriivalReportBeanDtl.slot}}</td>
									<td class="sticky-col sixth-col">{{objcargoAriivalReportBeanDtl.subSlot}}</td>
									<td><input type="text"
										value={{objcargoAriivalReportBeanDtl.m20}}
										ng-model="objcargoAriivalReportBeanDtl.m20" id="m20"
										ng-model="objcargoAriivalReportBeanDtl.m20"
										style="width: 34px; text-align: center;" /></td>
									<td><input type="text"
										value={{objcargoAriivalReportBeanDtl.m40}}
										ng-model="objcargoAriivalReportBeanDtl.m40" id="m40"
										style="width: 34px; text-align: center;" /></td>
									<td><input type="text"
										value={{objcargoAriivalReportBeanDtl.m45}}
										ng-model="objcargoAriivalReportBeanDtl.m45" id="m45"
										style="width: 34px; text-align: center;" /></td>
									<td><input type="text"
										value={{objcargoAriivalReportBeanDtl.d20}}
										ng-model="objcargoAriivalReportBeanDtl.d20" id="d20"
										style="width: 34px; text-align: center;" /></td>
									<td><input type="text"
										value={{objcargoAriivalReportBeanDtl.d40}}
										ng-model="objcargoAriivalReportBeanDtl.d40" id="d40"
										style="width: 34px; text-align: center;" /></td>
									<td><input type="text"
										value={{objcargoAriivalReportBeanDtl.d45}}
										ng-model="objcargoAriivalReportBeanDtl.d45" id="d45"
										style="width: 34px; text-align: center;" /></td>
									<td><input type="text"
										value={{objcargoAriivalReportBeanDtl.r20}}
										ng-model="objcargoAriivalReportBeanDtl.r20" id="r20"
										style="width: 34px; text-align: center;" /></td>
									<td><input type="text"
										value={{objcargoAriivalReportBeanDtl.r40}}
										ng-model="objcargoAriivalReportBeanDtl.r40" id="r40"
										style="width: 34px; text-align: center;" /></td>
									<td><input type="text"
										value={{objcargoAriivalReportBeanDtl.oog20}}
										ng-model="objcargoAriivalReportBeanDtl.oog20" id="oog20"
										style="width: 34px; text-align: center;" /></td>
									<td><input type="text"
										value={{objcargoAriivalReportBeanDtl.oog40}}
										ng-model="objcargoAriivalReportBeanDtl.oog40" id="oog40"
										style="width: 34px; text-align: center;" /></td>
									<td><input type="text"
										value={{objcargoAriivalReportBeanDtl.ri20}}
										ng-model="objcargoAriivalReportBeanDtl.ri20" id="ri20"
										style="width: 34px; text-align: center;" /></td>
									<td><input type="text"
										value={{objcargoAriivalReportBeanDtl.ri40}}
										ng-model="objcargoAriivalReportBeanDtl.ri40" id="ri40"
										style="width: 34px; text-align: center;" /></td>
									<td><input type="text"
										value={{objcargoAriivalReportBeanDtl.imco20}}
										ng-model="objcargoAriivalReportBeanDtl.imco20" id="imco20"
										style="width: 34px; text-align: center;" /></td>
									<td><input type="text"
										value={{objcargoAriivalReportBeanDtl.imco40}}
										ng-model="objcargoAriivalReportBeanDtl.imco40" id="imco40"
										style="width: 34px; text-align: center;" /></td>
									<td><input type="text"
										value={{objcargoAriivalReportBeanDtl.flexi20}}
										ng-model="objcargoAriivalReportBeanDtl.flexi20" id="flexi20"
										style="width: 34px; text-align: center;" /></td>
									<td><input type="text"
										value={{objcargoAriivalReportBeanDtl.flexi40}}
										ng-model="objcargoAriivalReportBeanDtl.flexi40" id="flexi40"
										style="width: 34px; text-align: center;" /></td>
									<td><input type="text"
										value={{objcargoAriivalReportBeanDtl.slotloss}}
										ng-model="objcargoAriivalReportBeanDtl.slotloss" id="slotloss"
										style="width: 34px; text-align: center;" /></td>

									<td><input type="text"
										value={{objcargoAriivalReportBeanDtl.sum20}}
										ng-model="objcargoAriivalReportBeanDtl.sum20" id="sum20"
										style="width: 34px; text-align: center;" /></td>

									<td><input type="text"
										value={{objcargoAriivalReportBeanDtl.sum40}}
										ng-model="objcargoAriivalReportBeanDtl.sum40" id="sum40"
										style="width: 34px; text-align: center;" /></td>
									<td><input type="text"
										value={{objcargoAriivalReportBeanDtl.teus}}
										ng-model="objcargoAriivalReportBeanDtl.teus" id="teus"
										style="width: 34px; text-align: center;" /></td>

									<td><label class="i-checks m-b-none"><input
											type="checkbox"
											data-ng-model="objcargoAriivalReportBeanDtl.check"
											ng-click="checkAlert(objcargoAriivalReportBeanDtl)">
											<i></i></label></td>
									<td><label class="i-checks m-b-none"><input
											type="checkbox"
											data-ng-model="objcargoAriivalReportBeanDtl.check1">
											<i></i></label></td>

									<td><textarea rows="2" cols="50"
											ng-model="objcargoAriivalReportBeanDtl.remarks">  {{objcargoAriivalReportBeanDtl.remarks}} </textarea>
									</td>
									<td>{{objcargoAriivalReportBeanDtl.stack}}</td>
									<td>{{objcargoAriivalReportBeanDtl.special}}</td>
									<td><textarea rows="4" cols="50"
											ng-model="objcargoAriivalReportBeanDtl.mloemail"> {{objcargoAriivalReportBeanDtl.mloemail}} </textarea>
									</td>

									<!-- <td>{{objcargoAriivalReportBeanDtl.remarks}}</td>
															<td>{{objcargoAriivalReportBeanDtl.mloemail}}</td> -->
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

		<div class="col-sm-12 col-md-12 col-lg-12">

			<div style="margin-bottom: 10px;">
				<label style="margin-right: 20px;"><b>SEND MODE</b></label> <label
					class="i-checks m-b-none" style="margin-right: 20px;"><input
					type="radio" name="sendMode" value="BOOKING" ng-model="sendMode"
					ng-change="onSendModeChange()"> <i></i> Separate mail per
					booking</label> <label class="i-checks m-b-none"><input type="radio"
					name="sendMode" value="POL" ng-model="sendMode"
					ng-change="onSendModeChange()"> <i></i> One mail per POL</label>
			</div>

			<div class="table-responsive" data-ng-if="sendMode=='POL'"
				style="margin-bottom: 10px;">
				<table id="polGroupSummary" border=1 cellspacing=0 cellpadding=0
					bordercolor="#808080"
					class="table table-striped table-bordered table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="width_10">POL</th>
							<th class="width_10">BOOKINGS</th>
							<th class="width_10">TOTAL TEUS</th>
							<th class="width_25">MLO</th>
							<th class="width_45">EMAIL_ID'S</th>
						</tr>
					</thead>
					<tbody>
						<tr data-ng-repeat="group in polGroups"
							ng-class="group.emailIds.trim()=='' ? 'icon-autoscroll-disabled' : 'icon-autoscroll'">
							<td>{{group.pol}}</td>
							<td>{{group.bookingCount}}</td>
							<td>{{group.teus}}</td>
							<td>{{group.mloNames}}</td>
							<td><textarea rows="2" cols="80" ng-model="group.emailIds"
									ng-change="markPolGroupEdited(group)"></textarea></td>
						</tr>
						<tr data-ng-if="polGroups.length==0">
							<td colspan="5">Tick the MAIL column against the bookings to
								be sent.</td>
						</tr>
					</tbody>
				</table>
			</div>

			<button class="btn btn-success" type="button"
				ng-click="bulkMail(cargoArrivalReportBean,cargoAriivalReportBeanDtl)">
				<i class="icon-envelope green "></i>Bulk Mail
			</button>
			
			<button class="btn btn-success" type="button"
				ng-click="UnsubscribebulkMail(cargoArrivalReportBean,cargoAriivalReportBeanDtl)">
				<i class="icon-envelope green "></i>Unsubscribe Bulk Mail
			</button>

			<button class="btn btn-success" type="button"
				ng-click="print(cargoArrivalReportBean,cargoAriivalReportBeanDtl)">
				<i class="fa fa-print" aria-hidden="true"></i> Print
			</button>
			<button class="btn btn-danger" ng-click="cancel()" type="button">
				Cancel</button>
		</div>
	</div>
</div>
<%--     <footer class="panel-footer">
     <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
    </footer> --%>
