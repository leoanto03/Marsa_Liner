<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
.text-wrap {
	white-space: nowrap;
}

.text-wrap-amtusd {
	padding: 8px 5px 8px 5px !important;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
		 
		<div class="panel-heading panel-heading-list padding-right-0 padding-left-0">
			
             <%@include file="/views/layout/panel-header.jsp"%>
			
			<input type="hidden" value="${form_code}" id="form_code_id">
		</div>
		<!-- /panel-heading -->
		<div class="panel panel-default">
			<div class="form-body form-horizontal">
				<div class="row m-t-sm">
					<div class="col-sm-12 col-md-3 col-lg-3 ">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label  vessel-text">Receipt
									No</label>
								<div class="col-md-7">
									<div id="receiptCode"
										class="selectivity-input example-input selectivity-slot receiptCode">
										<input type="text"
											class="input-sm selectivity-single-select-input"
											nextvalue="validFromDate">
									</div>
								</div>

							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-9 col-lg-9 ">


						<button class="btn btn-primary" type="button"
							data-ng-click="copyReceipt(receiptCode);">Copy Receipt</button>

						<security:authorize access="hasRole('${form_code}_${approve}')">
							<button class="btn btn-success" type="button"
								data-ng-click="reverseReceipt(receiptCode);">Reverse
								Receipt</button>


						</security:authorize>
						<button class="btn btn-info" type="button"
							data-ng-click="invoiceAllocation(receiptCode);">Invoice
							Allocation</button>

						<button class="btn btn-info" type="button"
							data-ng-click="proformaInvoiceAllocation(receiptCode);">Proforma
							Invoice Allocation</button>

						<button class="btn btn-info" type="button"
							data-ng-click="getCBRcptListdraft();">View Draft Lists</button>

						<button class="btn btn-info" type="button"
							data-ng-click="getCBRAll();">View All Records</button>

					</div>
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-12 col-md-3 col-lg-3">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label  vessel-text">Find
										Receipt No</label>
									<div class="col-md-7">
										<div id="receiptCodeno"
											class="selectivity-input example-input selectivity-slot receiptCodeno">
											<input type="text"
												class="input-sm selectivity-single-select-input"
												nextvalue="validFromDate">
										</div>
									</div>

								</div>
							</fieldset>
						</div>
						
						<div class="col-sm-12 col-md-9 col-lg-1">

							<button class="btn btn-primary" type="button"
								data-ng-click="getCBRSearch();">Search</button>
						</div>
						
						<div class="col-sm-12 col-md-4 col-lg-3">
								<fieldset>
									<div class="form-group">
             							<label for="inputPassword" class="control-label col-md-5">From Date
             							<span style="color: red;">*</span></label>
            								<div class="col-md-7">
             									<div class="input-group input-append date" id="cbr_fromDate">
                									<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
                									ng-model="cbrcptObj.fromDate" name="fromDate" id="fromDate">
		           									 <span class="input-group-addon add-on">
                        								<span class="glyphicon glyphicon-calendar"></span>
                    								 </span>
        									     </div>
            								</div>
           							</div>
								</fieldset>
							</div>
							<div class="col-sm-12 col-md-4 col-lg-3">
								<fieldset>
									<div class="form-group">
             							<label for="inputPassword" class="control-label col-md-5">To Date
             							<span style="color: red;">*</span></label>
            								<div class="col-md-7">
             									<div class="input-group input-append date" id="cbr_toDate">
                									<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
                									ng-model="cbrcptObj.toDate" name="toDate" id="toDate">
		           									 <span class="input-group-addon add-on">
                        								<span class="glyphicon glyphicon-calendar"></span>
                    								 </span>
        									     </div>
            								</div>
           							</div>
           					</fieldset>
						</div>

						<div class="col-sm-12 col-md-9 col-lg-2 ">
								<button class="btn btn-primary" ng-click="cbrReportExcel()">
           							<a id="CBRReport" stype="display:none" href="filePath/CBRAgewiseExcelReport.xlsx" 
           							download="CBRAgewiseExcelReport.xlsx"></a>
            								Export Excel
           							</button>
						</div> 
					</div>
				</div>

			</div>
			<div style="font-size: 14px; padding: 0; color: red;">
			<span> &nbsp;&nbsp;&nbsp; *By default, the list displays only the records for the CURRENT YEAR <b></b> records.To view All records click <b></b>"View All Records"</b> button</span><br> 
			<br>
		</div>
		
			
			<div class="table-responsive">
				<table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid" aria-describedby="dt_basic_info">
					<thead class="dataTables-Main-Head">
						<tr role="row">
							<th class="width_1"></th>
							<th class="sorting width_10"
								st-sort="objCashBankRCptListItem.voucherNo">Voucher No</th>
							<th class="sorting width_10"
								st-sort="objCashBankRCptListItem.cbReceiptDate1">Voucher Dt</th>
							<th class="sorting width_10"
								st-sort="objCashBankRCptListItem.paymentMode">Payment Type</th>
							<th class="sorting width_10"
								st-sort="objCashBankRCptListItem.accountName">{{cbrAcctLabel}}</th>
							<th class="sorting width_10"
								st-sort="objCashBankRCptListItem.receivedFrom">Received From</th>
							<th class="sorting width_10"
								st-sort="objCashBankRCptListItem.narration">Narration</th>
							<th class="sorting width_10"
								st-sort="objCashBankRCptListItem.chequeNO">Chq No</th>
							<th class="sorting width_10"
								st-sort="objCashBankRCptListItem.bcAmountHdr">BC Amt</th>
							<th class="sorting width_10"
								st-sort="objCashBankRCptListItem.tcAmountHdr">TC Amt</th>
							<th class="sorting width_10"
								st-sort="objCashBankRCptListItem.createdBy">Created By</th>
							<th class="sorting width_10"
								st-sort="objCashBankRCptListItem.reversedFor">Reversed For</th>
							<th class="sorting width_10"
								st-sort="objCashBankRCptListItem.reversedBy">Reversed By</th>
							<th>Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objCashBankRCptListItem in displayedCollection">
							<td class="width_1" cs-select="objCashBankRCptListItem"></td>
							<td class="width_10"><span
								ng-if="objCashBankRCptListItem.urIsView=='t'"> <a
									ng-href="#/transaction/{{cbrTok || 'cashbankreceipt'}}/view/{{objCashBankRCptListItem.voucherNo}}">
										<span tooltip="{{objCashBankRCptListItem.voucherNo}}"
										class="tool-tip-span font-blue"
										ng-bind="objCashBankRCptListItem.voucherNo"> </span>
								</a></span> <span ng-if="objCashBankRCptListItem.urIsView=='f'"> <span
									tooltip="{{objCashBankRCptListItem.voucherNo}}"
									class="tool-tip-span"
									ng-bind="objCashBankRCptListItem.voucherNo"> </span>
							</span></td>
							<td class="width_10"
								ng-bind="objCashBankRCptListItem.cbReceiptDate"></td>
							<td class="width_10" ng-bind="objCashBankRCptListItem.paymentMode == 'B' ? 'Bank' : (objCashBankRCptListItem.paymentMode == 'C' ? 'Cash' : objCashBankRCptListItem.paymentMode)"></td>
							<td class="width_10"><span
								tooltip="{{objCashBankRCptListItem.accountName}}"
								class="tool-tip-span text-wrap"
								ng-bind="objCashBankRCptListItem.accountName"></span></td>
							<td class="width_10" ng-bind="objCashBankRCptListItem.receivedFrom"></td>
							<td class="width_10" style="white-space: normal; word-break: break-word; max-width: 250px;" ng-bind="objCashBankRCptListItem.narration"></td>
							<td class="width_10" ng-bind="objCashBankRCptListItem.chequeNO"></td>
							<td class="width_10" ng-bind="objCashBankRCptListItem.bcAmountHdr | number:2"></td>
							<td class="width_10" ng-bind="objCashBankRCptListItem.tcAmountHdr | number:2"></td>
							<td class="width_10" ng-bind="objCashBankRCptListItem.createdBy"></td>
							<td class="width_10" ng-bind="objCashBankRCptListItem.reversedFor"></td>
							<td class="width_10" ng-bind="objCashBankRCptListItem.reversedBy"></td>
							<td class="width_10 td-actions text-center" style="white-space: nowrap;"><span
								data-ng-click="print(objCashBankRCptListItem.voucherNo)"
								id="{{objCashBankRCptListItem.voucherNo}}" title="Print"
								class=" glyphicon glyphicon-print "
								style="cursor: pointer; color: gray;"></span> 
								
								<a id="RPTExport" style="display: none" ng-href="{{fileName1}}" download="{{fileName}}"></a>
							<!-- 	<a id="RPTExport" style="display: none" ng-href="filePathSales/{{fileName}}" download="{{fileName}}">Click</a>  -->
								
								<span ng-if="objCashBankRCptListItem.fileexist==true" data-ng-click="downloadZip(objCashBankRCptListItem.voucherNo)" id="{{objCashBankRCptListItem.voucherNo}}" title="download"
								class="glyphicon glyphicon-download-alt"
								style="cursor: pointer; color: orange;"></span>
								 <security:authorize
									access="hasRole('${form_code}_${modify}')">
									<!--  <span ng-if="objCashBankRCptListItem.urIsEdit=='true'">  <i class="fa  fa-pencil text-success text" data-ng-click="editRowBtn(objCashBankRCptListItem.voucherNo)" tooltip="Edit"></i>
                                           </span> -->
        
								</security:authorize> 
								<security:authorize access="hasRole('${form_code}_${delete}')">
									<!--   <span ng-if="objCashBankRCptListItem.urIsDelete=='true'"> <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteCBRcptRow(objCashBankRCptListItem.voucherNo)" tooltip="Delete"></i>
                                           </span> -->
       
								</security:authorize></td>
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
<script type="text/ng-template" id="cbReceiptDeleteModal">

<div class="modal-header"> Are you sure to delete? </div>
<div class="row">
</div>
<div class="modal-footer">
	<button class="btn btn-info" type="button" ng-click="DeleteConfirm()">OK</button>
	<button class="btn btn-danger" ng-click="closeCBRcptDialog()">Cancel</button>
</div>
 </script>