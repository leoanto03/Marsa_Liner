<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
.table>tbody>tr>td, .table>tfoot>tr>td {
	padding: 4px 10px;
}

.table>thead>tr>th {
	padding: 8px 10px 8px 10px;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayCollection" st-safe-src="rowCollection">
		<%--   <%@include file="/views/layout/panel-header.jsp"%>
 --%>
		<input type="hidden" value="F0130" id="form_code_id"> <input
			type="text" st-search=""
			class="form-control  input-sm p-tb-10 bg-white rounded padder"
			placeholder="Search" style="width: 226px; float: right;"> <br></br>
		<div class="panel-body padding-0" style="font-size: smaller;">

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
							<th class="sorting width_12 text-center" st-sort="barge">Barge</th>
							<th class="sorting width_10 text-center" st-sort="port">Location</th>
							<th class="sorting width_10 text-center" st-sort="feedbackMailDate">Date feedback submitted</th>
							<th class="sorting width_10 text-center" st-sort="captName">Feedback Submitted By</th>
							<th class="sorting width_10 text-center" st-sort="totalRating">Total Rating</th>
							<th class="sorting width_10 text-center" st-sort="averageRating">Average Rating</th>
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
							<td class="width_4 text-center" ng-bind="objItem.barge"></td>
							<td class="width_3 text-center" ng-bind="objItem.port"></td>
							<td class="width_3 text-center" ng-bind="objItem.feedbackMailDate"></td>
							<td class="width_3 text-center" ng-bind="objItem.captName"></td>
							<td class="width_3 text-center" ng-bind="objItem.totalRating"></td>
							<td class="width_3 text-center" ng-bind="objItem.averageRating"></td>
							<td class="td-actions text-center width_1">
									<span data-ng-click="deleteandReSendFeedbackButton(objItem,objItem.purchaseOrderNo, objItem.vesselEmailID, $index)"
										title="Delete and Resend Feedback" style="padding-right: 10px;"> <i class="fa fa-envelope-o" aria-hidden="true"></i>
									</span>
									<span ng-if="objItem.feedbackSubmitCount>0" data-ng-click="viewFeedback(objItem,$index)"
										title="View Feedback" style="padding-right: 10px;"> <i class="fa fa-info-circle" aria-hidden="true"></i>
									</span>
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
			<div class="form-actions">
				<div class="row">
					<div class="col-md-12">
						<button class="btn btn-danger" ng-click="cancelConfirm()"
							type="button">
							<i class="fa fa-close"></i> Cancel
						</button>
					</div>
				</div>
			</div>
		</div>
	</div>
</div>
 
 <script type="text/ng-template" id="resendFeedback">
<div>
<div class="padding-0">
 <div class="panel panel-default padding-0">
  <div class="panel-body" style="font-size: 17px;font-weight: bold;">
   <div  style="text-align: center;">Do you want to proceed deleting the feedback and resent the link?</div>
   <div class="model-footer" style="text-align: center;border-top: -1px solid #e5e5e5;padding: 6px;">
    <div class="row">
     <div class="col-md-12">
      <button style="width: 10em;height: 38px;margin-top: 40px;margin-inline-start: -23px;margin-right: 175px; class="btn btn-success" type="Request" class="btn btn-success" data-ng-click="deleteandReSendFeedback()" >
       <i class="fa fa-check"></i>
      Yes
      </button>
      <button class="btn btn-danger" style="width: 10em;height: 38px;margin-top: 40px;margin-inline-start: 0px;margin-right: -48px;type="reset" class="btn btn-success"  data-ng-click="closePopup()">
       <i class="fa fa-close"></i>
       No
      </button>
     </div>
    </div>
   </div>
  </div>
 </div>
</div>
</div>
</script>