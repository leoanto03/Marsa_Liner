 <style>
 .ngdialog-overlay{
 
 }
.ngdialog.ngdialog-theme-plain .ngdialog-content {
	    max-width: 100%;
    width: 85%;
    position: absolute;
    top: 20%;
    left: 7%;
    margin: 0 auto;
}
</style>
<div class="wrapper-md">
	
 <div class="panel-body float-left padding-0" st-table="displayedCollection" st-safe-src="rowCollection">
   <div class="table-responsive" >
  
   <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid" aria-describedby="dt_basic_info">
     <thead class="dataTables-Main-Head">     	
      <tr role="row">
       <th class="width_1"></th>
       
       <%--
         Allocation grid, matching the Payment Information (Add Payment Order) screen so
         the two read identically. Inv TC/BC are the invoice's own amounts, captured as
         originalTcAmount/originalBcAmount when the list loads; Pay TC/BC stay bound to
         tcAmount/bcAmount, which is what the calculation and save logic already drives.
       --%>
       <th class="sorting width_9 padding-both-side-5" st-sort="objPaymentInformationItem.partyInvoiceNo">Party Inv no.</th>
       <th class="sorting width_7 padding-both-side-5" st-sort="objPaymentInformationItem.partyInvoiceDate">Party Inv Dt</th>
       <th class="sorting width_9 padding-both-side-5" st-sort="objPaymentInformationItem.invoiceNo">Inv No.</th>
       <th class="sorting width_7 padding-both-side-5" st-sort="objPaymentInformationItem.invoiceDate">Inv Dt.</th>
       <th class="sorting width_4 padding-both-side-5">Cur</th>
       <th class="sorting width_4 padding-both-side-5">Ex-Rt</th>
       <th class="sorting width_7 padding-both-side-5 text-right">Inv TC Amt</th>
       <th class="sorting width_7 padding-both-side-5 text-right">Inv BC Amt</th>
       <th class="sorting width_7 padding-both-side-5 text-right">Payable BC Amt</th>
       <th class="sorting width_7 padding-both-side-5 text-right">Local Amt(AED)</th>
       <th class="sorting width_8 padding-both-side-5 text-right">Pay TC Amt</th>
       <th class="sorting width_8 padding-both-side-5 text-right">Pay BC Amt</th>
      </tr>
      
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="[$index % 2 == 0? 'even' : 'odd', objPaymentInformationItem.heldByDraft ? 'text-muted' : '']" ng-repeat="(trIndex, objPaymentInformationItem) in displayedCollection">
       <td><label class="i-checks m-b-none"> <input type="checkbox" ng-model="objPaymentInformationItem.select" id="select{{trIndex}}" ng-disabled="objPaymentInformationItem.heldByDraft" ng-change="calculateTotalAmountForIA(displayedCollection)"><i></i></label></td>
       <td tooltip="{{objPaymentInformationItem.partyInvoiceNo}}" class="tool-tip-span padding-both-side-2"
           ng-bind="objPaymentInformationItem.partyInvoiceNo"></td>
       <td tooltip="{{objPaymentInformationItem.partyInvoiceDate}}" class="tool-tip-span padding-both-side-2"
           ng-bind="objPaymentInformationItem.partyInvoiceDate"></td>
       <td tooltip="{{objPaymentInformationItem.invoiceNo}}" class="tool-tip-span padding-both-side-2"
           ><span ng-bind="objPaymentInformationItem.invoiceNo"></span><div ng-if="objPaymentInformationItem.heldByDraft" class="text-danger small">Allocated to {{objPaymentInformationItem.heldByDraft}}</div></td>
       <td tooltip="{{objPaymentInformationItem.invoiceDate}}" class="tool-tip-span padding-both-side-2"
           ng-bind="objPaymentInformationItem.invoiceDate"></td>
       <td tooltip="{{objPaymentInformationItem.currency}}" class="tool-tip-span"
           ng-bind="objPaymentInformationItem.currency"></td>
       <td tooltip="{{objPaymentInformationItem.exchangeRate}}" class="tool-tip-span"
           ng-bind="objPaymentInformationItem.exchangeRate"></td>
       <td class="text-right">{{objPaymentInformationItem.originalTcAmount | number:2}}</td>
       <td class="text-right">{{objPaymentInformationItem.originalBcAmount | number:2}}</td>
       <td class="text-right">{{objPaymentInformationItem.pendingAmount | number:2}}</td>
       <td class="text-right">{{objPaymentInformationItem.localAmountAed | number:2}}</td>

						<td><input type="number"
							class="form-control input-sm input-remarks padding-both-side-2"
							ng-model="objPaymentInformationItem.tcAmount" ng-disabled="objPaymentInformationItem.heldByDraft"
							 ng-blur="calculateBCAmountForIA(objPaymentInformationItem)"
							  step="0.01" />
						</td>

						<td><input type="number"
							class="form-control input-sm input-remarks padding-both-side-2"
							ng-model="objPaymentInformationItem.bcAmount" ng-disabled="objPaymentInformationItem.heldByDraft"
							 ng-blur="calculateTCAmountForIA(objPaymentInformationItem)" step="0.01" />
						</td>
					</tr>
     </tbody>
    </table>
   </div>
  
 	<div class="row"><br></div>
    <div class="row">
						<div class="col-sm-12 col-md-12 col-lg-12">
							<div class="form-group pull-right">
								
								<label class="col-md-3 control-label"> Total TC Amt</label>
								<div class="col-md-3">
									<input type="text" class="form-control input-sm"
										ng-model="totalTCAmount" readonly
										name="TC Total">
								</div>
								
								<label class="col-md-3 control-label"> Total BC Amt</label>
								<div class="col-md-3">
									<input type="text" class="form-control input-sm"
										ng-model="totalBCAmount" readonly
										name="BC Total">
								</div>
								
							</div>
						</div>
	</div>
	
	 <div align="center">
				<div class="row">
					<div class="col-md-12">
	   					<button class="btn btn-success" ng-click="saveInvoiceDtl(displayedCollection)" type="button">submit</button>
	   				
	   					<button class="btn btn-danger" ng-click="cancelng()" type="button">Cancel</button>
	   				</div>
	   			</div>
	</div>
  </div>
  <footer class="panel-footer">
   </footer>
</div>