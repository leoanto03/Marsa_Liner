
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>

<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">

		<div class="panel-body">
			<form class="form-horizontal" name="Stackusageform" novalidate
				method="post">
				<div class="panel panel-default panel-default-list"
					st-table="displayedCollection" st-safe-src="rowCollection">
					<%@include file="/views/layout/panel-header.jsp"%>
					<div class="panel-body">
						<div class="table-responsive ">
							<table
								class="table table-striped b-t b-light table-hover dataTable no-footer">
								<thead class="dataTables-Main-Head">
									<tr>

										<th class="sorting width_12" st-sort="requestedId">Correction
											Departure id</th>
										<th class="sorting width_12" st-sort="id1">Correction
											Departure Date</th>
										<th class="sorting width_12" st-sort="id">Port</th>
										<th class="sorting width_12" st-sort="id">Port Sequence</th>
										<th class="sorting width_12" st-sort="id">Vessel</th>
										<th class="sorting width_12" st-sort="id">Voyage</th>
										<!-- <th class="sorting width_20" st-sort="status1">First
											Approval</th>
										<th class="sorting width_20" st-sort="status2">Second
											Approval</th> -->
											
											<th class="sorting width_12" st-sort="status2">	Approval</th>
											<th class="sorting width_12" st-sort="status2">Status</th>

										<th class="text-center">Action</th>
									</tr>
								</thead>
								<tbody ng-repeat="objGroupHeadItem in displayedCollection">
									<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
										<td class="sorting">{{objGroupHeadItem.requestedId}}</td>
										<td class="sorting">{{objGroupHeadItem.departureDate}}</td>
										<td class="sorting">{{objGroupHeadItem.port}}</td>
										<td class="sorting">{{objGroupHeadItem.portSeq}}</td>
										<td class="sorting">{{objGroupHeadItem.vesselName}}</td>
										<td class="sorting">{{objGroupHeadItem.voyageId}}</td>
										
										
										<!-- 
										<td class="sorting" ng-if="objGroupHeadItem.status1=='true'">Approved</td>
										<td class="sorting" ng-if="objGroupHeadItem.status1=='Level One Rejected'">Rejected</td>
										<td class="sorting" ng-if="objGroupHeadItem.status1=='false'">
										<button class="btn btn-success" type="button" tooltip="Approve1"  ng-if="userId == 'E582' || userId == 'E180' || userId == 'E367' || userId == 'E583'" ng-click="approve1(objGroupHeadItem.id)">Level One Approval</button>
										<button class="btn btn-success" type="button" tooltip="Approve1"   ng-click="approve2(objGroupHeadItem.id)">Level One Approval</button>
										</td>
										
										<td class="sorting" ng-if="objGroupHeadItem.status2 =='true' && objGroupHeadItem.status1=='true'">Approved</td>
										<td class="sorting" ng-if="objGroupHeadItem.status1=='false'">Pending For Level One Approval</td>
										<td class="sorting" ng-if="objGroupHeadItem.status2=='Level Two Rejected'">Rejected</td>
										<td class="sorting" ng-if="objGroupHeadItem.status1=='Level One Rejected' && objGroupHeadItem.status2 =='false'">Rejected</td>
										<td class="sorting" ng-if="objGroupHeadItem.status1=='true' && objGroupHeadItem.status2 =='false'">
										<button class="btn btn-success" type="button" tooltip="Approve2" ng-if="userId == 'E578' || userId == 'E108'" ng-click="approve2(objGroupHeadItem.id)">Level Two Approval</button>
										<button class="btn btn-success" type="button" tooltip="Approve2" ng-click="approve2(objGroupHeadItem.id)">Level Two Approval</button>
										</td>
										
										 -->
										 
										 <td class="sorting text-center" ng-if="objGroupHeadItem.status2 =='false' && objGroupHeadItem.status1=='false'"> 
										    <security:authorize access="hasRole('F3576_AU')">
										        <button class="btn btn-success" type="button" tooltip="Approve2" ng-click="approve2(objGroupHeadItem.id)">Approval</button>
										    </security:authorize>
										</td>										
										
										<td class="sorting text-center" ng-if="objGroupHeadItem.status2 =='false' && objGroupHeadItem.status1=='Level One Approved'"> 
										    <security:authorize access="hasRole('F3576_AU')">
										        <button class="btn btn-success" type="button" tooltip="Approve2" ng-click="approve2(objGroupHeadItem.id)">Approval</button>
										    </security:authorize>
										</td>
										
										<td class="sorting text-center" ng-if="objGroupHeadItem.status2 =='false' && objGroupHeadItem.status1=='true'"> 
										    <security:authorize access="hasRole('F3576_AU')">
										        <button class="btn btn-success" type="button" tooltip="Approve2" ng-click="approve2(objGroupHeadItem.id)">Approval</button>
										    </security:authorize>
										</td>
										<td class="sorting text-center" ng-if="objGroupHeadItem.status2 =='Level Two Approved' && objGroupHeadItem.status1=='Level One Approved'"> 
											<!-- <button class="btn btn-success" type="button" tooltip="Approve2" ng-if="userId == 'E578' || userId == 'E108' || userId == 'M001'" ng-click="approve2(objGroupHeadItem.id)">Approval</button> -->
										</td>
										<td class="sorting text-center" ng-if="objGroupHeadItem.status2 =='true' && objGroupHeadItem.status1=='true'"> 
											<!-- <button class="btn btn-success" type="button" tooltip="Approve2" ng-if="userId == 'E578' || userId == 'E108' || userId == 'M001'" ng-click="approve2(objGroupHeadItem.id)">Approval</button> -->
										</td>
										<td class="sorting text-center" ng-if="objGroupHeadItem.status2 =='false' && objGroupHeadItem.status1=='Level One Rejected'"> 
											<!-- <button class="btn btn-success" type="button" tooltip="Approve2" ng-if="userId == 'E578' || userId == 'E108' || userId == 'M001'" ng-click="approve2(objGroupHeadItem.id)">Approval</button> -->
										</td>
										<td class="sorting text-center" ng-if="objGroupHeadItem.status2 =='Level Two Rejected' && objGroupHeadItem.status1=='false'"> 
											<!-- <button class="btn btn-success" type="button" tooltip="Approve2" ng-if="userId == 'E578' || userId == 'E108' || userId == 'M001'" ng-click="approve2(objGroupHeadItem.id)">Approval</button> -->
										</td>
										<td class="sorting text-center" ng-if="objGroupHeadItem.status2 =='Level Two Rejected' && objGroupHeadItem.status1=='true'"> 
											<!-- <button class="btn btn-success" type="button" tooltip="Approve2" ng-if="userId == 'E578' || userId == 'E108' || userId == 'M001'" ng-click="approve2(objGroupHeadItem.id)">Approval</button> -->
										</td>
										
										
										<td class="sorting" ng-if="objGroupHeadItem.status2 =='true' && objGroupHeadItem.status1=='true'">Approved</td>
										<td class="sorting" ng-if="objGroupHeadItem.status2 =='false' && objGroupHeadItem.status1=='Rejected'">Rejected</td>
										<td class="sorting" ng-if="objGroupHeadItem.status2 =='Rejected' && objGroupHeadItem.status1=='Rejected'">Rejected</td>
										<td class="sorting" ng-if="objGroupHeadItem.status2 =='Rejected' && objGroupHeadItem.status1=='false'">Rejected</td>
										<td class="sorting" ng-if="objGroupHeadItem.status2 =='Rejected' && objGroupHeadItem.status1=='true'">Rejected</td>
										<td class="sorting" ng-if="objGroupHeadItem.status2 =='Level Two Rejected' && objGroupHeadItem.status1=='true'">Rejected</td>
										
										<td class="sorting" ng-if="objGroupHeadItem.status2 =='Level Two Rejected' && objGroupHeadItem.status1=='false'">Rejected</td>
										
										<td class="sorting" ng-if="objGroupHeadItem.status2 =='false' && objGroupHeadItem.status1=='Level One Rejected'">Rejected</td>
										<td class="sorting" ng-if="objGroupHeadItem.status2 =='Level Two Rejected' && objGroupHeadItem.status1=='Level One Rejected'">Rejected</td>
										<td class="sorting" ng-if="objGroupHeadItem.status2 =='false' && objGroupHeadItem.status1=='false'">Pending</td>
										
										
										<td class="sorting" ng-if="objGroupHeadItem.status2 =='false' && objGroupHeadItem.status1=='Level One Approved'">Pending</td>
										<td class="sorting" ng-if="objGroupHeadItem.status2 =='false' && objGroupHeadItem.status1=='true'">Pending</td>
										
										
										
										
										<td class=" td-actions text-center"><span> <i class="fa  fa-eye text-success text" data-ng-click="view(objGroupHeadItem.id)"></i></span> 
<!-- 												<span ng-if="objGroupHeadItem.status1 =='false' || objGroupHeadItem.status2 == 'false' || objGroupHeadItem.status1 == 'Level One Rejected' || objGroupHeadItem.status2 == 'Level Two Rejected'"><i class="fa fa-envelope text-success" data-ng-click="mail(objGroupHeadItem.id)"></i></span></td>
 -->
									</tr>
								</tbody>


							</table>


						</div>
						<table>
						</table>
						<footer class="panel-footer">
							<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
						</footer>

					</div>
				</div>

			</form>
		</div>
	</div>
</div>

<%-- <%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>
		<!-- </div> -->
		<div class="panel-body float-left padding-0">
			<div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
					<thead>
						<tr>
							<th class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
							</label></th>
							<th class="sorting width_10" st-sort="requestedId">Correction
								Departure id</th>
							<th class="sorting width_10" st-sort="requestedId">Correction
								Departure Date</th>
							<th class="sorting width_10" st-sort="requestedId">Port</th>
							<th class="sorting width_10" st-sort="requestedId">Port
								Sequence</th>
							<th class="sorting width_10" st-sort="requestedId">Vessel</th>
							<th class="sorting width_10" st-sort="requestedId">Voyage</th>
							<th class="sorting width_20" st-sort="status1">First
								Approval</th>
							<th class="sorting width_20" st-sort="status2">Second
								Approval</th>

							<th class="text-center">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objGroupHeadItem in displayedCollection">
							<td class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
							</label></td>
							<td class="sorting">{{objGroupHeadItem.requestedId}}</td>
							<td class="sorting">{{objGroupHeadItem.departureDate}}</td>
							<td class="sorting">{{objGroupHeadItem.port}}</td>
							<td class="sorting">{{objGroupHeadItem.portSeq}}</td>
							<td class="sorting">{{objGroupHeadItem.vesselName}}</td>
							<td class="sorting">{{objGroupHeadItem.voyageId}}</td>
							<td class="sorting" ng-if="objGroupHeadItem.status1=='true'">Approved</td>
							<td class="sorting" ng-if="objGroupHeadItem.status1=='false'"><button
									class="btn btn-success" type="button" tooltip="Approve1"
									ng-click="approve1(objGroupHeadItem.requestedId)">Level
									One Approval</button></td>
							<td class="sorting" ng-if="objGroupHeadItem.status1=='false'">Pending
								For Level One Approval</td>
							<td class="sorting"
								ng-if="objGroupHeadItem.status1=='true' && objGroupHeadItem.status2 =='false'"><button
									class="btn btn-success" type="button" tooltip="Approve2"
									ng-click="approve2(objGroupHeadItem.requestedId)">Level
									Two Approval</button></td>
							<td class="sorting" ng-if="objGroupHeadItem.status2 =='true'">Approved</td>

							<td class=" td-actions text-center"><span> <i
									class="fa  fa-eye text-success text"
									data-ng-click="view(objGroupHeadItem.requestedId)"></i>
							</span> <span> <i class="fa fa-envelope text-success"
									data-ng-click="mail(objGroupHeadItem.requestedId)"></i>
							</span></td>
						</tr>
					</tbody>

				</table>
			</div>
			<footer class="panel-footer panel-footer-list">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
		<!-- end widget content -->
	</div>
</div> --%>