<style>
.brk{
width:123px;
     display:block;
    word-break:break-all;
}

</style>

<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style>
.custom-col-md-6{padding-right: 0px;padding-left: 0px;}
.custom-col-md-3{padding-right:25px;}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
   <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
    <form name="jvAccountForm" class="form-horizontal" >
    <div class="row book-widget-row">


		<div class="col-sm-12">
			<fieldset>
				<div class="col-md-4">
						<div class="form-group">
							<label class="col-md-5 control-label">Payment Order No</label>
							<div class="col-md-7">
								<input type="text" class="form-control input-sm" id="paymentOrderNo" name="paymentOrderNo"
								ng-model="paymentOrder.paymentOrderNo" readonly/>
								
							</div>
						</div>
				</div>
				
				<div class="col-md-4">
					<div class="form-group">
						<label class="col-md-5 control-label">Payment Order Date </label>
						<div class="col-md-7 inputGroupContainer">
							<div class="input-group input-append date" id="paymentOrderDate">
          						<input type="text" class="form-control " name="paymentOrderDate" id="paymentOrderDate" ng-model="paymentOrder.paymentOrderDate" placeholder='dd/mm/yyyy' readonly />
          					<span class="input-group-addon add-on">
          					 <span class="glyphicon glyphicon-calendar"></span>
         					 </span>
          					</div>
						</div>
						
						
					</div>
				</div>
				
				<div class="col-md-4">
					<div class="form-group">
						<label class="col-md-5 control-label">Supplier</label>
						<div class="col-md-7">
							<input type="text" class="form-control input-sm" id="supplier" name="supplier"
								ng-model="paymentOrder.supplierName" readonly/>
						</div>
					</div>
				</div>
				

			</fieldset>
			<fieldset>
			
				<div class="col-md-4">
					<div class="form-group">
						<label class="col-md-5 control-label">Status</label>
						<div class="col-md-7">
							<input type="text" class="form-control input-sm" id="supplier" name="supplier"
								ng-model="paymentOrder.status" readonly/>
						</div>
					</div>
				</div>
				
				<div class="col-md-4">
					<div class="form-group">
						<label class="col-md-5 control-label">Advance To Supplier</label>
						<div class="col-md-7">
							<input type="text" class="form-control input-sm" id="outAmount" name="outAmount"
								ng-model="paymentOrder.outAmount | number:2" readonly/>
						</div>
					</div>
				</div>
				
				<div class="col-md-4">
					<div class="form-group">
						<label class="col-md-5 control-label">Trade Creditors</label>
						<div class="col-md-7">
							<input type="text" class="form-control input-sm" id="outAmount1" name="outAmount1"
								ng-model="paymentOrder.outAmount1 | number:2" readonly/>
						</div>
					</div>
				</div>
			</fieldset>
			<fieldset>
			
				<div class="col-md-4">
					<div class="form-group">
						<label class="col-md-5 control-label">Agents Collection</label>
						<div class="col-md-7">
							<input type="text" class="form-control input-sm" id="agent" name="agent"
								ng-model="paymentOrder.agent | number:2" readonly/>
						</div>
					</div>
				</div>
				
				
				<div class="col-md-4">
					<div class="form-group">
						<label class="col-md-5 control-label">Total Amount</label>
						<div class="col-md-7">
							<input type="text" class="form-control input-sm" id="totalAmount" name="totalAmount"
								ng-model="paymentOrder.totalAmount | number:2" readonly/>
						</div>
					</div>
				</div>

							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Company</label>

									<div class="col-md-7">
										<input type="text" class="form-control input-sm"
											id="company_id" name="companyName"
											ng-model="paymentOrder.companyName" readonly />
									</div>
								</div>
							</div>
						</fieldset>
		</div>

	</div>
      
      <br>
      <div class="table-responsive" >
      	<table class="table table-striped b-t b-light">
        	<thead>
          		<tr>
		            <th class="width_9 text-center v-middle">Due Date</th>
		            <th class=" width_12 text-center v-middle">Party Inv. No.</th>
		            <th class="width_9 text-center v-middle">Party Inv. Dt.</th>
		            <th class="width_10 text-center">Invoice No</th>
		            <th class="width_9 text-center v-middle">Invoice Posted Date</th>
		            <th class="width_7 text-center v-middle">Currency</th>
		             <th class="width_7 text-center v-middle">Ex-Rate</th>
		            <th class="width_9 text-center v-middle">Inv TC Amount </th>
		            <th class="width_9 text-center v-middle">Inv BC Amount </th>
		            <th class="width_12 text-center v-middle">Payable Amount</th>
		            <th class="width_12 text-center v-middle">Local Amount(AED)</th>
		            <th class="width_12 text-center v-middle">Pay TC Amount</th>
		            <th class="width_12 text-center v-middle">Pay BC Amount</th>
		            <th class="width_12 text-center v-middle">Files</th>
          		</tr>
          		
       		</thead>
       		
        	<tbody ng-repeat="(trIndex,objPaymentdetailRow) in paymentOrder.detailList">
         	<tr>
         		 
         		<td><span class="tool-tip-span"  ng-bind="objPaymentdetailRow.dueDate"></span></td>
         		<td><span class="brk tool-tip-span"  ng-bind="objPaymentdetailRow.partyInvoiceNo"></span></td>
         		<td><span class="tool-tip-span"  ng-bind="objPaymentdetailRow.partyInvoiceDate"></span></td>
		        <td style="text-decoration: underline;"> <a style="color: blueviolet;"   class="tool-tip-span"  ng-bind="objPaymentdetailRow.invoiceNo" data-ng-click="showPINDetails(objPaymentdetailRow.invoiceNo)"></a></td>
		        <td><span class="tool-tip-span"  ng-bind="objPaymentdetailRow.invoiceDate"></span></td>
		        <td><span class="tool-tip-span"  ng-bind="objPaymentdetailRow.currency"></span></td>
		        <td><span class="tool-tip-span"  ng-bind="objPaymentdetailRow.exchangeRate"></span></td>
		        <td><span class="tool-tip-span"  ng-bind="objPaymentdetailRow.tcAmount  | number:2"></span></td>
		        <td><span class="tool-tip-span"  ng-bind="objPaymentdetailRow.bcAmount  | number:2"></span></td>
		        <td><span class="tool-tip-span"  ng-bind="objPaymentdetailRow.pendingAmount  | number:2"></span></td>
		        <td><span class="tool-tip-span"  ng-bind="objPaymentdetailRow.localAmountAed  | number:2"></span></td>
		        <td><span class="tool-tip-span"  ng-bind="objPaymentdetailRow.payTCAmount  | number:2"></span></td>
		        <td><span class="tool-tip-span"  ng-bind="objPaymentdetailRow.payAmount  | number:2"></span></td>
        <td>
			        <span ng-if="!objPaymentdetailRow.fileList || objPaymentdetailRow.fileList.length == 0">
			            No files
			        </span>
			
			        <div ng-repeat="file in objPaymentdetailRow.fileList">
			            {{$index+1}} )
			            <a href="quotationfilePath/{{file.invoiceno}}/{{file.filename}}"
			               download="{{file.filename}}"
			               style="color: green;">
			               {{file.filename}}
			            </a>
			        </div>
    </td>
         	</tr>
         	</tbody>
        
      </table>
      
      	<div class="padding-right-5">
      		<div class="col-md-4">
          		 
          	</div>
          	<div class="col-md-12" ng-repeat="(trIndex,rowTotal) in listTotalAmtGroupByCurr">
					<div class="form-group " style="display: flex;justify-content: flex-end;">
						<label class="col-md-2 control-label bold">Total {{rowTotal.currency}} :</label>
						
								<label class="col-md-1 control-label">Local Amount(AED)</label>
						<div class="col-md-1">
								<input type="text" class="form-control input-sm" id="localAmountAed" name="localAmountAed"
									ng-model="rowTotal.localAmountAed | number:2" readonly>
						</div>
						<label class="col-md-1 control-label">TC Amount</label>
						<div class="col-md-1">
								<input type="text" class="form-control input-sm" id="totalTCAmount" name="totalTCAmount"
									ng-model="rowTotal.payTCAmount | number:2" readonly>
						</div>
						<label class="col-md-1 control-label">BC Amount</label>
						<div class="col-md-1">
								<input type="text" class="form-control input-sm" id="totalBCAmount" name="totalBCAmount"
									ng-model="rowTotal.payAmount  | number:2" readonly>
						</div>
					</div>
			</div>
        </div>
        
       
      </div>
      
      <div class="form-actions">
        <div class="row">
         <div class="col-md-12">
          <button class="btn btn-danger" ng-click="close()" type="button">
           <i class="fa fa-close"></i>
           Close
          </button>
           <button class="btn btn-success" ng-click="printPaymentInfoDiv(paymentOrder.paymentOrderNo)"  type="button">
        	  Print
          </button>
            <button  class="btn btn-primary"
            id="exportXl"   data-ng-click="excel(paymentOrder.paymentOrderNo);"
            type="button">
            <i class="fa fa-print"></i> Export Excel
            </button>
             <security:authorize access="hasRole('F0257_${approve}')">
            <%--
              A payment order raised from a Cash / Bank Payment draft is not approvable
              here - it is approved automatically when that payment clears its own final
              approval. Approve and Reject are withheld and the source draft is named, so
              nobody waits on an approval that will never come from this screen.
            --%>
            <button ng-if="paymentOrder.status == 'Pending' && !paymentOrder.draftNo" class="btn btn-info" ng-click="approvePaymentInformation(paymentOrder.paymentOrderNo)"  type="button">
        	  Approve
          	</button>
          	 <button ng-if="paymentOrder.status == 'Pending' && !paymentOrder.draftNo" class="btn btn-danger" ng-click="rejectPaymentInformation(paymentOrder.paymentOrderNo)"  type="button">Reject</button>
          	 <span ng-if="paymentOrder.status == 'Pending' && paymentOrder.draftNo"
          	       class="text-info" style="display:inline-block;padding:7px 12px;font-weight:600;">
          	  <i class="fa fa-info-circle"></i>
          	  POR Created From Draft Payment ({{paymentOrder.draftNo}}) &ndash;
          	  cannot be approved here, it will auto approve once the payment is approved
          	 </span>
          </security:authorize>
         </div>
        </div>
      </div>
	<!-- sub table Ends -->
   </form>
  </div>
 </div>
</div>
