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
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<div
			class="panel-heading panel-heading-list padding-right-0 padding-left-0">

			<%-- <%@include file="/views/layout/panel-header.jsp"%> --%>
			<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<security:authorize access="hasRole('F3629_${add}')" var="isAdd" />
<security:authorize access="hasRole('F3629_${delete}')" var="isDelete" />
<security:authorize access="hasRole('${form_code}_${upload}')" var="isUpload" />
<security:authorize access="hasRole('F3629_${search}')" var="isSearch" />
 <div class="panel-heading panel-heading-list padding-right-0 padding-left-0">
 <div class="row  m-n">
  <div class="col-md-6 padding-right-0 padding-left-0 header-with-breadcrumb font-bold">
   <state-breadcrumbs ng-hide="hideBreadcrumb"></state-breadcrumbs>
   <!-- <p>
   <button type="button" class="btn btn-success" data-ng-hide="started" data-ng-click="start()">Start Demo</button>
   <button type="button" class="btn btn-danger" data-ng-show="started" data-ng-click="stop()">Stop Demo</button>
  </p> -->
  </div>
  <div class="col-md-6 text-right padding-right-0">
   <div class="row">
    <div class="col-md-6 p-r-3">
     <div class="btn btn-sm btn-info">
      <span ng-click="changeFont(3)" class="inline-block padding-both-side-2">
       <i class="fa fa-font"></i>
      </span>
      <span ng-click="changeFont(1)" class="inline-block padding-both-side-2">
       <i class="fa fa-plus"></i>
      </span>
      <span ng-click="changeFont(2)" class="inline-block padding-both-side-2">
       <i class="fa fa-minus"></i>
      </span>
     </div>
     <button class="btn btn-sm btn-info" ng-click="refresh()">
      <i class="icon-refresh"></i>
     </button>
      <c:if test="${isUpload}">
     <button class="btn btn-sm btn-primary" ng-click="fileUpload()" ng-hide="hideUploadIcon">
      <span class="fa fa-upload"></span>
     </button>
     </c:if>
     <button class="btn btn-sm btn-dark" ng-click="fileDownload()" ng-show="hideDownloadIcon">
      <span class="fa fa-download"></span>
     </button>
     <c:if test="${isAdd}">
     <button class="btn btn-sm btn-success" ng-click="add()" ng-hide="hideAddIcon">
      <span class="fa fa-plus"></span>
     </button>
     </c:if>
      <c:if test="${isDelete}">
     <button class="btn btn-sm btn-danger" ng-click="deleteSelected()" ng-hide="hideEditIcon">
      <span class="fa fa-trash-o"></span>
     </button>
     </c:if>
     
     <button class="btn btn-sm btn-danger" ng-click="downloadSamplePdf()" ng-show ="showPdf">
      <span class="fa fa-file-pdf-o"></span>
     </button>
     
     <button class="btn btn-sm btn-info"   id="exportXl" ng-click="excel()" ng-show = "showExcel">
      <span class="fa fa-file-excel-o"></span>
     </button>
     <c:if test="${isAdd}">
      <button class="btn btn-sm btn-warning" ng-click="bulkmodification()" ng-show="showbulkmodification" data-toggle="tooltip" data-placement="top" title="Bulk Modification">
    <i class="fa fa-pencil-square-o" aria-hidden="true"></i>
     </button>
   </c:if>
    <!--   <button class="btn btn-sm btn-info"   id="exportXl" ng-click="excel1()" ng-show = "showExcel">
      <span class="fa fa-download"></span>
     </button> -->
    </div>
    <div class="col-md-6  p-l-0">
     <c:choose>
      <c:when test="${isSearch}">
       <input type="text" st-search="" class="form-control input-sm p-tb-14 bg-white rounded padder" placeholder="Search">
      </c:when>
      <c:otherwise>
       <input type="text" disabled="disabled" st-search="" class="form-control input-sm p-tb-14 bg-white rounded padder" placeholder="Search">
      </c:otherwise>
     </c:choose>
    </div>
   </div>
  </div>
 </div>
</div>
			<input type="hidden" value="${form_code}" id="form_code_id">
		</div>
		<!-- /panel-heading -->
		<div class="panel panel-default">
			<div class="form-body form-horizontal">
				<div class="row m-t-sm">
					 <div class="col-sm-12 col-md-12 col-lg-12">
         <div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label  vessel-text">Voucher No</label>
							<div class="col-md-6">
								<!-- <selectivity list="rowCollection" property="voucherNo" id="voucherNo"></selectivity> -->
							
							<div id="receipt" class="selectivity-input example-input selectivity-slot receipt" >
     <input type="text" class="input-sm selectivity-single-select-input" nextvalue="receipt"></div> 
						</div>
						</div>
					</fieldset>
				</div>
         <div class="col-sm-12 col-md-3 col-lg-3">
						<!-- <button class="btn btn-primary" type="button"
							data-ng-click="copyReceipt(receiptCode);">Copy Receipt</button> -->
						<%--   <security:authorize access="hasRole('${form_code}_${approve}')">   --%>
						
							<button class="btn btn-success" type="button"
								data-ng-click="reverseReceipt();">Reverse
								Receipt</button>
						<%--  </security:authorize>   --%>
						<!-- <button class="btn btn-info" type="button"
							data-ng-click="invoiceAllocation(receiptCode);">Invoice
							Allocation</button> -->
						<!-- <button class="btn btn-info" type="button"
							data-ng-click="proformaInvoiceAllocation(receiptCode);">Proforma Invoice Allocation</button> 						
						<button class="btn btn-info" type="button"
							data-ng-click="getCBRcptListdraft();">View Draft Lists</button>

						<button class="btn btn-info" type="button"
							data-ng-click="getCBRAll();">View All Records</button> -->
						<!-- 	<button class="btn btn-info" type="button"
							data-ng-click="getCBRcptListdraft();">View Draft Lists</button> -->
					</div>
					
				          <div class="col-sm-12 col-md-3 col-lg-3">

						<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label  vessel-text">Find Voucher No</label>
							<div class="col-md-6">
								<!-- <selectivity list="rowCollection" property="voucherNo" id="voucherNo"></selectivity> -->
							
							<div id="receiptno" class="selectivity-input example-input selectivity-slot receiptno" >
     <input type="text" class="input-sm selectivity-single-select-input" nextvalue="receiptno"></div> 
						</div>
						</div>
					</fieldset>
				</div>
         <div class="col-sm-12 col-md-3 col-lg-3">
				<button class="btn btn-success" type="button"
								data-ng-click="search();">Search</button>
								</div>
								</div>
			</div>
				</div>
				
									
	</div>
		</div>
		<!-- <div style="font-size: 14px; padding: 0; color: red;">
			<span> &nbsp;&nbsp;&nbsp; * By Default List displays only 2018
				and 2019 records.To view All records click "View All Records" button
			</span><br> <br>
		</div> -->
		<div style="font-size: 14px; padding: 0; color: red;">
			<span> &nbsp;&nbsp;&nbsp; * By default, the list displays only the records for the CURRENT YEAR  records. use Search button for old Records
			</span><br> <br>
		</div>
		<div class="panel-body" st-table="displayedCollection"
			st-safe-src="rowCollection">
			<div class="table-responsive">
				<table id="dt_basic"
					class="table table-striped table-bordered table-hover dataTable no-footer"
					width="100%" role="grid" aria-describedby="dt_basic_info">
					<thead class="dataTables-Main-Head">
						<tr role="row">
							<th class="width_1"></th>
							<th class="sorting width_15"
								st-sort="objCashBankRCptListItem.voucherNo">Voucher No</th>
							<th class="sorting width_10"
								st-sort="objCashBankRCptListItem.cbReceiptDate1">Voucher Dt</th>
							<th class="sorting width_30"
								st-sort="objCashBankRCptListItem.accountName">Bank/Cash</th>
							<th class="sorting width_10"
								st-sort="objCashBankRCptListItem.cbReceiptDate">cheque No</th>
							<th class="sorting width_10"
								st-sort="objCashBankRCptListItem.reversedFor">Reversed For</th>

							<th class="sorting width_10"
								st-sort="objCashBankRCptListItem.cbReceiptDate">Users</th>
								<th class="sorting width_10"
								st-sort="objCashBankRCptListItem.cbReceiptDate">Narration</th>
								<th class="sorting width_10"
								st-sort="objCashBankRCptListItem.cbReceiptDate">TC Amount</th>
									<th class="sorting width_10"
								st-sort="objCashBankRCptListItem.cbReceiptDate">BC Amount</th>
							<th>Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objCashBankRCptListItem in displayedCollection">
							<td class="width_1" cs-select="objCashBankRCptListItem"></td>
							<td class="width_20"><span
								ng-if="objCashBankRCptListItem.urIsView=='t'"> <a
									href="#/transaction/remittancercpt/view/{{objCashBankRCptListItem.voucherNo}}">
										<span tooltip="{{objCashBankRCptListItem.voucherNo}}"
										class="tool-tip-span font-blue"
										ng-bind="objCashBankRCptListItem.voucherNo"> </span>
								</a></span> <span ng-if="objCashBankRCptListItem.urIsView=='f'"> <span
									tooltip="{{objCashBankRCptListItem.voucherNo}}"
									class="tool-tip-span"
									ng-bind="objCashBankRCptListItem.voucherNo"> </span>
							</span></td>
							<td class="width_15"
								ng-bind="objCashBankRCptListItem.cbReceiptDate"></td>
							<td class="width_15"><span
								tooltip="{{objCashBankRCptListItem.accountName}}"
								class="tool-tip-span text-wrap"
								ng-bind="objCashBankRCptListItem.accountName"></span></td>
							<td class="width_15" ng-bind="objCashBankRCptListItem.chequeNO"></td>
							<td class="width_15"
								ng-bind="objCashBankRCptListItem.reversedFor"></td>

							<td class="width_15" ng-bind="objCashBankRCptListItem.createdBy"></td>
								<td class="width_15" ng-bind="objCashBankRCptListItem.narration"></td>
								<td class="width_15" ng-bind="objCashBankRCptListItem.tcamount"></td>
								<td class="width_15" ng-bind="objCashBankRCptListItem.bcamount"></td>
							<td class="width_10 td-actions text-center"><span
								data-ng-click="print(objCashBankRCptListItem.voucherNo)"
								id="{{objCashBankRCptListItem.voucherNo}}" title="Print"
								class=" glyphicon glyphicon-print "
								style="cursor: pointer; color: gray;"></span> 
								
								
								<!-- <a id="RPTExport"
								style="display: none" ng-href="filePathSales/{{fileName}}"
								download="{{fileName}}">Click</a> 
								<span
								data-ng-click="downloadZip(objCashBankRCptListItem.voucherNo)"
								id="{{objCashBankRCptListItem.voucherNo}}" title="download"
								class="glyphicon glyphicon-download-alt"
								style="cursor: pointer; color: orange;"></span> --> <security:authorize
									access="hasRole('${form_code}_${modify}')">
									<!--  <span ng-if="objCashBankRCptListItem.urIsEdit=='true'">
         <i class="fa  fa-pencil text-success text" data-ng-click="editRowBtn(objCashBankRCptListItem.voucherNo)" tooltip="Edit"></i>
        </span> -->
								</security:authorize> <security:authorize access="hasRole('${form_code}_${delete}')">
									<!--   <span ng-if="objCashBankRCptListItem.urIsDelete=='true'">
         <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteCBRcptRow(objCashBankRCptListItem.voucherNo)" tooltip="Delete"></i>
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