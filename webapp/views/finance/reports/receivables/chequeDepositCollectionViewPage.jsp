<style>
.custom-col-md-6 {
	padding-right: 0px;
	padding-left: 0px;
}

.custom-col-md-3 {
	padding-right: 25px;
}

 table.dataTable thead .sorting:after { 
   content: ""; 
 } 
 select{ 
 -webkit-appearance: none; 
   padding: 0; 
  text-indent: 8px; 
   padding : 0 !important; 
 } 
 .input-group-addon{ 
 display:none !important; 
 }
 .form-control[disabled], .form-control[readonly], fieldset[disabled] .form-control { 
  background-color:white !important; 
  border:0px !important; 
 } 
 .b-grey{ 
 border:0px !important;
}
.form-label-control{
line-height: 35px;
}
</style>

<div class="wrapper-md"  style="overflow-y: auto;">
<!-- 	<div class="panel panel-default panel-default-form">
 -->		
<%--  <%@include file="/views/layout/panel-header-form.jsp"%>
 --%>		<div class="panel-body">
			<form name="generalInvoiceForm" class="form-horizontal" novalidate>
				<div class="row" st-table="displayedCollection"
							st-safe-src="rowCollection1">
				<div class="table-responsive">
					<table class="table table-striped b-t b-light">
						<thead>
							<tr>
								
<!-- 								<th colspan=1 class="width_20 text-center">Payer Code</th>
 -->								<th colspan=1 class="width_20 text-center">Voucher No.</th>								
								<th colspan=1 class="width_20 text-center">Date</th>
								<th colspan=1 class="width_20 text-center">Amount</th>
								<th colspan=1 class="width_20 text-center">Cheque No.</th>
							</tr>
						</thead>
						
						<tbody>
							<tr data-ng-repeat="reportObj in displayedCollection">
								
							<!-- 	 <td st-search="mlocode" class="width_20 text-center"><span
													ng-bind="reportObj.payerCode"></span></td> -->
								
								 <td st-search="mlocode" class="width_20 text-center"><span
													ng-bind="reportObj.voucherNo"></span></td>
								 <td st-search="mlocode" class="width_20 text-center"><span
													ng-bind="reportObj.toDate"></span></td>
								 <td st-search="mlocode" class="width_20 text-center"><span
													ng-bind="reportObj.pdcamount"></span></td>
								<td st-search="mlocode" class="width_20 text-center"><span
													ng-bind="reportObj.chequeNo"></span></td>
								
							</tr>
							
						</tbody>
					</table>
					
				</div>
				</div>

				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<!-- <button class="btn btn-danger" ng-if="generalInvoiceTable!=true" ng-click="cancel()" type="button">
								<i class="fa fa-close"></i> Cancel
							</button> -->
							<!-- <button class="btn btn-success" ng-if="generalInvoiceTable!=true" ng-click="printGeneralInvoiceDiv(generalinvoice.invoiceNo)"  type="button">
				        	  Print
				          	</button>  -->
       <!--         <button class="btn btn-danger" ng-if="generalInvoiceTable==true" ng-click="cancel1()" type="button">
        <i class="fa fa-close"></i> Cancel
       </button> -->
       
       
        <button class="btn btn-danger" type="reset" class="btn btn-success" ng-click="closeThisDialog('button')">
       <i class="fa fa-close"></i>
      Cancel
      </button>
						</div>
					</div>
				</div>
				<!-- sub table Ends -->
			</form>
		</div>
<!-- 	</div>
 --></div>
