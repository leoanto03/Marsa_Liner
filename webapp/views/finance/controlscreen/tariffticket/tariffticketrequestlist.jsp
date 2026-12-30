<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="bg-light lter b-b wrapper-md">
	<div class="row">
		<div class="col-sm-12 col-xs-12 col-md-12">
			<div class="panel panel-default panel-default-form ">
				<%@include file="/views/layout/panel-header-form.jsp" %>
			</div>
		</div>
	</div>
	<input type="hidden" value="${form_code}" id="form_code_id">
	<div class="wrapper-md">
		
		<!-- Header -->
		
		<div class="panel panel-default">
			<div class="panel-heading font-bold">Tariff Ticket Request</div>
			<div class="panel-body form-horizontal">
				<div class="row book-widget-row">

					<div class="col-md-4">
						<div class="form-group">
							<label class="col-md-4 control-label">Tariff Type</label>
							<div class="col-md-6">
								<selectivity list="tariffTypesList" property="searchObj.tariffType" id="tariff-type" name="tariff-type" data-ng-model="searchObj.tariffType"></selectivity>
							</div>
						</div>
					</div>

					<div class="col-md-4">
						<div class="form-group">
							<label class="col-md-4 control-label">Port</label>
							<div class="col-md-6">
								<selectivity list="portList" property="searchObj.port" id="port" name="port" data-ng-model="searchObj.port"></selectivity>
							</div>
						</div>
					</div>

					<div class="col-md-4">
						<div class="form-group">
							<label class="col-md-4 control-label">Status</label>
							<div class="col-md-6">
								<selectivity list="statusTypes" property="searchObj.status" id="status" name="status" data-ng-model="searchObj.status"></selectivity>
							</div>
						</div>
					</div>

				</div>
				<div align="center">
					<div class="row panel-body">
						<div class="col-md-12 ">
							<button class="btn btn-success" type="button" data-ng-click="search();">
								<i class="fa fa-search"></i> Search
							</button>
						</div>
					</div>
				</div>
			</div>
		</div>
		
		<!-- End of Header-->
		
		<!-- Table -->
		<div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="tariffTickets">
			<div class="panel-heading panel-heading-list padding-right-0 padding-left-0 float-left font-bold">
				<%@include file="/views/layout/panel-header-no-breadcrumb.jsp" %>
			</div>
			<div class="panel-body float-left padding-0">
				<div class="table-responsive ">
					<table class="table table-striped table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="width_1"><label class="i-checks m-b-none">
										<input type="checkbox" name="post[]"> <i></i>
									</label></th>
								<th class="sorting" st-sort="departureId">Ticket No</th>
								<th class="sorting" st-sort="departureId">Request By</th>
								<th class="sorting" st-sort="departureId">Subject</th>
								<th class="sorting" st-sort="vesselName1">Request Date</th>
								<th class="sorting" st-sort="voyageId1">Request Type</th>
								<th class="sorting" st-sort="voyageId">Approved By</th>
								<th class="sorting" st-sort="portCode">Status</th>
								<th class="sorting" st-sort="portCode">Closed Date</th>
								<th class="text-center">Action</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="ticketRequest in displayedCollection">
								<td class=""><label class="i-checks m-b-none"> <input type="checkbox" name="post[]">
										<i></i>
									</label></td>
								<td class="">{{ticketRequest.tariffTicketNo}}</td>
								<td class="">{{ticketRequest.requestBy}}</td>
								<td class="">{{ticketRequest.subject}}</td>
								<td class="sorting ">{{ticketRequest.requestDate.substring(0, ticketRequest.requestDate.indexOf('.'))}}</td>
								<td class="sorting ">{{ticketRequest.requestType}}</td>
								<td class="sorting ">{{ticketRequest.approvedBy}}</td>
								<td class="sorting ">{{ticketRequest.status}}</td>
								<td class="sorting ">{{ticketRequest.amendedDate.substring(0, ticketRequest.amendedDate.indexOf('.'))}}</td>
								<td class="td-actions text-center">
									<!-- ----- STATUS : SAVED -------->
									<span ng-if="ticketRequest.status == 'SAVED'">
										<i class="fa fa-pencil text-success text" data-ng-click="navigateTariffTicket(ticketRequest, 'edit')" data-toggle="tooltip" title="Edit"></i>
									</span>
									<security:authorize access="hasRole('${form_code}_${delete}')">
										<span ng-if="ticketRequest.status == 'SAVED' && (ticketRequest.requestBy == loggedInUser.username || userId == 'M001')">
											<i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteTariffTicket(ticketRequest.tariffTicketNo)"></i>
										</span>
									</security:authorize>
									<!-- ------ STATUS : SUBMITTED -------->
									<span ng-if="ticketRequest.status == 'SUBMITTED' && (userId == ticketRequest.approvedBy.substring(0, ticketRequest.approvedBy.indexOf('-')) || userId == 'M001')">
										<i class="fa fa-share text" data-ng-click="navigateTariffTicket(ticketRequest, 'approve')" data-toggle="tooltip" title="Approve"></i>
									</span>
									<span ng-if="ticketRequest.status == 'SUBMITTED' && !(userId == ticketRequest.approvedBy.substring(0, ticketRequest.approvedBy.indexOf('-')) || userId == 'M001')">
										<i class="fa fa-eye text" data-ng-click="navigateTariffTicket(ticketRequest, 'view')" data-toggle="tooltip" title="View"></i>
									</span>
									<security:authorize access="hasRole('${form_code}_${delete}')">
										<span ng-if="ticketRequest.status == 'SUBMITTED' && (ticketRequest.requestBy == loggedInUser.username || userId == 'M001')">
											<i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteTariffTicket(ticketRequest.tariffTicketNo)"></i>
										</span>
									</security:authorize>
									<!-- ------- STATUS : APPROVED --------->
									<span ng-if="ticketRequest.status == 'APPROVED' && userId == 'M001'">
										<i class="fa fa-share text" data-ng-click="navigateTariffTicket(ticketRequest, 'amend')" data-toggle="tooltip" title="Amend"></i>
									</span>
									<span ng-if="ticketRequest.status == 'APPROVED' && !(userId == 'M001')">
										<i class="fa fa-eye text" data-ng-click="navigateTariffTicket(ticketRequest, 'view')" data-toggle="tooltip" title="View"></i>
									</span>
									<!-- --------STATUS : AMENDED ------------>
									<span ng-if="ticketRequest.status == 'AMENDED'">
										<i class="fa fa-eye text" data-ng-click="navigateTariffTicket(ticketRequest, 'view')" data-toggle="tooltip" title="View"></i>
									</span>
								</td>
							</tr>
						</tbody>
					</table>
				</div>
				<footer class="panel-footer panel-footer-list">
					<%@include file="/views/layout/panel-footer-pagination-custom.jsp" %>
				</footer>
			</div>
		</div>
		<!-- End of Table -->
	</div>
</div>