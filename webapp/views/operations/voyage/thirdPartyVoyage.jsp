<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="bg-light lter b-b wrapper-md">
	<div class="row">
		<div class="col-sm-12 col-xs-12 col-md-12">
		<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
			<!-- <ol class="breadcrumb padding-left-0">
				<li><a> Operations </a></li>
				<li><a>Voyage</a></li>
				<li><a>Third Party Voyage</a></li>
			</ol> -->
		</div>
	</div>
</div>
<input type="hidden" value="${form_code}" id="form_code_id">
<div class="wrapper-md">
	<div class="panel panel-default">
		<div class="panel-heading font-bold">Third Party Voyage</div>
		<div class="panel-body form-horizontal">
			<div class="row book-widget-row">
			<div class="col-sm-12 col-md-4 col-lg-4">
			<div class="form-group">
            <label class="col-md-3 control-label  vessel-text">Vessel</label>
            <div class="col-md-6" ">
	            <selectivity list="vesselList" property="voyageHeader.vesselCode" id="vessel_id"></selectivity>
            </div>
           </div>
           </div>
				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
						<div class="form-group">
							<label class="col-md-3 control-label">Voyage</label>
							<div class="col-md-6">
								<selectivity list="voyageList" property="voyageHeader.voyageId" id="voyage_id"></selectivity>
							</div>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12 col-md-4 col-lg-4">  
           <div class="form-group">
            <label class="col-md-4 control-label">Activity Type</label>
             <div class="col-md-6">
            <selectivity list="activityTypes" property="voyageHeader.activityCode" id="activity_id"></selectivity>
            </div>
           </div>
           </div>

			</div>
			<div align="center">
				<div class="row panel-body">
					<div class="col-md-12 ">
					 <security:authorize access="hasRole('${form_code}_${search}')">
						<button class="btn btn-success" type="button"
							data-ng-click="searchThirtPartyVoyage();">
							<i class="fa fa-search"></i> Search
						</button>
						</security:authorize>
					 	<security:authorize access="hasRole('${form_code}_${add}')">
						<button class="btn btn-primary" type="button"
							data-ng-click="copyVoyage();">
							<i class="fa fa-files-o"></i> Copy Voyage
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
							<th class="sorting" st-sort="portCode">Service</th>
							<th class="sorting" st-sort="departureId">Activity</th>
							<th class="sorting" st-sort="vesselName1">Schedule Start Date</th>
							<th class="sorting" st-sort="voyageId1">Schedule End Date</th>
							<th class="sorting" st-sort="voyageId">Vessel Operator</th>
							<th class="text-center">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="thirdPartyVoyage in displayedCollection">
							<td class=""><label class="i-checks m-b-none"> <input
									type="checkbox" name="post[]"> <i></i>
							</label></td>
							<td class="">{{thirdPartyVoyage.vesselName}}</td>
							<td class="">{{thirdPartyVoyage.voyageId}}</td>
								<td class="sorting ">{{thirdPartyVoyage.sectorName}}</td>
							<td class="">{{thirdPartyVoyage.activityName}}</td>
							<td class="sorting ">{{thirdPartyVoyage.schStartDate}}</td>
							<td class="sorting ">{{thirdPartyVoyage.schEndDate}}</td>
							<td class="sorting ">{{thirdPartyVoyage.vesselOperator}}</td>
							<td class=" td-actions text-center">
							 <security:authorize access="hasRole('${form_code}_${modify}')">
							<span> <i
									class="fa  fa-pencil text-success text"
									data-ng-click="editVoyage(thirdPartyVoyage)"></i>
							</span> 
							</security:authorize>
							 <security:authorize access="hasRole('${form_code}_${delete}')">
							<span> <i class="fa fa-trash-o text-danger-dker text"
									data-ng-click="deleteRow(thirdPartyVoyage.voyageId,$index)"></i>
							</span>
							</security:authorize>
							<security:authorize access="hasRole('${form_code}_${view}')">
							<span> <i
									class="fa   fa-eye text-success text"
									data-ng-click="viewVoyage(thirdPartyVoyage)"></i>
							</span>
							</security:authorize>
							<%-- <security:authorize access="hasRole('${form_code}_${loc_flag}')">
							<span> <i class="fa fa-refresh text-success"
									style="color: blue;" title="SyncVoyage" aria-hidden="true"
									data-ng-click="syncVoyage(thirdPartyVoyage.voyageId, $index)"></i>
							</span>
							</security:authorize> --%>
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
