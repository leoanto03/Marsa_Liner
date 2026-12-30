<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
.table>tbody>tr>td, .table>tfoot>tr>td {
	padding: 4px 10px;
}

.table>thead>tr>th {
	padding: 8px 10px 8px 10px;
}
#over:hover {     
    font-weight: 15px;
    color: red;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>
		<div class="panel-body padding-0" style="font-size: smaller;">
			<div class="form-body form-horizontal">
				<div class="row m-t-sm">
					<div class="col-sm-12 col-md-12 col-lg-11 ">
						<button class="btn btn-primary pull-right" type="button"
							data-ng-click="viewPOConfirmList();" style="margin-left: 16px;">Confirm List</button>
					</div>
				</div>
			</div>
			<div class="table-responsive ">
				<table
					class="table table-striped b-t b-light table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<!--   <th class="width_1"></th> -->
							<th class="sorting width_12 text-center" st-sort="bunkerConf">Bunker
								Conf No</th>
							<!--  <th class="sorting width_8 text-center" st-sort="supplierDate">SUPPLIER DATE</th> -->
							<th class="sorting width_12 text-center" st-sort="vessel">Vessel</th>
							<th class="sorting width_12 text-center" st-sort="voyage">Voyage</th>
							<th class="sorting width_12 text-center" st-sort="supplierName">Supplier</th>
							<th class="sorting width_12 text-center" st-sort="phySupplier">Physical Supplier</th>
							<th class="sorting width_10 text-center" st-sort="port">Location</th>
							<th class="sorting width_10 text-center" st-sort="feedbackMailDate">Date email sent</th>
							<th class="sorting width_10 text-center" st-sort="feedbackMailSentBy">Email Sent by</th>
							<th class="width_2 text-center">Action</th>
						</tr>
					</thead>
					<tbody>
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="(trIndex,objItem) in displayCollection"
							class="purchase_order_cls">
							<td class="width_5 text-center" ng-bind="objItem.bunkerConf"></td>
							<td class="width_4 text-center" ng-bind="objItem.vessel"></td>
							<td class="width_4 text-center" ng-bind="objItem.voyage"></td>
							<td class="width_4 text-center" ng-bind="objItem.supplierName"></td>
							<td class="width_4 text-center" ng-bind="objItem.phySupplier"></td>
							<td class="width_3 text-center" ng-bind="objItem.port"></td>
							<td class="width_3 text-center" ng-bind="objItem.feedbackMailDate"></td>
							<td class="width_3 text-center" ng-bind="objItem.feedbackMailSentBy"></td>
							<td class="td-actions text-center width_1">
								<security:authorize access="hasRole('${form_code}_${modify}')">
									<span data-ng-click="sendMailPOFeedback(objItem,objItem.purchaseOrderNo, objItem.vesselEmailID, $index)"
										title="Resend Feedback Mail" style="padding-right: 10px;"> <i class="fa fa-envelope-o" aria-hidden="true"></i>
									</span>
								</security:authorize>
							</td>
						</tr>

						<tr x-ng-show="showEmptyLabel">
							<td colspan="9">No Records Found</td>
						</tr>
					</tbody>
				</table>
			</div>
			<footer class="panel-footer">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
	</div>
</div>

<script type="text/ng-template" id="CancelPO">
<div class="modal-header">Are you to Cancel Purchase Order? </div>
		<div class="modal-footer">
			<button class="btn btn-info" type="button" ng-click="yesCancelPo()">Yes</button>
			<button class="btn btn-danger" ng-click="noCancelPO()">No</button>
		</div>
 </script>