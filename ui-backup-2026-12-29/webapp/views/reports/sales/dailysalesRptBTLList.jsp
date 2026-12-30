<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="breadcrumb-wrapper ng-scope">
	<!-- <div class="panel-heading panel-heading-form font-bold"> -->
	<div class="panel panel-default panel-default-list"
		st-persist="salesPlanTable" st-table="displayedCollection"
		st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>
		<div class="panel-body padding-10">

			<!-- NEW STABLE TAB DESIGN -->
			<div class="tab-container-custom">
				<button type="button" class="tab-btn"
					ng-class="{'tab-active': activeTab === 'tracker'}"
					ng-if="!userDetails.agent" ng-click="switchTab('tracker')">
					Performance Tracker List</button>
				<button type="button" class="tab-btn"
					ng-class="{'tab-active': activeTab === 'forecast'}"
					ng-click="switchTab('forecast')">Agent Forecast List</button>
			</div>

			<div class="table-responsive"
				style="border: 1px solid #CCC; margin-top: -1px;">

				<!-- TABLE 1: TRACKER -->

				<div ng-if="activeTab === 'tracker' && !userDetails.agent"
					class="forecast-filter-box">

					<div class="row">

						<!-- Service -->
						<div class="col-md-3">
							<label class="filter-label">Service</label> <select
								class="form-control custom-filter"
								ng-model="trackerFilter.service"
								ng-change="onTrackerServiceChange()"
								ng-options="s for s in serviceList">

								<option value="">ALL</option>

							</select>
						</div>

						<!-- Vessel -->
						<div class="col-md-3">
							<label class="filter-label">Vessel</label> <select
								class="form-control custom-filter"
								ng-model="trackerFilter.vessel"
								ng-change="onTrackerVesselChange()"
								ng-options="v for v in trackerVesselList">

								<option value="">ALL</option>

							</select>
						</div>

						<!-- Voyage -->
						<div class="col-md-3">
							<label class="filter-label">Voyage</label> <select
								class="form-control custom-filter"
								ng-model="trackerFilter.voyage"
								ng-options="v for v in trackerVoyageList">

								<option value="">ALL</option>

							</select>
						</div>

						<!-- Buttons -->
						<div class="col-md-3 filter-btn-section">

							<button class="btn btn-success custom-btn"
								ng-click="applyTrackerFilter()">

								<i class="fa fa-filter"></i> Apply

							</button>

							<button class="btn btn-default custom-btn-reset"
								ng-click="resetTrackerFilter()">

								<i class="fa fa-refresh"></i> Reset

							</button>

						</div>

					</div>

				</div>
				<div ng-if="activeTab === 'tracker' && !userDetails.agent"
					class="tracker-quickbar">
					<input type="text" class="form-control tracker-search"
						ng-model="trackerFilter.search"
						ng-model-options="{ debounce: 250 }"
						ng-change="applyTrackerFilter()"
						placeholder="Search vessel or voyage">
					<button type="button" class="chip"
						ng-class="{'chip-active': !trackerFilter.completeness}"
						ng-click="setCompletenessFilter('')">All</button>
					<button type="button" class="chip"
						ng-class="{'chip-active': trackerFilter.completeness === 'bsa'}"
						ng-click="setCompletenessFilter('bsa')">
						Needs BSA <span class="chip-count">{{trackerIncompleteCount('bsa')}}</span>
					</button>
					<button type="button" class="chip"
						ng-class="{'chip-active': trackerFilter.completeness === 'btl'}"
						ng-click="setCompletenessFilter('btl')">
						Needs BTL <span class="chip-count">{{trackerIncompleteCount('btl')}}</span>
					</button>
				</div>

				<table ng-if="activeTab === 'tracker' && !userDetails.agent"
					class="table table-striped table-hover dataTable">
					<!-- st-table="displayedCollection" st-safe-src="rowCollection"> -->
					<thead class="dataTables-Main-Head">
						<tr>
							<th st-sort="voyageId">Vessel / Voyage</th>
							<th st-sort="serviceId">Service</th>
							<th st-sort="polCount" class="text-center">POLs</th>
							<!-- BSA / BTL completeness columns removed per customer: the
							     Needs BSA / Needs BTL buttons above the grid cover it. The
							     counts are still selected by trackerlist() because those
							     buttons need them for their totals and filtering. -->
							<!-- <th st-sort="createdBy">Created By</th> -->
							<th st-sort="createdDate">Created Date</th>
							<th st-sort="modifieddate">Modified Date</th>
							<th class="text-center">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr ng-repeat="row in displayedCollection">
							<td><span class="row-primary">{{row.voyageId}}</span> <i
								class="fa fa-exclamation-circle bsa-pending"
								ng-if="row.bsaPolCount < row.polCount"
								title="BSA pending at: {{row.bsaMissingPols}}"></i> <span
								class="row-secondary">{{row.vesselName}}</span></td>
							<td>{{row.serviceId}}</td>
							<td class="text-center">{{row.polCount}}</td>
							<!-- <td>{{row.createdBy}}</td> -->
							<td>{{row.createdDate | date:'dd-MM-yyyy'}}</td>
							<td>{{row.modifieddate | date:'dd-MM-yyyy'}}</td>
							<td class="td-actions text-center"><i
								class="fa fa-pencil text-primary"
								ng-click="editVoyage(row.vesselId,row.serviceId,row.voyageId)"></i>
								<i class="fa fa-eye text-primary"
								ng-click="viewVoyage(row.vesselId,row.serviceId,row.voyageId)"></i>
							</td>
						</tr>
					</tbody>
					<tfoot>
						<tr>
							<td colspan="6">
								<div class="row" style="margin: 0;">
									<div class="col-sm-12 col-md-1 col-md-offset-4 padding-right-0">
										<select
											class="pagination-bottom-select input-sm form-control inline v-middle"
											ng-model="itemsByPage" convert-to-number>
											<option value="50">50</option>
											<option value="100">100</option>
											<option value="150">150</option>
											<option value="300">300</option>
											<option value="500">500</option>
											<option value="999999">All</option>
										</select>
									</div>
									<div class="col-sm-12 col-md-7">
										<div st-items-by-page="itemsByPage" st-pagination=""
											st-template="pagination.custom"></div>
									</div>
								</div>
							</td>
						</tr>
					</tfoot>
				</table>

				<!-- Forecast Filters -->
				<div ng-if="activeTab === 'forecast' || userDetails.agent"
					class="forecast-filter-box">

					<div class="row">

						<div class="col-md-3">
							<label class="filter-label">Vessel</label> <select
								class="form-control custom-filter" ng-model="filterData.vessel"
								ng-change="onVesselChange()" ng-options="v for v in vesselList">

								<option value="">ALL</option>

							</select>
						</div>

						<div class="col-md-3">
							<label class="filter-label">Voyage</label> <select
								class="form-control custom-filter" ng-model="filterData.voyage"
								ng-change="onVoyageChange()" ng-options="v for v in voyageList">

								<option value="">ALL</option>

							</select>
						</div>

						<div class="col-md-3">
							<label class="filter-label">POL</label> <select
								class="form-control custom-filter" ng-model="filterData.pol"
								ng-options="p for p in polList">

								<option value="">ALL</option>

							</select>
						</div>

						<div class="col-md-3 filter-btn-section">

							<button class="btn btn-success custom-btn"
								ng-click="applyForecastFilter()">

								<i class="fa fa-filter"></i> Apply

							</button>

							<button class="btn btn-default custom-btn-reset"
								ng-click="resetForecastFilter()">

								<i class="fa fa-refresh"></i> Reset

							</button>

						</div>

					</div>

				</div>

				<div ng-if="activeTab === 'forecast' || userDetails.agent"
					class="tracker-quickbar">
					<input type="text" class="form-control tracker-search"
						ng-model="filterData.search"
						ng-model-options="{ debounce: 250 }"
						ng-change="applyForecastFilter()"
						placeholder="Search country, POL, vessel or voyage">
				</div>

				<!-- TABLE 2: FORECAST -->
				<table ng-if="activeTab === 'forecast' || userDetails.agent"
					class="table table-striped table-hover dataTable">
					<!-- st-table="displayedCollection" st-safe-src="rowCollection"> -->
					<thead class="dataTables-Main-Head">
						<tr>
							<th st-sort="countryCode">Country</th>
							<th st-sort="pol">POL</th>
							<th st-sort="vslVoy">Vessel / Voyage</th>
							<th st-sort="custCount" class="text-center">Customers</th>
							<th st-sort="totalTeus" class="text-center">TEUs</th>
							<th st-sort="totalTons" class="text-center">TONs</th>
							<th st-sort="createdBy">Created By</th>
							<th st-sort="modifiedDate">Modified Date</th>
							<th class="text-center">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr ng-repeat="row in displayedCollection">
							<td>{{row.countryName}}</td>
							<td>{{row.pol}}</td>
							<td><span class="row-primary">{{row.vslVoy}}</span> <span
								class="row-secondary">{{row.vesselName}}</span></td>
							<td class="text-center">{{row.custCount}}</td>
							<td class="text-center">{{row.totalTeus | number:0}}</td>
							<td class="text-center">{{row.totalTons | number:2}}</td>
							<td>{{row.createdBy}}</td>
							<td>{{row.modifiedDate | date:'dd-MM-yyyy'}}</td>
							<td class="td-actions text-center"><i
								class="fa fa-pencil text-primary"
								ng-click="editForecast(row.countryCode, row.pol,row.createdBy,row.vslVoy)"></i>
								<i class="fa fa-eye text-primary"
								ng-click="viewForecast(row.countryCode, row.pol,row.createdBy,row.vslVoy)"></i>
							</td>
						</tr>
					</tbody>
					<tfoot>
						<tr>
							<td colspan="9">
								<div class="row" style="margin: 0;">
									<div class="col-sm-12 col-md-1 col-md-offset-4 padding-right-0">
										<select
											class="pagination-bottom-select input-sm form-control inline v-middle"
											ng-model="itemsByPage" convert-to-number>
											<option value="50">50</option>
											<option value="100">100</option>
											<option value="150">150</option>
											<option value="300">300</option>
											<option value="500">500</option>
											<option value="999999">All</option>
										</select>
									</div>
									<div class="col-sm-12 col-md-7">
										<div st-items-by-page="itemsByPage" st-pagination=""
											st-template="pagination.custom"></div>
									</div>
								</div>
							</td>
						</tr>
					</tfoot>
				</table>
			</div>
		</div>

		<!-- end widget content -->
	</div>
</div>
</div>


<script type="text/ng-template" id="fileModal">
 <div class="modal-header"> File Upload</div>
  <div class="row">
   <div class="col-lg-12">
    <div class="col-lg-12">
     <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFile(this)"  accept=".xls,.xlsx,.xlsm" />
    </div>
   </div> 
  </div>
  <div class="modal-footer">
  <a href="assets/docs/PTRBulkUPload.xlsx" class="control-label">Download sample excel file</a>
   <button class="btn btn-info" type="button" ng-click="uploadPTR()" >Upload</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script>

<script type="text/ng-template" id="uploadAlertModal">
<div class="row"> 
 <div class="col-lg-12">
<br><br>
<div><span class="padding-left-30" style="color: green;">File Uploaded Successfully!</span></div><br>
 <div><span class="padding-left-30" style="color: red;">{{errorData}}</span></div>
</div>
</div>
<div class="modal-footer">
 <button class="btn btn-success" ng-click="downloadReport()">
      Download Report
    </button>
    <button class="btn btn-warning" ng-click="closeErrorDialog()">Close</button>
</div>
</script>
<script type="text/ng-template" id="uploadFailAlertModal">
<div class="row"> 
 <div class="col-lg-12">
<br><br>
<div><span class="padding-left-30" style="color: red;"> Failed! {{uploadFailAlertModalMsg}}</span></div><br>
</div>
</div>
<div class="modal-footer">
    <button class="btn btn-warning" ng-click="closeErrorDialog()">Close</button>
</div>
</script>
<style>
.deletebtn {
	display: block !important;
}

/* Container for the tabs */
.tab-container-custom {
	display: flex;
	background: #f1f1f1;
	border: 1px solid #ccc;
	border-bottom: none;
	width: fit-content;
	border-radius: 4px 4px 0 0;
}

/* Base style for buttons */
.tab-btn {
	padding: 10px 25px;
	border: none;
	outline: none;
	cursor: pointer;
	font-weight: bold;
	font-size: 14px;
	transition: 0.3s;
	background-color: #f1f1f1; /* Light grey for inactive */
	color: #666; /* Dark grey text for inactive */
}

/* Hover effect */
.tab-btn:hover {
	background-color: #ddd;
}

.pagination {
	margin: 10px 0 !important;
}

.pagination>li>a, .pagination>li>span {
	color: #5cb85c !important;
}

.pagination>.active>a, .pagination>.active>span {
	background-color: #5cb85c !important;
	border-color: #5cb85c !important;
	color: #fff !important;
}

/* ACTIVE TAB STYLE (Green background like your image) */
.tab-btn.tab-active {
	background-color: #5cb85c; /* Success Green */
	color: white !important; /* White text for contrast */
	border-bottom: 2px solid #4cae4c;
}

/* Fix for the "Hover to see data" bug */
.table-responsive {
	opacity: 1 !important;
	visibility: visible !important;
	display: block !important;
}

/* Ensure table rows don't require hover to show */
.dataTable tbody tr {
	background-color: transparent !important;
}

/* =========================
   Forecast Filter Section
========================= */
.forecast-filter-box {
	background: #fff;
	padding: 12px 14px;
	border: 1px solid #dfe3e8;
	border-radius: 5px;
	margin: 10px 10px 14px 10px;
	display: flex;
	align-items: end;
	gap: 14px;
	flex-wrap: wrap;
}

/* Label */
.filter-label {
	display: block;
	font-size: 12px;
	font-weight: 600;
	color: #4a5568;
	margin-bottom: 5px;
	text-transform: uppercase;
	letter-spacing: 0.4px;
}

/* Dropdown */
.custom-filter {
	height: 36px !important;
	min-width: 220px;
	border: 1px solid #cfd6dd !important;
	border-radius: 4px !important;
	font-size: 13px;
	padding: 5px 10px;
	box-shadow: none !important;
	background: #fff;
}

.custom-filter:focus {
	border-color: #5cb85c !important;
	box-shadow: 0 0 4px rgba(92, 184, 92, 0.25) !important;
}

/* Button Section */
.filter-btn-section {
	display: flex;
	align-items: center;
	gap: 10px;
	margin-top: 21px;
}

/* Buttons */
.custom-btn, .custom-btn-reset {
	height: 36px;
	padding: 0 18px;
	font-size: 13px;
	font-weight: 600;
	border-radius: 4px;
}

/* =========================
   Tracker quick search + completeness chips
========================= */
.tracker-quickbar {
	display: flex;
	align-items: center;
	gap: 8px;
	flex-wrap: wrap;
	margin: 0 10px 10px 10px;
}

.tracker-search {
	height: 34px !important;
	width: 260px;
	font-size: 13px;
	border: 1px solid #cfd6dd !important;
	border-radius: 4px !important;
	box-shadow: none !important;
}

.tracker-search:focus {
	border-color: #5cb85c !important;
	box-shadow: 0 0 4px rgba(92, 184, 92, 0.25) !important;
}

.chip {
	height: 30px;
	padding: 0 12px;
	font-size: 12px;
	font-weight: 600;
	border: 1px solid #cfd6dd;
	border-radius: 15px;
	background: #fff;
	color: #4a5568;
	cursor: pointer;
}

.chip:hover {
	border-color: #5cb85c;
}

.chip.chip-active {
	background: #5cb85c;
	border-color: #5cb85c;
	color: #fff;
}

.chip-count {
	font-weight: 700;
	margin-left: 3px;
}

/* Voyage over vessel name, so three columns collapse into one */
/* Marks a voyage with at least one load port still missing its BSA. Hover names
   the ports. BSA only, not BTL — BTL is currently unset on every voyage, so a
   marker for it would appear on every row and signal nothing. */
.bsa-pending {
	color: #e8a33d;
	margin-left: 5px;
	cursor: help;
	font-size: 12px;
}

.row-primary {
	display: block;
	font-weight: 600;
	color: #263548;
}

.row-secondary {
	display: block;
	font-size: 11px;
	color: #8a94a0;
}

</style>