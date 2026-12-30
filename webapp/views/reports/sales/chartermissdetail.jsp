<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollectionlist">
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel panel-default">

			<%@include file="/views/layout/panel-header.jsp"%>
			<form class="form-horizontal" novalidate>
				
			</form>
			

			<div class="panel-body float-left padding-0">

				<div class="table-responsive ">
					<table class="table table-striped table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="width_1"></th>
								<th class="sorting" st-sort="vesselid">Vessel</th>
								<th class="sorting" st-sort="sectorid">Service</th>
								<th class="sorting" st-sort="effcapacity">Effective Charter</th>
								<th class="sorting" st-sort="dailyhire">Daily Charter Hire</th>
								<th class="sorting" st-sort="revisehire">Revised Charter Hire</th>
								
								<th class="sorting" st-sort="noticedays">No.of.Days</th>
								<th class="sorting" st-sort="ewriamount">EWRI</th>
								<th class="text-center">Action</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="objBean in displayedCollection">
								<td></td>
								<td class="sorting ">{{objBean.vesselid}}</td>
								<td class="sorting ">{{objBean.sectorid}}</td>
								<td class="sorting ">{{objBean.effcapacity}}</td>
								<td class="sorting ">{{objBean.dailyhire}}</td>
								<td class="sorting ">{{objBean.revisehire}}</td>
								<td class="sorting ">{{objBean.noticedays}}</td>
								<td class="sorting ">{{objBean.ewriamount}}</td>
								
								<td><security:authorize
										access="hasRole('${form_code}_${modify}')">
										<span> <i class="fa  fa-pencil text-success text"
											data-ng-click="editRow(objBean.charterarrivalid,$index)"></i>
										</span>
									</security:authorize> <security:authorize access="hasRole('${form_code}_${delete}')">
										<span> <i class="fa fa-trash-o text-danger-dker text"
											data-ng-click="deleteRow(objBean.charterarrivalid,$index)"></i></span>
									</security:authorize></td>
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

</div>
