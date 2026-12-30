<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="breadcrumb-wrapper ng-scope">
	<div class="panel panel-default panel-default-list"
		st-persist="salesPlanTable" st-table="displayedCollection"
		st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>


		<div class="panel-body padding-10">

			<div class="row">
				<div class="col-md-3">
					<label class="control-label">FROM DATE</label>
					<ng-bs3-datepicker ng-model="noonFilter.fromDate" />
				</div>
				<div class="col-md-3">
					<label class="control-label">TO DATE</label>
					<ng-bs3-datepicker ng-model="noonFilter.toDate" />
				</div>
				<div class="col-md-3">
					<label class="control-label">VESSEL</label> <select
						class="form-control" ng-model="noonFilter.vesselCode"
						ng-options="v.vesselCode as v.vessel for v in vesselList">
						<option value="">ALL</option>
					</select>
				</div>
				<div class="col-md-3">
					<label class="control-label">&nbsp;</label>
					<div>
						<button class="btn btn-success" type="button"
							ng-click="getlist()">
							<i class="fa fa-search"></i> Search
						</button>
						<button class="btn btn-default" type="button"
							ng-click="resetFilter()">
							<i class="fa fa-refresh"></i> Reset
						</button>
						<button class="btn btn-primary" type="button"
							ng-click="exportExcel()"
							title="Ships' noon report format - one sheet per day">
							<i class="fa fa-file-excel-o"></i> Export
						</button>
						<button class="btn btn-info" type="button"
							ng-click="exportComparison()"
							title="Day-over-day comparison - one tab per vessel, days across">
							<i class="fa fa-bar-chart"></i> Comparison
						</button>
					</div>
				</div>
			</div>

			<div class="table-responsive"
				style="border: 1px solid #CCC; margin-top: 10px;">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>

							<th class="sorting" st-sort="vessel">Vessel Name</th>
							<th class="sorting" st-sort="dateObj">Report Date</th>
							<th class="sorting" st-sort="etaDateObj">ETA</th>
							<th>Average Speed</th>
							<th>Latitude</th>
							<th class="text-center">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="row in displayedCollection">

							<td>{{row.vessel}}</td>
							<td>{{row.date}}</td>
							<td>{{row.etaDate}}</td>
							<td class="text-right">{{row.avgSpeed}}</td>
							<td>{{row.latitude}}</td>
							<td class="td-actions text-center"><span> <i
									class="fa fa-eye text-success text" title="View"
									data-ng-click="viewVoyage(row.noonReportEntryId)"></i> <i
									class="fa fa-file-excel-o text-success text" title="Download"
									data-ng-click="exportDay(row.noonReportEntryId)"></i>


							</span></td>
						</tr>
					</tbody>
				</table>
			</div>
			<footer class="panel-footer panel-footer-list" style="padding: 0px;">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
		<!-- end widget content -->
	</div>
</div>
</div>
