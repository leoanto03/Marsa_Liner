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
							data-ng-click="viewPOConfirmList();" style="margin-left: 16px;">Confirmed List</button>
						<button id="exportXl" class="btn btn-primary pull-right"
							data-ng-click="Export()" type="button">
							<i class="fa fa-print"></i>  Download PO
						</button>
						<a id="tbExcelExport" style="display: none"
							ng-href={{poQuantityDetails.filePath}}
							download={{poQuantityDetails.fileName}}></a>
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
								Conf</th>
							<th class="sorting width_12 text-center" st-sort="supplierName">Supplier</th>
							<!--  <th class="sorting width_8 text-center" st-sort="supplierDate">SUPPLIER DATE</th> -->
							<th class="sorting width_12 text-center" st-sort="vessel">Vessel</th>
							<th class="sorting width_12 text-center" st-sort="voyage">Voyage</th>
							<th class="sorting width_10 text-center" st-sort="port">Port</th>
							<th class="sorting width_10 text-center" st-sort="quantityNomin">Nominated Quantity</th>
							<th class="sorting width_10 text-center" st-sort="quantityNew">Delivered Quantity</th>
							<th class="sorting width_10 text-center" st-sort="invocieNo">Invoice No</th>
							<th class="sorting width_5 text-center" st-sort="feedbackMailCount">Feedback Sent</th>
							<th class="sorting width_5 text-center" st-sort="feedbackSubmitCount">Feedback Status</th>
							<!-- <th class="sorting width_2 text-center" st-sort="foQty">FO
								Qty</th>
							<th class="sorting width_2 text-center" st-sort="hsfoQty">HSFO
								Qty</th>
							<th class="sorting width_2 text-center" st-sort="vlsfoQty">VLSFO
								Qty</th>
							<th class="sorting width_2 text-center" st-sort="goQty">GO
								Qty</th>
							<th class="sorting width_2 text-center" st-sort="lsgoQty">LSMGO
								Qty</th>
							<th class="sorting width_2 text-center" st-sort="foPrice">FO
								Price</th>
							<th class="sorting width_2 text-center" st-sort="goPrice">GO
								Price</th>
							<th class="sorting width_2 text-center" st-sort="foValue">FO
								Value</th>
							<th class="sorting width_2 text-center" st-sort="hsfoValue">HSFO
								Value</th>
							<th class="sorting width_2 text-center" st-sort="vlsfoValue">VLSFO
								Value</th>
							<th class="sorting width_2 text-center" st-sort="goValue">GO
								Value</th>
							<th class="sorting width_2 text-center" st-sort="lsgoValue">LSMGO
								Value</th>

							<th class="sorting width_2 text-center" st-sort="totalBargingFee">Barging
								Fees</th>
							<th class="sorting width_4 text-center"
								st-sort="totalBunkerValue">Tot. Bunker Value</th>
							<th class="sorting width_4 text-center" st-sort="remarks">Remarks</th>
							<th class="sorting width_4 text-center" st-sort="verifyRemarks">Verify
								Remarks</th>
							<th class="sorting width_4 text-center" st-sort="verifyFlag">Verify
								Flag</th> -->

							<th class="width_2 text-center">Action</th>
						</tr>
					</thead>
					<tbody>
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="(trIndex,objItem) in displayCollection"
							class="purchase_order_cls">
							<!-- <td class="width_1 text-center">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="selectedTypes[]" ng-checked="selection.indexOf(objItem.bunkerConf) > -1" value="{{objItem.bunkerConf}}"
          ng-click="toggleSelection(objItem.bunkerConf)" class="bulk-delete">
         <i></i>
        </label>
       </td>  -->
							<td class="width_5 text-center">
								<a ng-click="viewPurchase(objItem.purchaseOrderNo)"> <span
									tooltip="{{objItem.bunkerConf}}"
									class="tool-tip-span font-blue">{{objItem.bunkerConf}}</span>
								</a>
								<i class="fa fa-plus" id="over" aria-hidden="true" style="color: red; margin-left: 10px;" ng-click="viewPODetails(objItem)"></i>
							</td>
							<td class="width_4 text-center" ng-bind="objItem.supplierName"></td>
							<td class="width_4 text-center" ng-bind="objItem.vessel"></td>
							<!-- <td class="width_8 text-center">{{objItem.supplierDate}}</td> -->
							<td class="width_4 text-center" ng-bind="objItem.voyage"></td>
							<td class="width_3 text-center" ng-bind="objItem.port"></td>
							<td class="width_3 text-center" ng-bind="objItem.quantityNomin | number:2"></td>
							<td class="width_3 text-center" ng-bind="objItem.quantityNew | number:2"></td>
							<td class="width_3 text-center" ng-bind="objItem.remarks"></td>
							<td ng-if="objItem.feedbackMailCount==0" class="width_4 text-left">N</td>
							<td ng-if="objItem.feedbackMailCount>0" class="width_4 text-left">Y</td>
							<td ng-if="objItem.feedbackSubmitCount==0" class="width_4 text-left">N</td>
							<td ng-if="objItem.feedbackSubmitCount>0" class="width_4 text-left">Y</td>
							<!-- <td class="width_2 text-right"
								ng-bind="objItem.foQty  | number : 4"></td>
							<td class="width_2 text-right"
								ng-bind="objItem.hsfoQty  | number : 4"></td>
							<td class="width_2 text-right"
								ng-bind="objItem.vlsfoQty  | number : 4"></td>
							<td class="width_2 text-right"
								ng-bind="objItem.goQty  | number : 4"></td>
							<td class="width_2 text-right"
								ng-bind="objItem.lsgoQty | number : 4"></td>
							<td class="width_2 text-right"
								ng-bind="objItem.foPrice  | number : 2"></td>
							<td class="width_2 text-right"
								ng-bind="objItem.goPrice  | number : 2"></td>
							<td class="width_2 text-right"
								ng-bind="objItem.foValue  | number : 2"></td>
							<td class="width_2 text-right"
								ng-bind="objItem.hsfoValue  | number : 2"></td>
							<td class="width_2 text-right"
								ng-bind="objItem.vlsfoValue  | number : 2"></td>
							<td class="width_2 text-right"
								ng-bind="objItem.goValue  | number : 2"></td>
							<td class="width_2 text-right"
								ng-bind="objItem.lsgoValue  | number : 2"></td>

							<td class="width_2 text-right"
								ng-bind="objItem.totalBargingFee  | number : 2"></td>
							<td class="width_4 text-right"
								ng-bind="objItem.totalBunkerValue  | number : 2"></td>
							<td class="width_4 text-left" ng-bind="objItem.remarks"></td>
							<td class="width_4 text-left"><span
								ng-if="objItem.verifyRemarks!=null"
								ng-bind="objItem.verifyRemarks"></span> <input type="text"
								class="form-control input-sm"
								ng-if="objItem.verifyRemarks==null" id="remarks{{trIndex}}" />
							</td>
							<td class="width_4 text-center">
								<button class="btn btn-success"
									ng-if="objItem.verifyRemarks==null"
									ng-click="verify(objItem,trIndex)">Verify</button> <i
								class="glyphicon glyphicon-remove-sign text-danger-dker text"
								ng-if="objItem.verifyRemarks=='BUNKER CANCELLED'"></i> <i
								class="glyphicon glyphicon-ok-sign text-success text"
								ng-if="objItem.verifyRemarks!='BUNKER CANCELLED'&& objItem.verifyFlag=='Y'"></i>
							</td> -->

							<td class="td-actions text-center width_1"><security:authorize
									access="hasRole('${form_code}_${modify}')">
									<span class="edit-button padding-right-5"
										data-ng-click="editPurchase(objItem.purchaseOrderNo,objItem.eStatus)"
										tooltip="Edit Row"> <i
										class="fa  fa-pencil text-success text"></i>
									</span>
									<span data-ng-click="sendMailPOFeedback(objItem,objItem.purchaseOrderNo, objItem.vesselEmailID, $index)"
										title="Send Feedback Mail" style="padding-right: 10px;"> <i class="fa fa-envelope-o" aria-hidden="true"></i>
									</span>
									<span ng-if="objItem.feedbackSubmitCount>0" data-ng-click="viewFeedback(objItem,$index)"
										title="View Feedback" style="padding-right: 10px;"> <i class="fa fa-info-circle" aria-hidden="true"></i>
									</span>
								</security:authorize> <security:authorize access="hasRole('${form_code}_${delete}')">
									<span class="delete-button" ng-if="objItem.verifyFlag==null"
										data-ng-click="cancelPO(objItem.purchaseOrderNo,objItem.bunkerConf,$index,objItem.eStatus)"
										title="Cancel PO"> <i
										class="fa fa-close text-danger-dker text"></i>
									</span>
									<span class="delete-button"
										ng-if="objItem.verifyRemarks!='BUNKER CANCELLED' && objItem.verifyFlag=='Y'"
										data-ng-click="cancelPO(objItem.purchaseOrderNo,objItem.bunkerConf,$index,objItem.eStatus)"
										title="Cancel PO"> <i
										class="fa fa-close text-danger-dker text"></i>
									</span>
								</security:authorize></td>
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
<div class="modal-header text-center">Are you sure to cancel purchase order - {{bunkerConfID}}? </div>
		<div class="modal-footer">
			<button class="btn btn-info" type="button" ng-click="yesCancelPo()">Yes</button>
			<button class="btn btn-danger" ng-click="noCancelPO()">No</button>
		</div>
 </script>