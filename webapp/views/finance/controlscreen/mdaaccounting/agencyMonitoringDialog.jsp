
<style>
.ngdialog-overlay {
	
}

.ngdialog.ngdialog-theme-plain .ngdialog-content {
	max-width: 100%;
	width: 85%;
	position: absolute;
	top: 20%;
	left: 7%;
	margin: 0 auto;
}
.filter-container {
  background-color: #dc3545; /* Bootstrap 'danger' red */
  display: inline-block;
  padding: 8px 16px;
  border-radius: 4px;
  color: #fff;
  font-weight: bold;
}

.filter-checkbox {
  margin-right: 20px;
  display: inline-flex;
  align-items: center;
  cursor: pointer;
}

.filter-checkbox input[type="checkbox"] {
  margin-right: 6px;
  transform: scale(1.2);
  accent-color: white;
}

#loading-bar-spinner {
    pointer-events: all;
    border: none;
	width: 100%;
    height: 100%;
	cursor: wait;
    background-color: rgba(0, 0, 0, 0.6);
    left:0px !important;
    top:0% !important;
	display: flex;
	align-items: flex-start;
	justify-content: center;
	padding-top: 50px;
}

</style>
<div class="wrapper-md">
<br><br>
	<div align="center" ng-if="!isAgent1">
		<div class="filter-container">
			<label class="filter-checkbox"> <input type="checkbox"
				ng-checked="pendingStatus"
				ng-click="pendingStatus = !pendingStatus; filterList(pendingStatus, approveStatus)" />
				<span>Pending</span>
			</label> 
			<label class="filter-checkbox"> <input type="checkbox"
				ng-checked="approveStatus"
				ng-click="approveStatus = !approveStatus; filterList(pendingStatus, approveStatus)" />
				<span>Approved</span>
			</label>
			<!-- Estimate Approve Button -->
			<button class="btn btn-success btn-sm" style="margin-left: 15px;"
				ng-click="approveSelectedEstimate()" ng-disabled="isCheckOpt" >Estimate Approve</button>
		</div>
	</div>
	<div class="panel-body float-left padding-0"
		st-table="displayedCollection3" st-safe-src="allList">
		<div class="row padding-top-10">
			<div class="col-sm-12">
				<div class="table-responsive">

					<table id="dt_basic"
						class="table table-striped table-bordered table-hover dataTable no-footer"
						width="100%" role="grid" aria-describedby="dt_basic_info">
						<thead class="dataTables-Main-Head">
							<tr role="row">
								<th class="width_1" ng-if="!isAgent1"><label
									class="i-checks m-b-none"> <input type="checkbox"
										name="post[]" ng-checked="selectAllPending"
										ng-click="selectAllPending = !selectAllPending; toggleAllPending(selectAllPending)">
										<i></i>
								</label></th>
								<th class="sorting width_3 text-center" st-sort="voyage">Voyage</th>
								<th class="sorting width_3 text-center" st-sort="port">Port</th>
								<th class="sorting width_3 text-center" st-sort="portSeq">Port Sequence</th>
								<th class="sorting width_3 text-center" st-sort="totalTues">TotalTues</th>
								<th class="sorting width_3 text-center" st-sort="eststatus" ng-if = "!isAgent1">Estimate Status</th>
								<th class="sorting width_3 text-center" st-sort="eststatus" ng-if = "!isAgent1">Journal No</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">

							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="(trIndex, row) in displayedCollection3">
								<td class="" ng-if = "!isAgent1"><label class="i-checks m-b-none" ng-if="row.eststatus == 'Pending'"> <input type="checkbox" name="post[]" ng-model="row.select">
										<i></i>
									</label></td>
								<td class="text-center"><span tooltip="{{row.voyage}}" class="tool-tip-span"
									ng-bind="row.voyage"></span></td>
								<td class="text-center"><span
									tooltip="{{row.port}}" ng-bind="row.port"></span></td>
								<td class="text-center"><span tooltip="{{row.portSeq}}" class="tool-tip-span"
									ng-bind="row.portSeq"></span></td>
								<td class="text-center"><span
									tooltip="{{row.totalTues}}" ng-bind="row.totalTues"></span></td>
								<td class="text-center" ng-if = "!isAgent1"><span
									tooltip="{{row.eststatus}}" ng-bind="row.eststatus"></span></td>
								<td class="text-center tool-tip-span" ng-if = "!isAgent1" ng-click="printJournalVoucherDiv(row.jvNo)" ><span style="color: #007bff;"
									tooltip="{{row.jvNo}}" ng-bind="row.jvNo"></span></td>
							</tr>
						</tbody>
					</table>
				</div>
			</div>
		</div>
		<footer class="panel-footer"> </footer>
	</div>
</div>
