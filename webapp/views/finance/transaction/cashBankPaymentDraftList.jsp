<%--
  Cash Bank Payment - draft list.

  For the Cash Payment and Bank Payment modules this list is also the approval screen.
  Each row carries canApproveLevel1 / canApproveLevel2, computed on the server from
  cbp_approval_config for the logged-in user, so the level 1 action appears only for that
  module's level 1 approver and the level 2 action only for the final approver. The buttons
  are a convenience - the DAO re-checks the user before it acts on anything.
--%>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style>
.text-wrap{white-space:nowrap;}
.text-wrap-amtusd{  padding: 8px 5px 8px 5px !important;}

/* Approval status chip in the list */
.cbp-stage-label{white-space:nowrap;font-size:11px;font-weight:600;padding:4px 8px;}
.cbp-draft-link{cursor:pointer;font-weight:600;text-decoration:underline;}

/* Approval filter bar */
.cbp-filter-bar{padding:8px 12px;border-bottom:1px solid #e0e0e0;background:#fafafa;}
.cbp-filter-bar label{font-weight:600;margin-right:8px;margin-bottom:0;line-height:30px;}
.cbp-filter-bar .form-control{display:inline-block;width:auto;min-width:190px;}
.cbp-filter-count{margin-left:12px;color:#777;line-height:30px;}

/* --- Approval dialog -------------------------------------------------------------
   Deliberately thin. The dialog body reuses the app's own form/panel/table classes so it
   reads like the View screen; the only rules here are the ones ngDialog cannot give us:
   a stronger backdrop, the lifted panel, and read-only value text. */

/* Dim the page hard and lift the dialog off it, so the popup is clearly the active thing.
   ngDialog's stock overlay is rgba(0,0,0,.4), which barely separates the two.

   The z-index pair matters: vendor ngDialog.css gives .ngdialog-overlay position:fixed but
   leaves .ngdialog-content unpositioned, so the overlay paints OVER the dialog and washes
   its contents out. Barely visible at .4, obvious once the backdrop is darkened. Position
   the content and order the two explicitly. */
.cbp-approval-ngdialog .ngdialog-overlay{background:rgba(0,0,0,.7);z-index:1;}
.cbp-approval-ngdialog .ngdialog-content{position:relative;z-index:2;
         width:98% !important;max-width:1600px !important;
         margin:0 auto !important;padding:0 !important;background:#fff;border-radius:2px;
         box-shadow:0 24px 70px rgba(0,0,0,.55),0 0 0 1px rgba(255,255,255,.65);}

/* theme-plain reserves 160px top and bottom; reclaim it so the dialog can run taller. */
.ngdialog.ngdialog-theme-plain.cbp-approval-ngdialog{padding-top:24px;padding-bottom:24px;}

.cbp-approval-dialog .panel{margin-bottom:0;}
.cbp-approval-dialog .panel-body{min-height:420px;max-height:80vh;overflow-y:auto;}
.cbp-approval-dialog .cbp-dlg-actions{padding:10px 15px;background:#f6f8f8;border-top:1px solid #edf1f2;}
.cbp-approval-dialog .cbp-dlg-actions .form-actions{margin:0;padding:0;border:0;text-align:right;}

/* Read-only values, styled like the borderless disabled inputs on the View screen. */
.cbp-approval-dialog .form-control-static{padding-top:6px;padding-bottom:0;min-height:28px;
         font-size:13px;color:#333;word-break:break-word;}
.cbp-approval-dialog .control-label{font-size:12px;color:#5b6b7b;padding-top:6px;}
.cbp-val-strong{font-weight:700;}
.cbp-val-amt{font-weight:700;}
.cbp-dim{color:#98a4b0;font-style:italic;}
.cbp-file{display:block;}
.cbp-file a{color:green;}

/* Voyage / vessel / service strip under the line it belongs to. */
.cbp-subrow > td{background:#f7fafc !important;border-top:0 !important;padding-top:2px !important;
         padding-bottom:6px !important;font-size:11px;color:#5b6b7b;}
.cbp-subrow b{color:#7b8794;font-weight:600;margin-right:4px;}
.cbp-subrow span{margin-right:22px;white-space:nowrap;}

.cbp-sub-title{font-size:12px;font-weight:700;color:#5b6b7b;text-transform:uppercase;letter-spacing:.5px;margin:14px 0 6px;}
.cbp-total-box{display:inline-block;min-width:110px;padding:4px 8px;background:#fff;
         border:1px solid #ddd;border-radius:2px;font-weight:700;text-align:right;}

.cbp-note{padding:8px 12px;margin-bottom:10px;border-radius:2px;font-size:12px;}
.cbp-note-ok{background:#eaf6ec;border:1px solid #cfe8d4;color:#2d6a39;}
.cbp-note-bad{background:#fdecea;border:1px solid #f5c6c2;color:#a33227;}
.cbp-note-warn{background:#fff8e6;border:1px solid #f2e0a8;color:#8a6100;}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <div class="panel-heading panel-heading-list padding-right-0 padding-left-0">

   <%@include file="/views/layout/panel-header.jsp"%>
    <input type="hidden" value="${form_code}" id="form_code_id">
  </div><!-- /panel-heading -->
  <div class="panel panel-default">

  <%-- Approval status filter. Purely client side - the list is already fetched whole. --%>
  <div class="cbp-filter-bar" ng-if="approvalEnabled">
   <label for="cbpApprovalFilter">Approval Status</label>
   <select id="cbpApprovalFilter" class="form-control input-sm"
           ng-model="$parent.approvalFilter" ng-change="applyApprovalFilter()"
           ng-options="opt.value as opt.label for opt in approvalFilterOptions"></select>
   <span class="cbp-filter-count">
    Showing {{rowCollection.length}} of {{allDraftRows.length}}
   </span>
  </div>

  <div class="panel-body" st-table="displayedCollection" st-safe-src="rowCollection">
   <div class="table-responsive">
    <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid" aria-describedby="dt_basic_info">
     <thead class="dataTables-Main-Head">
      <tr role="row">
       <th class="width_1"></th>
       <th class="sorting width_15" st-sort="objCashBankPmtListItem.cbVoucherNo">Voucher No</th>
       <th class="sorting width_10" st-sort="objCashBankPmtListItem.cashbankPmtDate">Voucher Dt</th>
       <th class="sorting width_30" st-sort="objCashBankPmtListItem.accountName">Bank Account Name</th>
       <th class="sorting width_30" st-sort="objCashBankPmtListItem.accountName">Narration</th>
       <th class="sorting width_10 text-wrap" st-sort="objCashBankPmtListItem.bcAmountHdr">BC Amt</th>
       <th class="sorting width_10 text-wrap text-wrap-amtusd" st-sort="objCashBankPmtListItem.tcAmountHdr">TC Amt</th>
       <th class="sorting width_10" st-sort="objCashBankPmtListItem.approvalStage" ng-if="approvalEnabled">Approval Status</th>
       <th>Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objCashBankPmtListItem in displayedCollection">
       <td class="width_1" cs-select="objCashBankPmtListItem"></td>
<!--        <td class="width_20" ng-bind="objCashBankPmtListItem.cbVoucherNo"></td> -->
       <%-- The voucher number is a second way into the approval popup, alongside the
            action icons - approvers reach for the number first. --%>
       <td class="width_15">
        <a class="cbp-draft-link" ng-if="approvalEnabled"
           data-ng-click="openDraftRow(objCashBankPmtListItem)"
           tooltip="Open for approval">{{objCashBankPmtListItem.draftNo}}</a>
        <span ng-if="!approvalEnabled">{{objCashBankPmtListItem.draftNo}}</span>
       </td>
       <td class="width_15" ng-bind="objCashBankPmtListItem.cashbankPmtDate"></td>
       <td class="width_15">
        <span tooltip="{{objCashBankPmtListItem.accountName}}" class="tool-tip-span text-wrap" ng-bind="objCashBankPmtListItem.accountName"></span>
       </td>
       <td class="width_15">
        <span tooltip="{{objCashBankPmtListItem.narration}}" class="tool-tip-span text-wrap" ng-bind="objCashBankPmtListItem.narration"></span>
       </td>
       <td class="width_10  text-right" ng-bind="objCashBankPmtListItem.bcAmountHdr"></td>
       <td class="width_10  text-right" ng-bind="objCashBankPmtListItem.tcAmountHdr"></td>
       <td class="width_10 text-center" ng-if="approvalEnabled">
        <span class="label cbp-stage-label"
              ng-class="{'label-danger': objCashBankPmtListItem.approvalStatus == 'REJECTED',
                         'label-warning': objCashBankPmtListItem.approvalStatus != 'REJECTED' && objCashBankPmtListItem.approvalLevel == 0,
                         'label-info': objCashBankPmtListItem.approvalStatus != 'REJECTED' && objCashBankPmtListItem.approvalLevel == 1}"
              tooltip="{{approvalTooltip(objCashBankPmtListItem)}}">
         {{objCashBankPmtListItem.approvalStage}}
        </span>
       </td>
       <td class="width_10 td-actions text-center">
        <i class="fa fa-eye text-info text" ng-if="approvalEnabled"
           data-ng-click="viewDraftRow(objCashBankPmtListItem)" tooltip="View"></i>
        <i class="fa  fa-pencil text-success text" ng-if="canEditRow(objCashBankPmtListItem)"
           data-ng-click="editRowBtn(objCashBankPmtListItem.draftNo)" tooltip="Edit"></i>
        <i class="fa fa-check-circle text-success text" ng-if="objCashBankPmtListItem.canApproveLevel1"
           data-ng-click="openApprovalDialog(objCashBankPmtListItem, 1, 'APPROVE')" tooltip="Approve - Level 1"></i>
        <i class="fa fa-check-circle text-success text" ng-if="objCashBankPmtListItem.canApproveLevel2"
           data-ng-click="openApprovalDialog(objCashBankPmtListItem, 2, 'APPROVE')" tooltip="Final Approve - Level 2"></i>
        <i class="fa fa-times-circle text-danger-dker text"
           ng-if="objCashBankPmtListItem.canApproveLevel1 || objCashBankPmtListItem.canApproveLevel2"
           data-ng-click="openApprovalDialog(objCashBankPmtListItem, objCashBankPmtListItem.canApproveLevel1 ? 1 : 2, 'REJECT')"
           tooltip="Reject"></i>
        <%-- Only while the draft is un-approved; after level 1 signs, rejection is the route. --%>
        <i class="fa fa-trash-o text-danger-dker text" ng-if="canEditRow(objCashBankPmtListItem)"
           data-ng-click="confirmDeleteDraft(objCashBankPmtListItem)" tooltip="Delete Draft"></i>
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


<%--

<%--
  Approval popup - read-only voucher document.


<%--
  Approval popup.

  Built from the app's own panel / form-horizontal / table classes so it reads as the View
  screen rather than a separate visual language: same panel heading and breadcrumb, same
  col-md-5 / col-md-7 label-value split, same striped b-t b-light detail table, same
  form-actions footer. Values use form-control-static so they render as text and wrap,
  instead of being clipped inside a disabled input.
--%>
<script type="text/ng-template" id="cbpApprovalModal">
<div class="cbp-approval-dialog">
 <div class="panel panel-default panel-default-form">

  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb inline-block padding-left-10">
    <li><a>Finance</a></li>
    <li><a>Transaction</a></li>
    <li><a>{{approvalDialog.row.pmtType == 'B' ? 'Bank Payment' : 'Cash Payment'}}</a></li>
    <li><a x-ui-sref="#">
     {{approvalDialog.mode == 'REJECT' ? 'Reject'
       : (approvalDialog.mode == 'APPROVE' ? 'Approval - Level ' + approvalDialog.level : 'View')}}
     &nbsp;{{approvalDialog.draftNo}}
    </a></li>
   </ol>
   <span class="pull-right padding-right-10"
         ng-class="{'label label-danger': approvalDialog.row.approvalStatus == 'REJECTED',
                    'label label-warning': approvalDialog.row.approvalStatus != 'REJECTED'}"
         ng-if="approvalDialog.row.approvalStage">
    {{approvalDialog.row.approvalStage}}
   </span>
  </div>

  <div class="panel-body">
   <div class="cbp-note cbp-note-warn" ng-if="approvalDialog.loading">Loading voucher...</div>

   <form class="form-horizontal" novalidate ng-if="!approvalDialog.loading">

    <div class="cbp-note cbp-note-ok" ng-if="v.level1ApprovedBy">
     <i class="fa fa-check"></i>&nbsp; Level 1 approved by
     <strong>{{v.level1ApprovedBy}}</strong> on {{v.level1ApprovedDt}}
    </div>
    <div class="cbp-note cbp-note-bad" ng-if="v.approvalStatus == 'REJECTED'">
     <i class="fa fa-times"></i>&nbsp; Rejected by <strong>{{v.rejectedBy}}</strong>
     at level {{v.rejectedLevel}} on {{v.rejectedDt}} &mdash; {{v.rejectRemarks}}
    </div>

    <div class="row book-widget-row">
     <div class="col-sm-12">

      <div class="col-sm-4">
       <div class="form-group">
        <label class="col-md-5 control-label">Voucher No</label>
        <div class="col-md-7"><p class="form-control-static cbp-val-strong">{{v.draftNo}}</p></div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">Payment Date</label>
        <div class="col-md-7"><p class="form-control-static">{{v.cashbankPmtDate}}</p></div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">Company</label>
        <div class="col-md-7"><p class="form-control-static">{{v.companyName}}</p></div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">Payment Type</label>
        <div class="col-md-7"><p class="form-control-static">{{v.pmtType == 'B' ? 'Bank' : 'Cash'}}</p></div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">{{v.pmtType == 'B' ? 'Bank Acct' : 'Cash Acct'}}</label>
        <div class="col-md-7"><p class="form-control-static">{{v.accountName}}</p></div>
       </div>
      </div>

      <div class="col-sm-4">
       <div class="form-group">
        <label class="col-md-5 control-label">Currency</label>
        <div class="col-md-7"><p class="form-control-static">{{v.acctCurrency}}</p></div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">Exchange Rate</label>
        <div class="col-md-7"><p class="form-control-static text-right">{{v.exchangeRate}}</p></div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">Paid To</label>
        <div class="col-md-7"><p class="form-control-static">{{v.paidTo || '-'}}</p></div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">TC Amount</label>
        <div class="col-md-7"><p class="form-control-static text-right cbp-val-amt">{{v.tcAmountHdr | number:2}}</p></div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">Local Amount (AED)</label>
        <div class="col-md-7"><p class="form-control-static text-right cbp-val-amt">{{v.localAmount | number:2}}</p></div>
       </div>
      </div>

      <div class="col-sm-4">
       <div class="form-group">
        <label class="col-md-5 control-label">Payment Ref No</label>
        <div class="col-md-7"><p class="form-control-static">{{v.chequeNo || '-'}}</p></div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">Payment Ref Date</label>
        <div class="col-md-7"><p class="form-control-static">{{v.chequeDate || '-'}}</p></div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">Mode</label>
        <div class="col-md-7"><p class="form-control-static">{{v.bankMode}}</p></div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">BC Amount ({{v.companyCurrency}})</label>
        <div class="col-md-7"><p class="form-control-static text-right cbp-val-amt">{{v.bcAmountHdr | number:2}}</p></div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">Raised By</label>
        <div class="col-md-7"><p class="form-control-static">{{v.createdBy}}
         <small ng-if="v.createddate" class="cbp-dim">({{v.createddate}})</small></p></div>
       </div>
      </div>

      <div class="col-sm-8">
       <div class="form-group">
        <label class="col-md-2 control-label">Narration</label>
        <div class="col-md-10"><p class="form-control-static">{{v.narration}}</p></div>
       </div>
      </div>
      <div class="col-sm-4">
       <div class="form-group">
        <label class="col-md-5 control-label">Attached Files</label>
        <div class="col-md-7">
         <p class="form-control-static">
          <span ng-if="!v.files || v.files.length == 0" class="cbp-dim">No files</span>
          <span class="cbp-file" ng-repeat="(fIndex, filelist) in v.files">
           {{fIndex+1}} )
           <a href="quotationfilePath/{{filelist.invoiceno}}/{{filelist.filename}}"
              download="{{filelist.filename}}">{{filelist.filename}}</a> <a cbp-preview="quotationfilePath/{{filelist.invoiceno}}/{{filelist.filename}}"></a>
          </span>
         </p>
        </div>
       </div>
      </div>

     </div>
    </div>

    <div class="table-responsive clear">
     <table class="table table-striped b-t b-light">
      <thead>
       <tr>
        <th colspan=1 class="width_1 text-center">Sl.No</th>
        <th colspan=1 class="width_13 text-center">Company</th>
        <th colspan=1 class="width_13 text-center">Account Name</th>
        <th colspan=1 class="width_10 text-center">Sub Account Code</th>
        <th colspan=1 class="width_13 text-center">Short Detail</th>
        <th colspan=1 class="width_8 text-center">Currency</th>
        <th colspan=1 class="width_8 text-center">Exchange Rate</th>
        <th colspan=1 class="width_8 text-center">Local Amt(AED)</th>
        <th colspan=1 class="width_8 text-center">TC Amt</th>
        <th colspan=1 class="width_8 text-center">BC Amt({{v.companyCurrency}})</th>
       </tr>
      </thead>
      <tbody ng-repeat="row in v.cbptables">
       <tr>
        <td class="text-center">{{$index + 1}}</td>
        <td>{{row.companyName}}</td>
        <td>{{row.accountHeadName}}</td>
        <td>{{row.subAccountName}}</td>
        <td>{{row.cbpdtlPmtOrderNo}}</td>
        <td class="text-center">{{row.cbpdtlCurrencyCode}}</td>
        <td class="text-right">{{row.cbpdtlExgRate}}</td>
        <td class="text-right">{{row.localAmount | number:2}}</td>
        <td class="text-right">{{row.cbpDtlTcAmount | number:2}}</td>
        <td class="text-right">{{row.cbpDtlBcAmount | number:2}}</td>
       </tr>
       <%-- Cost attribution, only when the line carries any. --%>
       <tr class="cbp-subrow" ng-if="row.voyageCode || row.vesselName || row.sectorName">
        <td></td>
        <td colspan="9">
         <span ng-if="row.voyageCode"><b>Voyage</b> {{row.voyageCode}}</span>
         <span ng-if="row.vesselName"><b>Vessel</b> {{row.vesselName}}</span>
         <span ng-if="row.sectorName"><b>Service</b> {{row.sectorName}}</span>
        </td>
       </tr>
      </tbody>
      <tbody ng-if="!v.cbptables || v.cbptables.length == 0">
       <tr><td colspan="10" class="text-center cbp-dim">No detail lines on this draft.</td></tr>
      </tbody>
      <tfoot ng-if="v.cbptables.length > 0">
       <tr>
        <td colspan="7" class="text-right"><b>Total</b></td>
        <td class="text-right"><span class="cbp-total-box">{{approvalDialog.totalLocal | number:2}}</span></td>
        <td class="text-right"><span class="cbp-total-box">{{approvalDialog.totalTc | number:2}}</span></td>
        <td class="text-right"><span class="cbp-total-box">{{approvalDialog.totalBc | number:2}}</span></td>
       </tr>
      </tfoot>
     </table>
    </div>

    <%--
      Invoice Details - the same table the View screen shows, driven by the same
      cbpInvoiceDtl shape, so an approver sees the allocated invoices and each invoice's own
      attachments before signing. Hidden entirely when nothing is allocated.
    --%>
    <div class="table-responsive clear" ng-if="v.cbpInvoiceDtl.length > 0">
     <div class="cbp-sub-title">Invoice Details</div>
     <table class="table table-striped b-t b-light dotted-border small-table"
            border="1" cellspacing="0" cellpadding="2">
      <thead>
       <tr>
        <th class="width_15 dotted-border text-center"><span class="bold">Invoice No</span></th>
        <th class="width_15 dotted-border text-center"><span class="bold">Party Invoice No</span></th>
        <th class="width_9 text-center v-middle">Invoice Posted Date</th>
        <th class="width_7 text-center v-middle">Currency</th>
        <th class="width_7 text-center v-middle">Ex-Rate</th>
        <th class="width_10 dotted-border text-center"><span class="bold">Received TC Amount</span></th>
        <th class="width_10 dotted-border text-center"><span class="bold">Received BC Amount</span></th>
        <th class="width_7 text-center v-middle">Status</th>
        <th class="width_15 text-center v-middle">Files</th>
       </tr>
      </thead>
      <tbody>
       <tr ng-repeat="objDet in v.cbpInvoiceDtl">
        <td>{{objDet.invoiceNo}}</td>
        <td>{{objDet.partyInvoiceNo}}</td>
        <td class="text-center">{{objDet.invoicedate}}</td>
        <td class="text-center">{{objDet.currency}}</td>
        <td class="text-center">{{objDet.exchangerate}}</td>
        <td class="text-right">{{objDet.receivedAmount | number:2}}</td>
        <td class="text-right">{{objDet.receivedAmountUSD | number:2}}</td>
        <td class="text-center">
         <span class="label"
               ng-class="objDet.allocStatus == 'A' ? 'label-success' : 'label-warning'">
          {{objDet.allocStatus || 'D'}}
         </span>
        </td>
        <td>
         <span ng-if="!objDet.invoiceFilesList || objDet.invoiceFilesList.length === 0" class="cbp-dim">
          No files
         </span>
         <%-- Direct per-file links: the popup has no zip-download helper on its scope. --%>
         <span class="cbp-file" ng-repeat="invFile in objDet.invoiceFilesList">
          {{$index+1}} )
          <a href="quotationfilePath/{{invFile.invoiceno}}/{{invFile.filename}}"
             download="{{invFile.filename}}">{{invFile.filename}}</a> <a cbp-preview="quotationfilePath/{{invFile.invoiceno}}/{{invFile.filename}}"></a>
         </span>
        </td>
       </tr>
      </tbody>
      <tfoot>
       <tr>
        <td colspan="5" class="text-right"><b>Total</b></td>
        <td class="text-right"><span class="cbp-total-box">{{approvalDialog.allocTc | number:2}}</span></td>
        <td class="text-right"><span class="cbp-total-box">{{approvalDialog.allocBc | number:2}}</span></td>
        <td></td>
        <td></td>
       </tr>
      </tfoot>
     </table>
    </div>

    <div class="row">
     <div class="col-sm-12">
      <div class="form-group">
       <label class="col-md-3 control-label">
        Remarks &ndash; First Level Approver
        <span class="text-danger" ng-if="approvalDialog.mode == 'REJECT' &amp;&amp; approvalDialog.level == 1">*</span>
       </label>
       <div class="col-md-9">
        <textarea class="form-control input-sm" rows="2" ng-model="approvalDialog.remarks"
                  ng-if="approvalDialog.mode != 'VIEW' &amp;&amp; approvalDialog.level == 1"
                  placeholder="{{approvalDialog.mode == 'REJECT' ? 'Reason for rejection (required)' : 'Optional to approve - required to reject'}}"></textarea>
        <p class="form-control-static"
           ng-if="approvalDialog.mode == 'VIEW' || approvalDialog.level != 1">{{v.level1Remarks || '-'}}</p>
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-3 control-label">
        Remarks &ndash; Final Level Approver
        <span class="text-danger" ng-if="approvalDialog.mode == 'REJECT' &amp;&amp; approvalDialog.level == 2">*</span>
       </label>
       <div class="col-md-9">
        <textarea class="form-control input-sm" rows="2" ng-model="approvalDialog.remarks"
                  ng-if="approvalDialog.mode != 'VIEW' &amp;&amp; approvalDialog.level == 2"
                  placeholder="{{approvalDialog.mode == 'REJECT' ? 'Reason for rejection (required)' : 'Optional to approve - required to reject'}}"></textarea>
        <p class="form-control-static"
           ng-if="approvalDialog.mode == 'VIEW' || approvalDialog.level != 2">{{v.level2Remarks || '-'}}</p>
       </div>
      </div>
     </div>
    </div>

    <div class="cbp-note cbp-note-warn"
         ng-if="approvalDialog.mode == 'APPROVE' && approvalDialog.level == 2">
     <i class="fa fa-exclamation-triangle"></i>&nbsp; This is the final approval. The payment
     voucher will be posted to the accounts and can no longer be edited.
    </div>

   </form>
  </div>

  <%-- Actions sit outside the scrolling body so they stay reachable on a long voucher. --%>
  <div class="panel-footer cbp-dlg-actions">
   <div class="form-actions">
    <button class="btn btn-success" type="button"
            ng-if="approvalDialog.mode == 'APPROVE'"
            ng-disabled="approvalDialog.loading || approvalDialog.saving"
            ng-click="confirmApproval()">
     <i class="fa fa-save"></i>
     {{approvalDialog.level == 2 ? 'Final Approve' : 'Approve'}}
    </button>
    <%--
      Reject is offered in APPROVE mode too, not only from the row's reject icon. A draft
      opened from a notification lands here in APPROVE mode, and an approver who finds a
      problem must be able to send it back from the same popup rather than close it and
      hunt for the row. confirmRejection sends approvalDialog.level (1 or 2), and the
      server re-checks that level against the draft before rejecting.
    --%>
    <button class="btn btn-warning" type="button"
            ng-if="approvalDialog.mode == 'APPROVE' || approvalDialog.mode == 'REJECT'"
            ng-disabled="approvalDialog.loading || approvalDialog.saving"
            ng-click="confirmRejection()">
     <i class="fa fa-ban"></i>
     {{approvalDialog.mode == 'APPROVE' ? 'Reject - Level ' + approvalDialog.level : 'Reject'}}
    </button>
    <button class="btn btn-danger" type="button" ng-click="closeApprovalDialog()">
     <i class="fa fa-close"></i>
     Close
    </button>
   </div>
  </div>

 </div>
</div>
</script>
