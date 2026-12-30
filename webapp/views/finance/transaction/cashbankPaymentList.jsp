
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style>
.text-wrap{white-space:nowrap;}
.text-wrap-amtusd{  padding: 8px 5px 8px 5px !important;}

/* Action toolbar: even gaps and a bottom margin on every button, so a wrapped row
   lines up with the one above it instead of butting against the next control. */
.cbp-list-actions{padding-left:0;}
.cbp-list-actions > .btn{margin:0 6px 8px 0;vertical-align:top;}
.cbp-list-actions > .btn .badge{margin-left:6px;background:#fff;color:#8a6100;}


</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <div class="panel-heading panel-heading-list padding-right-0 padding-left-0">

   <%@include file="/views/layout/panel-header.jsp"%>
    <input type="hidden" value="${form_code}" id="form_code_id">
  </div><!-- /panel-heading -->
  <div class="col-md-12" style="font-size: 14px;padding: 0;color:red;">
		<br>
      <span> &nbsp;&nbsp;&nbsp; * By default, the list displays only the records for the CURRENT YEAR <b></b>.To view All records click <b>"View All Records"</b> button</span><br>
     </div> 
  <div class="panel panel-default">
		<div class="form-body form-horizontal">
			<div class="row m-t-sm">
				<div class="col-sm-12 col-md-3 col-lg-3 ">
						<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label  vessel-text">Payment No</label>
							<div class="col-md-6">
<!-- 								<selectivity list="rowCollection" property="paymentCode" id="paymentCode"></selectivity>
 -->
								<!-- <selectivity list="rowCollection" property="voucherNo" id="voucherNo"></selectivity> -->
							<div id="paymentCode" class="selectivity-input example-input selectivity-slot paymentCode" >
     <input type="text" class="input-sm selectivity-single-select-input" nextvalue="paymentCode"></div> 
						</div>
						</div>
					</fieldset>
					
				
				</div>
				
				<%--
				  Action toolbar. cbp-list-actions gives every button the same gap and
				  bottom margin, so the row wraps evenly instead of the last few buttons
				  hanging off on their own line with inconsistent spacing.
				--%>
				<div class="col-sm-12 col-md-9 col-lg-9 cbp-list-actions">

					<button class="btn btn-primary" type="button"
						data-ng-click="copyPayment();">
						Copy Payment
					</button>
					<security:authorize access="hasRole('${form_code}_${approve}')">
						<button class="btn btn-success" type="button"
							data-ng-click="reversePayment();">
							Reverse Payment
						</button>
					</security:authorize>
					<%-- Prepaid Expense hidden on request; prepaidExpenseAutoJV() is left in
					     the controller so this is a one-line restore.
					<button class="btn btn-success" type="button"
						data-ng-click="prepaidExpenseAutoJV();">
						Prepaid Expense
					</button>
					--%>
					<button class="btn btn-info" type="button"
						data-ng-click="getCBRcptListdraft();">
						View Draft Lists
					</button>
					<%--
					  Approval shortcuts. Each is rendered only for the user configured for
					  that level in cbp_approval_config, so a level 1 approver never sees the
					  final-approval button and vice versa. The count is what is actually
					  waiting on them.
					--%>
					<button class="btn btn-warning" type="button" ng-if="canApproveLevel1"
						data-ng-click="goToApprovalList(1);">
						First Level Approval Pending
						<span class="badge" ng-if="pendingLevel1 > 0">{{pendingLevel1}}</span>
					</button>
					<button class="btn btn-warning" type="button" ng-if="canApproveLevel2"
						data-ng-click="goToApprovalList(2);">
						Final Level Approval Pending
						<span class="badge" ng-if="pendingLevel2 > 0">{{pendingLevel2}}</span>
					</button>
					<a ng-href="#/transaction/{{cbpHdrTok || 'cashbankpaymenthdr'}}/manualAllocation"
						class="btn btn-info" role="button" data-ng-click="manualAllocation();">
						Manual Allocation
					</a>
					<button class="btn btn-info" type="button"
						data-ng-click="unallocatedAdvance();">
						Unallocated Advance
					</button>
					<button class="btn btn-info" type="button"
						data-ng-click="getCBPListAll();">
						View All Records
					</button>
					<%-- Petra Sync: one shared button for Cash and Bank Payment. Opens the full-screen Petra Sync page: the list of
					     every voucher eligible for Petra (posted, Neptune, not reversed) with its status. --%>
					<button class="btn btn-warning" type="button"
						data-ng-click="openPetraSync();">
						<i class="fa fa-refresh"></i> Petra Sync
					</button>
				</div>
			
								<div class="col-sm-12 col-md-12 col-lg-12">				
			
			<div class="col-sm-12 col-md-3 col-lg-3 ">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label  vessel-text">Find Payment No</label>
							<div class="col-md-6">
								<!-- <selectivity list="rowCollection" property="paymentCode" id="paymentCode"></selectivity>

								<selectivity list="rowCollection" property="voucherNo" id="voucherNo"></selectivity> -->
							<div id="paymentCodeno" class="selectivity-input example-input selectivity-slot paymentCodeno" >
     <input type="text" class="input-sm selectivity-single-select-input" nextvalue="paymentCodeno"></div> 
						</div>
						</div>
					</fieldset>
					</div>
					
									<div class="col-sm-12 col-md-9 col-lg-9 ">

					<button class="btn btn-primary" type="button"
						data-ng-click="getCBSearch();">
						Search
					</button>

					<!-- Payment Type Filter Dropdown -->
					<select class="form-control" style="display: inline-block; width: 150px; margin-left: 10px;"
						ng-model="paymentTypeFilter" ng-options="option.value as option.text for option in paymentTypeOptions">
					</select>

					<!-- Export Button -->
					<button class="btn btn-success" type="button" style="margin-left: 10px;"
						data-ng-click="exportPaymentListExcel();">
						<i class="fa fa-download"></i> Export
					</button>

					<a id="CBPaymentExportLink" style="display: none" ng-href="{{exportFileName}}" download="{{exportFileName}}"></a>
						</div>
						</div>
		</div>
		
	</div>
	
   <div class="table-responsive">
    <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid" aria-describedby="dt_basic_info">
     <thead class="dataTables-Main-Head">
      <tr role="row">
       <th class="width_1"></th>
       <th class="sorting width_10" st-sort="objCashBankPmtListItem.cbVoucherNo">Voucher No</th>
       <th class="sorting width_8" st-sort="objCashBankPmtListItem.cashbankPmtDate1">Voucher Dt</th>
       <th class="sorting width_8" st-sort="objCashBankPmtListItem.paymentType">Payment Type</th>
       <th class="sorting width_20" st-sort="objCashBankPmtListItem.accountName">{{cbpAcctLabel}}</th>
       <th class="sorting width_30" st-sort="objCashBankPmtListItem.narration">Narration</th>
       <th class="sorting width_10" st-sort="objCashBankPmtListItem.chequeNo">Chq No</th>
       <th class="sorting width_10 text-wrap" st-sort="objCashBankPmtListItem.bcAmountHdr">BC Amt</th>
       <th class="sorting width_10 text-wrap text-wrap-amtusd" st-sort="objCashBankPmtListItem.tcAmountHdr">TC Amt</th>
       <th class="sorting width_10 text-wrap" st-sort="objCashBankPmtListItem.createdBy">Created By</th>
       <th class="sorting width_10" st-sort="objCashBankPmtListItem.reversedFor">Reversed For</th>
       <th class="sorting width_10" st-sort="objCashBankPmtListItem.reversedBy">Reversed By</th>
       <th>Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objCashBankPmtListItem in displayedCollection">
       <td class="width_1" cs-select="objCashBankPmtListItem"></td>
<!--        <td class="width_20" ng-bind="objCashBankPmtListItem.cbVoucherNo"></td> -->
       <td><span ng-if="objCashBankPmtListItem.urIsView=='t'">
       <a ng-click="view(objCashBankPmtListItem.cbVoucherNo)">
		             <span tooltip="{{objCashBankPmtListItem.cbVoucherNo}}" class="tool-tip-span font-blue">{{objCashBankPmtListItem.cbVoucherNo}}</span>
		         </a></span>
		         <span ng-if="objCashBankPmtListItem.urIsView=='f'">
		         <span tooltip="{{objCashBankPmtListItem.cbVoucherNo}}" class="tool-tip-span">{{objCashBankPmtListItem.cbVoucherNo}}</span>
		         </span>
       </td>
       <td class="width_8" ng-bind="objCashBankPmtListItem.cashbankPmtDate"></td>
       <td class="width_8">
        <span tooltip="{{objCashBankPmtListItem.paymentType}}" class="tool-tip-span text-wrap" ng-bind="objCashBankPmtListItem.paymentType"></span>
       </td>
       <td class="width_20">
        <span tooltip="{{objCashBankPmtListItem.accountName}}" class="tool-tip-span" style="white-space: normal; word-break: break-word;" ng-bind="objCashBankPmtListItem.accountName"></span>
       </td>
       <td class="width_30" style="white-space: normal; word-break: break-word; min-width: 240px;" ng-bind="objCashBankPmtListItem.narration"></td>
       <td class="width_10" style="word-break: break-all;">
        <span tooltip="{{objCashBankPmtListItem.chequeNo}}" class="tool-tip-span" ng-bind="objCashBankPmtListItem.chequeNo"></span>
       </td>
       <td class="width_10  text-right" ng-bind="objCashBankPmtListItem.bcAmountHdr | number:2"></td>
       <td class="width_10  text-right" ng-bind="objCashBankPmtListItem.tcAmountHdr | number:2"></td>
       <td class="width_10 text-left" ng-bind="objCashBankPmtListItem.createdBy"></td>
       <td class="width_10">
        <a ng-if="objCashBankPmtListItem.reversedFor" ng-click="view(objCashBankPmtListItem.reversedFor)">
         <span tooltip="{{objCashBankPmtListItem.reversedFor}}" class="tool-tip-span font-blue">{{objCashBankPmtListItem.reversedFor}}</span></a>
       </td>
       <td class="width_10">
        <a ng-if="objCashBankPmtListItem.reversedBy" ng-click="view(objCashBankPmtListItem.reversedBy)">
         <span tooltip="{{objCashBankPmtListItem.reversedBy}}" class="tool-tip-span font-blue">{{objCashBankPmtListItem.reversedBy}}</span></a>
       </td>
       <!--   <td class="width_10  text-right" ng-bind="objCashBankPmtListItem.intercompanyJv"></td> -->
              
       <%-- Intercompany JV link column removed: it had no matching header (<th>), so it
            shifted the Action column and the attachment icon out of alignment.
            Kept here, commented, for reference. --%>
       <%--
       <td><a href="#/transaction/journalvoucher/view/{{objCashBankPmtListItem.intercompanyJv}}" target="_blank">
        <span tooltip="{{objCashBankPmtListItem.intercompanyJv}}" class="tool-tip-span font-blue">{{objCashBankPmtListItem.intercompanyJv}}</span></a></td>
       --%>
       <td class=" td-actions text-center" style="white-space: nowrap;">
       <a id="RPTExport" style="display: none" ng-href="{{fileName1}}" download="{{fileName}}"></a>
		 <span ng-if="objCashBankPmtListItem.fileexist==true"
		data-ng-click="downloadZip(objCashBankPmtListItem.cbVoucherNo)"
		id="{{objCashBankPmtListItem.cbVoucherNo}}" title="download"
		class="glyphicon glyphicon-download-alt"
		style="cursor: pointer; color: orange; margin-right: 10px;"></span>
		 <i class="fa fa-print" title="Print voucher"
		data-ng-click="printVoucher(objCashBankPmtListItem.cbVoucherNo)"
		style="cursor: pointer; color: #337ab7;"></i>
										
        <security:authorize access="hasRole('${form_code}_${modify}')">
       <!--  <span ng-if="objCashBankPmtListItem.urIsEdit=='true'">
          <i class="fa  fa-pencil text-success text" data-ng-click="editRowBtn(objCashBankPmtListItem.cbVoucherNo)"></i>
         </span> -->
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
        <!--  <span ng-if="objCashBankPmtListItem.urIsDelete=='true'">
          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objCashBankPmtListItem.cbVoucherNo)"></i>
         </span> -->
        </security:authorize>
       </td>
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

 <script type="text/ng-template" id="cbpaymentDeleteModal">

<div class="modal-header"> Are you sure to delete? </div>
<div class="row">
</div>
<div class="modal-footer">
	<button class="btn btn-info" type="button" ng-click="DeleteConfirm()">OK</button>
	<button class="btn btn-danger" ng-click="closeCBPDialog()">Cancel</button>
</div>
 </script>
