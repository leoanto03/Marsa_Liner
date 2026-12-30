<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style>
.text-wrap{white-space:nowrap;}
.text-wrap-amtusd{  padding: 8px 5px 8px 5px !important;}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <div class="panel-heading panel-heading-list padding-right-0 padding-left-0">

   <%@include file="/views/layout/panel-header.jsp"%>
    <input type="hidden" value="${form_code}" id="form_code_id">
  </div><!-- /panel-heading -->
	 <div class="form-body form-horizontal">
	 	<security:authorize access="hasRole('${form_code}_${add}')">
			<div class="row m-t-sm">
			 <div class="col-sm-12 col-md-12 col-lg-12">
         <div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label  vessel-text">Receipt No</label>
							<div class="col-md-7">
								
								<!-- <input type="text" data-ng-model="agencyreceipt.invoiceNo"
									class="form-control input-sm ng-pristine ng-valid ng-touched"></input> -->
									
										<div id="receiptCode" class="selectivity-input example-input selectivity-slot receiptCode" >
                                <input type="text" class="input-sm selectivity-single-select-input" nextvalue="receiptCode"></div> 
								
						
							</div>
						</div>
					</fieldset>
				</div>
         <div class="col-sm-12 col-md-3 col-lg-3">
					 <fieldset>
           <div class="form-group">
					
					
					
					<button class="btn btn-success" type="button"
						data-ng-click="reverseReceipt();">
						Reverse ODF
					</button>
					
					<!-- <button class="btn btn-success" type="button"
						data-ng-click="View();">
						View All Records
					</button> -->
					</div>
          </fieldset>    
				</div>
								<div class="col-sm-12 col-md-3 col-lg-3">

						<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label  vessel-text">Find ODF No</label>
							<div class="col-md-7">
								
						
									
										<div id="receiptCodeno" class="selectivity-input example-input selectivity-slot receiptCodeno" >
                                <input type="text" class="input-sm selectivity-single-select-input" nextvalue="receiptCodeno"></div> 
								
						
							</div>
						</div>
					</fieldset>
				</div>
				
				 <div class="col-sm-12 col-md-3 col-lg-3">
				<button class="btn btn-success" type="button"
						data-ng-click="search();">
						Search
					</button>
					</div>
					</div>
					</div>
				<!-- <div class="col-md-12" style="font-size: 14px;padding: 0;color:red;">
		<br>
      <span> &nbsp;&nbsp;&nbsp; * By Default List displays only <b> Shown Current Year records</b>.To view All records click <b>"View All Records"</b> button</span><br>
     </div> -->
				<!-- <div class="row">
		<div class="col-sm-12 col-md-12 col-lg-12">
			<span class ="padding-left-10">
		 		<a class="btn btn-success btn-sm" data-ng-click="helpVideo('Agent_Receipt','Agent Receipt Help')"> Help video </a>	         	
		    </span>
		   
	    </div>
	</div>  -->
				
			</div>
			</security:authorize>
			<!-- <button class="btn btn-info" type="button"
						data-ng-click="invoiceAllocationAgent();">
						Invoice Allocation
			</button>
			<button class="btn btn-info" type="button"
						data-ng-click="proformainvoiceAllocationAgent();">
						Proforma Invoice Allocation
			</button> -->
		</div> 
	</div>
  <div class="panel-body" st-table="displayedCollection" st-safe-src="rowCollection">
   <div class="table-responsive">
    <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid" aria-describedby="dt_basic_info">
     <thead class="dataTables-Main-Head">
      <tr role="row">
       <th class="width_1"></th>
       <th class="sorting width_15" st-sort="objCashBankRCptListItem.voucherNo">Voucher No</th>
       <th class="sorting width_10" st-sort="objCashBankRCptListItem.cbReceiptDate">Voucher Dt</th>
       <th class="sorting width_30" st-sort="objCashBankRCptListItem.accountName">Agent</th>
       <th class="sorting width_30" st-sort="objCashBankRCptListItem.payerName">Payer Name</th>
       <th class="sorting width_30" st-sort="objCashBankRCptListItem.payerName">BC Amount</th>
       <th class="sorting width_30" st-sort="objCashBankRCptListItem.payerName">TC Amount</th>
       <th class="sorting width_30" st-sort="objCashBankRCptListItem.payerName">Narration</th>
       <th class="sorting width_10" st-sort="objCashBankRCptListItem.reversedFor">Reversed For</th>
       <th>Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objCashBankRCptListItem in displayedCollection">
       <td class="width_1" cs-select="objCashBankRCptListItem"></td>
       <td class="width_20" >
        <span ng-if="objCashBankRCptListItem.urIsView=='t'">
       	<a href="#/transaction/overduefreight/view/{{objCashBankRCptListItem.voucherNo}}">
	     <span tooltip="{{objCashBankRCptListItem.voucherNo}}" class="tool-tip-span font-blue" ng-bind="objCashBankRCptListItem.voucherNo">
	     </span></a></span>
	      <span ng-if="objCashBankRCptListItem.urIsView=='f'">
	      <span tooltip="{{objCashBankRCptListItem.voucherNo}}" class="tool-tip-span" ng-bind="objCashBankRCptListItem.voucherNo">
	      </span>
       </td>
       <td class="width_15" ng-bind="objCashBankRCptListItem.cbReceiptDate"></td>
       <td class="width_15">
        <span tooltip="{{objCashBankRCptListItem.accountName}}" class="tool-tip-span text-wrap" ng-bind="objCashBankRCptListItem.accountName"></span>
       </td>
       <td class="width_15">
        <span tooltip="{{objCashBankRCptListItem.payerName}}" class="tool-tip-span text-wrap" ng-bind="objCashBankRCptListItem.payerName"></span>
       </td>
       <td class="width_15">
        <span tooltip="{{objCashBankRCptListItem.bcAmountHdr}}" class="tool-tip-span text-wrap" ng-bind="objCashBankRCptListItem.bcAmountHdr | number:2"></span>
       </td>
       <td class="width_15">
        <span tooltip="{{objCashBankRCptListItem.tcAmountHdr}}" class="tool-tip-span text-wrap" ng-bind="objCashBankRCptListItem.tcAmountHdr | number:2"></span>
       </td>
       <td class="width_15">
        <span tooltip="{{objCashBankRCptListItem.narration}}" class="tool-tip-span text-wrap" ng-bind="objCashBankRCptListItem.narration"></span>
       </td>
       <td class="width_15">
        <span tooltip="{{objCashBankRCptListItem.reversedFor}}" class="tool-tip-span text-wrap" ng-bind="objCashBankRCptListItem.reversedFor"></span>
       </td>
       <td class="width_10 td-actions text-center">
       <%-- <security:authorize access="hasRole('${form_code}_${modify}')">
       <span ng-if="objCashBankRCptListItem.urIsEdit=='t'">
         <i class="fa  fa-pencil text-success text" data-ng-click="editRowBtn(objCashBankRCptListItem.voucherNo)" tooltip="Edit"></i>
        </span>
           </security:authorize>
         <security:authorize access="hasRole('${form_code}_${delete}')">
         <span ng-if="objCashBankRCptListItem.urIsDelete=='t'">
         <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteCBRcptRow(objCashBankRCptListItem.voucherNo)" tooltip="Delete"></i>
        </span>
        </security:authorize> --%>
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
 <script type="text/ng-template" id="cbReceiptDeleteModal">

<div class="modal-header"> Are you sure to delete? </div>
<div class="row">
</div>
<div class="modal-footer">
	<button class="btn btn-info" type="button" ng-click="DeleteConfirm()">OK</button>
	<button class="btn btn-danger" ng-click="closeCBRcptDialog()">Cancel</button>
</div>
 </script>