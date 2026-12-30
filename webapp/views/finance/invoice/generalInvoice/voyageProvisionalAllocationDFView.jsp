<style>
.custom-width-height .ngdialog-content {
    width: 100%;  /* Set the desired width */
    height: 80%; /* Set the desired height */
    position: fixed;
    top: 50%;
    left: 50%;
    transform: translate(-50%, -50%);
    margin: 0;
}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
      <%@include file="/views/layout/panel-header-form.jsp"%>
      <input type="hidden" value="${form_code}" id="form_code_id">
      <div class="panel-body">
       <form name="purchaseInvoiceForm" class="form-horizontal" novalidate>
        <div class="row book-widget-row">
       <div class="col-sm-12 col-md-4 col-lg-4">
        <fieldset>
         <div class="form-group">
          <label class="col-md-5 control-label"> Company
           
          </label>
          <div class="col-md-7" >
          <input type="text" class="form-control input-sm text-right"
											name="Company" ng-model="purchaseInvoiceData.companyName"
											id="Company" friendly-name="Company" disabled="true"/>
<!--            <selectivity ng-if="edit" disabled="edit" list="companyList" ng-model="purchaseInvoiceData.company" property="purchaseInvoiceData.company" -->
<!--            id="company_id" object="company" name="company_id" -->
<!--            validation="required" friendly-name="Company" form-name = "purchaseInvoiceForm"></selectivity> -->
          </div>
         </div>
         <div class="form-group">
                    <label for="inputPassword" class="control-label col-md-5">Invoice Date
                    </label>
                    <div class="col-md-7">
<!--                       <div class="input-group input-append date" id="pi_date"> -->
<!--                          <input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy" -->
<!--                          ng-model="purchaseInvoiceData.puchaseInvoiceDate" name="Date" id="purchase_invoice_date" -->
<!--                          validation="required" friendly-name="Invoice Date" ng-blur="datevalidation(purchaseInvoiceData.puchaseInvoiceDate)"> -->
<!--                        <span class="input-group-addon add-on"> -->
<!--                                 <span class="glyphicon glyphicon-calendar"></span> -->
<!--                              </span> -->

<ng-bs3-datepicker
												data-ng-model="purchaseInvoiceData.puchaseInvoiceDate"
												id="purchase_invoice_date" name="Date"
												form-name="purchaseInvoiceForm"
												data-ng-change="checkDatesCL(purchaseInvoiceData.puchaseInvoiceDate)"
												friendly-name="Invoice Date" validation="required" />
<!--                       </div> -->
                    </div>
                  </div>
                  <div class="form-group">
          <label class="col-md-5 control-label"> Agent
           
          </label>
          <div class="col-md-7">
          <input type="text" class="form-control input-sm text-right"
											name="supplier_id" ng-model="purchaseInvoiceData.supplierName"
											id="supplier_id" friendly-name="supplier" disabled="true"/>
<!--               <selectivity list="supplierList" property="purchaseInvoiceData.supplier" ng-model="purchaseInvoiceData.supplier"  id="supplier_id" name="supplier_id" -->
<!--            object="supplier" validation="required" friendly-name="supplier" form-name = "purchaseInvoiceForm"></selectivity> -->
          </div>
         </div>
                  <div class="form-group">
                    <label for="inputPassword" class="control-label col-md-5">Description</label>
                   <div class="col-md-7">
                    <textarea rows="2" cols="4" class="form-control resize-vertical" name="Description" ng-model="purchaseInvoiceData.description" ng-disabled = true>
                    </textarea>
                   </div>
                  </div>
                  
                  
                  <!-- ADDED BY SUGAND REQUESTED BY AKHIL AND KISHORE -->
                   <div class="form-group">
                    <label for="inputPassword" class="control-label col-md-5">File</label>
                   <div class="col-md-7">
                    <div class="input-group">
								  <input type="file" class="form-control btn-primary" name="file" 
								  ng-model="file"  friendly-name="File Upload" form-name="purchaseInvoiceForm"
								  onchange="angular.element(this).scope().uploadFile(this)" />
								  
								  	<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-disabled="purchaseInvoiceData.addblock" ng-click="adduploadfiles()" data-toggle="tooltip" title="Add File">
											<i class="fa fa-plus"></i>
										</button>
									</span>
									</div>
                   </div>
                  </div>
					
					<div class="col-sm-12 col-md-4 col-lg-4">
						<div class="" ng-repeat="(tIndex, filelist) in purchaseInvoiceData.files">
								<a id="tbnewExport{{tIndex}}" style="display: none"
												href="vpaPath/{{filelist.piaNo}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a> 
												<div ng-if="filelist.piaNo!=''">
												{{tIndex+1}} )
												<a href="vpaPath/{{filelist.piaNo}}/{{filelist.filename}}"
													download="{{filelist.filename}}" style="color: green">{{filelist.filename}}</a>
													</div>
											<!-- <div ng-if="filelist.piaNo!=''">
											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)" style="color:green">{{filelist.filename}}</a>
											</div> -->
											
											<div ng-if="filelist.piaNo==''">
											{{tIndex+1}} ) <a style="color:green">{{filelist.filename}}</a>
											<button class="btn btn-default input-sm" type="button"
											ng-click="deleteuploadfiles(filelist.filename)" data-toggle="tooltip" title="Delete file">
											<i class="fa fa-trash"></i>
										</button>
											</div>
							
							</div>
					</div>
                  <!-- END -->
                  
                 <!--   <div class="form-group">
                    <label for="inputPassword" class="control-label col-md-5">Remarks</label>
                   <div class="col-md-7">
                    <textarea rows="2" cols="4" class="form-control resize-vertical" name="Remarks" ng-model="purchaseInvoiceData.remarks">
                    </textarea>
                   </div>
                  </div> -->
        </fieldset>
       </div>
           <div class="col-sm-12 col-md-4 col-lg-4">
        <fieldset>
         <div class="form-group">
          <label class="col-md-5 control-label"> Party Invoice No 
          </label>
          <div class="col-md-7">
           <input type="text" class="form-control input-sm" ng-model="purchaseInvoiceData.partyInvoiceNo"
           name="Party Invoice No" friendly-name="Party Invoice No" ng-blur="checkPartyInv(purchaseInvoiceData.partyInvoiceNo)">
          </div>
         </div>
         <div class="form-group">
                    <label for="inputPassword" class="control-label col-md-5">Party Invoice Date </label>
                    <div class="col-md-7">
                      <div class="input-group input-append date" id="party_date">
                         <input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
                          ng-model="purchaseInvoiceData.partyInvoiceDate" name="Party Invoice Date" id="party_invoice_date"
                          friendly-name="Party Invoice Date" > 
                          <span class="input-group-addon add-on">
                                <span class="glyphicon glyphicon-calendar"></span>
                             </span>
                                </div>
                    </div>
                  </div>
         <div class="form-group">
          <label class="col-md-5 control-label"> Currency 
          </label>
          <div class="col-md-7">
            <input type="text" class="form-control input-sm" ng-model="purchaseInvoiceData.currency"
            name="Currency" validation="required" friendly-name="Currency" readonly> 
<!--            <selectivity list="currencyList" property="purchaseInvoiceData.currency" name="Currency"   -->
<!--            id="currency" object="currency" validation="required" friendly-name="Currency" form-name = "purchaseInvoiceForm" -->
<!--            ng-model="purchaseInvoiceData.currency" disabled="true"></selectivity> -->
          </div>
         </div>
         <div class="form-group">
          <label class="col-md-5 control-label"> TC Amount
          </label>
          <div class="col-md-7">
           <input type="text" class="form-control input-sm text-right" ng-model="totalTCAmount"
            name="TC Amount" disabled="true" friendly-name="TC Amount"
            validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=TC Amount Should be 2 digit|required"  step="0.01">
          </div>
         </div>
                 </fieldset>
       </div>
           <div class="col-sm-12 col-md-4 col-lg-4">
           <div class="form-group">
          <label class="col-md-5 control-label"> Purchase Order No
          </label>
          <div class="col-md-7">
           <!-- <select class="form-control input-sm" name="Purchase No" ng-model="purchaseInvoiceData.purchaseOrderNo"
           data-ng-options="r.purchaseOrderNo as r.purchaseOrderNo for r in purchaseOrderList" ng-change="getPurchaseCur(purchaseInvoiceData.purchaseOrderNo)">
            <option value="" selected="selected">--Select--</option>
           </select> -->
  <input type="text" class="form-control input-sm" ng-model="purchaseInvoiceData.purchaseOrderNo" name="purchaseOrder_id" friendly-name="purchaseOrder_id" disabled="true">
<!--            <selectivity list="purchaseOrderList" property="purchaseInvoiceData.purchaseOrderNo" id="purchaseOrder_id" object="purchaseOrder"></selectivity> -->

          </div>
         </div>

            <div class="form-group" ng-if="!purchaseInvoiceData.isDueDate">
                    <label for="inputPassword" class="control-label col-md-5">Due Date</label>
                    <div class="col-md-7">
                      <div class="input-group input-append date" id="du_date">
                         <input type="text" class="form-control input-sm" name="Due Date"
                         placeholder="dd/mm/yyyy" id="due_date"
                         ng-model="purchaseInvoiceData.dueDate" validation="required" friendly-name="Due Date" >
                         <span class="input-group-addon add-on">
                                <span class="glyphicon glyphicon-calendar"></span>
                             </span>
                                </div>
                    </div>
                  </div>
                  <div class="form-group">
           <label class="col-md-5 control-label"> Exchange Rate 
           </label>
           <div class="col-md-7">
            <input type="text" class="form-control input-sm text-right"  ng-model="purchaseInvoiceData.exchangeRate" disabled="true"
             name="Exchange Rate"  ng-pattern-restrict="^\d+(?:\.\d{0,3})?$" friendly-name="Exchange Rate" ng-blur="exchageratehdr(purchaseInvoiceData.exchangeRate)">
           </div>
         </div>
         
         <div class="form-group">
          <label class="col-md-5 control-label"> BC Amount
          </label>
          <div class="col-md-7">
           <input type="text" class="form-control input-sm text-right" ng-model="totalBCAmount" disabled="true"
            name="Amount" validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=BC Amount Should be 2 digit|required"  step="0.01" friendly-name="BC Amount" ng-blur="exchageratehdr(purchaseInvoiceData.exchangeRate)" >
          </div>
         </div>

       </div>
      </div>
      <div class="table-responsive clear"  style='overflow-x:scroll;overflow-y:hidden'>
<!--       <table style="width: 250%;max-width: 300%;margin-bottom: 20px;border-bottom :1px solid;border-left :1px solid ;border-top: 1px solid ;background: #42a5f5 !important;">
 -->            <table class="table table-striped b-t b-light" style="width:150%;max-width: 200%;margin-bottom: 20px;">
             <thead>
               <tr>
                 <th colspan=1 class="width_1"></th>
                 <th colspan=1  class="width_4 text-center">Company</th>
                 <th colspan=1  class="width_8 text-center">Account Name</th>
                 <th colspan=1 class="width_8 text-center">Sub Account Code</th>
                 <th colspan=1  class="width_6 text-center">Voyage</th>
                 <th colspan=1  class="width_5 text-center">Port</th>
                 <th colspan=1  class="width_5 text-center">Corrected Est Amt</th>
                 <th colspan=1  class="width_5 text-center">Est Amt</th>
                 <th colspan=1  class="width_1 text-center">Partial Alloc</th>
                 <th colspan=1 class=" width_5 text-center">Currency</th>
                 <th colspan=1 class=" width_4 text-center">Rate</th>
                 <th colspan=1 class="width_5 text-center">TC Amt</th>
                 <th colspan=1 class="width_5 text-center">BC Amt</th>
                 <th colspan=1 class="width_5 text-center">Balance Provision Amt</th>
                  <th colspan=1 class="width_12 text-center">Remarks</th>
               </tr>
             </thead>
             <tbody ng-repeat="(trIndex, row) in purchaseInvoiceData.purchaseInvoiceDetail">
              <tr>
           <td><label class="i-checks m-b-none"> <input type="checkbox" ng-model="row.select"><i></i></label></td>
         <!-- <td>
          <selectivity list="subGrpList" property="row.subGrpCode" id="subGroupCode{{trIndex}}" object="subGroup"></selectivity>
         </td> -->
         <td>
          <input type="text" class="form-control input-sm" ng-model="row.companyName" id="company{{trIndex}}" name="company{{trIndex}}" friendly-name="{{ 'Row' + $index + '(Company)'}}" disabled="true">
<!--           <selectivity list="companyList" property="row.companyCode" id="companyCode{{trIndex}}" -->
<!--           ng-model="row.companyCode" name ="companyCode{{trIndex}}" validation="required" -->
<!--           friendly-name="{{ 'Row' + $index + '(Company)'}}" form-name = "purchaseInvoiceForm"></selectivity> -->
         </td>

         <td>
          <input type="text" class="form-control input-sm" ng-model="row.accountHeadName" id="accountHeadCode{{trIndex}}" name="accountHeadCode{{trIndex}}" friendly-name="{{ 'Row' + $index + '(Account Head)'}}" disabled="true">
<!--           <selectivity list="accountList" property="row.accountHeadCode" id="accountHeadCode{{trIndex}}" object="account" -->
<!--           ng-model="row.accountHeadCode" name ="accountHeadCode{{trIndex}}" validation="required" -->
<!--           friendly-name="{{ 'Row' + $index + '(Account Head)'}}" form-name = "purchaseInvoiceForm"></selectivity> -->
         </td>
         <td>
           <input type="text" class="form-control input-sm" ng-model="row.subAccountCode" id="subAccountCode{{trIndex}}" name="subAccountCode{{trIndex}}" disabled="true">
<!--           <selectivity list="row.subAcctList" property="row.subAccountCode" id="subAcctCode{{trIndex}}" -->
<!--           ng-model="row.subAccountCode" name ="subAccountCode{{trIndex}}" disabled="row.subAcctDisable"></selectivity> -->
         </td>
         <td>
         <div class="col-md-9" style="padding:0px;margine:0px;">
           <input type="text" class="form-control input-sm" ng-model="row.voyageCode" id="voyageCode{{trIndex}}" name="voyageCode{{trIndex}}" disabled="true">
<!--          	<selectivity list="voyageList" property="row.voyageCode" id="voyageCode{{trIndex}}" ></selectivity> -->
         </div>
<!--          <div class="col-md-2" style="padding:5px;"> -->
<!--          	<button ng-click="showEstAmt(row.accountHeadCode,row.voyageCode,row.companyCode)" class="btn btn-xs btn-primary" type="button" data-toggle="tooltip" title="" ng-disabled="disabled"> -->
<!--          		<i class="fa fa-list-alt"></i> -->
<!--          	</button> -->
<!--          </div> -->
         </td>

                <td>
                    <div class="col-md-9" style="padding:0px;margine:0px;">
                    <input type="text" class="form-control input-sm" ng-model="row.portCode" id="portCode{{trIndex}}" name="portCode{{trIndex}}" disabled="true">
<!--           <selectivity list="row.portList" property="row.portCode" id="portCode{{trIndex}}" ></selectivity> -->
            </div>
            
<!--                  <div class="col-md-2" style="padding:5px;" ng-if="row.portCode!=''&&row.accountHeadCode=='20050005'&&row.portChargeStatus"> -->
           
<!--                  	<i class="fa fa-info-circle text-primary" style="cursor:pointer;" ng-click="chargesInfo1(row,trIndex)" data-toggle="tooltip" data-original-title="Info" tooltip></i> -->
<!--                  </div> -->
<!--                   <div class="col-md-2" style="padding:5px;" ng-if="row.portCode!=''&&row.accountHeadCode=='20050001'&&row.agencyChargeStatus"> -->
           
<!--                  	<i class="fa fa-info-circle text-primary" style="cursor:pointer;" ng-click="chargesOprAgencyInfo(row,trIndex)" data-toggle="tooltip" data-original-title="Info" tooltip></i> -->
<!--                  </div> -->
                 
<!--                  <div class="col-md-2" style="padding:5px;" ng-if="row.portCode!=''&&row.accountHeadCode=='20050031'|| row.accountHeadCode=='10090030'&&row.agencyMonFeeStatus"> -->
           
<!--                  	<i class="fa fa-info-circle text-primary" style="cursor:pointer;" ng-click="chargesOprMonitoringInfo(row,trIndex)" data-toggle="tooltip" data-original-title="Info" tooltip></i> -->
<!--                  </div> -->
                 
<!--                     <div class="col-md-2" style="padding:5px;" ng-if="row.portCode!=''&&row.accountHeadCode=='20050002'&&row.otherChargeStatus"> -->
           
<!--                  	<i class="fa fa-info-circle text-primary" style="cursor:pointer;" ng-click="chargesOprOtherInfo(row,trIndex)" data-toggle="tooltip" data-original-title="Info" tooltip></i> -->
<!--                  </div> -->
                 
<!--                   <div class="col-md-2" style="padding:5px;" ng-if="row.portCode!=''&& row.accountHeadCode=='20050004' && row.THCChargeStatus -->
<!--                   && (row.portCode.indexOf('PSA') > -1  -->
<!--                                             || row.portCode.indexOf('CNXMN') > -1 -->
<!--                                             || row.portCode.indexOf('CNHUA') > -1 -->
<!--                                             || row.portCode.indexOf('CNSHA') > -1 -->
<!--                                             || row.portCode.indexOf('CNNGB') > -1 -->
<!--                                             || row.portCode.indexOf('KRINC') > -1 -->
<!--                                             || row.portCode.indexOf('KRPUS') > -1 -->
<!--                                             || row.portCode.indexOf('KRKAN') > -1 -->
<!--                                             || row.portCode.indexOf('CNTSN') > -1 -->
<!--                                             || row.portCode.indexOf('CNTAO') > -1 -->
<!--                                             || row.portCode.indexOf('CNSHK') > -1 -->
<!--                                             || row.portCode.indexOf('CNXGG') > -1) > -1"> -->
           
<!--                  	<i class="fa fa-info-circle text-primary" style="cursor:pointer;" ng-click="chargesOprTHCInfo(row,trIndex)" data-toggle="tooltip" data-original-title="Info" tooltip></i> -->
<!--                  </div> -->
                 
                 
<!--                     <div class="col-md-2" style="padding:5px;" ng-if="row.portCode!=''&& row.accountHeadCode=='20050017' && row.TSTHCChargeStatus -->
<!--                   && (row.portCode.indexOf('SARGT') > -1  -->
<!--                                             || row.portCode.indexOf('SASCT') > -1 -->
<!--                                             || row.portCode.indexOf('NCT') > -1 -->
<!--                                             || row.portCode.indexOf('SAJED') > -1)"> -->
           
<!--                  	<i class="fa fa-info-circle text-primary" style="cursor:pointer;" ng-click="chargesOprTSTHCInfo(row,trIndex)" data-toggle="tooltip" data-original-title="Info" tooltip></i> -->
<!--                  </div> -->
         </td>
         
          <td> <div class="row">
                    <div class="col-xs-10 padding-0">
                      <input type="text" class="form-control input-sm" ng-model="row.sysBcAmount" id="sysBcAmount{{trIndex}}" name="sysBcAmount{{trIndex}}" readonly><!-- readonly -->
                 </div> 
                <!--  <div class="col-xs-2 padding-left-0 padding-right-0 padding-top-5" ng-if="row.estAmount>0">
                 	<i class="fa fa-info-circle text-primary" style="cursor:pointer;" ng-click="chargesInfo(row)" data-toggle="tooltip" data-original-title="Info" tooltip></i>
                 </div> -->
                </div>
          </td>
          
         <td> <div class="row">
                    <div class="col-xs-10 padding-0">
                      <input type="text" class="form-control input-sm" ng-model="row.estAmount" id="estAmount{{trIndex}}" name="estAmount{{trIndex}}" readonly><!-- readonly -->
                 </div> 
<!--                  <div class="col-xs-2 padding-left-0 padding-right-0 padding-top-5" ng-if="row.estAmount>0 || row.sysBcAmount>0"> -->
<!--                  	<i class="fa fa-info-circle text-primary" style="cursor:pointer;" ng-click="check(row)" data-toggle="tooltip" data-original-title="Info" tooltip></i> -->
                 	
<!--                  </div> -->
                 <div class="col-xs-2 padding-left-0 padding-right-0" ng-if="row.estAmount>0">
                 <i class="fa fa-info-circle text-primary" style="cursor:pointer;color:red" ng-click="allocateCheck(row)" data-toggle="tooltip" data-original-title="Allocated Info" tooltip></i>
                 </div>
               </div>
<!--                 <a id="tbPortExcelExport" style="display:none" href="filePath/PortTariffDetails.xls" download="PortTariffDetails.xls"></a> -->
          </td>
               <td class="text-center">
        <!--   <selectivity list="approveList" property="row.status" id="status{{trIndex}}" name ="status{{trIndex}}" validation="required" ng-model="row.status"
          friendly-name="{{ 'Row' + $index + '(Status)'}}" form-name = "purchaseInvoiceForm"></selectivity> -->
          <label class="i-checks m-b-none"> <input type="checkbox" ng-click="setStatus(row)" ng-model="row.allocType" id="allocType{{trIndex}}" ><i></i></label>
         </td>
               <td>
               
               <div class="row">
               <input type="text" class="form-control input-sm" ng-model="row.currency" id="currency{{trIndex}}" name="currency{{trIndex}}" disabled="true">
<!--                     <div class="row"  ng-if="(row.companyCode=='C0001' || (row.companyCode=='C0028' && row.subAccountCode!='VGFS0002' && row.subAccountCode!='VGLO0005' )) && (!row.isCurrencyBlocked && row.subAcctDisable==false && row.subAccountCode.startsWith('V') )"> -->
<!--                       <input type="text" class="form-control input-sm" id="currency{{trIndex}}" ng-model="row.currency"  name="currency{{trIndex}}"
<!--                       validation="required" friendly-name="{{ 'Row' + $index + '(Currency)'}}" readonly> --> 
<!--                        <selectivity list="currencyList" property="row.currency" id="currency{{trIndex}}" object="currency" name="currency{{trIndex}}" -->
<!--                       validation="required" friendly-name="{{ 'Row' + $index + '(Currency)'}}" ng-model="row.currency" property="row.currency" disabled="true"></selectivity> -->
<!--                  </div> -->
                </div>
<!--                 <div class="row"> -->
<!--                     <div class="row"  ng-if="(row.companyCode=='C0029')|| (row.isCurrencyBlocked ) || (((row.companyCode!='C0001' || row.companyCode!='C0028') || row.isCurrencyBlocked ) && (row.subAcctDisable==false||row.subAcctDisable==true) && (!row.subAccountCode.startsWith('V') || row.isCurrencyBlocked))"> -->
<!--                       <input type="text" class="form-control input-sm" id="currency{{trIndex}}" ng-model="row.currency"  name="currency{{trIndex}}"
<!--                       validation="required" friendly-name="{{ 'Row' + $index + '(Currency)'}}" > --> 
<!--                        <selectivity list="currencyList" property="row.currency" id="currency{{trIndex}}" object="currency" name="currency{{trIndex}}" -->
<!--                       validation="required" friendly-name="{{ 'Row' + $index + '(Currency)'}}" ng-model="row.currency" property="row.currency" ></selectivity> -->
<!--                  </div> -->
<!--                 </div> -->
                
<!--                  <div class="row"> -->
<!--                     <div class="row"  ng-if="(row.companyCode=='C0028' && row.subAccountCode=='VGFS0002') || (row.companyCode=='C0028' && row.subAccountCode=='VGLO0005')"> -->
<!--                       <input type="text" class="form-control input-sm" id="currency{{trIndex}}" ng-model="row.currency"  name="currency{{trIndex}}"
<!--                       validation="required" friendly-name="{{ 'Row' + $index + '(Currency)'}}" readonly> --> 
<!--                        <selectivity list="currencyList" property="row.currency" id="currency{{trIndex}}" object="currency" name="currency{{trIndex}}" -->
<!--                       validation="required" friendly-name="{{ 'Row' + $index + '(Currency)'}}" ng-model="row.currency" property="row.currency"></selectivity> -->
<!--                  </div> -->
<!--                 </div> -->
                
                
                
               </td>
               
               <td> <div class="row">
                    <div class="col-xs-12">
                    <input type="text" class="form-control input-sm" ng-model="row.exchangeRate" id="exchangeRate{{trIndex}}" name="exchangeRate{{trIndex}}" disabled="true">
<!--                       <input type="text" class="form-control input-sm text-right" id="exchangeRate{{trIndex}}" ng-model="row.exchangeRate"   -->
<!--                       ng-blur="amountCalculationexchange(row.exchangeRate,trIndex,row)"  ng-pattern-restrict="^\d+(?:\.\d{0,3})?$" -->
<!--                       name="exchangeRate{{trIndex}}" validation="required" friendly-name="{{ 'Row' + $index + '(Exchange rate)'}}" data-toggle="tooltip" data-original-title="{{row.exchangeRate}}" tooltip> -->
                      
                       <input type="hidden" class="form-control input-sm text-right" id="txtFromCurrency{{trIndex}}" ng-model="row.fromCurrency"  
		           		 name="From Currency{{trIndex}}" ng-pattern-restrict="^\d+(?:\.\d{0,3})?$" readonly />
		           	   <input type="hidden" class="form-control input-sm text-right" id="txtToCurrency{{trIndex}}" ng-model="row.toCurrency"  
		           		 name="To Currency{{trIndex}}" ng-pattern-restrict="^\d+(?:\.\d{0,3})?$" readonly />
                 </div>
                </div>
               </td>
               <td> <div class="row">
                    <div class="col-xs-12">
                      <input type="text" class="form-control input-sm text-right" id="tcAmount{{trIndex}}" ng-model="row.tcAmount"  name="tcAmount{{trIndex}}"
                      ng-blur="amountCalculationTCTable(row.tcAmount,trIndex,row)" data-toggle="tooltip" data-original-title="{{row.tcAmount}}" tooltip
                      validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=TC Amount Should be in 2 decimal places|required"  step="0.01" friendly-name="{{ 'Row' + $index + '(TC Amount)'}}">
                 </div>
                </div>
               </td>
               <td> <div class="row">
                    <div class="col-xs-12">
                     <input type="text" class="form-control input-sm text-right"  id="bcAmount{{trIndex}}" ng-model="row.bcAmount" name="bcAmount{{trIndex}}"
                      ng-blur="amountCalculationBCTable(row.bcAmount,trIndex,row)" data-toggle="tooltip" data-original-title="{{row.bcAmount}}" tooltip
                      validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=BC Amount Amount Should be in 2 decimal places|required"  step="0.01" friendly-name="{{ 'Row' + $index + '(BC Amount)'}}">
                </div>
                </div>
               </td>
               <td> <div class="row">
                    <div class="col-xs-12">
                     <input type="text" class="form-control input-sm text-right"  id="balanceAmount{{trIndex}}" ng-model="row.balanceAmount" name="balanceAmount{{trIndex}}" data-toggle="tooltip" data-original-title="{{row.balanceAmount}}" tooltip
                         step="0.01" friendly-name="{{ 'Row' + $index + '(Balance Amount)'}}">
                </div>
                </div>
               </td>

  			<td> <div class="row">
                    <div class="col-xs-12">
                     <textarea rows="2" cols="4" class="form-control resize-vertical" id="Remarks{{trIndex}}"  name="Remarks{{trIndex}}" ng-model="row.remarks" friendly-name="{{ 'Row' + $index + '(Remarks)'}}" 
                     style="margin-top: 0px; margin-bottom: 0px; height: 50px;">
                    </textarea>
                     </div>
                </div>
               </td>
               
             </tr>

           </tbody>
           </table>
             
             <table  style="width: 150%;max-width: 200%;margin-bottom: 20px;">
             <tr>
             <td colspan=1 class="width_1"></td>
             
             <td colspan=1  class="width_4 text-center">
         </td>

         <td colspan=1  class="width_8 text-center">
          
         </td>
         <td colspan=1 class="width_8 text-center">
          
         </td>
         <td  colspan=1  class="width_6 text-center">
         
       
         </td>

               <td colspan=1  class="width_5 text-center">
         </td>
         
         <td colspan=1  class="width_5 text-center"> 
               </td>
               <td colspan=1  class="width_1 text-center">
       
         </td>
               <td colspan=1 class=" width_5 text-center">
                 
               </td>
               <td colspan=1 class=" width_4 text-center"> 
                  
                 <label >Total
          </label>
               </td > 
               <td colspan=1 class="width_5 text-center"> <input type="text" class="form-control input-sm text-right" ng-model="purchaseInvoiceData.estAmt" readonly
           name="TC Total" placeholder="0.0">
               </td>
               <td class="width_1 text-center"></td>
               
               <td colspan=1 class="width_5 text-center"> <input type="text" class="form-control input-sm text-right" ng-model="totalTCAmount" readonly
           name="TC Total" placeholder="0.0">
               </td>
                <td class="width_1 text-center"></td>
               <td colspan=1 class="width_5 text-center"> 
                 <input type="text" class="form-control input-sm text-right" ng-model="totalBCAmount" readonly
           name="BC Total" placeholder="0.0">
               </td>

  			<td colspan=1 class="width_12 text-center"> 
               </td>
               
             </tr>
             </table>
             
             <div class="row">
        <div class="col-sm-12 col-md-12 col-lg-12">
            <div class="content">
              <div class="form-actions">
           <div class="row">
            <div class="col-md-12">
             <button ng-model="add" class="btn btn-success"
               class="btn btn-success" ng-click="onSubmit(purchaseInvoiceForm,purchaseInvoiceData)">
              <i class="fa fa-save"></i> Save
             </button>
             <button class="btn btn-danger" type="reset"
              class="btn btn-success" ng-click="cancel()">
              <i class="fa fa-close"></i> Cancel
             </button>
            </div>
           </div>
          </div><!-- /form-actions -->
         </div>
        </div>
       </div>
           </div> <!-- /table-responsive -->
     </form>
    </div> <!-- /panel-body -->
   </div> <!-- /panel-default -->
  </div>
 </div>
</div>
<script type="text/ng-template" id="allocatedchargesInfo">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
	<legend> Charges Info </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
       <tr>
        <th>Voucher No</th>
        <th>Naration</th>
        <th>Amount</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in allocatedchargesList">
        <td>{{charges.invoiceNo}}</td>
		<td>{{charges.remarks}}</td>
		<td>{{charges.estBcAmountTotal | number:3}}</td>
       </tr>
      </tbody>
     </table>   
    </div>
	
	<div class="col-sm-12 col-md-12 col-lg-12">        
        <div class="form-actions m-b-none">          
      		<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>           
         </div>
    </div>
   </div>

  </div>
 </div>
  </script>