<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="bg-light lter b-b wrapper-md">
	<div class="row">
		<div class="col-sm-12 col-xs-12 col-md-12">
			<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
			<!-- <ol class="breadcrumb padding-left-0">
				<li><a> Operations </a></li>
				<li><a>Voyage</a></li>
				<li><a>Actual Voyage</a></li>
			</ol> -->
		</div>
	</div>
	</div>
</div>
<div class="wrapper-md">
	<div class="panel panel-default">
		<div class="panel-heading font-bold">Actual Voyage-Dead Freight Purchase</div>
		<div class="panel-body form-horizontal">
			<div class="row book-widget-row">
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
								<ng-bs3-datepicker data-ng-model="voyageHeader.actualEndDate" date-format="DD/MM/YYYY" id="sch_start_date"  />
							</div>
						</div>
					</fieldset>
				</div>

			</div>
			<div align="center">
				<div class="row panel-body">
					<div class="col-md-12 ">
					<security:authorize access="hasRole('${form_code}_${search}')">
						<button class="btn btn-success" type="button"
							data-ng-click="searchActualVoyage();">
							<i class="fa fa-search"></i> Search
						</button>
						</security:authorize>
						
					</div>
				</div>
			</div>
		</div>
	</div>
	
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<div
			class="panel-heading panel-heading-list padding-right-0 padding-left-0 float-left font-bold">
			 <%@include file="/views/layout/panel-header-no-breadcrumb.jsp"%>
		</div>
		<div class="panel-body float-left padding-0">
			<div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
							</label></th>
							<th class="sorting" st-sort="departureId">Vessel</th>
							<th class="sorting" st-sort="departureId">Voyage</th>
							<th class="sorting" st-sort="vesselName1">Schedule Start Date</th>
							<th class="sorting" st-sort="voyageId1">Schedule End Date</th>
							<th class="sorting" st-sort="portCode">Service</th>
							<th class="sorting" st-sort="portCode">Activity Type</th>
							<th class="sorting" st-sort="portCode">Status</th>
							<th class="sorting" st-sort="completiondate">Completion Date</th>
							<th class="text-center">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="actualVoyage in displayedCollection">
							<td class=""><label class="i-checks m-b-none"> <input
									type="checkbox" name="post[]"> <i></i>
							</label></td>
							<td class="">{{actualVoyage.vesselName}}</td>
							<td class="">{{actualVoyage.voyageId}}</td>
							<td class="sorting ">{{actualVoyage.scheduleStartDate}}</td>
							<td class="sorting ">{{actualVoyage.scheduleEndDate}}</td>
							<td class="sorting ">{{actualVoyage.sectorName}}</td>
							<td class="sorting ">{{actualVoyage.activityType}}</td>
							<td class="sorting" ng-if="actualVoyage.status=='Close'">Closed</td>
							<td class="sorting" ng-if="actualVoyage.status!='Close'">{{actualVoyage.status}}</td>
							<td class="sorting ">{{actualVoyage.completionDate}}</td>
							<td class=" td-actions text-center">
							<security:authorize access="hasRole('${form_code}_${view}')">
							<span> <i
									class="fa   fa-eye text-success text"
									data-ng-click="viewVoyage(actualVoyage)"></i>
							</span> </security:authorize></td>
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
