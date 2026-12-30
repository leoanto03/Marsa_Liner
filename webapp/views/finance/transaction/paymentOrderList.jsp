<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
   <%@include file="/views/layout/panel-header.jsp"%>
  <input type="hidden" value="${form_code}" id="form_code_id">
  <div class="panel-body float-left padding-0" st-table="displayedCollection" st-safe-src="rowCollection">
   <div class="table-responsive ">
   <div class="col-md-12" style="font-size: 14px;padding: 0;color:red;">
		<br>
   <span> &nbsp;&nbsp;&nbsp; * If POR of invoice currency and user selecting Account Heads currency, both are same then user has to select the same Ex.rate to generate the Payment. It's applied from 21/10/2022 onwards.</span><br>
   </div>
    <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid" aria-describedby="dt_basic_info">
     <thead class="dataTables-Main-Head">
     <thead>
     <tr>
       <th class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></th>
            
       <th class="sorting width_10 padding-both-side-5" st-sort="supplierName">Supplier</th>
       <th class="sorting width_6 padding-both-side-5" st-sort="paymentOrderNo">POR No.</th>
       <th class="sorting width_8 padding-both-side-5" st-sort="paymentOrderDate1">Date</th>
       <th class=" width_4 padding-both-side-5" >cur</th>
       <th class=" width_4 padding-both-side-5" >Rate</th>
       <th class=" width_5 padding-both-side-5" >TC Amt</th>
       <th class=" width_5 padding-both-side-5" >BC Amt</th>
       <th class=" width_13 padding-both-side-5" >Company</th>
       <th class=" width_14 padding-both-side-5" >Acct</th>
       <th class=" width_6 padding-both-side-5" >Cur</th>
       <th class=" width_6 padding-both-side-5" >Rate</th>
       <th class=" width_9 padding-both-side-5" >TC Amt</th>
       <th class=" width_10 padding-both-side-5" >BC Amt</th>
       <th class=" width_4 padding-both-side-5" >Chq.No</th>       
       <th class=" width_12 padding-both-side-5" >Chq.Dt</th>
       
      </tr>
      </thead>
    <tbody class="dataTables-Main-Body" ng-repeat="(trIndex,objPaymentOrderItem) in displayedCollection"  ng-controller="tableCtrl">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"    ><!-- ng-controller="paymentOrderSelectivity" -->
       <td><label class="i-checks m-b-none"> <input type="checkbox" ng-if="!isReconcileList" ng-model="objPaymentOrderItem.select" id="select{{trIndex}}" ng-click="selectOne($index,displayedCollection)"><i></i></label></td>
       
       <td class="width_10" data-ng-if="!objPaymentOrderItem.delobj">
        <span tooltip="{{objPaymentOrderItem.supplierName}}" class="tool-tip-span text-wrap" ng-bind="objPaymentOrderItem.supplierName"></span>
           <span data-ng-if="!objPaymentOrderItem.original"
										class="ng-scope"><i
											data-ng-class="!isReconcileList ? 'glyphicon glyphicon-plus' : 'glyphicon glyphicon-minus' "
											data-ng-click="loadSubList($index,objPaymentOrderItem)"
											class="glyphicon glyphicon-plus" style="color: green;" ></i></span>
											   <span data-ng-if="objPaymentOrderItem.delobj"
										class="ng-scope"><i class="glyphicon glyphicon-trash"
																data-ng-click="deleteSubList($index,trIndex)" ></i></span>
       </td>
       
       <td class="width_15" data-ng-if="objPaymentOrderItem.delobj">
        <span tooltip="{{objPaymentOrderItem.supplierName}}" class="tool-tip-span text-wrap" ng-bind="objPaymentOrderItem.supplierName"></span>
           <span data-ng-if="!objPaymentOrderItem.original"
										class="ng-scope"><i
											data-ng-class="!isReconcileList ? 'glyphicon glyphicon-plus' : 'glyphicon glyphicon-minus' "
											data-ng-click="loadSubList($index,objPaymentOrderItem)"
											class="glyphicon glyphicon-plus"></i></span>
											   <span data-ng-if="objPaymentOrderItem.delobj"
										class="ng-scope"><i class="glyphicon glyphicon-trash"
																data-ng-click="deleteSubList($index,trIndex)" style="color:red;"></i></span>
       </td>
    
           
       <td class="width_6 padding-both-side-2" data-ng-if="!objPaymentOrderItem.delobj" ng-bind="objPaymentOrderItem.paymentOrderNo" ></td>
   <td class="width_6 padding-both-side-8" data-ng-if="objPaymentOrderItem.delobj" ng-bind="objPaymentOrderItem.paymentOrderNo"></td>
								
       <td class="width_8 padding-both-side-2" data-ng-if="!objPaymentOrderItem.delobj" ng-bind="objPaymentOrderItem.paymentOrderDate"></td>
              <td class="width_8 padding-both-side-8" data-ng-if="objPaymentOrderItem.delobj" ng-bind="objPaymentOrderItem.paymentOrderDate"></td>
       

       <td class="width_4 padding-both-side-2" data-ng-if="!objPaymentOrderItem.delobj" ng-bind="objPaymentOrderItem.pocurrency"></td>
              <td class="width_4 padding-both-side-8" data-ng-if="objPaymentOrderItem.delobj" ng-bind="objPaymentOrderItem.pocurrency"></td>
       
       <td class="width_4 padding-both-side-2 " data-ng-if="!objPaymentOrderItem.delobj" ng-bind="objPaymentOrderItem.poexchangeRate"></td>
              <td class="width_4 padding-both-side-8" data-ng-if="objPaymentOrderItem.delobj" ng-bind="objPaymentOrderItem.poexchangeRate"></td>
       
       <td class="width_5 padding-both-side-2 " data-ng-if="!objPaymentOrderItem.delobj" ng-bind="objPaymentOrderItem.paymentOrderTCAmount"></td>
              <td class="width_5 padding-both-side-8" data-ng-if="objPaymentOrderItem.delobj" ng-bind="objPaymentOrderItem.paymentOrderTCAmount"></td>
       
       <td class="width_5 padding-both-side-2 " data-ng-if="!objPaymentOrderItem.delobj" ng-bind="objPaymentOrderItem.paymentOrderBCAmount"></td>
              <td class="width_5 padding-both-side-8" data-ng-if="objPaymentOrderItem.delobj" ng-bind="objPaymentOrderItem.paymentOrderBCAmount"></td>
       
	   <td class="width_13 inputGroupContainer" data-ng-if="!objPaymentOrderItem.delobj" >
		 <selectivity list="companyList"
		property="objPaymentOrderItem.companyCode" id="txtCompanyCode" name="companyCode"
		ng-model="objPaymentOrderItem.companyCode"></selectivity>
	   </td>
	   
	   <td class="width_13 inputGroupContainer" data-ng-if="objPaymentOrderItem.delobj">
		 <selectivity list="companyList"
		property="objPaymentOrderItem.companyCode" id="txtCompanyCode" name="companyCode"
		ng-model="objPaymentOrderItem.companyCode"></selectivity>
	   </td>
	   
	   <td class="width_14 inputGroupContainer" data-ng-if="!objPaymentOrderItem.delobj">
		 <selectivity list="acctHeadList"
		property="objPaymentOrderItem.accountHeadCode" id="txtAcctHead" name="acctHead"
		ng-model="objPaymentOrderItem.accountHeadCode"></selectivity>
		
	   </td>
	   
	      <td class="width_14 inputGroupContainer" data-ng-if="objPaymentOrderItem.delobj">
		 <selectivity list="acctlist"
		property="objPaymentOrderItem.accountHeadCode" id="txtAcctHead" name="acctHead"
		ng-model="objPaymentOrderItem.accountHeadCode"></selectivity>
		
	   </td>
	   
	   <td class="width_6 padding-both-side-2 inputGroupContainer" data-ng-if="!objPaymentOrderItem.delobj">
       	<input  type="text" class="form-control input-sm" name="currency" id="currency{{trIndex}}" ng-model="objPaymentOrderItem.currency">
       </td>
     <!--   <td class="width_6 padding-both-side-0 inputGroupContainer" data-ng-if="objPaymentOrderItem.delobj">  </td>
     
       <td class="width_6 padding-both-side-2 inputGroupContainer" ng-if="!objPaymentOrderItem.delobj">
       	<input  type="text" class="form-control input-sm text-right" name="rate" id="exchangeRate{{trIndex}}" ng-model="objPaymentOrderItem.exchangeRate"  ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" > -->
       </td>
        <td class="width_6 padding-both-side-0 inputGroupContainer" ng-if="objPaymentOrderItem.delobj">  </td>
      
        <td class="width_6 padding-both-side-2 inputGroupContainer" ng-if="!objPaymentOrderItem.delobj">
       	<input  type="text" class="form-control input-sm text-right" name="rate" id="exchangeRate{{trIndex}}" ng-model="objPaymentOrderItem.exchangeRate"  ng-pattern-restrict="^\d+(?:\.\d{0,4})?$">
       </td>
        <td class="width_6 padding-both-side-0 inputGroupContainer" ng-if="objPaymentOrderItem.delobj"> </td>
        
       <td class="width_9 padding-both-side-2 inputGroupContainer" data-ng-if="!objPaymentOrderItem.delobj">
       	<input  type="text" class="form-control input-sm text-right" name="amountTC" id="paidAmountTC{{trIndex}}"  ng-model="objPaymentOrderItem.paidAmountTC" ng-keyup="$event.keyCode !== 9 && TCtoBCAmountCalculationForPartyAccountDetTbl(objPaymentOrderItem.paidAmountTC,trIndex,objPaymentOrderItem)" validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=TC Amount Should be 2 digit"  step="0.01">
       </td>
        
       <td class="width_9 padding-both-side-0 inputGroupContainer" data-ng-if="objPaymentOrderItem.delobj">
       </td>
       
       <td class="width_10 padding-both-side-2 inputGroupContainer" data-ng-if="!objPaymentOrderItem.delobj">
       	<input  type="text" class="form-control input-sm text-right" name="amountBC" id="paidAmountBC{{trIndex}}" ng-model="objPaymentOrderItem.paidAmountBC" ng-keyup="$event.keyCode !== 9 && BCtoTCAmountCalculationForPartyAccountDetTbl(objPaymentOrderItem.paidAmountBC,trIndex,objPaymentOrderItem)" validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=BC Amount Should be 2 digit"  step="0.01">
       </td>
       <td class="width_9 padding-both-side-0 inputGroupContainer" data-ng-if="objPaymentOrderItem.delobj">
       </td>
       
       <td class="width_4 padding-both-side-2 inputGroupContainer" data-ng-if="!objPaymentOrderItem.delobj">
       	<input  type="text" class="form-control input-sm" name="chequeNo" id="chequeNo{{trIndex}}" ng-model="objPaymentOrderItem.chequeNo">
       </td>
        <td class="width_4 padding-both-side-0 inputGroupContainer" data-ng-if="objPaymentOrderItem.delobj">
       </td>
       <td class="width_12 padding-left-10 input-group date" data-ng-if="!objPaymentOrderItem.delobj">  
		 <div class="input-group input-append date" id="chequeDate{{trIndex}}">
          <input type="text" class="form-control input-sm" name="subValidTo"  style=" width: 90px; " id="chequeDateVal{{trIndex}}" ng-model="objPaymentOrderItem.chequeDate" placeholder='dd/mm/yyyy' />
          <span class="input-group-addon add-on">
           <span class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
       </td>
         <td class="width_0 padding-left-0 input-group date" data-ng-if="objPaymentOrderItem.delobj">
       </td>
      </tr>
     </tbody>
    </table>
   </div>
      <footer class="panel-footer panel-footer-list">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
    <div class="form-actions">
			<div class="row">
				<div class="col-md-12">
					<security:authorize access="hasRole('${form_code}_${add}')">
   					<button class="btn btn-success" ng-click="generatePayment(displayedCollection)"  type="button">Generate Payment</button>
   					</security:authorize>
   	</div></div></div>
   </footer>
  </div>
  <!-- end widget content -->
 </div>
</div>