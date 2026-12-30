<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="bg-light lter b-b wrapper-md">
	<div class="row">
		<div class="col-sm-12 col-xs-12 col-md-12">
			<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		</div>
	</div>
	</div>
</div>
<div class="wrapper-md">
	<div class="panel panel-default">
		<div class="panel-heading font-bold">Actual Voyage</div>
		<div class="panel-body form-horizontal">
			<!-- <div class="row book-widget-row">
				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label">Voyage</label>
							<div class="col-md-7">
								<selectivity list="voyageList" property="voyageHeader.voyageId" id="voyage_id"></selectivity>
							</div>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label">Schedule Start Date</label>
							<div class="col-md-7">
								<ng-bs3-datepicker data-ng-model="voyageHeader.actualStartDate" date-format="DD/MM/YYYY" id="sch_start_date" />
							</div>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label">Schedule End Date</label>
							<div class="col-md-7">
								<ng-bs3-datepicker data-ng-model="voyageHeader.actualEndDate" date-format="DD/MM/YYYY" id="sch_end_date" />
							</div>
						</div>
					</fieldset>
				</div>
			</div> -->
			
			
				<div class="row">
				<div class="col-sm-12 col-md-10 col-md-offset-1 col-lg-8 col-lg-offset-2">
					<div class="row book-widget-row">
						<div class="col-sm-12 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label">Voyage</label>
									<div class="col-md-7">
										<selectivity list="voyageList" property="voyageHeader.voyageId" id="voyage_id"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label">Status</label>
									<div class="col-md-7">
										<selectivity list="statusList" property="voyageHeader.status" id="status_id"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>
					</div>
			
					<div class="row book-widget-row">
						<div class="col-sm-12 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label">Schedule Start Date</label>
									<div class="col-md-7">
										<ng-bs3-datepicker data-ng-model="voyageHeader.actualStartDate" date-format="DD/MM/YYYY" id="sch_start_date" />
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label">Schedule End Date</label>
									<div class="col-md-7">
										<ng-bs3-datepicker data-ng-model="voyageHeader.actualEndDate" date-format="DD/MM/YYYY" id="sch_end_date" />
									</div>
								</div>
							</fieldset>
						</div>
					</div>
				</div>
			</div>
			
			<div align="center">
				<div class="row panel-body">
					<div class="col-md-12">
						<security:authorize access="hasRole('${form_code}_${search}')">
							<button class="btn btn-success" type="button" data-ng-click="searchActualVoyage();">
								<i class="fa fa-search"></i> Search
							</button>
						</security:authorize>
						<security:authorize access="hasRole('${form_code}_${export}')">
							<button class="btn btn-success" type="button" data-ng-click="exportActualVoyageList();">
								<i class="fa fa-file-excel-o"></i> Export Excel
							</button>
						</security:authorize>
					</div>
				</div>
			</div>
		</div>
	</div>

	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<div class="panel-heading panel-heading-list padding-right-0 padding-left-0 float-left font-bold">
			<%@include file="/views/layout/panel-header-no-breadcrumb.jsp"%>
		</div>
		<div class="panel-body float-left padding-0">
			<!-- Third Party = voyage.third_party 'T', everything else is Own. The tabs filter the loaded list; no extra query. -->
			<ul class="nav nav-tabs voy-tabs">
				<li ng-class="{active: voyageTab == 'OWN'}">
					<a href="" ng-click="selectVoyageTab('OWN')">Own <span class="badge">{{voyageTabCount.own}}</span></a>
				</li>
				<li ng-class="{active: voyageTab == 'THIRD'}">
					<a href="" ng-click="selectVoyageTab('THIRD')">Third Party <span class="badge">{{voyageTabCount.third}}</span></a>
				</li>
			</ul>
			<div class="table-responsive">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="width_1">
								<label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
								</label>
							</th>
							<th class="sorting" st-sort="vesselName">Vessel</th>
							<th class="sorting" st-sort="voyageId">Voyage</th>
							<th class="sorting" st-sort="vesselName1">Schedule Start Date</th>
							<th class="sorting" st-sort="voyageId1">Schedule End Date</th>
							<th class="sorting" st-sort="sectorName">Service</th>
							<th class="sorting" st-sort="statusOrder">Voyage Status</th>
							<th class="sorting" st-sort="opsStatusOrder">Ops. Status</th>
							<th class="sorting" st-sort="finStatusOrder">Fin. Status</th>
							<th class="sorting" st-sort="completiondate">Completion Date</th>
							<th class="text-center">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0 ? 'even' : 'odd'"
							ng-repeat="actualVoyage in displayedCollection">
							<td>
								<label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
								</label>
							</td>
							<td>{{actualVoyage.vesselName}}</td>
							<td>{{actualVoyage.voyageId}}</td>

							<!-- Schedule Start Date:
							     Priority 1 — actualStartDate (from list query)
							     Priority 2 — voyageStartDate (fallback field name used in some queries)
							     Shows dash only when truly no date exists in DB -->
							<td class="sorting">
								<span ng-if="actualVoyage.actualStartDate && actualVoyage.actualStartDate != ''">
									{{actualVoyage.actualStartDate}}
								</span>
								<span ng-if="(!actualVoyage.actualStartDate || actualVoyage.actualStartDate == '') && actualVoyage.voyageStartDate && actualVoyage.voyageStartDate != ''">
									{{actualVoyage.voyageStartDate}}
								</span>
								<span ng-if="(!actualVoyage.actualStartDate || actualVoyage.actualStartDate == '') && (!actualVoyage.voyageStartDate || actualVoyage.voyageStartDate == '')"
									  class="text-muted">-</span>
							</td>

							<!-- Schedule End Date: same fallback logic -->
							<td class="sorting">
								<span ng-if="actualVoyage.actualEndDate && actualVoyage.actualEndDate != ''">
									{{actualVoyage.actualEndDate}}
								</span>
								<span ng-if="(!actualVoyage.actualEndDate || actualVoyage.actualEndDate == '') && actualVoyage.voyageEndDate && actualVoyage.voyageEndDate != ''">
									{{actualVoyage.voyageEndDate}}
								</span>
								<span ng-if="(!actualVoyage.actualEndDate || actualVoyage.actualEndDate == '') && (!actualVoyage.voyageEndDate || actualVoyage.voyageEndDate == '')"
									  class="text-muted">-</span>
							</td>

							<td class="sorting">{{actualVoyage.sectorName}}</td>

							<!-- STATUS LOGIC:
							     1. Closed   — status == 'Close'
							     2. Completed — end date has passed today's date (voyage finished but not formally closed)
							                    OR completionDate is set but status not yet 'Close'
							     3. Ongoing  — everything else (voyage in progress, no end date passed) -->
				<td class="sorting">
	<span ng-if="actualVoyage.status == 'Close'"
		  class="status-badge status-closed">Closed</span>

	<span ng-if="actualVoyage.status != 'Close' && (
			(actualVoyage.completionDate && actualVoyage.completionDate != '') ||
			isEndDatePassed(actualVoyage.actualEndDate) ||
			isEndDatePassed(actualVoyage.voyageEndDate)
		  )"
		  class="status-badge status-completed">Completed</span>

	<span ng-if="actualVoyage.status != 'Close' &&
			!(actualVoyage.completionDate && actualVoyage.completionDate != '') &&
			!isEndDatePassed(actualVoyage.actualEndDate) &&
			!isEndDatePassed(actualVoyage.voyageEndDate) &&
			isStartDateFuture(actualVoyage.actualStartDate)"
		  class="status-badge status-scheduled">Scheduled</span>

	<span ng-if="actualVoyage.status != 'Close' &&
			!(actualVoyage.completionDate && actualVoyage.completionDate != '') &&
			!isEndDatePassed(actualVoyage.actualEndDate) &&
			!isEndDatePassed(actualVoyage.voyageEndDate) &&
			!isStartDateFuture(actualVoyage.actualStartDate)"
		  class="status-badge status-ongoing">Ongoing</span>
</td>

							<!-- Ops. Status: whole voyage in booking lines (booked, loaded, BL raised) -->
							<td class="sorting">
								<span ng-if="actualVoyage.progress" title="{{opsStatusTitle(actualVoyage.progress)}}"
									  ng-class="progressClass(actualVoyage.progress.opsStatus)">{{voyageStatusLabel(actualVoyage.progress.opsStatus)}}</span>
								<span ng-if="!actualVoyage.progress" class="text-muted">{{progressLoaded ? '-' : '...'}}</span>
							</td>

							<!-- Fin. Status: freight invoices raised and estimate approval -->
							<td class="sorting">
								<span ng-if="actualVoyage.progress" title="{{finStatusTitle(actualVoyage.progress)}}"
									  ng-class="progressClass(actualVoyage.progress.finStatus)">{{voyageStatusLabel(actualVoyage.progress.finStatus)}}</span>
								<span ng-if="!actualVoyage.progress" class="text-muted">{{progressLoaded ? '-' : '...'}}</span>
							</td>

							<!-- Completion Date -->
							<td class="sorting">
								<span ng-if="actualVoyage.completionDate && actualVoyage.completionDate != ''">
									{{actualVoyage.completionDate}}
								</span>
								<span ng-if="!actualVoyage.completionDate || actualVoyage.completionDate == ''"
									  class="text-muted">-</span>
							</td>

							<td class="td-actions text-center">
								<security:authorize access="hasRole('${form_code}_${view}')">
									<span>
										<i class="fa fa-eye text-success text"
										   data-ng-click="viewVoyage(actualVoyage)"></i>
									</span>

									<!-- Booking / Loading / BL / freight invoice progress, coloured by Ops. Status.
									     Red   — nothing booked yet
									     Amber — booked, some lines not loaded or without BL
									     Green — every booking line loaded with its BL
									     Grey  — roll-up not loaded yet -->
									<span class="padding-left-10">
										<i class="fa fa-info-circle voy-progress-icon"
										   title="{{progressTitle(actualVoyage)}}"
										   data-ng-class="{'voy-progress-red'   : actualVoyage.progress.overallStatus == 'R',
										                   'voy-progress-amber' : actualVoyage.progress.overallStatus == 'A',
										                   'voy-progress-green' : actualVoyage.progress.overallStatus == 'G',
										                   'voy-progress-idle'  : !actualVoyage.progress}"
										   data-ng-click="showVoyageProgress(actualVoyage)"></i>
									</span>
								</security:authorize>
							</td>
						</tr>
					</tbody>
				</table>
			</div>
			<footer class="panel-footer panel-footer-list">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
	</div>
</div>

<script type="text/ng-template" id="voyageProgressModal">
<div class="modal-header">
	Booking / Loading / BL / Freight Invoice Status &mdash; {{progressVoyage.vesselName}} {{progressVoyage.voyageId}}
</div>
<div class="row">
	<div class="col-lg-12">
		<!-- Voyage-level Ops. / Fin. Status, taken from the list row -->
		<table class="voy-progress-summary" ng-if="progressVoyage.progress">
			<tr>
				<td class="voy-progress-summary-label">Ops. Status</td>
				<td>
					<span ng-class="progressClass(progressVoyage.progress.opsStatus)">{{voyageStatusLabel(progressVoyage.progress.opsStatus)}}</span>
				</td>
				<td class="voy-progress-detail">
					{{progressVoyage.progress.bookedTotal}} booking lines &middot;
					Loaded {{progressVoyage.progress.loadedTotal}}/{{progressVoyage.progress.bookedTotal}} &middot;
					BL {{progressVoyage.progress.blCreatedTotal}}/{{progressVoyage.progress.blExpectedTotal}}
				</td>
			</tr>
			<tr>
				<td class="voy-progress-summary-label">Fin. Status</td>
				<td>
					<span ng-class="progressClass(progressVoyage.progress.finStatus)">{{voyageStatusLabel(progressVoyage.progress.finStatus)}}</span>
				</td>
				<td class="voy-progress-detail">
					Freight invoiced {{progressVoyage.progress.invDoneTotal}}/{{progressVoyage.progress.invExpectedTotal}} &middot;
					Estimate {{estimateLabel(progressVoyage.progress)}}
					<span ng-if="progressVoyage.progress.estVoyLines > 0">
						(insurance {{progressVoyage.progress.estVoyPosted}}/{{progressVoyage.progress.estVoyLines}}, rest by port below)
					</span>
				</td>
			</tr>
		</table>

		<p class="text-muted padding-left-10" ng-if="progressLoading">Loading...</p>

		<div class="table-responsive" ng-if="!progressLoading && progressPorts.length > 0">
			<table class="table table-striped table-hover voy-progress-table">
				<thead class="dataTables-Main-Head">
					<tr>
						<th class="text-center">Seq</th>
						<th>Port</th>
						<th class="text-center">Booking</th>
						<th class="text-center">Loading</th>
						<th class="text-center">BL</th>
						<th class="text-center">Freight Invoice</th>
						<th class="text-center">Estimate</th>
					</tr>
				</thead>
				<tbody>
					<tr ng-repeat="port in progressPorts">
						<td class="text-center">{{port.portSequence}}</td>
						<td>{{port.portCode}}</td>

						<td class="text-center">
							<span ng-class="progressClass(port.bookingStatus)">
								{{port.bookingStatus == 'C' ? 'Completed' : 'Pending'}}
							</span>
							<div class="voy-progress-count" ng-if="port.bookedCount > 0">
								{{port.bookedCount}} lines
							</div>
						</td>

						<td class="text-center">
							<span ng-class="progressClass(port.loadingStatus)">
								{{progressLabel(port.loadingStatus, port.loadedCount, port.bookedCount)}}
							</span>
							<div class="voy-progress-count" ng-if="port.loadingStatus == 'C' && port.bookedCount > 0">
								{{port.loadedCount}}/{{port.bookedCount}}
							</div>
						</td>

						<td class="text-center">
							<span ng-class="progressClass(port.blStatus)">
								{{progressLabel(port.blStatus, port.blCreatedCount, port.blExpectedCount)}}
							</span>
							<div class="voy-progress-count" ng-if="port.blStatus == 'C' && port.blExpectedCount > 0">
								{{port.blCreatedCount}}/{{port.blExpectedCount}}
							</div>
							<!-- flag 2 and above: later legs, no BL raised -->
							<div class="voy-progress-note" ng-if="port.laterLegCount > 0">
								{{port.laterLegApprovedCount}}/{{port.laterLegCount}} later-leg approved
							</div>
						</td>
						<td class="text-center">
							<span ng-class="progressClass(port.invoiceStatus)">
								{{progressLabel(port.invoiceStatus, port.invDoneCount, port.invExpectedCount)}}
							</span>
							<div class="voy-progress-count" ng-if="port.invoiceStatus == 'C' && port.invExpectedCount > 0">
								{{port.invDoneCount}}/{{port.invExpectedCount}}
							</div>
						</td>
						<!-- Port-wise bunker / charter lines posted from Voyage Costing -->
						<td class="text-center">
							<span ng-class="progressClass(port.estimateStatus)">
								{{progressLabel(port.estimateStatus, port.estPostedCount, port.estLinesCount)}}
							</span>
							<div class="voy-progress-count" ng-if="port.estimateStatus == 'C'">
								{{port.estPostedCount}}/{{port.estLinesCount}}
							</div>
						</td>
					</tr>
				</tbody>
			</table>
		</div>

		<p class="text-muted padding-left-10" ng-if="!progressLoading && progressPorts.length == 0">
			<b>No port calls found for this voyage.</b>
		</p>

		<p class="text-muted padding-left-10 voy-progress-note">
			Counted in booking lines. Ports marked as next voyage are excluded. Freight invoice counts first-leg loadings on Marsa slot BA1000, leaving out DF, Not to be Invoiced and SWAP. Estimate counts the port-wise bunker and charter lines with an amount, plus voyage insurance; ports with no or negative bunker have no line to post. Fin. Status is Completed once every counted loading is invoiced and every estimate line is posted.
		</p>
	</div>
</div>
<div class="modal-footer">
	<button class="btn btn-danger" ng-click="closeProgressDialog()">Close</button>
</div>
</script>
