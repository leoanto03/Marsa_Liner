<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
/* Container to make the table scrollable */
.handsontable-container {
	max-height: 500px; /* Adjust this to fit your screen needs */
	overflow-y: auto;
	overflow-x: auto;
	border: 1px solid #ccc;
	margin-bottom: 20px;
	background: #fff;
}

/* The Table Grid */
.handsontable-mimic {
	border-collapse: collapse;
	width: 100%;
	margin: 0;
	table-layout: auto;
}

/* Sticky Headers - Locks them to the top when scrolling down */
.handsontable-mimic thead th {
	position: sticky;
	top: 0;
	background-color: #f0f0f0; /* Classic Excel gray */
	color: #222;
	border: 1px solid #ccc;
	font-weight: bold;
	text-align: center;
	padding: 8px 10px;
	white-space: nowrap;
	z-index: 10;
	box-shadow: 0 1px 0 #ccc; /* Prevents border bleed on scroll */
}

/* Data Cells */
.handsontable-mimic tbody td {
	border: 1px solid #ccc;
	padding: 6px 10px;
	text-align: center;
	vertical-align: middle !important;
	white-space: nowrap;
	color: #333;
	font-size: 13px;
}

/* Grouped Column Styling (The Merged Cells) */
.handsontable-mimic td.grouped-cell {
	background-color: #fdfdfd;
	font-weight: bold;
	color: #111;
}

/* Status Row Colors */
.actual_voyage {
	background-color: #e6f7ff;
} /* Light blue for actual */
.plan_voyage {
	background-color: #f9f9f9;
} /* Light gray for planned */
.wewak-bg {
	background-color: #F39D9D !important;
}

.padding-10.border-bottom .btn-group, .padding-10.border-bottom .multiselect
	{
	width: 250px !important; /* Adjust this to your preferred width */
	text-align: left;
}

/* Make the text smaller and handle overflow */
.padding-10.border-bottom .multiselect-selected-text {
	font-size: 12px;
	display: inline-block;
	max-width: 180px;
	overflow: hidden;
	text-overflow: ellipsis;
	white-space: nowrap;
	vertical-align: middle;
}

/* Reduce the height/padding of the button */
.padding-10.border-bottom .multiselect.btn {
	padding: 4px 10px;
	height: 30px;
	line-height: 20px;
}
</style>
<link href="/css/schedule-voyage-handson.css" rel="stylesheet"
	type="text/css">

<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Operations</a></li>
				<li><a x-ui-sref="app.operations.voyage">Voyage</a></li>
				<li><a x-ui-sref="app.operations.voyage.scheduleVoyage">IMR
						Schedule Voyage</a></li>
				<li><a x-ui-sref="app.operations.voyage.scheduleVoyage-add">Add
				</a></li>
			</ol>
		</div>

		<div class="panel-body">
			<form class="form-horizontal" name="bookingRequestForm" role="form"
				novalidate>

				<div class="row margin-bottom-20">
					<div class="col-sm-12 col-md-4">
						<div class="form-group">
							<label class="col-md-3 control-label vessel-text">Service</label>
							<div class="col-md-8">
								<selectivity list="serviceList"
									property="vesselHeader.serviceCode" id="service_id"></selectivity>
							</div>
						</div>
					</div>

					<div class="col-sm-12 col-md-4">
						<div class="form-group">
							<label class="col-md-3 control-label vessel-text">Cycle</label>
							<div class="col-md-8">
								<select id="cycleCode" multiple="multiple" name="cycleCode"
									ng-model="vesselHeader.cycleCode"
									ng-options="option.text for option in cycleList"
									data-dropdownmultiselect>
								</select>
							</div>
						</div>
					</div>
				</div>

				<div ng-repeat="cycle in vesselHeader.cycleCode track by cycle.id"
					class="panel panel-default margin-bottom-20">
					<div class="panel-heading font-bold"
						style="background-color: #eef2f5; color: white;">
						{{cycle.text || cycle.cycleCode}}</div>
					<div class="panel-body p-0">
						<div class="margin-bottom-10"
							ng-if="orderedVesselsByCycle [cycle.id].length > 0">
							<strong>Selected Sequence:</strong> <span
								class="label label-info margin-right-5"
								ng-repeat="v in orderedVesselsByCycle[cycle.id]">
								{{$index + 1}}. {{v.text}} </span>
						</div>
						<br>
						<div class="padding-10 border-bottom">
							<label class="font-bold margin-right-10">Select Vessels:</label>
							<select multiple="multiple" class="form-control"
								name="vesselCode_{{cycle.id}}"
								ng-model="selectedVesselsByCycle[cycle.id]"
								ng-options="v as v.text for v in vesselListsByCycle[cycle.id]"
								data-dropdownmultiselect>
							</select>
						</div> <br>

						<div class="handsontable-container">
							<table class="table handsontable-mimic">
								<thead>
									<tr>
										<th>Cycle</th>
										<th>Service</th>
										<th>Vessel</th>
										<th>Voyage</th>
										<th>Port</th>
										<th>Terminal</th>
										<th>Bound</th>
										<th>ETA / Arrival</th>
										<th>ETB / Berthing</th>
										<th>ETD / Sailing</th>
										<th>Rotation</th>
										<th>Remarks</th>
									</tr>
								</thead>
								<tbody>
									<tr
										ng-repeat="row in voyageDataByCycle[cycle.id] track by $index"
										ng-class="{
                                            'actual_voyage': row.isActualVoyage, 
                                            'plan_voyage': row.isPlanVoyage,
                                            'wewak-bg': row.isWewak
                                        }">

										<td ng-if="!row.hidden.cycle" rowspan="{{row.rowspans.cycle}}"
											class="grouped-cell">{{row.cycle}}</td>
										<td ng-if="!row.hidden.service"
											rowspan="{{row.rowspans.service}}" class="grouped-cell">{{row.serviceCode}}</td>
										<td ng-if="!row.hidden.vessel"
											rowspan="{{row.rowspans.vessel}}" class="grouped-cell">{{row.vesselName}}</td>
										<td ng-if="!row.hidden.voyage"
											rowspan="{{row.rowspans.voyage}}" class="grouped-cell">{{
											row.vesselCode + '' + row.voyageId }}</td>

										<td>{{row.portiso}}</td>
										<td>{{row.startPort}}</td>
										<td>{{row.leg}}</td>
										<td>
										    <input type="text" class="form-control input-sm" 
										           ng-model="row.eta" 
										           ng-change="recalculateSchedule(cycle.id, $index, 'eta')"
										           placeholder="dd/mm/yyyy hh:mm">
										</td>
										<td>
										    <input type="text" class="form-control input-sm" 
										           ng-model="row.etb" 
										           ng-change="recalculateSchedule(cycle.id, $index, 'etb')"
										           placeholder="dd/mm/yyyy hh:mm">
										</td>
										<td>
										    <input type="text" class="form-control input-sm" 
										           ng-model="row.ets" 
										           ng-change="recalculateSchedule(cycle.id, $index, 'ets')"
										           placeholder="dd/mm/yyyy hh:mm">
										</td>
										<td>{{row.rotationNo}}</td>
										<td>
										    <input type="text" class="form-control input-sm" 
										           ng-model="row.remark" 
										           placeholder="Enter remarks">
										</td>
									</tr>
									<tr
										ng-if="!voyageDataByCycle[cycle.id] || voyageDataByCycle[cycle.id].length === 0">
										<td colspan="12" class="text-center padding-20 text-muted">
											Select vessels to view schedule data.</td>
									</tr>
								</tbody>
							</table>
						</div>

					</div>
				</div>

				<div class="form-actions">
					<div class="row">
						<div class="col-md-12 text-center">
						<button class="btn btn-success" ng-click="updateScheduleData();" type="button">
						    <i class="fa fa-save"></i> Update Schedule
						</button>
									
							<button class="btn btn-primary" ng-click="exportData();"
								type="button">
								<i class="fa fa-file-excel-o"></i> Export Excel
							</button>
							    <button class="btn btn-info" style=" background-color: #ec694a; border-color: #ec694a;" id="send_mail"  ng-click="sendMail();"  type="button">
        <i class="fa fa-envelope"></i>
        Publish & Send Mail
       </button>
							
										
					 <a id="tbPdfExport" stype="display:none" href="assets/excelDocument/scheduleVoyageIMR.xls" download="scheduleVoyageIMR.xls"></a>
							
						</div>
					</div>
				</div>

			</form>
		</div>
	</div>
</div>

<script type="text/ng-template" id="myModalContent">
<div class="modal-header mail-header h4">Send Mail To The Customer</div>
	<div class="col-md-12 m-t-sm">

<div class="col-xs-6"> 
    <label class="col-md-5 control-label">Service</label>
    <div class="col-md-7 padding-bottom-10">
        
        <select class="form-control input-sm"
                ng-model="mailData.selectedService"
                ng-options="s.id as s.text for s in serviceList1"
                ng-change="onServiceChange()">
            <option value="">Select Service</option>
        </select>

    </div>
</div>

<div class="col-xs-4" ng-if="employeeList.length">
    <label class="col-md-5 control-label">Country</label>
    <div class="col-md-7 padding-bottom-10">
       <select class="form-control input-sm"
        ng-model="mailData.selectedCountry"
         ng-options="c.id as c.text for c in countryList">
    <option value="">Select Country</option>
</select>
    </div>
</div>
	</div>
<div class="panel panel-default panel-default-list"
     st-table="displayedCollection"
     st-safe-src="employeeList">

		<div class="panel-body float-left padding-0">
			<div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox"
                           ng-model="selectAll"
                           ng-change="toggleSelectAll(selectAll)"> <i></i>
							</label></th>
            				<th class="width_30 text-center">Email Id</th>
							<th class="width_30 text-center">Country</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
          <tr ng-repeat="objEmployeeList in filteredEmployees = (displayedCollection | filter:countryFilter) track by $index">
            <td class="width_1">
             <label class="i-checks m-b-none">
              <input type="checkbox" name="post[]" ng-model="objEmployeeList.checked"  ng-change="onRowSelectionChange()" class="bulk-delete">
              <i></i>
             </label>
            </td>
            <td class="width_30 text-center">
            	<input type="text" ng-model="objEmployeeList.emailId" class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
 
            </td>

<td class="width_30 text-center">
    <span class="text-info font-bold">
        {{getCountryName(objEmployeeList.countryCode)}}
    </span>
</td>

           </tr>

<tr ng-if="filteredEmployees.length == 0">
    <td colspan="3" class="text-center text-danger">
        No Result Found
    </td>
</tr>
            </tbody>
				</table>
			</div>
			<footer class="panel-footer panel-footer-list">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
<div class="modal-footer">
	<button class="btn btn-success m-t-sm" ng-click="mailConform(objEmployeeList)">OK</button>
	<button class="btn btn-danger m-t-sm" ng-click="closeThisDialog()">Cancel</button>
</div>
	</div>

 </script>

