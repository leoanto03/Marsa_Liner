<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style>
.multiple_qt
{
background: orange !important;
}
</style>

<div class="wrapper-md">
 <div class="panel panel-default panel-default-form"  st-table="displayCollection" st-safe-src="rowCollection"  >
  <div class="panel-heading panel-heading-form font-bold">
     <ol class="breadcrumb inline-block padding-left-10">
    <li>
     <a x-ui-sref="app.finance">Finance</a>
    </li>
    <li>
     <a x-ui-sref="app.finance.invoice">Invoice</a>
    </li>
    <li>
     <a x-ui-sref="app.finance.invoice.invoiceGenerate">Debit Note View</a>
    </li>
   </ol>
   </div>
  
   <div class="panel-body float-left padding-0">
   <!-- <form class="form-horizontal" name="invoiceGenerateForm" role="form" ng-submit= "invoiceGenerateForm(invoiceGenerateForm,invoiceGenerateData)" novalidate> -->
   <form class="form-horizontal" name="invoiceGenerateForm" role="form" novalidate>
   <div class="table-responsive " >
    <table class="table table-striped b-t b-light table-hover dataTable no-footer">
<!--      <thead class="dataTables-Main-Head"> -->
<!--       <tr> -->
<!--        <th colspan="5">Vessel</th> -->
<!--        <th colspan="5">{{getinvoiceGenerateData.vesselCode}}</th> -->
<!--        <th colspan="6">Voyage</th> -->
<!--        <th colspan="5">{{getinvoiceGenerateData.voyageId}}</th> -->
<!--      </thead> -->
     <tbody>
       <thead class="dataTables-Main-Head">
      <tr>
<!--       <td class="width_1">Select</td> -->
      <td class="width_1">Vessel</td>
      <td class="width_1">Voyage</td>
      <td class="width_1">BL No</td>
	  <td class="width_1">Invoice No.</td>
      <td class="width_1">POL</td>
      <td class="width_1">POD</td>
      <td class="width_1">Debit Note Date</td>
      <td class="width_1">Currency </td>
      <td class="width_1">Exchange Rate</td>
      <td class="width_2">BC Amount</td>
      <td class="width_1">TC Amount</td>
      <!-- <td class="width_1">Payment Center</td> -->

      </tr>
</thead>
<tr ng-repeat="objItem in displayCollection">
<!--        <td class="width_1 text-center"><label class="i-checks m-b-none"> -->
<!--                <input type="checkbox" name="selectedTypes[]"  ng-model="objItem.selectt"> -->
<!--               <i></i> -->
<!--              </label></td> -->
       <td class="width_1">{{objItem.vesselCode}}</td>
       <td class="width_1">{{objItem.voyage}}</td>
       <td class="width_1">{{objItem.blNo}}</td>
       <td class="width_1">{{objItem.invoiceNo}}</td>
       <td class="width_1">{{objItem.newPol}}</td>
       <td class="width_1">{{objItem.newPod}}</td>
       <td class="width_1">{{objItem.debitNoteDate}}</td>
       <td class="width_1">{{objItem.currencyCode}}</td>
       <td class="width_2">{{objItem.exchangeRate}}</td>
       <td class="width_1">{{objItem.bcAmount}}</td>
       <td class="width_1">{{objItem.tcAmount}}</td>
      </tr>
      <tr x-ng-show="showEmptyLabel">
       <td colspan="6">No Records Found</td>
      </tr>
     </tbody>
    </table>
   </div>
   <div class="form-actions">
			<div class="row">
						<div class="col-md-13">
			
		<button class="btn btn-success" ng-if="userId!='E046' && userId!='E276'"
		type="submit" ng-click="saveDebit()">
	 Generate Debit
	</button>
	&nbsp;&nbsp;
	<button class="btn btn-danger" ng-click="cancel()" type="button">
									<i class="fa fa-close"></i> Cancel
								</button>&nbsp;&nbsp;&nbsp;
<%-- <security:authorize access="hasRole('F0012_${unlock}')">							 --%>
<!-- <button class="btn btn-success" type="button" -->
<!-- 								ng-click="onSubmitPrintPreview(displayCollection)"> -->
<!-- 								<i class="fa fa-print"></i> Proforma Invoice -->
<%-- 							</button></security:authorize> --%>
	</div>
</div>
</div>
   <footer class="panel-footer">
   <%--   <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%> --%>
   </footer>
   </form>
  </div>
 </div>
</div>