<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
	
<style type="text/css">

/* First 8 frozen columns */

/* 1. Vessel */
.freeze-1 {
    position: sticky;
    left: 0;
    width: 120px;
    min-width: 120px;
}

/* 2. Voyage */
.freeze-2 {
    position: sticky;
    left: 120px;
    width: 130px;
    min-width: 130px;
}

/* 3. Service */
.freeze-3 {
    position: sticky;
    left: 250px;
    width: 100px;
    min-width: 100px;
}

/* 4. Port Rotation - Proforma */
.freeze-4 {
    position: sticky;
    left: 350px;
    width: 160px;
    min-width: 160px;
}

/* 5. Port Rotation - Actual */
.freeze-5 {
    position: sticky;
    left: 510px;
    width: 160px;
    min-width: 160px;
}

/* 6. Voyage Start Date */
.freeze-6 {
    position: sticky;
    left: 670px;
    width: 110px;
    min-width: 110px;
}

/* 7. Completion Date */
.freeze-7 {
    position: sticky;
    left: 780px;
    width: 120px;
    min-width: 120px;
}

/* 8. Completed Month */
.freeze-8 {
    position: sticky;
    left: 900px;
    width: 110px;
    min-width: 110px;
}

/* Frozen header cells */
.dataTables-Main-Head .freeze-col {
    background: #0f4c5c;
    color: #fff;
    z-index: 10;
}

/* Frozen body cells */
.dataTables-Main-Body .freeze-col {
    background: #fff;
    z-index: 5;
}

/* Alternate row backgrounds */
.dataTables-Main-Body tr.odd .freeze-col {
    background: #f9f9f9;
}

.dataTables-Main-Body tr.even .freeze-col {
    background: #fff;
}

/* Frozen column separators */
.dataTables-Main-Body .freeze-col {
    border-right: 1px solid #ddd;
}

/* Port Rotation group header - spans Proforma + Actual */
.dataTables-Main-Head .freeze-port-group {
    position: sticky;
    left: 350px;
    width: 320px;
    min-width: 320px;
    background: #0f4c5c;
    color: #fff;
    z-index: 12;
    text-align: center;
}


</style>
	
<div class="bg-light lter b-b wrapper-md">
	<div class="row">
		<div class="col-sm-12 col-xs-12 col-md-12">
			<div class="panel panel-default panel-default-form "></div>
		</div>
	</div>
	<input type="hidden" value="${form_code}" id="form_code_id">
	<div class="wrapper-md">

		<div class="panel panel-default panel-default-list"
			st-table="displayedCollection" st-safe-src="rowCollection">
			<div style="width: 90%"
				class="panel-heading panel-heading-list padding-right-0 padding-left-0 float-left font-bold">
				<%@include file="/views/layout/panel-header_1.jsp"%>

			</div>
			<div style="width: 10%"
				class="panel-heading panel-heading-list padding-right-0 padding-left-0 float-left font-bold">
				<button class="btn btn-sm btn-success" ng-click="addScreen()">
					<span class="fa fa-plus"></span>
				</button>
				<%-- the list as on screen, in the business's sheet layout --%>
				<button class="btn btn-sm btn-primary" ng-click="exportList()" ng-disabled="exporting || !rowCollection.length"
					title="Export the filtered list to Excel">
					<span class="fa fa-file-excel-o"></span>
				</button>
			</div>
			<%-- filters run on the loaded list; Month and the dates follow the voyage date
			     (commencement, else the schedule start) --%>
			<div class="panel-body float-left padding-0" style="width: 100%;">
				<div class="row" style="margin: 10px 0 5px 0;">
					<div class="col-sm-2">
						<label class="control-label">Vessel</label>
						<select class="form-control input-sm" ng-model="filter.vessel"
							ng-options="v as v for v in vesselOptions">
							<option value="">All</option>
						</select>
					</div>
					<div class="col-sm-2">
						<label class="control-label">Voyage</label>
						<input type="text" class="form-control input-sm text-uppercase" ng-model="filter.voyage" placeholder="MARZ-2604">
					</div>
					<div class="col-sm-1">
						<label class="control-label">Month</label>
						<select class="form-control input-sm" ng-model="filter.month"
							ng-options="m.id as m.text for m in monthOptions">
							<option value="">All</option>
						</select>
					</div>
					<div class="col-sm-2">
						<label class="control-label">Date From</label>
						<ng-bs3-datepicker data-ng-model="filter.fromDate" id="fromDate" name="fromDate" />
					</div>
					<div class="col-sm-2">
						<label class="control-label">Date To</label>
						<ng-bs3-datepicker data-ng-model="filter.toDate" id="toDate" name="toDate" />
					</div>
					<div class="col-sm-1">
						<label class="control-label">Status</label>
						<select class="form-control input-sm" ng-model="filter.status">
							<option value="">All</option>
							<option value="Completed">Completed</option>
							<option value="Ongoing">Ongoing</option>
						</select>
					</div>
					<div class="col-sm-1">
						<label class="control-label">Service</label>
						<select class="form-control input-sm" ng-model="filter.service"
							ng-options="s as s for s in serviceOptions">
							<option value="">All</option>
						</select>
					</div>
					<div class="col-sm-1" style="padding-top: 22px;">
						<button type="button" class="btn btn-sm btn-default" ng-click="clearFilter()">Clear</button>
					</div>
				</div>
				<div class="table-responsive ">
					<table class="table table-striped table-hover dataTable no-footer">
							<%-- SUMMARY LAYOUT of 04-Dec-2026 (Forecast / Actual per column, chevron opens the Summary), kept
							     commented out on purpose - the list now shows the business's "COMPLETED VOY" sheet layout below.
							     To switch back: uncomment this block and comment out the sheet layout.
						<thead class="dataTables-Main-Head">
								<!-- Summary columns (04-Dec-2026): F = forecast, A = actual, worked out live as on
								     the forecast screen (costs from the ledger, 0 until posted) -->
								<tr>
									<th class="sorting width_10" st-sort="voyageNo">Voyage</th>
									<th class="sorting width_10" st-sort="vesselName">Vessel</th>
									<th class="sorting width_10" st-sort="serviceName">Service / Type</th>
									<th class="sorting width_5" st-sort="voyageStatus">Status</th>
									<th class="sorting text-right" st-sort="rvdays">R/V days</th>
									<th class="sorting text-right" st-sort="fcTeu">TEU</th>
									<th class="sorting text-right" st-sort="costF">Total cost $</th>
									<th class="sorting text-right" st-sort="fcRevenue">Net revenue $</th>
									<th class="sorting text-right" st-sort="fcPl">P&amp;L $</th>
									<th class="sorting text-right" st-sort="slotF">Slot cost / TEU</th>
									<th class="text-center width_10">Action</th>
								</tr>
								<tr>
									<td colspan="11" style="font-size: 11px; font-weight: normal; background: #f4f7fb; padding: 4px 8px;">
										<b style="color: #6a3fb5;">F</b> Forecast &nbsp;
										<b style="color: #1d7a45;">A</b> Actual (ledger and invoices, live; costs 0 until posted) &nbsp;
										Var: <span style="color: #1d7a45;">green = better</span>, <span style="color: #c0392b;">red = worse</span> &nbsp;
										<i class="fa fa-chevron-right"></i> opens the voyage's full summary
									</td>
								</tr>
						</thead>
						<!-- one tbody per voyage: the original heads it, its versions "(1)", "(2)" open under the + -->
						<tbody class="dataTables-Main-Body" ng-repeat="estimate in displayedCollection">
								<tr ng-repeat-start="row in groupRows(estimate)"
									data-ng-class="$parent.$index % 2 == 0 ? 'even' : 'odd'"
									ng-style="summaryOpen[row.voyageEstId] ? {'background-color': '#eef4fb'} : (row === estimate ? {} : {'background-color': '#f4f7fb'})">
									<td class="sorting" style="white-space: nowrap;" title="{{row.poc}}">
										<i ng-if="row === estimate && estimate.children.length" class="fa"
											ng-class="expanded[estimate.groupKey] ? 'fa-minus-square-o' : 'fa-plus-square-o'"
											style="cursor: pointer; margin-right: 4px;" title="Show / hide versions"
											ng-click="toggleVersions(estimate)"></i>
										<i class="fa text-primary" ng-class="summaryOpen[row.voyageEstId] ? 'fa-chevron-down' : 'fa-chevron-right'"
											style="cursor: pointer; margin-right: 4px;" title="Show / hide the summary"
											ng-click="toggleSummary(row)"></i>
										<span ng-style="row === estimate ? {} : {'padding-left': '18px'}">{{versionName(row)}}</span>
										<span ng-if="row.finalVersion" class="label label-success" title="Finalized by {{row.finalizedBy}}">Final</span>
										<span ng-if="row === estimate && !row.finalVersion && estimate.groupFinal" class="text-muted"
											style="font-size: 11px;">Final: {{estimate.groupFinal}}</span>
									</td>
									<!-- full name, falling back to the code when the vessel is not on the master -->
									<td class="sorting">{{row.vesselName ||
										row.vesselCode}}</td>
									<td class="sorting" title="{{row.serviceCode}}">{{row.serviceName || row.serviceCode}}
										<div class="text-muted" style="font-size: 11px;">{{serviceTypeText(row.serviceType)}}</div></td>
									<td class="sorting" title="{{row.voyageDate}}">{{row.voyageStatus}}
										<div ng-if="row.sum.partial" style="font-size: 10px; color: #a14c00;"
											title="Revenue is in but bunker or charter hire is not posted yet - the actual P&amp;L is not final">Costs partly posted</div></td>
									<td class="sorting text-right" style="white-space: nowrap;">
										<div style="color: #6a3fb5;">F {{row.rvdays | number:2}}</div>
										<div style="color: #1d7a45;">A <span ng-if="row.actRvdays">{{row.actRvdays | number:2}}</span><span ng-if="!row.actRvdays">&mdash;</span></div></td>
									<td class="sorting text-right" style="white-space: nowrap;">
										<div style="color: #6a3fb5;">F {{row.fcTeu | number:0}}</div>
										<div style="color: #1d7a45;">A <span ng-if="row.blCount">{{row.actTeu | number:0}}</span><span ng-if="!row.blCount">&mdash;</span></div></td>
									<td class="sorting text-right" style="white-space: nowrap;">
										<div style="color: #6a3fb5;">F {{row.costF | number:0}}</div>
										<div style="color: #1d7a45;">A <span ng-if="row.ledgerRows">{{row.costA | number:0}}</span><span ng-if="!row.ledgerRows">&mdash;</span></div></td>
									<td class="sorting text-right" style="white-space: nowrap;">
										<div style="color: #6a3fb5;">F {{row.fcRevenue | number:0}}</div>
										<div style="color: #1d7a45;">A <span ng-if="row.blCount">{{row.actRevenue | number:0}}</span><span ng-if="!row.blCount">&mdash;</span></div></td>
									<td class="sorting text-right" style="white-space: nowrap;">
										<div ng-style="row.fcPl < 0 ? {'color': '#c0392b'} : {'color': '#6a3fb5'}">F {{row.fcPl | number:0}}</div>
										<div ng-style="row.actPl < 0 ? {'color': '#c0392b'} : {'color': '#1d7a45'}">A <span ng-if="row.actPl !== null">{{row.actPl | number:0}}</span><span ng-if="row.actPl === null">&mdash;</span></div>
										<div ng-if="row.actPl !== null" style="font-weight: 600;" ng-style="{'color': varColor(row.actPl - row.fcPl)}">Var {{signed(row.actPl - row.fcPl, 0)}}</div></td>
									<td class="sorting text-right" style="white-space: nowrap;">
										<div style="color: #6a3fb5;">F {{row.slotF | number:2}}</div>
										<div style="color: #1d7a45;">A <span ng-if="row.ledgerRows">{{row.slotA | number:2}}</span><span ng-if="!row.ledgerRows">&mdash;</span></div></td>
								<td class="td-actions text-center" style="white-space: nowrap;"><i
									class="fa fa-pencil text-success" title="Edit"
									ng-click="editVoyage(row.voyageEstId)"></i> <i
									class="fa fa-copy text-info" title="Duplicate as a new version"
									ng-click="duplicateRow(row)"></i> <i
									ng-if="!row.finalVersion" class="fa fa-check-circle-o text-primary" title="Mark as Final"
									ng-click="finalizeRow(row)"></i> <i
									class="fa fa-trash-o text-danger" title="Delete"
									ng-click="deleteRow(row.voyageEstId)"></i> <!--   <i class="fa fa-eye text-info" ng-click="viewVoyage(estimate.voyageEstId)"></i> -->
								</td>
								</tr>
								<!-- the forecast screen's Summary for this row: Forecast / Actual / Variance -->
								<tr ng-repeat-end ng-if="summaryOpen[row.voyageEstId]">
									<td colspan="11" style="background: #f6f8fb; padding: 10px 14px 14px 40px;">
										<div class="row">
											<div class="col-sm-7">
												<table class="table table-condensed table-bordered" style="background: #ffffff; margin-bottom: 0;">
													<thead>
														<tr style="background: #00a3a3; color: #ffffff;">
															<th>Summary &ndash; {{versionName(row)}}</th>
															<th class="text-right">Forecast</th>
															<th class="text-right">Actual</th>
															<th class="text-right">Variance</th>
														</tr>
													</thead>
													<tbody>
														<tr ng-repeat="l in row.sum.lines" ng-style="l.bold ? {'font-weight': 600} : {}">
															<td>{{l.label}}</td>
															<td class="text-right" style="color: #6a3fb5;">{{l.f | number:l.dp}}</td>
															<td class="text-right" style="color: #0f766e;"><span ng-if="l.a !== null">{{l.a | number:l.dp}}</span><span ng-if="l.a === null">&mdash;</span></td>
															<td class="text-right" ng-style="{'color': varColor(l.v)}"><span ng-if="l.v !== null">{{signed(l.v, l.dp)}}</span><span ng-if="l.v === null">&mdash;</span></td>
														</tr>
													</tbody>
												</table>
											</div>
											<div class="col-sm-5" style="font-size: 12px; line-height: 1.9;">
												<b>Voyage facts</b><br>
												POC: {{row.poc}}<br>
												Effective TEU: {{row.eff_teu | number:0}}<br>
												TEU loaded: F {{row.fcTeu | number:0}} &middot; A <span ng-if="row.blCount">{{row.actTeu | number:0}}</span><span ng-if="!row.blCount">&mdash;</span><br>
												Tons loaded: F {{row.fcTon | number:0}} &middot; A <span ng-if="row.blCount">{{row.actTon | number:0}}</span><span ng-if="!row.blCount">&mdash;</span><br>
												Voyage date: {{row.voyageDate}}<br>
												Created by {{row.createdBy}} on {{row.createdDate}}<br>
												<span class="text-muted" style="font-size: 11px;">Cost variance = Forecast &minus; Actual; revenue and P&amp;L variance = Actual &minus; Forecast.</span>
											</div>
										</div>
									</td>
								</tr>
						</tbody>
							END OF SUMMARY LAYOUT --%>
							<%-- The business's "COMPLETED VOY" sheet layout (07-Dec-2026): Proforma / Actual / Variance per line,
							     actuals live as on the forecast screen (costs from the ledger, 0 until posted).
							     Cost / R/V days variance = Proforma - Actual; revenue and P&L variance = Actual - Proforma. --%>
							<thead class="dataTables-Main-Head" style="font-size: 11px;">
								<tr>
									<th rowspan="3" class="sorting freeze-1 freeze-col">Vessel</th>
									<th rowspan="3" class="sorting freeze-2 freeze-col">Voyage</th>
									<th rowspan="3" class="sorting freeze-3 freeze-col">Service</th>
									<th colspan="2" class="text-center freeze-port-group freeze-col">
									    Port rotation
									</th>
									<th rowspan="3" class="sorting freeze-6 freeze-col">Voy start date</th>
									<th rowspan="3" class="sorting freeze-7 freeze-col">Completion Date</th>
									<th rowspan="3" class="freeze-8 freeze-col">Completed Month</th>
									<th colspan="3" class="text-center">R/V DAYS</th>
									<th colspan="3" class="text-center">CHARTER HIRE</th>
									<th colspan="6" class="text-center">BUNKER</th>
									<th colspan="3" class="text-center">PORT COST</th>
									<th colspan="3" class="text-center">EWRI + MISC</th>
									<th colspan="3" class="text-center">VOYAGE RUN COST</th>
									<th colspan="3" class="text-center">REVENUE</th>
									<th colspan="3" class="text-center">P&amp;L</th>
									<th rowspan="3">OPS status</th>
									<th rowspan="3">Finance status</th>
									<th rowspan="3">Management Review Status</th>
									<th rowspan="3">Management Remarks</th>
									<th rowspan="3" class="text-center">Action</th>
								</tr>
								<tr>
									<th rowspan="2" class="freeze-4 freeze-col">Proforma</th><th rowspan="2" class="freeze-5 freeze-col">Actual</th>
									<th rowspan="2" class="text-right">Proforma</th><th rowspan="2" class="text-right">Actual</th><th rowspan="2" class="text-right">Variance</th>
									<th rowspan="2" class="text-right">Proforma</th><th rowspan="2" class="text-right">Actual</th><th rowspan="2" class="text-right">Variance</th>
									<th colspan="2" class="text-center">Proforma</th><th colspan="2" class="text-center">Actual</th><th colspan="2" class="text-center">Variance</th>
									<th rowspan="2" class="text-right">Proforma</th><th rowspan="2" class="text-right">Actual</th><th rowspan="2" class="text-right">Variance</th>
									<th rowspan="2" class="text-right">Proforma</th><th rowspan="2" class="text-right">Actual</th><th rowspan="2" class="text-right">Variance</th>
									<th rowspan="2" class="text-right">Proforma</th><th rowspan="2" class="text-right">Actual</th><th rowspan="2" class="text-right">Variance</th>
									<th rowspan="2" class="text-right">Proforma</th><th rowspan="2" class="text-right">Actual</th><th rowspan="2" class="text-right">Variance</th>
									<th rowspan="2" class="text-right">Proforma</th><th rowspan="2" class="text-right">Actual</th><th rowspan="2" class="text-right">Variance</th>
								</tr>
								<tr>
									<th class="text-right">F.O</th><th class="text-right">D.O</th>
									<th class="text-right">F.O</th><th class="text-right">D.O</th>
									<th class="text-right">F.O</th><th class="text-right">D.O</th>
								</tr>
							</thead>
							<%-- one tbody per voyage: the original heads it, its versions "(1)", "(2)" open under the + --%>
							<tbody class="dataTables-Main-Body" ng-repeat="estimate in displayedCollection" style="font-size: 11px;">
								<tr ng-repeat="row in groupRows(estimate)"
									data-ng-class="$parent.$index % 2 == 0 ? 'even' : 'odd'"
									ng-style="row === estimate ? {} : {'background-color': '#f4f7fb'}">
									<%-- full name, falling back to the code when the vessel is not on the master --%>
									<td class="freeze-1 freeze-col" style="white-space: nowrap;">{{row.vesselName || row.vesselCode}}</td>
									<td class="freeze-2 freeze-col" style="white-space: nowrap;">
										<i ng-if="row === estimate && estimate.children.length" class="fa"
											ng-class="expanded[estimate.groupKey] ? 'fa-minus-square-o' : 'fa-plus-square-o'"
											style="cursor: pointer; margin-right: 4px;" title="Show / hide versions"
											ng-click="toggleVersions(estimate)"></i>
										<span ng-style="row === estimate ? {} : {'padding-left': '18px'}">{{versionName(row)}}</span>
										<span ng-if="row.finalVersion" class="label label-success" title="Finalized by {{row.finalizedBy}}">Final</span>
										<div ng-if="row === estimate && !row.finalVersion && estimate.groupFinal" class="text-muted"
											style="font-size: 10px;">Final: {{estimate.groupFinal}}</div>
									</td>
									<td class="freeze-3 freeze-col">{{row.serviceName || row.serviceCode}}
										<div class="text-muted" style="font-size: 10px;">{{serviceTypeText(row.serviceType)}}</div></td>
									<td class="freeze-4 freeze-col">{{row.poc}}</td>
									<td class="freeze-5 freeze-col">{{row.actPoc}}</td>
									<td class="freeze-6 freeze-col" style="white-space: nowrap;">
									    {{row.voyStartDate}}
									</td>
									<td class="freeze-7 freeze-col">{{row.completionDate}}</td>
									<td class="freeze-8 freeze-col">{{row.completedMonth}}</td>
									<%-- R/V days, charter hire --%>
									<td ng-repeat-start="t in row.sheet.first" class="text-right" style="white-space: nowrap;">{{t.p | number:t.dp}}</td>
									<td class="text-right" style="white-space: nowrap;"><span ng-if="t.a !== null">{{t.a | number:t.dp}}</span><span ng-if="t.a === null">&mdash;</span></td>
									<td ng-repeat-end class="text-right" style="white-space: nowrap;" ng-style="{'color': varColor(t.v)}"><span ng-if="t.v !== null">{{t.v | number:t.dp}}</span></td>
									<%-- bunker, fuel oil / gas oil --%>
									<td class="text-right" style="white-space: nowrap;">{{row.sheet.bunker.pFo | number:2}}</td>
									<td class="text-right" style="white-space: nowrap;">{{row.sheet.bunker.pDo | number:2}}</td>
									<td class="text-right" style="white-space: nowrap;"><span ng-if="row.sheet.bunker.aFo !== null">{{row.sheet.bunker.aFo | number:2}}</span><span ng-if="row.sheet.bunker.aFo === null">&mdash;</span></td>
									<td class="text-right" style="white-space: nowrap;"><span ng-if="row.sheet.bunker.aDo !== null">{{row.sheet.bunker.aDo | number:2}}</span><span ng-if="row.sheet.bunker.aDo === null">&mdash;</span></td>
									<td class="text-right" style="white-space: nowrap;" ng-style="{'color': varColor(row.sheet.bunker.vFo)}"><span ng-if="row.sheet.bunker.vFo !== null">{{row.sheet.bunker.vFo | number:2}}</span></td>
									<td class="text-right" style="white-space: nowrap;" ng-style="{'color': varColor(row.sheet.bunker.vDo)}"><span ng-if="row.sheet.bunker.vDo !== null">{{row.sheet.bunker.vDo | number:2}}</span></td>
									<%-- port cost, EWRI + misc, voyage run cost, revenue, P&L --%>
									<td ng-repeat-start="t in row.sheet.second" class="text-right" style="white-space: nowrap;">{{t.p | number:t.dp}}</td>
									<td class="text-right" style="white-space: nowrap;"><span ng-if="t.a !== null">{{t.a | number:t.dp}}</span><span ng-if="t.a === null">&mdash;</span></td>
									<td ng-repeat-end class="text-right" style="white-space: nowrap;" ng-style="{'color': varColor(t.v)}"><span ng-if="t.v !== null">{{t.v | number:t.dp}}</span></td>
									<%-- the Actual Voyages screen's own Ops. / Fin. Status rules --%>
									<td style="white-space: nowrap;" ng-style="{'color': statusColor(progress[row.voyageRef].opsStatus)}">{{statusText(progress[row.voyageRef].opsStatus)}}</td>
									<td style="white-space: nowrap;" ng-style="{'color': statusColor(progress[row.voyageRef].finStatus)}">{{statusText(progress[row.voyageRef].finStatus)}}</td>
									<td style="min-width: 120px;" title="{{row.mgmtReviewedBy ? 'Saved by ' + row.mgmtReviewedBy + ' on ' + row.mgmtReviewedDate : ''}}">
										<select class="form-control input-sm" ng-model="row.mgmtReviewStatus" ng-change="row.reviewDirty = true"
											ng-options="s for s in reviewStatuses">
											<option value=""></option>
										</select>
									</td>
									<td style="min-width: 200px;">
										<textarea class="form-control input-sm" rows="2" maxlength="1000" ng-model="row.mgmtRemarks"
											ng-change="row.reviewDirty = true" style="font-size: 11px;"></textarea>
										<button type="button" class="btn btn-xs btn-primary" ng-if="row.reviewDirty" ng-click="saveReview(row)"
											style="margin-top: 3px;"><i class="fa fa-save"></i> Save</button>
									</td>
									<td class="td-actions text-center" style="white-space: nowrap;"><i
										class="fa fa-pencil text-success" title="Edit"
										ng-click="editVoyage(row.voyageEstId)"></i> <i
										class="fa fa-copy text-info" title="Duplicate as a new version"
										ng-click="duplicateRow(row)"></i> <i
										ng-if="!row.finalVersion" class="fa fa-check-circle-o text-primary" title="Mark as Final"
										ng-click="finalizeRow(row)"></i> <i
										class="fa fa-trash-o text-danger" title="Delete"
										ng-click="deleteRow(row.voyageEstId)"></i>
									</td>
								</tr>
							</tbody>
							<%-- TOTAL of every voyage the filters leave (all pages), one row per voyage (its original) --%>
							<tbody ng-if="totals.count" style="font-size: 11px; font-weight: 600;">
								<tr style="background: #e8eef6;">
									<td colspan="8" class="text-right">TOTAL ({{totals.count}} voyages)</td>
									<td ng-repeat-start="t in totals.first" class="text-right" style="white-space: nowrap;">{{t.p | number:t.dp}}</td>
									<td class="text-right" style="white-space: nowrap;">{{t.a | number:t.dp}}</td>
									<td ng-repeat-end class="text-right" style="white-space: nowrap;" ng-style="{'color': varColor(t.v)}">{{t.v | number:t.dp}}</td>
									<td class="text-right" style="white-space: nowrap;">{{totals.bunker.pFo | number:2}}</td>
									<td class="text-right" style="white-space: nowrap;">{{totals.bunker.pDo | number:2}}</td>
									<td class="text-right" style="white-space: nowrap;">{{totals.bunker.aFo | number:2}}</td>
									<td class="text-right" style="white-space: nowrap;">{{totals.bunker.aDo | number:2}}</td>
									<td class="text-right" style="white-space: nowrap;" ng-style="{'color': varColor(totals.bunker.vFo)}">{{totals.bunker.vFo | number:2}}</td>
									<td class="text-right" style="white-space: nowrap;" ng-style="{'color': varColor(totals.bunker.vDo)}">{{totals.bunker.vDo | number:2}}</td>
									<td ng-repeat-start="t in totals.second" class="text-right" style="white-space: nowrap;">{{t.p | number:t.dp}}</td>
									<td class="text-right" style="white-space: nowrap;">{{t.a | number:t.dp}}</td>
									<td ng-repeat-end class="text-right" style="white-space: nowrap;" ng-style="{'color': varColor(t.v)}">{{t.v | number:t.dp}}</td>
									<td colspan="5"></td>
								</tr>
							</tbody>

						<div class="modal fade" id="deleteConfirmModal" tabindex="-1"
							role="dialog" aria-labelledby="deleteConfirmModalLabel">

							<div class="modal-dialog modal-sm" role="document">

								<div class="modal-content">

									<div class="modal-header">
										<button type="button" class="close" data-dismiss="modal"
											aria-label="Close">
											<span aria-hidden="true">&times;</span>
										</button>

										<h4 class="modal-title" id="deleteConfirmModalLabel">
											Confirm Delete</h4>
									</div>

									<div class="modal-body text-center">

										<i class="fa fa-exclamation-triangle text-danger"
											style="font-size: 40px; margin-bottom: 15px;"> </i>

										<p>Are you sure you want to delete this row?</p>

									</div>

									<div class="modal-footer">

										<button type="button" class="btn btn-default"
											data-dismiss="modal">Cancel</button>

										<button type="button" class="btn btn-danger"
											ng-click="confirmDelete()">
											<i class="fa fa-trash-o"></i> Delete
										</button>

									</div>

								</div>

							</div>
						</div>

					</table>
				</div>



				<footer class="panel-footer panel-footer-list">
					<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
				</footer>
			</div>
		</div>
	</div>
