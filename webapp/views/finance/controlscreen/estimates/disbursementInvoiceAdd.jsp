<style>
#loading-bar-spinner {
    pointer-events: all;
    border: none;
	width: 100%;
    height: 100%;
	cursor: wait;
    background-color: rgba(0, 0, 0, 0.6);
    left:0px !important;
    top:0% !important;
	display: flex;
	align-items: flex-start;
	justify-content: center;
	padding-top: 50px;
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
           <span style="color: red;">*</span>
          </label>
          <div class="col-md-7" >
           <selectivity ng-if="edit" disabled="edit" list="companyList" ng-model="purchaseInvoiceData.company" property="purchaseInvoiceData.company"
           id="company_id" object="company" name="company_id"
           validation="required" friendly-name="Company" form-name = "purchaseInvoiceForm"></selectivity>
          </div>
          <div class="col-md-7" >
           <selectivity ng-if="!edit" list="companyList" ng-model="purchaseInvoiceData.company" property="purchaseInvoiceData.company"
           id="company_id" object="company" name="company_id"
           validation="required" friendly-name="Company" form-name = "purchaseInvoiceForm"></selectivity>
          </div>
         </div>
         <div class="form-group">
                    <label for="inputPassword" class="control-label col-md-5">Invoice Date
                    <span style="color: red;">*</span></label>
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
           <span style="color: red;">*</span>
          </label>
          <div class="col-md-7">
              <selectivity list="supplierList" property="purchaseInvoiceData.supplier" ng-model="purchaseInvoiceData.supplier"  id="supplier_id" name="supplier_id"
           object="supplier" validation="required" friendly-name="supplier" form-name = "purchaseInvoiceForm"></selectivity>
          </div>
         </div>
                  <div class="form-group">
                    <label for="inputPassword" class="control-label col-md-5">Description</label>
                   <div class="col-md-7">
                    <textarea rows="2" cols="4" class="form-control resize-vertical" name="Description" ng-model="purchaseInvoiceData.description">
                    </textarea>
                   </div>
                  </div>
                  
                  
                  <!-- ADDED BY SUGAND REQUESTED BY AKHIL AND KISHORE -->
                   <div class="form-group">
                    <label for="inputPassword" class="control-label col-md-5">File<span style="color: red;">*</span></label>
                   <div class="col-md-7">
                    <div class="input-group">
								  <input type="file" class="form-control btn-primary" name="file" 
								  ng-model="file" validation="required" friendly-name="File Upload" form-name="purchaseInvoiceForm"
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
           <span style="color: red;">*</span>
          </label>
          <div class="col-md-7">
           <input type="text" class="form-control input-sm" ng-model="purchaseInvoiceData.partyInvoiceNo"
           name="Party Invoice No" validation="required" friendly-name="Party Invoice No" ng-blur="checkPartyInv(purchaseInvoiceData.partyInvoiceNo)">
          </div>
         </div>
         <div class="form-group">
                    <label for="inputPassword" class="control-label col-md-5">Party Invoice Date
                    <span style="color: red;">*</span></label>
                    <div class="col-md-7">
                      <div class="input-group input-append date" id="party_date">
                         <input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
                          ng-model="purchaseInvoiceData.partyInvoiceDate" name="Party Invoice Date" id="party_invoice_date"
                          validation="required" friendly-name="Party Invoice Date">
                          <span class="input-group-addon add-on">
                                <span class="glyphicon glyphicon-calendar"></span>
                             </span>
                                </div>
                    </div>
                  </div>
         <div class="form-group">
          <label class="col-md-5 control-label"> Currency
           <span style="color: red;">*</span>
          </label>
          <div class="col-md-7">
           <!-- <input type="text" class="form-control input-sm" readonly ng-model="purchaseInvoiceData.currency"
            name="Currency" validation="required" friendly-name="Currency"> -->
           <selectivity list="currencyList" property="purchaseInvoiceData.currency" name="Currency"  
           id="currency" object="currency" validation="required" friendly-name="Currency" form-name = "purchaseInvoiceForm"
           ng-model="purchaseInvoiceData.currency" disabled="False"></selectivity>
          </div>
         </div>
         <div class="form-group">
          <label class="col-md-5 control-label"> TC Amount
           <span style="color: red;">*</span>
          </label>
          <div class="col-md-7">
           <input type="text" class="form-control input-sm text-right" ng-model="purchaseInvoiceData.tcAmount"
            name="TC Amount" ng-keyup="amountLocalCalculation(purchaseInvoiceData.tcAmount)"
            friendly-name="TC Amount" validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=TC Amount Should be 2 digit|required"  step="0.01" ng-blur="exchageratehdr(purchaseInvoiceData.exchangeRate)">
          </div>
         </div>
		 
		 <!-- Local Amount (AED) -->
		 <div class="form-group">
				<label class="col-md-5 control-label"> Local Amount (AED)<span
					style="color: red;">*</span>
				</label>
				<div class="col-md-7">
					<input type="text" class="form-control input-sm text-right"
						ng-model="purchaseInvoiceData.localAmount" name="Local Amount" disabled="true"
						step="0.001" friendly-name="Local Amount" format-number/>
				</div>
			</div>
         
         <!-- <div class="form-group">
         <label class="col-md-5 control-label bold"> Is Trade Transaction </label>
         <input type="checkbox" class="checkbox style-0" checked="checked" name="ttl" ng-model="purchaseInvoiceData.tradeFlag" disabled="true"> <i></i>
         </div> -->
         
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

           <selectivity list="purchaseOrderList" property="purchaseInvoiceData.purchaseOrderNo" id="purchaseOrder_id" object="purchaseOrder"></selectivity>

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
            <span style="color: red;">*</span>
           </label>
           <div class="col-md-7">
            <input type="text" class="form-control input-sm text-right"  ng-model="purchaseInvoiceData.exchangeRate"
             name="Exchange Rate" validation="required" ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" friendly-name="Exchange Rate" ng-blur="exchageratehdr(purchaseInvoiceData.exchangeRate)">
           </div>
         </div>
         
         <div class="form-group">
          <label class="col-md-5 control-label"> BC Amount({{companyCurrency}})
           <span style="color: red;">*</span>
          </label>
          <div class="col-md-7">
           <input type="text" class="form-control input-sm text-right" ng-model="purchaseInvoiceData.bcAmount"
            name="Amount" ng-blur="amountCalculation(purchaseInvoiceData.bcAmount)" validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=BC Amount Should be 2 digit|required"  step="0.01" friendly-name="BC Amount" ng-blur="exchageratehdr(purchaseInvoiceData.exchangeRate)" >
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
                 <th colspan=1  class="width_4 text-center">Company<span style="color: red;">*</span></th>
                 <th colspan=1  class="width_8 text-center">Account Name<span style="color: red;">*</span></th>
                 <th colspan=1 class="width_8 text-center">Sub Account Code<span style="color: red;">*</span></th>
                 <th colspan=1  class="width_6 text-center">Voyage</th>
                 <th colspan=1  class="width_5 text-center">Port</th>
                 <th colspan=1  class="width_5 text-center">Corrected Est Amt</th>
                 <th colspan=1  class="width_5 text-center">Est Amt</th>
                 <th colspan=1  class="width_1 text-center">Partial Alloc</th>
                 <th colspan=1 class=" width_5 text-center">Currency<span style="color: red;">*</span></th>
                 <th colspan=1 class=" width_4 text-center">Rate<span style="color: red;">*</span></th>
				 <th colspan=1 class="width_5 text-center">Local Amt (AED)<span style="color: red;">*</span></th>
                 <th colspan=1 class="width_5 text-center">TC Amt<span style="color: red;">*</span></th>
                 <th colspan=1 class="width_5 text-center">BC Amt ({{companyCurrency}})<span style="color: red;">*</span></th>
                 <th colspan=1 class="width_5 text-center">Balance Provision Amt ({{companyCurrency}})</th>
                  <th colspan=1 class="width_12 text-center">Remarks</th>
               </tr>
             </thead>
             <tbody ng-repeat="(trIndex, row) in purchaseInvoiceData.purchaseInvoiceDetail" ng-controller="tableCtrl">
              <tr>
           <td><label class="i-checks m-b-none"> <input type="checkbox" ng-model="row.select"><i></i></label></td>
         <!-- <td>
          <selectivity list="subGrpList" property="row.subGrpCode" id="subGroupCode{{trIndex}}" object="subGroup"></selectivity>
         </td> -->
         <td>
          <selectivity list="companyList" property="row.companyCode" id="companyCode{{trIndex}}"
          ng-model="row.companyCode" name ="companyCode{{trIndex}}" validation="required"
          friendly-name="{{ 'Row' + $index + '(Company)'}}" form-name = "purchaseInvoiceForm"></selectivity>
         </td>

         <td>
          <selectivity list="accountList" property="row.accountHeadCode" id="accountHeadCode{{trIndex}}" object="account"
          ng-model="row.accountHeadCode" name ="accountHeadCode{{trIndex}}" validation="required"
          friendly-name="{{ 'Row' + $index + '(Account Head)'}}" form-name = "purchaseInvoiceForm"></selectivity>
         </td>
         <td>
          <selectivity list="row.subAcctList" property="row.subAccountCode" id="subAcctCode{{trIndex}}"
          ng-model="row.subAccountCode" name ="subAccountCode{{trIndex}}" disabled="row.subAcctDisable"></selectivity>
         </td>
         <td>
         <div class="col-md-9" style="padding:0px;margine:0px;">
         	<selectivity list="voyageList" property="row.voyageCode" id="voyageCode{{trIndex}}" ></selectivity>
         </div>
         <div class="col-md-2" style="padding:5px;">
         	<button ng-click="showEstAmt(row.accountHeadCode,row.voyageCode,row.companyCode)" class="btn btn-xs btn-primary" type="button" data-toggle="tooltip" title="" ng-disabled="disabled">
         		<i class="fa fa-list-alt"></i>
         	</button>
         </div>
         </td>

                <td>
                    <div class="col-md-9" style="padding:0px;margine:0px;">
          <selectivity list="row.portList" property="row.portCode" id="portCode{{trIndex}}" ></selectivity>
            </div>
            
                 <div class="col-md-2" style="padding:5px;" ng-if="row.portCode!=''&&row.accountHeadCode=='20050005'&&row.portChargeStatus">
           
                 	<i class="fa fa-info-circle text-primary" style="cursor:pointer;" ng-click="chargesInfo1(row,trIndex)" data-toggle="tooltip" data-original-title="Info" tooltip></i>
                 </div>
                  <div class="col-md-2" style="padding:5px;" ng-if="row.portCode!=''&&row.accountHeadCode=='20050001'&&row.agencyChargeStatus">
           
                 	<i class="fa fa-info-circle text-primary" style="cursor:pointer;" ng-click="chargesOprAgencyInfo(row,trIndex)" data-toggle="tooltip" data-original-title="Info" tooltip></i>
                 </div>
                 
                 <div class="col-md-2" style="padding:5px;" ng-if="row.portCode!=''&&row.accountHeadCode=='20050031'|| row.accountHeadCode=='10090030'&&row.agencyMonFeeStatus">
           
                 	<i class="fa fa-info-circle text-primary" style="cursor:pointer;" ng-click="chargesOprMonitoringInfo(row,trIndex)" data-toggle="tooltip" data-original-title="Info" tooltip></i>
                 </div>
                 
                    <div class="col-md-2" style="padding:5px;" ng-if="row.portCode!=''&&row.accountHeadCode=='20050002'&&row.otherChargeStatus">
           
                 	<i class="fa fa-info-circle text-primary" style="cursor:pointer;" ng-click="chargesOprOtherInfo(row,trIndex)" data-toggle="tooltip" data-original-title="Info" tooltip></i>
                 </div>
                 
                  <div class="col-md-2" style="padding:5px;" ng-if="row.portCode!=''&& row.accountHeadCode=='20050004' && row.THCChargeStatus
                  && (row.portCode.indexOf('PSA') > -1 
                                            || row.portCode.indexOf('CNXMN') > -1
                                            || row.portCode.indexOf('CNHUA') > -1
                                            || row.portCode.indexOf('CNSHA') > -1
                                            || row.portCode.indexOf('CNNGB') > -1
                                            || row.portCode.indexOf('KRINC') > -1
                                            || row.portCode.indexOf('KRPUS') > -1
                                            || row.portCode.indexOf('KRKAN') > -1
                                            || row.portCode.indexOf('CNTSN') > -1
                                            || row.portCode.indexOf('CNTAO') > -1
                                            || row.portCode.indexOf('CNSHK') > -1
                                            || row.portCode.indexOf('CNXGG') > -1) > -1">
           
                 	<i class="fa fa-info-circle text-primary" style="cursor:pointer;" ng-click="chargesOprTHCInfo(row,trIndex)" data-toggle="tooltip" data-original-title="Info" tooltip></i>
                 </div>
                 
                 
                    <div class="col-md-2" style="padding:5px;" ng-if="row.portCode!=''&& row.accountHeadCode=='20050017' && row.TSTHCChargeStatus
                  && (row.portCode.indexOf('SARGT') > -1 
                                            || row.portCode.indexOf('SASCT') > -1
                                            || row.portCode.indexOf('NCT') > -1
                                            || row.portCode.indexOf('SAJED') > -1)">
           
                 	<i class="fa fa-info-circle text-primary" style="cursor:pointer;" ng-click="chargesOprTSTHCInfo(row,trIndex)" data-toggle="tooltip" data-original-title="Info" tooltip></i>
                 </div>
         </td>
         
          <td> <div class="row">
                    <div class="col-xs-10 padding-0">
                      <input type="text" class="form-control input-sm" ng-model="row.sysBcAmount | number:3" id="sysBcAmount{{trIndex}}" name="sysBcAmount{{trIndex}}" readonly><!-- readonly -->
                 </div> 
                <!--  <div class="col-xs-2 padding-left-0 padding-right-0 padding-top-5" ng-if="row.estAmount>0">
                 	<i class="fa fa-info-circle text-primary" style="cursor:pointer;" ng-click="chargesInfo(row)" data-toggle="tooltip" data-original-title="Info" tooltip></i>
                 </div> -->
                </div>
          </td>
          
         <td> <div class="row">
                    <div class="col-xs-10 padding-0">
                      <input type="text" class="form-control input-sm" ng-model="row.estAmount | number:3" id="estAmount{{trIndex}}" name="estAmount{{trIndex}}" readonly><!-- readonly -->
                 </div> 
                 <div class="col-xs-2 padding-left-0 padding-right-0 padding-top-5" ng-if="row.estAmount>0 || row.sysBcAmount>0">
                 	<i class="fa fa-info-circle text-primary" style="cursor:pointer;" ng-click="check(row)" data-toggle="tooltip" data-original-title="Info" tooltip></i>
                 	
                 </div>
                 <div class="col-xs-2 padding-left-0 padding-right-0" ng-if="row.estAmount>0">
                 <i class="fa fa-info-circle text-primary" style="cursor:pointer;color:red" ng-click="allocateCheck(row)" data-toggle="tooltip" data-original-title="Allocated Info" tooltip></i>
                 </div>
               </div>
                <a id="tbPortExcelExport" style="display: none" href={{disbursementAccount.filePath}} download={{disbursementAccount.fileName}}></a>
                <!-- <a id="tbPortExcelExport" style="display:none" href="filePath/PortTariffDetails.xls" download="PortTariffDetails.xls"></a> -->
          </td>
               <td class="text-center">
        <!--   <selectivity list="approveList" property="row.status" id="status{{trIndex}}" name ="status{{trIndex}}" validation="required" ng-model="row.status"
          friendly-name="{{ 'Row' + $index + '(Status)'}}" form-name = "purchaseInvoiceForm"></selectivity> -->
          <label class="i-checks m-b-none"> <input type="checkbox" ng-click="setStatus(row)" ng-model="row.allocType" id="allocType{{trIndex}}"><i></i></label>
         </td>
               <td>
               
               <div class="row">
                    <div class="row"  ng-if="(row.companyCode=='C0001' || (row.companyCode=='C0028' && row.subAccountCode!='VGFS0002' && row.subAccountCode!='VGLO0005' )) && (!row.isCurrencyBlocked && row.subAcctDisable==false && row.subAccountCode.startsWith('V') )">
                      <!-- <input type="text" class="form-control input-sm" id="currency{{trIndex}}" ng-model="row.currency"  name="currency{{trIndex}}"
                      validation="required" friendly-name="{{ 'Row' + $index + '(Currency)'}}" readonly> -->
                       <selectivity list="currencyList" property="row.currency" id="currency{{trIndex}}" object="currency" name="currency{{trIndex}}"
                      validation="required" friendly-name="{{ 'Row' + $index + '(Currency)'}}" ng-model="row.currency" property="row.currency" disabled="true"></selectivity>
                 </div>
                </div>
                <div class="row">
                    <div class="row"  ng-if="(row.companyCode=='C0029' || row.companyCode=='C0031' || row.companyCode=='C0032')|| (row.isCurrencyBlocked ) || (((row.companyCode!='C0001' || row.companyCode!='C0028') || row.isCurrencyBlocked ) && (row.subAcctDisable==false||row.subAcctDisable==true) && (!row.subAccountCode.startsWith('V') || row.isCurrencyBlocked))">
                      <!-- <input type="text" class="form-control input-sm" id="currency{{trIndex}}" ng-model="row.currency"  name="currency{{trIndex}}"
                      validation="required" friendly-name="{{ 'Row' + $index + '(Currency)'}}" > -->
                       <selectivity list="currencyList" property="row.currency" id="currency{{trIndex}}" object="currency" name="currency{{trIndex}}"
                      validation="required" friendly-name="{{ 'Row' + $index + '(Currency)'}}" ng-model="row.currency" property="row.currency" ></selectivity>
                 </div>
                </div>
                
                 <div class="row">
                    <div class="row"  ng-if="(row.companyCode=='C0028' && row.subAccountCode=='VGFS0002') || (row.companyCode=='C0028' && row.subAccountCode=='VGLO0005')">
                      <!-- <input type="text" class="form-control input-sm" id="currency{{trIndex}}" ng-model="row.currency"  name="currency{{trIndex}}"
                      validation="required" friendly-name="{{ 'Row' + $index + '(Currency)'}}" readonly> -->
                       <selectivity list="currencyList" property="row.currency" id="currency{{trIndex}}" object="currency" name="currency{{trIndex}}"
                      validation="required" friendly-name="{{ 'Row' + $index + '(Currency)'}}" ng-model="row.currency" property="row.currency"></selectivity>
                 </div>
                </div>
                
                
                
               </td>
               <!-- <div class="row">
                    <div class="col-xs-12" ng-if="row.isCurrencyBlocked">
                      <input type="text" class="form-control input-sm" id="currency{{trIndex}}" ng-model="row.currency"  name="currency{{trIndex}}"
                      validation="required" friendly-name="{{ 'Row' + $index + '(Currency)'}}" readonly>
                       <selectivity list="currencyList" property="row.currency" id="currency{{trIndex}}" object="currency" name="currency{{trIndex}}"
                      validation="required" friendly-name="{{ 'Row' + $index + '(Currency)'}}" ng-model="row.currency" property="row.currency"></selectivity>
                 </div>
                </div>
                 <div class="row">
                    <div class="col-xs-12" ng-if="row.companyCode!='C0001'&&!row.isCurrencyBlocked">
                      <input type="text" class="form-control input-sm" id="currency{{trIndex}}" ng-model="row.currency"  name="currency{{trIndex}}"
                      validation="required" friendly-name="{{ 'Row' + $index + '(Currency)'}}" readonly>
                       <selectivity list="currencyList" property="row.currency" id="currency{{trIndex}}" object="currency" name="currency{{trIndex}}"
                      validation="required" friendly-name="{{ 'Row' + $index + '(Currency)'}}" ng-model="row.currency" property="row.currency"></selectivity>
                 </div>
                </div>
                
                <div class="row">
                    <div class="col-xs-12" ng-if="!row.isCurrencyBlocked&&row.subAccountCode==true&&row.companyCode=='C0001' ||!row.isCurrencyBlocked&&row.subAccountCode==true&&row.companyCode=='C0028'">
                      <input type="text" class="form-control input-sm" id="currency{{trIndex}}" ng-model="row.currency"  name="currency{{trIndex}}"
                      validation="required" friendly-name="{{ 'Row' + $index + '(Currency)'}}" readonly>
                       <selectivity list="currencyList" property="row.currency" id="currency{{trIndex}}" object="currency" name="currency{{trIndex}}"
                      validation="required" friendly-name="{{ 'Row' + $index + '(Currency)'}}" ng-model="row.currency" property="row.currency" disabled="true"></selectivity>
                 </div>
                </div>
               
                <div class="row">
                    <div class="col-xs-12"  ng-if="!row.isCurrencyBlocked&&row.subAccountCode!=true&&row.companyCode!='C0001' ||!row.isCurrencyBlocked&&row.subAccountCode!=true&&row.companyCode!='C0028'">
                      <input type="text" class="form-control input-sm" id="currency{{trIndex}}" ng-model="row.currency"  name="currency{{trIndex}}"
                      validation="required" friendly-name="{{ 'Row' + $index + '(Currency)'}}" readonly>
                       <selectivity list="currencyList" property="row.currency" id="currency{{trIndex}}" object="currency" name="currency{{trIndex}}"
                      validation="required" friendly-name="{{ 'Row' + $index + '(Currency)'}}" ng-model="row.currency" property="row.currency" ></selectivity>
                 </div>
                </div> -->
               
               <td> <div class="row">
                    <div class="col-xs-12">
                      <input type="text" class="form-control input-sm text-right" id="exchangeRate{{trIndex}}" ng-model="row.exchangeRate"  
                      ng-blur="amountCalculationexchange(row.exchangeRate,trIndex,row)"  ng-pattern-restrict="^\d+(?:\.\d{0,4})?$"
                      name="exchangeRate{{trIndex}}" validation="required" friendly-name="{{ 'Row' + $index + '(Exchange rate)'}}" data-toggle="tooltip" data-original-title="{{row.exchangeRate}}" tooltip>
                      
                       <input type="hidden" class="form-control input-sm text-right" id="txtFromCurrency{{trIndex}}" ng-model="row.fromCurrency"  
		           		 name="From Currency{{trIndex}}" ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" readonly />
		           	   <input type="hidden" class="form-control input-sm text-right" id="txtToCurrency{{trIndex}}" ng-model="row.toCurrency"  
		           		 name="To Currency{{trIndex}}" ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" readonly />
                 </div>
                </div>
               </td>

			   <!------- Local Amt (AED) -------->
			   <td>
			   	<div class="row">
			   		<div class="col-xs-12">
			   			<input type="text" class="form-control input-sm text-right"
			   				id="localAmount{{trIndex}}" ng-model="row.localAmt"
			   				name="localAmount{{trIndex}}" disabled= "true"
			   				step="0.001"
			   				 format-number/>
			   		</div>
			   	</div>
			   </td>
			   
               <td> <div class="row">
                    <div class="col-xs-12">
                      <input type="text" class="form-control input-sm text-right" id="tcAmount{{trIndex}}" ng-model="row.tcAmount"  name="tcAmount{{trIndex}}"
                      ng-keyup="amountCalculationTCTable(row.tcAmount,trIndex,row)" data-toggle="tooltip" data-original-title="{{row.tcAmount}}" tooltip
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
           <div class="padding-right-5">
             <div class="col-md-4">
                   <button ng-click="addRow(purchaseInvoiceData.purchaseInvoiceDetail)" class="btn btn-sm btn-info" tooltip="Add Row" type="button">
                   <i class="fa fa-plus"></i>
                  </button>
                  <button ng-click="removeRow(purchaseInvoiceData.purchaseInvoiceDetail)" class="btn btn-sm btn-danger" type="button" tooltip="Delete">
                   <i class="fa  fa-trash-o"></i>
                  </button>
                </div>
              <!--   <div class="col-md-8">
          <div class="form-group">
          <label class="col-md-3 control-label">Total
          </label>
          <div class="col-md-3">
           <input type="text" class="form-control input-sm text-right" ng-model="purchaseInvoiceData.estAmt" readonly
           name="TC Total" placeholder="0.0">
          </div>
          
          <div class="col-md-3">
           <input type="text" class="form-control input-sm text-right" ng-model="totalTCAmount" readonly
           name="TC Total" placeholder="0.0">
          </div>

          <div class="col-md-3">
           <input type="text" class="form-control input-sm text-right" ng-model="totalBCAmount" readonly
           name="BC Total" placeholder="0.0">
          </div>

         </div>
        </div> -->
             </div>
             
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
               <td colspan=1 class="width_5 text-center"> <input type="text" class="form-control input-sm text-right" ng-model="purchaseInvoiceData.estAmt | number:3" readonly
           name="TC Total" placeholder="0.0">
               </td>
               <td class="width_1 text-center"></td>
			   
			   <!-- Total Local Currency Amount -->
			   
			   <td colspan=1 class="width_5 text-center"> <input type="text" class="form-control input-sm text-right" ng-model="totalLocalAmount | number:3" readonly
	              name="Local Total" placeholder="0.0">
	            </td>
	            <td class="width_1 text-center"></td>
							   
               <td colspan=1 class="width_5 text-center"> <input type="text" class="form-control input-sm text-right" ng-model="totalTCAmount | number:3" readonly
           name="TC Total" placeholder="0.0">
               </td>
                <td class="width_1 text-center"></td>
               <td colspan=1 class="width_5 text-center"> 
                 <input type="text" class="form-control input-sm text-right" ng-model="totalBCAmount | number:3" readonly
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
             <button ng-model="add" class="btn btn-success" ng-if="!edit"
               class="btn btn-success" ng-click="onSubmit(purchaseInvoiceForm,purchaseInvoiceData)">
              <i class="fa fa-save"></i> Save
             </button>
             <button class="btn btn-success" ng-if="edit"
             ng-click="onSubmit(purchaseInvoiceForm,purchaseInvoiceData)">
              <i class="fa fa-save"></i> Update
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

<script type="text/ng-template" id="chargesInfo">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
	<legend> Break up </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
       <tr>
        <th></th>
        <th class="text-right">Containers Count</th>
        <th class="text-right">RATE PER BOX / TUES</th>
		<th class="text-right">TOTAL</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>EMPTY IMPORT</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>20'</td>
		<td align="right">{{charges.mty_import20}}</td> 
		<td align="right">{{charges.mty_imports_rate}}</td>
		<td align="right">{{charges.total_mty_import20}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
		<td>40'</td>
		<td align="right">{{charges.mty_import40}}</td>
		<td align="right">{{charges.mty_imports_rate40}}</td>
		<td align="right">{{charges.total_mty_import40}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>EMPTY EXPORT</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>20'</td>
		<td align="right">{{charges.mty_export20}}</td>
		<td align="right">{{charges.mty_exports_rate}}</td>
		<td align="right">{{charges.total_mty_export20}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>40'</td>
		<td align="right">{{charges.mty_export40}}</td>
		<td align="right">{{charges.mty_exports_rate40}}</td>
		<td align="right">{{charges.total_mty_export40}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" >
        <td>LADEN IMPORT</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" >
        <td>20'</td>
		<td align="right">{{charges.laden_import20}}</td>
		<td align="right">{{charges.laden_imports_rate}}</td>
		<td align="right">{{charges.total_laden_import20}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" >
        <td>40'</td>
		<td align="right">{{charges.laden_import40}}</td>
		<td align="right">{{charges.laden_imports_rate40}}</td>
		<td align="right">{{charges.total_laden_import40}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" ng-if="port != 'CN'">
        <td>LADEN EXPORT</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" ng-if="port != 'CN'">
        <td>20'</td>
		<td align="right">{{charges.laden_exports20}}</td>
		<td align="right">{{charges.laden_exports_rate}}</td>
		<td align="right">{{charges.total_laden_exports20}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" ng-if="port != 'CN'">
        <td>40'</td>
		<td align="right">{{charges.laden_exports40}}</td>
		<td align="right">{{charges.laden_exports_rate40}}</td>
		<td align="right">{{charges.total_laden_exports40}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" ng-if="port == 'CN'">
        <td>LADEN EXPORT</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" ng-if="port == 'CN'">
        <td>20'</td>
		<td align="right">{{charges.laden_exports20}}</td>
		<td align="right">{{charges.laden_exports_rate20}}</td>
		<td align="right">{{charges.total_laden_exports20}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" ng-if="port == 'CN'">
        <td>40'</td>
		<td align="right">{{charges.laden_exports40}}</td>
		<td align="right">{{charges.laden_exports_rate40}}</td>
		<td align="right">{{charges.total_laden_exports40}}</td>
       </tr>
 <tr  ng-repeat="charges in chargesList" >
        <td>Tax</td>
<td></td>
<td></td>

		<td align="right">{{charges.serviceTax}}</td>

</tr>
      </tbody>
     </table>   
    </div>
	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
		<div class="col-md-7 padding-left-0">
			<input type="text" align="right" class="form-control input-sm text-right" ng-model="boxcommission | number:3"  disabled>
		</div>
	</div>
		
	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
</div>
 
 <div class="col-sm-12 col-md-12 col-lg-12 ">
<table class="table table-striped table-hover dataTable no-footer">
<thead class="dataTables-Main-Head">
       <tr>
        <th class="text-left" colspan="1">Invoice No</th>
        <th class="text-right" colspan="1">Amount</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body" ng-repeat="charges in invList">
		<td align="left">{{charges.invoiceNo}}</td>
		<td align="right" class="form-control input-sm text-right">{{charges.bcAmount | number :3}}</td>
   </tbody>
</table>
</div>
         	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b> Allocated Amount</b></label>
		<div class="col-md-7 padding-left-0">

			<input type="text"  class="form-control input-sm text-right"  ng-model="allAmount | number:3" disabled>
		</div>
	</div>

         	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b> Balance Amount</b></label>
		<div class="col-md-7 padding-left-0">

			<input type="text" class="form-control input-sm text-right" ng-model="balAmount | number:3" disabled>
		</div>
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
  
  <script type="text/ng-template" id="THC">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
	<legend class="text-center"> Terminal Handling Charges </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
<tr>
        <th></th>
        <th class="text-center" colspan="4">Regular</th>
        <th class="text-center" colspan="4">Transhipment
</th>
		<th></th>
       </tr>		
<tr>
        <th></th>
        <th class="text-center" colspan="2">Load</th>
        <th class="text-center" colspan="2">Discharge</th>
        <th class="text-center" colspan="2">Load</th>
        <th class="text-center" colspan="2">Discharge</th>
		<th></th>

       </tr>
       <tr>
        <th class="text-center">Container Type</th>
        <th class="text-center">Count</th>
        <th class="text-center">Rate</th>
		<th class="text-center">Count</th>
        <th class="text-center">Rate</th>
        <th class="text-center">Count</th>
        <th class="text-center">Rate</th>
		<th class="text-center">Count</th>
        <th class="text-center">Rate</th>
		<th class="text-center">Amount</th>

       </tr>
      </thead>
      <tbody class="dataTables-Main-Body"  >
<tr>
        <td align="center">M20 </td>
		<td align="right">{{THCList.import_m20}}</td>
		<td align="right">{{THCList.lcm20}}</td>	

		<td align="right">{{THCList.export_m20}}</td>
		<td align="right">{{THCList.lcm20}}</td>	
	   
        <td align="right">{{Transhipment.import_m20}}</td>
		<td align="right">{{Transhipment.lcm20}}</td>	

		<td align="right">{{Transhipment.export_m20}}</td>
		<td align="right">{{Transhipment.lcm20}}</td>	
	
		<td align="right">{{THCList.m20_rate}}</td>

       </tr>
<tr >
        <td align="center">M40</td>
		<td align="right">{{THCList.import_m40}}</td>
		<td align="right">{{THCList.lcm40}}</td>	

		<td align="right">{{THCList.export_m40}}</td>
		<td align="right">{{THCList.lcm40}}</td>	
	   
        <td align="right">{{Transhipment.import_m40}}</td>
		<td align="right">{{Transhipment.lcm40}}</td>	

		<td align="right">{{Transhipment.export_m40}}</td>
		<td align="right">{{Transhipment.lcm40}}</td>	

		<td align="right">{{THCList.m40_rate}}</td>

       </tr>
<tr >
        <td align="center">M45</td>
				<td align="right">{{THCList.import_m45}}</td>
		<td align="right">{{THCList.lcm45}}</td>	

		<td align="right">{{THCList.export_m45}}</td>
		<td align="right">{{THCList.lcm45}}</td>	
	   
        <td align="right">{{Transhipment.import_m45}}</td>
		<td align="right">{{Transhipment.lcm45}}</td>	

		<td align="right">{{Transhipment.export_m45}}</td>
		<td align="right">{{Transhipment.lcm45}}</td>	

		<td align="right">{{THCList.m45_rate}}</td>

       </tr>
 <tr >
        <td align="center">D20</td>
		<td align="right">{{THCList.import_d20}}</td>
		<td align="right">{{THCList.lcd20}}</td>	

		<td align="right">{{THCList.export_d20}}</td>
		<td align="right">{{THCList.lcd20}}</td>	
	   
        <td align="right">{{Transhipment.import_d20}}</td>
		<td align="right">{{Transhipment.lcd20}}</td>	

		<td align="right">{{Transhipment.export_d20}}</td>
		<td align="right">{{Transhipment.lcd20}}</td>	 

		<td align="right">{{THCList.d20_rate}}</td>

       </tr>
 <tr >
        <td align="center">D40</td>
		<td align="right">{{THCList.import_d40}}</td>
		<td align="right">{{THCList.lcd40}}</td>	

		<td align="right">{{THCList.export_d40}}</td>
		<td align="right">{{THCList.lcd40}}</td>	
	   
        <td align="right">{{Transhipment.import_d40}}</td>
		<td align="right">{{Transhipment.lcd40}}</td>	

		<td align="right">{{Transhipment.export_d40}}</td>
		<td align="right">{{Transhipment.lcd40}}</td>	 

		<td align="right">{{THCList.d40_rate}}</td>

       </tr>
<tr >
        <td align="center">D45</td>
		<td align="right">{{THCList.import_d45}}</td>
		<td align="right">{{THCList.lcd45}}</td>	

		<td align="right">{{THCList.export_d45}}</td>
		<td align="right">{{THCList.lcd45}}</td>	
	   
        <td align="right">{{Transhipment.import_d45}}</td>
		<td align="right">{{Transhipment.lcd45}}</td>	

		<td align="right">{{Transhipment.export_d45}}</td>
		<td align="right">{{Transhipment.lcd45}}</td>	

		<td align="right">{{THCList.d45_rate}}</td>

       </tr>
<tr>
        <td align="center">R20</td>
		<td align="right">{{THCList.import_r20}}</td>
		<td align="right">{{THCList.lcr20}}</td>	

		<td align="right">{{THCList.export_r20}}</td>
		<td align="right">{{THCList.lcr20}}</td>	
	   
        <td align="right">{{Transhipment.import_r20}}</td>
		<td align="right">{{Transhipment.lcr20}}</td>	

		<td align="right">{{Transhipment.export_r20}}</td>
		<td align="right">{{Transhipment.lcr20}}</td>

		<td align="right">{{THCList.r20_rate}}</td>

       </tr>
<tr >
        <td align="center">R40</td>
		<td align="right">{{THCList.import_r40}}</td>
		<td align="right">{{THCList.lcr40}}</td>	

		<td align="right">{{THCList.export_r40}}</td>
		<td align="right">{{THCList.lcr40}}</td>	
	   
        <td align="right">{{Transhipment.import_r40}}</td>
		<td align="right">{{Transhipment.lcr40}}</td>	

		<td align="right">{{Transhipment.export_r40}}</td>
		<td align="right">{{Transhipment.lcr40}}</td>

		<td align="right">{{THCList.r40_rate}}</td>

       </tr>
<tr >
        <td align="center">OOG20</td>
		<td align="right">{{THCList.import_oog20}}</td>
		<td align="right">{{THCList.lcoog20}}</td>	

		<td align="right">{{THCList.export_oog20}}</td>
		<td align="right">{{THCList.lcoog20}}</td>	
	   
        <td align="right">{{Transhipment.import_oog20}}</td>
		<td align="right">{{Transhipment.lcoog20}}</td>	

		<td align="right">{{Transhipment.export_oog20}}</td>
		<td align="right">{{Transhipment.lcoog20}}</td>

		<td align="right">{{THCList.oog20_rate}}</td>

       </tr>
<tr >
        <td align="center">OOG40</td>
		<td align="right">{{THCList.import_oog40}}</td>
		<td align="right">{{THCList.lcoog40}}</td>	

		<td align="right">{{THCList.export_oog40}}</td>
		<td align="right">{{THCList.lcoog40}}</td>	
	   
        <td align="right">{{Transhipment.import_oog40}}</td>
		<td align="right">{{Transhipment.lcoog40}}</td>	

		<td align="right">{{Transhipment.export_oog40}}</td>
		<td align="right">{{Transhipment.lcoog40}}</td>

		<td align="right">{{THCList.oog40_rate}}</td>

       </tr>
<tr>
        <td align="center">IMCO 20</td>
		<td align="right">{{THCList.import_imco20}}</td>
		<td align="right">{{THCList.lcimco20}}</td>	

		<td align="right">{{THCList.export_imco20}}</td>
		<td align="right">{{THCList.lcimco20}}</td>	
	   
        <td align="right">{{Transhipment.import_imco20}}</td>
		<td align="right">{{Transhipment.lcimco20}}</td>	

		<td align="right">{{Transhipment.export_imco20}}</td>
		<td align="right">{{Transhipment.lcimco20}}</td>

		<td align="right">{{THCList.im20_rate}}</td>

       </tr>
<tr>
        <td align="center">IMCO 40</td>
		<td align="right">{{THCList.import_imco40}}</td>
		<td align="right">{{THCList.lcimco40}}</td>	

		<td align="right">{{THCList.export_imco40}}</td>
		<td align="right">{{THCList.lcimco40}}</td>	
	   
        <td align="right">{{Transhipment.import_imco40}}</td>
		<td align="right">{{Transhipment.lcimco40}}</td>	

		<td align="right">{{Transhipment.export_imco40}}</td>
		<td align="right">{{Transhipment.lcimco40}}</td>

		<td align="right">{{THCList.im40_rate}}</td>

       </tr>
<tr >
        <td align="center">FLEXI 20</td>
		<td align="right">{{THCList.import_flexi20}}</td>
		<td align="right">{{THCList.lcflexi20}}</td>	

		<td align="right">{{THCList.export_flexi20}}</td>
		<td align="right">{{THCList.lcflexi20}}</td>	
	   
        <td align="right">{{Transhipment.import_flexi20}}</td>
		<td align="right">{{Transhipment.lcflexi20}}</td>	

		<td align="right">{{Transhipment.export_flexi20}}</td>
		<td align="right">{{Transhipment.lcflexi20}}</td>

		<td align="right">{{THCList.flexi20_rate}}</td>

       </tr>
<tr >
        <td align="center">FLEXI 40</td>
		<td align="right">{{THCList.import_flexi40}}</td>
		<td align="right">{{THCList.lcflexi40}}</td>	

		<td align="right">{{THCList.export_flexi40}}</td>
		<td align="right">{{THCList.lcflexi40}}</td>	
	   
        <td align="right">{{Transhipment.import_flexi40}}</td>
		<td align="right">{{Transhipment.lcflexi40}}</td>	

		<td align="right">{{Transhipment.export_flexi40}}</td>
		<td align="right">{{Transhipment.lcflexi40}}</td>

		<td align="right">{{THCList.flexi40_rate}}</td>

       </tr>
 <tr >
        <td align="center">DI20</td>
		<td align="right">{{THCList.import_di20}}</td>
		<td align="right">{{THCList.lcdi20}}</td>	

		<td align="right">{{THCList.export_di20}}</td>
		<td align="right">{{THCList.lcdi20}}</td>	
	   
        <td align="right">{{Transhipment.import_di20}}</td>
		<td align="right">{{Transhipment.lcdi20}}</td>	

		<td align="right">{{Transhipment.export_di20}}</td>
		<td align="right">{{Transhipment.lcdi20}}</td>

		<td align="right">{{THCList.di20_rate}}</td>

       </tr>
<tr >
        <td align="center">DI40</td>
		<td align="right">{{THCList.import_di40}}</td>
		<td align="right">{{THCList.lcdi40}}</td>	

		<td align="right">{{THCList.export_di40}}</td>
		<td align="right">{{THCList.lcdi40}}</td>	
	   
        <td align="right">{{Transhipment.import_di40}}</td>
		<td align="right">{{Transhipment.lcdi40}}</td>	

		<td align="right">{{Transhipment.export_di40}}</td>
		<td align="right">{{Transhipment.lcdi40}}</td>

		<td align="right">{{THCList.di40_rate}}</td>

       </tr>
<tr >
        <td align="center">General Mertic</td>
		<td align="right">{{THCList.general_mertic}}</td>
		<td align="right">{{THCList.general_mertic}}</td>	

		<td align="right">{{THCList.general_mertic}}</td>
		<td align="right">{{THCList.general_mertic}}</td>	
	   
        <td align="right">{{Transhipment.general_mertic}}</td>
		<td align="right">{{Transhipment.general_mertic}}</td>	

		<td align="right">{{Transhipment.general_mertic}}</td>
		<td align="right">{{Transhipment.general_mertic}}</td>

		<td align="right">{{THCList.general_mertic}}</td>

       </tr><tr >
        <td align="center">stevedore</td>
		<td align="right">{{THCList.stevedore}}</td>
		<td align="right">{{THCList.stevedore}}</td>	

		<td align="right">{{THCList.stevedore}}</td>
		<td align="right">{{THCList.stevedore}}</td>	
	   
        <td align="right">{{Transhipment.stevedore}}</td>
		<td align="right">{{Transhipment.stevedore}}</td>	

		<td align="right">{{Transhipment.stevedore}}</td>
		<td align="right">{{Transhipment.stevedore}}</td>

		<td align="right">{{THCList.stevedore}}</td>

       </tr>
<tr >
        <td align="center">MUNTAJAT CARGO</td>
		<td align="right">{{THCList.muntajat}}</td>
		<td align="right">{{THCList.muntajat}}</td>	

		<td align="right">{{THCList.muntajat}}</td>
		<td align="right">{{THCList.muntajat}}</td>	
	   
        <td align="right">{{Transhipment.muntajat}}</td>
		<td align="right">{{Transhipment.muntajat}}</td>	

		<td align="right">{{Transhipment.muntajat}}</td>
		<td align="right">{{Transhipment.muntajat}}</td>

		<td align="right">{{THCList.muntajat}}</td>

       </tr>

      </tbody>
     </table>   
    </div>
	
	</div><div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
		<div class="col-md-7 padding-left-0">
  <input type="text" align="right" class="form-control input-sm text-right" ng-model="total  | number:3"  disabled>

		</div>
	</div> 
	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
</div>
 <div class="col-sm-12 col-md-12 col-lg-12 ">
<table class="table table-striped table-hover dataTable no-footer">
<thead class="dataTables-Main-Head">
       <tr>
        <th class="text-left" colspan="1">Invoice No</th>
        <th class="text-right" colspan="1">Amount</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body" ng-repeat="charges in invList">
		<td align="left">{{charges.invoiceNo}}</td>
		<td align="right" class="form-control input-sm text-right">{{charges.bcAmount | number :3}}</td>
   </tbody>
</table>
</div>
         	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b> Allocated Amount</b></label>
		<div class="col-md-7 padding-left-0">

			<input type="text"  class="form-control input-sm text-right" ng-model="allAmount | number:3" disabled>
		</div>
	</div>

         	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b> Balance Amount</b></label>
		<div class="col-md-7 padding-left-0">

			<input type="text"  class="form-control input-sm text-right" ng-model="balAmount | number:3" disabled>
		</div>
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
  
<script type="text/ng-template" id="THCOther">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
	<legend class="text-center"> Terminal Handling Charges </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
<tr>
        <th align="center">Tariff Currency : {{THCList.currency}}</th>
        <th class="text-center" colspan="4">Regular</th>
</th>
		<th></th>
       </tr>		
<tr>
        <th align="center">Exchange Rate : {{THCList.exchangerate}}</th>
        <th class="text-center" colspan="2">Load</th>
        <th class="text-center" colspan="2">Discharge</th>
        
		<th></th>

       </tr>
       <tr>
        <th class="text-center">Container Type</th>
        <th class="text-center">Count</th>
        <th class="text-center">Rate</th>
		<th class="text-center">Count</th>
        <th class="text-center">Rate</th>
      
		<th class="text-center">Amount</th>

       </tr>
      </thead>
      <tbody class="dataTables-Main-Body"  >
<tr>
        <td align="center">M20 </td>
		<td align="right">{{THCList.import_m20}}</td>
		<td align="right">{{THCList.m20l}}</td>	

		<td align="right">{{THCList.export_m20}}</td>
		<td align="right">{{THCList.m20d}}</td>	
	
		<td align="right">{{THCList.m20_rate}}</td>

       </tr>
<tr >
        <td align="center">M40</td>
		<td align="right">{{THCList.import_m40}}</td>
		<td align="right">{{THCList.m40l}}</td>	

		<td align="right">{{THCList.export_m40}}</td>
		<td align="right">{{THCList.m40d}}</td>	
	  
		<td align="right">{{THCList.m40_rate}}</td>

       </tr>
<tr >
        <td align="center">M45</td>
				<td align="right">{{THCList.import_m45}}</td>
		<td align="right">{{THCList.m45l}}</td>	

		<td align="right">{{THCList.export_m45}}</td>
		<td align="right">{{THCList.m45d}}</td>	
	
		<td align="right">{{THCList.m45_rate}}</td>

       </tr>
 <tr >
        <td align="center">D20</td>
		<td align="right">{{THCList.import_d20}}</td>
		<td align="right">{{THCList.d20l}}</td>	

		<td align="right">{{THCList.export_d20}}</td>
		<td align="right">{{THCList.d20d}}</td>	
	   
		<td align="right">{{THCList.d20_rate}}</td>

       </tr>
 <tr >
        <td align="center">D40</td>
		<td align="right">{{THCList.import_d40}}</td>
		<td align="right">{{THCList.d40l}}</td>	

		<td align="right">{{THCList.export_d40}}</td>
		<td align="right">{{THCList.d40d}}</td>	
	  
		<td align="right">{{THCList.d40_rate}}</td>

       </tr>
<tr >
        <td align="center">D45</td>
		<td align="right">{{THCList.import_d45}}</td>
		<td align="right">{{THCList.d45l}}</td>	

		<td align="right">{{THCList.export_d45}}</td>
		<td align="right">{{THCList.d45d}}</td>	
	
		<td align="right">{{THCList.d45_rate}}</td>

       </tr>
<tr>
        <td align="center">R20</td>
		<td align="right">{{THCList.import_r20}}</td>
		<td align="right">{{THCList.r20l}}</td>	

		<td align="right">{{THCList.export_r20}}</td>
		<td align="right">{{THCList.r20d}}</td>	

		<td align="right">{{THCList.r20_rate}}</td>

       </tr>
<tr >
        <td align="center">R40</td>
		<td align="right">{{THCList.import_r40}}</td>
		<td align="right">{{THCList.r40l}}</td>	

		<td align="right">{{THCList.export_r40}}</td>
		<td align="right">{{THCList.r40d}}</td>	
	   
		<td align="right">{{THCList.r40_rate}}</td>

       </tr>
<tr >
        <td align="center">OOG20</td>
		<td align="right">{{THCList.import_oog20}}</td>
		<td align="right">{{THCList.oog20l}}</td>	

		<td align="right">{{THCList.export_oog20}}</td>
		<td align="right">{{THCList.oog20d}}</td>	
	   

		<td align="right">{{THCList.oog20_rate}}</td>

       </tr>
<tr >
        <td align="center">OOG40</td>
		<td align="right">{{THCList.import_oog40}}</td>
		<td align="right">{{THCList.oog40l}}</td>	

		<td align="right">{{THCList.export_oog40}}</td>
		<td align="right">{{THCList.oog40d}}</td>	
	   

		<td align="right">{{THCList.oog40_rate}}</td>

       </tr>
<tr>
        <td align="center">IMCO 20</td>
		<td align="right">{{THCList.import_imco20}}</td>
		<td align="right">{{THCList.imco20l}}</td>	

		<td align="right">{{THCList.export_imco20}}</td>
		<td align="right">{{THCList.imco20d}}</td>	
	   

		<td align="right">{{THCList.im20_rate}}</td>

       </tr>
<tr>
        <td align="center">IMCO 40</td>
		<td align="right">{{THCList.import_imco40}}</td>
		<td align="right">{{THCList.imco40l}}</td>	

		<td align="right">{{THCList.export_imco40}}</td>
		<td align="right">{{THCList.imco40d}}</td>	
	   

		<td align="right">{{THCList.im40_rate}}</td>

       </tr>
<tr >
        <td align="center">FLEXI 20</td>
		<td align="right">{{THCList.import_flexi20}}</td>
		<td align="right">{{THCList.flexi20l}}</td>	

		<td align="right">{{THCList.export_flexi20}}</td>
		<td align="right">{{THCList.flexi20d}}</td>	
	   

		<td align="right">{{THCList.flexi20_rate}}</td>

       </tr>
<tr >
        <td align="center">FLEXI 40</td>
		<td align="right">{{THCList.import_flexi40}}</td>
		<td align="right">{{THCList.flexi40l}}</td>	

		<td align="right">{{THCList.export_flexi40}}</td>
		<td align="right">{{THCList.flexi40d}}</td>	
	   

		<td align="right">{{THCList.flexi40_rate}}</td>

       </tr>
 <tr >
        <td align="center">DI20</td>
		<td align="right">{{THCList.import_di20}}</td>
		<td align="right">{{THCList.di20l}}</td>	

		<td align="right">{{THCList.export_di20}}</td>
		<td align="right">{{THCList.di20d}}</td>	
	   

		<td align="right">{{THCList.di20_rate}}</td>

       </tr>
<tr >
        <td align="center">DI40</td>
		<td align="right">{{THCList.import_di40}}</td>
		<td align="right">{{THCList.di40l}}</td>	

		<td align="right">{{THCList.export_di40}}</td>
		<td align="right">{{THCList.di40d}}</td>	
	   

		<td align="right">{{THCList.di40_rate}}</td>

       </tr>
<tr >
        <td align="center">General Mertic</td>
		<td align="right">{{THCList.general_mertic}}</td>
		<td align="right">{{THCList.general_mertic}}</td>	

		<td align="right">{{THCList.general_mertic}}</td>
		<td align="right">{{THCList.general_mertic}}</td>	
	   
		<td align="right">{{THCList.general_mertic}}</td>

       </tr><tr >
        <td align="center">stevedore</td>
		<td align="right">{{THCList.stevedore}}</td>
		<td align="right">{{THCList.stevedore}}</td>	

		<td align="right">{{THCList.stevedore}}</td>
		<td align="right">{{THCList.stevedore}}</td>	

		<td align="right">{{THCList.stevedore}}</td>

       </tr>
<tr >
        <td align="center">MUNTAJAT CARGO</td>
		<td align="right">{{THCList.muntajat}}</td>
		<td align="right">{{THCList.muntajat}}</td>	

		<td align="right">{{THCList.muntajat}}</td>
		<td align="right">{{THCList.muntajat}}</td>	
	   

		<td align="right">{{THCList.muntajat}}</td>

       </tr>
<tr >
        <td align="center">ADMINISTRATION AND STAMP DUTY</td>
		<td align="right">{{0}}</td>
		<td align="right">{{THCList.administrationAndStampDuty}}</td>	

		<td align="right">{{0}}</td>
		<td align="right">{{THCList.administrationAndStampDuty}}</td>	
	   

		<td align="right">{{THCList.administrationAndStampDuty}}</td>

       </tr>

      </tbody>
     </table>   
    </div>
	
	</div><div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
		<div class="col-md-7 padding-left-0">
			
  <input type="text" align="right" class="form-control input-sm text-right" ng-model="total  | number:3"  disabled>

		</div>
	</div> 
	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
</div>
 <div class="col-sm-12 col-md-12 col-lg-12 ">
<table class="table table-striped table-hover dataTable no-footer">
<thead class="dataTables-Main-Head">
       <tr>
        <th class="text-left" colspan="1">Invoice No</th>
        <th class="text-right" colspan="1">Amount</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body" ng-repeat="charges in invList">
		<td align="left">{{charges.invoiceNo}}</td>
		<td align="right" class="form-control input-sm text-right">{{charges.bcAmount | number :3}}</td>
   </tbody>
</table>
</div>
         	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b> Allocated Amount</b></label>
		<div class="col-md-7 padding-left-0">

			<input type="text"  class="form-control input-sm text-right"  ng-model="allAmount | number:3" disabled>
		</div>
	</div>

         	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b> Balance Amount</b></label>
		<div class="col-md-7 padding-left-0">

			<input type="text"  class="form-control input-sm text-right" ng-model="balAmount | number:3" disabled>
		</div>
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
  <script type="text/ng-template" id="THCOtherTerminal">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
	<legend class="text-center"> Terminal Handling Charges </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
<tr>
        <th></th>
        <th class="text-center" colspan="4">Regular</th>
</th>
		<th></th>
       </tr>		
<tr>
        <th></th>
        <th class="text-center" colspan="2">Load</th>
        <th class="text-center" colspan="2">Discharge</th>
        
		<th></th>

       </tr>
       <tr>
        <th class="text-center">Container Type</th>
        <th class="text-center">Count</th>
        <th class="text-center">Rate</th>
		<th class="text-center">Count</th>
        <th class="text-center">Rate</th>
      
		<th class="text-center">Amount</th>

       </tr>
      </thead>
      <tbody class="dataTables-Main-Body"  >
<tr>
        <td align="center">M20 </td>
		<td align="right">{{THCList.import_m20}}</td>
		<td align="right">{{THCList.lcm20}}</td>	

		<td align="right">{{THCList.export_m20}}</td>
		<td align="right">{{THCList.lcm20}}</td>	
	
		<td align="right">{{THCList.m20_rate}}</td>

       </tr>
<tr >
        <td align="center">M40</td>
		<td align="right">{{THCList.import_m40}}</td>
		<td align="right">{{THCList.lcm40}}</td>	

		<td align="right">{{THCList.export_m40}}</td>
		<td align="right">{{THCList.lcm40}}</td>	
	  
		<td align="right">{{THCList.m40_rate}}</td>

       </tr>
<tr >
        <td align="center">M45</td>
				<td align="right">{{THCList.import_m45}}</td>
		<td align="right">{{THCList.lcm45}}</td>	

		<td align="right">{{THCList.export_m45}}</td>
		<td align="right">{{THCList.lcm45}}</td>	
	
		<td align="right">{{THCList.m45_rate}}</td>

       </tr>
 <tr >
        <td align="center">D20</td>
		<td align="right">{{THCList.import_d20}}</td>
		<td align="right">{{THCList.lcd20}}</td>	

		<td align="right">{{THCList.export_d20}}</td>
		<td align="right">{{THCList.lcd20}}</td>	
	   
		<td align="right">{{THCList.d20_rate}}</td>

       </tr>
 <tr >
        <td align="center">D40</td>
		<td align="right">{{THCList.import_d40}}</td>
		<td align="right">{{THCList.lcd40}}</td>	

		<td align="right">{{THCList.export_d40}}</td>
		<td align="right">{{THCList.lcd40}}</td>	
	  
		<td align="right">{{THCList.d40_rate}}</td>

       </tr>
<tr >
        <td align="center">D45</td>
		<td align="right">{{THCList.import_d45}}</td>
		<td align="right">{{THCList.lcd45}}</td>	

		<td align="right">{{THCList.export_d45}}</td>
		<td align="right">{{THCList.lcd45}}</td>	
	
		<td align="right">{{THCList.d45_rate}}</td>

       </tr>
<tr>
        <td align="center">R20</td>
		<td align="right">{{THCList.import_r20}}</td>
		<td align="right">{{THCList.lcr20}}</td>	

		<td align="right">{{THCList.export_r20}}</td>
		<td align="right">{{THCList.lcr20}}</td>	

		<td align="right">{{THCList.r20_rate}}</td>

       </tr>
<tr >
        <td align="center">R40</td>
		<td align="right">{{THCList.import_r40}}</td>
		<td align="right">{{THCList.lcr40}}</td>	

		<td align="right">{{THCList.export_r40}}</td>
		<td align="right">{{THCList.lcr40}}</td>	
	   
		<td align="right">{{THCList.r40_rate}}</td>

       </tr>
<tr >
        <td align="center">OOG20</td>
		<td align="right">{{THCList.import_oog20}}</td>
		<td align="right">{{THCList.lcoog20}}</td>	

		<td align="right">{{THCList.export_oog20}}</td>
		<td align="right">{{THCList.lcoog20}}</td>	
	   

		<td align="right">{{THCList.oog20_rate}}</td>

       </tr>
<tr >
        <td align="center">OOG40</td>
		<td align="right">{{THCList.import_oog40}}</td>
		<td align="right">{{THCList.lcoog40}}</td>	

		<td align="right">{{THCList.export_oog40}}</td>
		<td align="right">{{THCList.lcoog40}}</td>	
	   

		<td align="right">{{THCList.oog40_rate}}</td>

       </tr>
<tr>
        <td align="center">IMCO 20</td>
		<td align="right">{{THCList.import_imco20}}</td>
		<td align="right">{{THCList.lcimco20}}</td>	

		<td align="right">{{THCList.export_imco20}}</td>
		<td align="right">{{THCList.lcimco20}}</td>	
	   

		<td align="right">{{THCList.im20_rate}}</td>

       </tr>
<tr>
        <td align="center">IMCO 40</td>
		<td align="right">{{THCList.import_imco40}}</td>
		<td align="right">{{THCList.lcimco40}}</td>	

		<td align="right">{{THCList.export_imco40}}</td>
		<td align="right">{{THCList.lcimco40}}</td>	
	   

		<td align="right">{{THCList.im40_rate}}</td>

       </tr>
<tr >
        <td align="center">FLEXI 20</td>
		<td align="right">{{THCList.import_flexi20}}</td>
		<td align="right">{{THCList.lcflexi20}}</td>	

		<td align="right">{{THCList.export_flexi20}}</td>
		<td align="right">{{THCList.lcflexi20}}</td>	
	   

		<td align="right">{{THCList.flexi20_rate}}</td>

       </tr>
<tr >
        <td align="center">FLEXI 40</td>
		<td align="right">{{THCList.import_flexi40}}</td>
		<td align="right">{{THCList.lcflexi40}}</td>	

		<td align="right">{{THCList.export_flexi40}}</td>
		<td align="right">{{THCList.lcflexi40}}</td>	
	   

		<td align="right">{{THCList.flexi40_rate}}</td>

       </tr>
 <tr >
        <td align="center">DI20</td>
		<td align="right">{{THCList.import_di20}}</td>
		<td align="right">{{THCList.lcdi20}}</td>	

		<td align="right">{{THCList.export_di20}}</td>
		<td align="right">{{THCList.lcdi20}}</td>	
	   

		<td align="right">{{THCList.di20_rate}}</td>

       </tr>
<tr >
        <td align="center">DI40</td>
		<td align="right">{{THCList.import_di40}}</td>
		<td align="right">{{THCList.lcdi40}}</td>	

		<td align="right">{{THCList.export_di40}}</td>
		<td align="right">{{THCList.lcdi40}}</td>	
	   

		<td align="right">{{THCList.di40_rate}}</td>

       </tr>
<tr >
        <td align="center">General Mertic</td>
		<td align="right">{{THCList.general_mertic}}</td>
		<td align="right">{{THCList.general_mertic}}</td>	

		<td align="right">{{THCList.general_mertic}}</td>
		<td align="right">{{THCList.general_mertic}}</td>	
	   
		<td align="right">{{THCList.general_mertic}}</td>

       </tr><tr >
        <td align="center">stevedore</td>
		<td align="right">{{THCList.stevedore}}</td>
		<td align="right">{{THCList.stevedore}}</td>	

		<td align="right">{{THCList.stevedore}}</td>
		<td align="right">{{THCList.stevedore}}</td>	

		<td align="right">{{THCList.stevedore}}</td>

       </tr>
<tr >
        <td align="center">MUNTAJAT CARGO</td>
		<td align="right">{{THCList.muntajat}}</td>
		<td align="right">{{THCList.muntajat}}</td>	

		<td align="right">{{THCList.muntajat}}</td>
		<td align="right">{{THCList.muntajat}}</td>	
	   

		<td align="right">{{THCList.muntajat}}</td>

       </tr>
<tr >
        <td align="center">ADMINISTRATION AND STAMP DUTY</td>
		<td align="right">{{0}}</td>
		<td align="right">{{THCList.administrationAndStampDuty}}</td>	

		<td align="right">{{0}}</td>
		<td align="right">{{THCList.administrationAndStampDuty}}</td>	
	   

		<td align="right">{{THCList.administrationAndStampDuty}}</td>

       </tr>

      </tbody>
     </table>   
    </div>
	
	</div><div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
		<div class="col-md-7 padding-left-0">
			
  <input type="text" align="right" class="form-control input-sm text-right" ng-model="total  | number:3"  disabled>

		</div>
	</div> 
	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
</div>
 <div class="col-sm-12 col-md-12 col-lg-12 ">
<table class="table table-striped table-hover dataTable no-footer">
<thead class="dataTables-Main-Head">
       <tr>
        <th class="text-left" colspan="1">Invoice No</th>
        <th class="text-right" colspan="1">Amount</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body" ng-repeat="charges in invList">
		<td align="left">{{charges.invoiceNo}}</td>
		<td align="right" class="form-control input-sm text-right">{{charges.bcAmount | number :3}}</td>
   </tbody>
</table>
</div>
         	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b> Allocated Amount</b></label>
		<div class="col-md-7 padding-left-0">

			<input type="text"  class="form-control input-sm text-right"  ng-model="allAmount | number:3" disabled>
		</div>
	</div>

         	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b> Balance Amount</b></label>
		<div class="col-md-7 padding-left-0">

			<input type="text"  class="form-control input-sm text-right" ng-model="balAmount | number:3" disabled>
		</div>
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
  <!-- <script type="text/javascript">
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
	<legend> Charges Info </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
       <tr>
        <th>Invoice No</th>
        <th>Container Type</th>
		<th>Quantity</th>
		<th>Rate</th>
        <th>Amount</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>{{charges.invoiceNo}}</td>
		<td>{{charges.remarks}}</td>
		<td>{{charges.qty}}</td>
		<td>{{charges.rate}}</td>
		<td>{{charges.estBcAmountTotal}}</td>
       </tr>
      </tbody>
     </table>   
    </div>
	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
		<div class="col-md-7 padding-left-0">
			<input type="text" class="form-control input-sm" ng-model="estTotal" disabled>
		</div>
	</div>
	<div class="col-sm-12 col-md-12 col-lg-12">        
        <div class="form-actions m-b-none">          
      		<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>           
         </div>
    </div>
   </div>

  </div>
 </div> -->
  </script>
  
  <script type="text/ng-template" id="thcCost">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
	<legend> Break up </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
		<tr ng-if="port == 'PSA'">
		<th></th>
        <th class="text-center" colspan="3">Regular</th>
		<th class="text-center" colspan="3">Transhipment</th>
		<th></th>
		<th></th>
       </tr>
       <tr>
        <th>Container Type</th>
        <th>Cost</th>
        <th>Export</th>
		<th>Import</th>
		<th ng-if="port == 'PSA'">Cost</th>
        <th ng-if="port == 'PSA'">Export</th>
		<th ng-if="port == 'PSA'">Import</th>
		<th>Total No of Containers</th>
		<th>Amount</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>M20</td>
		<td align="right">{{charges.m20C}}</td>
		<td align="right">{{charges.m20E}}</td>
		<td align="right">{{charges.m20I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.m20Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.m20Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.m20Its}}</td>

		<td align="right">{{charges.m20T}}</td>
		<td align="right">{{charges.m20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>M40</td>
		<td align="right">{{charges.m40C}}</td>
		<td align="right">{{charges.m40E}}</td>
		<td align="right">{{charges.m40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.m40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.m40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.m40Its}}</td>

		<td align="right">{{charges.m40T}}</td>
		<td align="right">{{charges.m40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>M45</td>
		<td align="right">{{charges.m45C}}</td>
		<td align="right">{{charges.m45E}}</td>
		<td align="right">{{charges.m45I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.m45Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.m45Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.m45Its}}</td>

		<td align="right">{{charges.m45T}}</td>
		<td align="right">{{charges.m45A}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>D20</td>
		<td align="right">{{charges.d20C}}</td>
		<td align="right">{{charges.d20E}}</td>
		<td align="right">{{charges.d20I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.d20Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.d20Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.d20Its}}</td>

		<td align="right">{{charges.d20T}}</td>
		<td align="right">{{charges.d20A}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>D40</td>
		<td align="right">{{charges.d40C}}</td>
		<td align="right">{{charges.d40E}}</td>
		<td align="right">{{charges.d40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.d40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.d40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.d40Its}}</td>

		<td align="right">{{charges.d40T}}</td>
		<td align="right">{{charges.d40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>D45</td>
		<td align="right">{{charges.d45C}}</td>
		<td align="right">{{charges.d45E}}</td>
		<td align="right">{{charges.d45I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.d45Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.d45Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.d45Its}}</td>

		<td align="right">{{charges.d45T}}</td>
		<td align="right">{{charges.d45A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>R20</td>
		<td align="right">{{charges.r20C}}</td>
		<td align="right">{{charges.r20E}}</td>
		<td align="right">{{charges.r20I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.r20Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.r20Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.r20Its}}</td>

		<td align="right">{{charges.r20T}}</td>
		<td align="right">{{charges.r20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>R40</td>
		<td align="right">{{charges.r40C}}</td>
		<td align="right">{{charges.r40E}}</td>
		<td align="right">{{charges.r40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.r40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.r40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.r40Its}}</td>

		<td align="right">{{charges.r40T}}</td>
		<td align="right">{{charges.r40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>OOG20</td>
		<td align="right">{{charges.oog20C}}</td>
		<td align="right">{{charges.oog20E}}</td>
		<td align="right">{{charges.oog20I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.oog20Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.oog20Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.oog20Its}}</td>

		<td align="right">{{charges.oog20T}}</td>
		<td align="right">{{charges.oog20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>OOG40</td>
		<td align="right">{{charges.oog40C}}</td>
		<td align="right">{{charges.oog40E}}</td>
		<td align="right">{{charges.oog40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.oog40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.oog40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.oog40Its}}</td>

		<td align="right">{{charges.oog40T}}</td>
		<td align="right">{{charges.oog40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>RI20</td>
		<td align="right">{{charges.ri20C}}</td>
		<td align="right">{{charges.ri20E}}</td>
		<td align="right">{{charges.ri20I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.ri20Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.ri20Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.ri20Its}}</td>

		<td align="right">{{charges.ri20T}}</td>
		<td align="right">{{charges.ri20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>RI40</td>
		<td align="right">{{charges.ri40C}}</td>
		<td align="right">{{charges.ri40E}}</td>
		<td align="right">{{charges.ri40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.ri40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.ri40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.ri40Its}}</td>

		<td align="right">{{charges.ri40T}}</td>
		<td align="right">{{charges.ri40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>MH40</td>
		<td align="right">{{charges.mh40C}}</td>
		<td align="right">{{charges.mh40E}}</td>
		<td align="right">{{charges.mh40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.mh40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.mh40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.mh40Its}}</td>

		<td align="right">{{charges.mh40T}}</td>
		<td align="right">{{charges.mh40A}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>DH40</td>
		<td align="right">{{charges.dh40C}}</td>
		<td align="right">{{charges.dh40E}}</td>
		<td align="right">{{charges.dh40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.dh40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.dh40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.dh40Its}}</td>

		<td align="right">{{charges.dh40T}}</td>
		<td align="right">{{charges.dh40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>RH40</td>
		<td align="right">{{charges.rh40C}}</td>
		<td align="right">{{charges.rh40E}}</td>
		<td align="right">{{charges.rh40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.rh40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.rh40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.rh40Its}}</td>

		<td align="right">{{charges.rh40T}}</td>
		<td align="right">{{charges.rh40A}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>DI20</td>
		<td align="right">{{charges.di20C}}</td>
		<td align="right">{{charges.di20E}}</td>
		<td align="right">{{charges.di20I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.di20Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.di20Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.di20Its}}</td>

		<td align="right">{{charges.di20T}}</td>
		<td align="right">{{charges.di20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>DI40</td>
		<td align="right">{{charges.di40C}}</td>
		<td align="right">{{charges.di40E}}</td>
		<td align="right">{{charges.di40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.di40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.di40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.di40Its}}</td>

		<td align="right">{{charges.di40T}}</td>
		<td align="right">{{charges.di40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>IMCO 5.1 / 5.2 20</td>
		<td align="right">{{charges.imco20C}}</td>
		<td align="right">{{charges.imco20E}}</td>
		<td align="right">{{charges.imco20I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.imco20Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.imco20Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.imco20Its}}</td>

		<td align="right">{{charges.imco20T}}</td>
		<td align="right">{{charges.imco20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>IMCO 5.1 / 5.2 40</td>
		<td align="right">{{charges.imco40C}}</td>
		<td align="right">{{charges.imco40E}}</td>
		<td align="right">{{charges.imco40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.imco40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.imco40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.imco40Its}}</td>

		<td align="right">{{charges.imco40T}}</td>
		<td align="right">{{charges.imco40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>MI20</td>
		<td align="right">{{charges.mi20C}}</td>
		<td align="right">{{charges.mi20E}}</td>
		<td align="right">{{charges.mi20I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.mi20Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.mi20Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.mi20Its}}</td>

		<td align="right">{{charges.mi20T}}</td>
		<td align="right">{{charges.mi20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>MI40</td>
		<td align="right">{{charges.mi40C}}</td>
		<td align="right">{{charges.mi40E}}</td>
		<td align="right">{{charges.mi40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.mi40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.mi40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.mi40Its}}</td>

		<td align="right">{{charges.mi40T}}</td>
		<td align="right">{{charges.mi40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>OOGI20</td>
		<td align="right">{{charges.oogi20C}}</td>
		<td align="right">{{charges.oogi20E}}</td>
		<td align="right">{{charges.oogi20I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.oogi20Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.oogi20Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.oogi20Its}}</td>

		<td align="right">{{charges.oogi20T}}</td>
		<td align="right">{{charges.oogi20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>OOGI40</td>
		<td align="right">{{charges.oogi40C}}</td>
		<td align="right">{{charges.oogi40E}}</td>
		<td align="right">{{charges.oogi40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.oogi40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.oogi40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.oogi40Its}}</td>

		<td align="right">{{charges.oogi40T}}</td>
		<td align="right">{{charges.oogi40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>General Mertic</td>
		<td align="right">{{charges.total_mty_import20}}</td>
		<td align="right">{{charges.total_mty_import20}}</td>
		<td align="right">{{charges.total_mty_import20}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.total_mty_import20}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.total_mty_import20}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.total_mty_import20}}</td>

		<td align="right">{{charges.generalMertic}}</td>
		<td align="right">{{charges.total_mty_import20}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>STEVEDORE</td>
		<td align="right">{{charges.total_mty_import20}}</td>
		<td align="right">{{charges.total_mty_import20}}</td>
		<td align="right">{{charges.total_mty_import20}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.total_mty_import20}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.total_mty_import20}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.total_mty_import20}}</td>

		<td align="right">{{charges.stevedore}}</td>
		<td align="right">{{charges.total_mty_import20}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>MUNTAJAT CARGO</td>
		<td align="right">{{charges.total_mty_import20}}</td>
		<td align="right">{{charges.total_mty_import20}}</td>
		<td align="right">{{charges.total_mty_import20}}</td>
		
		<td align="right" ng-if="port == 'PSA'">{{charges.total_mty_import20}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.total_mty_import20}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.total_mty_import20}}</td>

		<td align="right">{{charges.total_mty_import20}}</td>
		<td align="right">{{charges.muntajatCargoA}}</td>
       </tr>
      </tbody>
     </table>   
    </div>
	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
		<div class="col-md-7 padding-left-0">
			<input type="text" align="right" class="form-control input-sm text-right" ng-model="total | number:3"  disabled>
		</div>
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

  
  <script type="text/ng-template" id="agencyFees">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
	<legend> Break up </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
       <tr>
        <th></th>
        <th align="right">Containers Count</th>
        <th align="right">RATE PER BOX / TUES</th>
		<th align="right">TOTAL</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>EMPTY IMPORT</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>20'</td>
		<td align="right">{{charges.mty_import20}}</td> 
		<td align="right">{{charges.mty_imports_rate}}</td>
		<td align="right">{{charges.total_mty_import20}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
		<td>40'</td>
		<td align="right">{{charges.mty_import40}}</td>
		<td align="right">{{charges.mty_imports_rate}}</td>
		<td align="right">{{charges.total_mty_import40}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>EMPTY EXPORT</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>20'</td>
		<td align="right">{{charges.mty_export20}}</td>
		<td align="right">{{charges.mty_exports_rate}}</td>
		<td align="right">{{charges.total_mty_export20}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>40'</td>
		<td align="right">{{charges.mty_export40}}</td>
		<td align="right">{{charges.mty_exports_rate}}</td>
		<td align="right">{{charges.total_mty_export40}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" >
        <td>LADEN IMPORT</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" >
        <td>20'</td>
		<td align="right">{{charges.laden_import20}}</td>
		<td align="right">{{charges.laden_imports_rate}}</td>
		<td align="right">{{charges.total_laden_import20}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" >
        <td>40'</td>
		<td align="right">{{charges.laden_import40}}</td>
		<td align="right">{{charges.laden_imports_rate}}</td>
		<td align="right">{{charges.total_laden_import40}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" ng-if="port != 'CN'">
        <td>LADEN EXPORT</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" ng-if="port != 'CN'">
        <td>20'</td>
		<td align="right">{{charges.laden_exports20}}</td>
		<td align="right">{{charges.laden_exports_rate}}</td>
		<td align="right">{{charges.total_laden_exports20}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" ng-if="port != 'CN'">
        <td>40'</td>
		<td align="right">{{charges.laden_exports40}}</td>
		<td align="right">{{charges.laden_exports_rate}}</td>
		<td align="right">{{charges.total_laden_exports40}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" ng-if="port != 'CN'">
        <td>Husbandry Fees</td>
		<td align="right"></td>
		<td align="right"></td>
		<td align="right">{{charges.husbandryFee}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" ng-if="port == 'CN'">
        <td>LADEN EXPORT</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" ng-if="port == 'CN'">
        <td>20'</td>
		<td align="right">{{charges.laden_exports20}}</td>
		<td align="right">{{charges.laden_exports_rate20}}</td>
		<td align="right">{{charges.total_laden_exports20}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" ng-if="port == 'CN'">
        <td>40'</td>
		<td align="right">{{charges.laden_exports40}}</td>
		<td align="right">{{charges.laden_exports_rate40}}</td>
		<td align="right">{{charges.total_laden_exports40}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" ng-if="port == 'CN'">
        <td>Husbandry Fees</td>
		<td align="right"></td>
		<td align="right"></td>
		<td align="right">{{charges.husbandryFee}}</td>
       </tr>
      </tbody>
     </table>   
    </div>
	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
		<div class="col-md-7 padding-left-0">
			<input type="text" align="right" class="form-control input-sm text-right" ng-model="total | number:3"  disabled>
		</div>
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
  
  <script type="text/ng-template" id="tsThc">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
	<legend> Charges Info </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
       <tr>
        <th>Container Type</th>
        <th>Load/Discharge</th>
<th> Shipment</th>
     <th> Count</th>
<th> Rate</th>
		<th>Amount</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
		<td>{{charges.containerType}}</td>
        <td>{{charges.loadType}}</td>
        <td>{{charges.shipment}}</td>
           <td>{{charges.qty}}</td>
     <td align="right">{{charges.rate | number:3}}</td>
		<td align="right">{{charges.totalAmount | number:3}}</td>
       </tr>
      </tbody>
     </table>   
    </div>
	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
		<div class="col-md-7 padding-left-0">
			<input type="text" class="form-control input-sm text-right" ng-model="estTotal | number:3" disabled>
		</div>
	</div>
  	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
</div>
 <div class="col-sm-12 col-md-12 col-lg-12 ">
<table class="table table-striped table-hover dataTable no-footer">
<thead class="dataTables-Main-Head">
       <tr>
        <th class="text-left" colspan="1">Invoice No</th>
        <th class="text-right" colspan="1">Amount</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body" ng-repeat="charges in invList">
		<td align="left">{{charges.invoiceNo}}</td>
		<td align="right" class="form-control input-sm text-right">{{charges.bcAmount | number :3}}</td>
   </tbody>
</table>
</div>
         	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b> Allocated Amount</b></label>
		<div class="col-md-7 padding-left-0">

			<input type="text"  class="form-control input-sm text-right"  ng-model="allAmount | number:3" disabled>
		</div>
	</div>

         	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b> Balance Amount</b></label>
		<div class="col-md-7 padding-left-0">

			<input type="text" class="form-control input-sm text-right" ng-model="balAmount | number:3" disabled>
		</div>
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
  <script type="text/ng-template" id="porttariff123">
   
   <a href ng-model="tab =  1"  aria-controls="home" ></a>
  <br>
  <div ng-show="tab == 1">
   <div style="overflow: scroll; height: auto; width: 100% ;overflow-x:hidden;overflow-y:hidden">
              <div id="detailsdata" class="handsontable" ></div></div>
        </div>
</script>
  <script type="text/ng-template" id="agencyCrc">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
<tr>		<legend class="text-center" colspan="6" >{{head}}</legend>
</tr>
		<tr>
        <th></th>
        <th class="text-center" colspan="2">Load</th>
        <th class="text-center" colspan="2">Discharge</th>
		<th></th>
       </tr>
       <tr>
        <th class="text-center">Container Type</th>
        <th class="text-center">Count</th>
        <th class="text-center">Rate</th>
		<th class="text-center">Count</th>
        <th class="text-center">Rate</th>
		<th class="text-center">Amount</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">M20</td>
		<td align="right">{{charges.m20C}}</td>
		<td align="right">{{charges.m20R}}</td>	

		<td align="right">{{charges.m20CD}}</td>
		<td align="right">{{charges.m20RD}}</td>	
	
		<td align="right">{{charges.m20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">M40</td>
		<td align="right">{{charges.m40C}}</td>
		<td align="right">{{charges.m40R}}</td>

		<td align="right">{{charges.m40CD}}</td>
		<td align="right">{{charges.m40RD}}</td>

		<td align="right">{{charges.m40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">M45</td>
		<td align="right">{{charges.m45C}}</td>
		<td align="right">{{charges.m45R}}</td>

		<td align="right">{{charges.m45CD}}</td>
		<td align="right">{{charges.m45RD}}</td>

		<td align="right">{{charges.m45A}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">D20</td>
		<td align="right">{{charges.d20C}}</td>
		<td align="right">{{charges.d20R}}</td>

		<td align="right">{{charges.d20CD}}</td>
		<td align="right">{{charges.d20RD}}</td>

		<td align="right">{{charges.d20A}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">D40</td>
		<td align="right">{{charges.d40C}}</td>
		<td align="right">{{charges.d40R}}</td>

		<td align="right">{{charges.d40CD}}</td>
		<td align="right">{{charges.d40RD}}</td>

		<td align="right">{{charges.d40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">D45</td>
		<td align="right">{{charges.d45C}}</td>
		<td align="right">{{charges.d45R}}</td>

		<td align="right">{{charges.d45CD}}</td>
		<td align="right">{{charges.d45RD}}</td>

		<td align="right">{{charges.d45A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">R20</td>
		<td align="right">{{charges.r20C}}</td>
		<td align="right">{{charges.r20R}}</td>

		<td align="right">{{charges.r20CD}}</td>
		<td align="right">{{charges.r20RD}}</td>

		<td align="right">{{charges.r20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">R40</td>
		<td align="right">{{charges.r40C}}</td>
		<td align="right">{{charges.r40R}}</td>

		<td align="right">{{charges.r40CD}}</td>
		<td align="right">{{charges.r40RD}}</td>

		<td align="right">{{charges.r40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">OOG20</td>
		<td align="right">{{charges.oog20C}}</td>
		<td align="right">{{charges.oog20R}}</td>

		<td align="right">{{charges.oog20CD}}</td>
		<td align="right">{{charges.oog20RD}}</td>

		<td align="right">{{charges.oog20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">OOG40</td>
		<td align="right">{{charges.oog40C}}</td>
		<td align="right">{{charges.oog40R}}</td>

		<td align="right">{{charges.oog40CD}}</td>
		<td align="right">{{charges.oog40RD}}</td>

		<td align="right">{{charges.oog40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">IMCO 20</td>
		<td align="right">{{charges.imco_20C}}</td>
		<td align="right">{{charges.imco_20R}}</td>

		<td align="right">{{charges.imco_20CD}}</td>
		<td align="right">{{charges.imco_20RD}}</td>

		<td align="right">{{charges.imco_20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">IMCO 40</td>
		<td align="right">{{charges.imco_40C}}</td>
		<td align="right">{{charges.imco_40R}}</td>

		<td align="right">{{charges.imco_40CD}}</td>
		<td align="right">{{charges.imco_40RD}}</td>

		<td align="right">{{charges.imco_40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">FLEXI 20</td>
		<td align="right">{{charges.flexi_20C}}</td>
		<td align="right">{{charges.flexi_20R}}</td>

		<td align="right">{{charges.flexi_20CD}}</td>
		<td align="right">{{charges.flexi_20RD}}</td>

		<td align="right">{{charges.flexi_20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">FLEXI 40</td>
		<td align="right">{{charges.flexi_40C}}</td>
		<td align="right">{{charges.flexi_40R}}</td>

		<td align="right">{{charges.flexi_40CD}}</td>
		<td align="right">{{charges.flexi_40RD}}</td>

		<td align="right">{{charges.flexi_40A}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">DI20</td>
		<td align="right">{{charges.di20C}}</td>
		<td align="right">{{charges.imco_20R}}</td>

		<td align="right">{{charges.di20CD}}</td>
		<td align="right">{{charges.imco_20RD}}</td>

		<td align="right">{{charges.di20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">DI40</td>
		<td align="right">{{charges.di40C}}</td>
		<td align="right">{{charges.imco_40R}}</td>

		<td align="right">{{charges.di40CD}}</td>
		<td align="right">{{charges.imco_40RD}}</td>

		<td align="right">{{charges.di40A}}</td>
       </tr>

      </tbody>
     </table>   
    </div>
	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
		<div class="col-md-7 padding-left-0">
			<input type="text"  class="form-control input-sm text-right" ng-model="total | number:3"  disabled>
		</div>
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
  
  <script type="text/ng-template" id="slotCostDtl">

<div class="modal-header bold"> Slot Cost Details </div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">  
  <div class="table-responsive tr-fixed">
<div ng-if="slotCostDtlList.length == 0 || slotCostDtlObj.totalCost==0">

<span style="color:red;" class="bold">Slot cost details not found!. </span>

</div>
   <table border=1 cellspacing=0 cellpadding=0
              bordercolor="#808080"
              class="table table-striped table-hover dataTable no-footer booksfixed">
       <thead class="tr-thead dataTables-Main-Head" ng-if="slotCostDtlList.length > 0 && slotCostDtlObj.totalCost>0">

        <tr>
<th class="width_6">Quotation No.</th>
<th class="width_6">Customer</th>
<th class="width_6">Slot</th>
<th class="width_6" ng-if="slotCostDtlObj.m20>0">M20</th>
<th class="width_6" ng-if="slotCostDtlObj.m40>0">M40</th>
<th class="width_6" ng-if="slotCostDtlObj.m45>0">M45</th>
<th class="width_6" ng-if="slotCostDtlObj.d20>0">D20</th>
<th class="width_6" ng-if="slotCostDtlObj.d40>0">D40</th>
<th class="width_6" ng-if="slotCostDtlObj.d45>0">D45</th>
<th class="width_6" ng-if="slotCostDtlObj.r20>0">R20</th>
<th class="width_6" ng-if="slotCostDtlObj.r40>0">R40</th>
<th class="width_6" ng-if="slotCostDtlObj.oog20>0">OOG20</th>
<th class="width_6" ng-if="slotCostDtlObj.oog40>0">OOG40</th>
<th class="width_6" ng-if="slotCostDtlObj.rI20>0">RI20</th>
<th class="width_6" ng-if="slotCostDtlObj.rI40>0">RI40</th>
<th class="width_6" ng-if="slotCostDtlObj.flexi20>0">FLEXI_20</th>
<th class="width_6" ng-if="slotCostDtlObj.flexi40>0">FLEXI_40</th>
<th class="width_6" ng-if="slotCostDtlObj.im20>0">IMCO_20</th>
<th class="width_6" ng-if="slotCostDtlObj.im40>0">IMCO_40</th>
<th class="width_6" ng-if="slotCostDtlObj.oogSlotLoss>0">OOG Slot Loss</th>

<th class="width_6" ng-if="slotCostDtlObj.m20Rate>0">M20 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.m40Rate>0">M40 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.m45Rate>0">M45 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.d20Rate>0">D20 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.d40Rate>0">D40 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.d45Rate>0">D45 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.r20Rate>0">R20 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.r40Rate>0">R40 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.oog20Rate>0">OOG20 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.oog40Rate>0">OOG40 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.rI20Rate>0">RI20 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.rI40Rate>0">RI40 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.rev>0">Cost</th>
<th class="width_6" ng-if="slotCostDtlObj.rebate>0">Rebate</th>
<th class="width_6" ng-if="slotCostDtlObj.totalCost>0">Cost-Rebate</th>
           </tr>
       </thead>
      
       <tbody class="tr-tbody" >
        <tr ng-repeat="slotCostDtl in slotCostDtlList" ng-init="$rowIndex = $index" ng-if="slotCostDtlList.length > 0  &&  slotCostDtl.stack=='VERESK' " style="background-color:#98fb98 !important">
 <td class="width_6 padding-text-align text-left "  >
            <span>{{slotCostDtl.pqNo}}</span>            
         </td>
         <td class="width_6 padding-text-align text-left " >
            <span>{{slotCostDtl.mloName}}</span>            
         </td>
  			<td class="width_6 padding-text-align text-center " >
            <span>{{slotCostDtl.slotName}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m20>0 ">
            <span>{{slotCostDtl.m20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m40>0">
            <span>{{slotCostDtl.m40}}</span>            
         </td>
  		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m45>0">
            <span>{{slotCostDtl.m45}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d20>0">
            <span>{{slotCostDtl.d20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d40>0">
            <span>{{slotCostDtl.d40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d45>0" >
            <span>{{slotCostDtl.d45}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r20>0" >
            <span>{{slotCostDtl.r20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.r40>0">
            <span>{{slotCostDtl.r40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog20>0">
            <span>{{slotCostDtl.oog20}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.oog40>0">
            <span>{{slotCostDtl.oog40}}</span>            
         </td>

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI20>0">
            <span>{{slotCostDtl.rI20}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.rI40>0">
            <span>{{slotCostDtl.rI40}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.flexi20>0" >
            <span>{{slotCostDtl.flexi20}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.flexi40>0">
            <span>{{slotCostDtl.flexi40}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.im20>0">
            <span>{{slotCostDtl.im20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.im40>0">
            <span>{{slotCostDtl.im40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oogSlotLoss>0">
            <span>{{slotCostDtl.oogSlotLoss}}</span>            
         </td>
  		

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m20Rate>0">
            <span>{{slotCostDtl.m20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m40Rate>0">
            <span>{{slotCostDtl.m40Rate}}</span>            
         </td>
  		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m45Rate>0">
            <span>{{slotCostDtl.m45Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d20Rate>0">
            <span>{{slotCostDtl.d20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d40Rate>0">
            <span>{{slotCostDtl.d40Rate}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d45Rate>0">
            <span>{{slotCostDtl.d45Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r20Rate>0">
            <span>{{slotCostDtl.r20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r40Rate>0">
            <span>{{slotCostDtl.r40Rate}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog20Rate>0">
            <span>{{slotCostDtl.oog20Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog40Rate>0">
            <span>{{slotCostDtl.oog40Rate}}</span>            
         </td>

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI20Rate>0">
            <span>{{slotCostDtl.rI20Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI40Rate>0">
            <span>{{slotCostDtl.rI40Rate}}</span>            
         </td>
<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.rev>0">
            <span class="bold">{{slotCostDtl.rev}}</span>            
         </td>
<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.rebate>0">
            <span class="bold">{{slotCostDtl.rebate}}</span>            
         </td>
  			<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.totalCost>0">
            <span>{{slotCostDtl.totalCost}}</span>            
         </td>
        </tr>

     <tr ng-repeat="slotCostDtl in slotCostDtlList" ng-init="$rowIndex = $index" ng-if="slotCostDtlList.length > 0  &&  slotCostDtl.stack!='VERESK' " >
 <td class="width_6 padding-text-align text-left "  >
            <span>{{slotCostDtl.pqNo}}</span>            
         </td>
         <td class="width_6 padding-text-align text-left " >
            <span>{{slotCostDtl.mloName}}</span>            
         </td>
  			<td class="width_6 padding-text-align text-center " >
            <span>{{slotCostDtl.slotName}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m20>0 ">
            <span>{{slotCostDtl.m20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m40>0">
            <span>{{slotCostDtl.m40}}</span>            
         </td>
  		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m45>0">
            <span>{{slotCostDtl.m45}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d20>0">
            <span>{{slotCostDtl.d20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d40>0">
            <span>{{slotCostDtl.d40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d45>0" >
            <span>{{slotCostDtl.d45}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r20>0" >
            <span>{{slotCostDtl.r20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.r40>0">
            <span>{{slotCostDtl.r40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog20>0">
            <span>{{slotCostDtl.oog20}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.oog40>0">
            <span>{{slotCostDtl.oog40}}</span>            
         </td>

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI20>0">
            <span>{{slotCostDtl.rI20}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.rI40>0">
            <span>{{slotCostDtl.rI40}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.flexi20>0" >
            <span>{{slotCostDtl.flexi20}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.flexi40>0">
            <span>{{slotCostDtl.flexi40}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.im20>0">
            <span>{{slotCostDtl.im20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.im40>0">
            <span>{{slotCostDtl.im40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oogSlotLoss>0">
            <span>{{slotCostDtl.oogSlotLoss}}</span>            
         </td>
  		

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m20Rate>0">
            <span>{{slotCostDtl.m20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m40Rate>0">
            <span>{{slotCostDtl.m40Rate}}</span>            
         </td>
  		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m45Rate>0">
            <span>{{slotCostDtl.m45Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d20Rate>0">
            <span>{{slotCostDtl.d20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d40Rate>0">
            <span>{{slotCostDtl.d40Rate}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d45Rate>0">
            <span>{{slotCostDtl.d45Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r20Rate>0">
            <span>{{slotCostDtl.r20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r40Rate>0">
            <span>{{slotCostDtl.r40Rate}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog20Rate>0">
            <span>{{slotCostDtl.oog20Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog40Rate>0">
            <span>{{slotCostDtl.oog40Rate}}</span>            
         </td>

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI20Rate>0">
            <span>{{slotCostDtl.rI20Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI40Rate>0">
            <span>{{slotCostDtl.rI40Rate}}</span>            
         </td>
<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.rev>0">
            <span class="bold">{{slotCostDtl.rev}}</span>            
         </td>
<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.rebate>0">
            <span class="bold">{{slotCostDtl.rebate}}</span>            
         </td>
  			<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.totalCost>0">
            <span>{{slotCostDtl.totalCost}}</span>            
         </td>
        </tr>
      

<tr ng-if="slotCostDtlList.length > 0 && slotCostDtlObj.totalCost>0">
         <td class="width_6 padding-text-align text-left " colspan="3" >          
            <span class="bold">Total</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m20>0">
            <span class="bold">{{slotCostDtlObj.m20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m40>0">
            <span class="bold">{{slotCostDtlObj.m40}}</span>            
         </td>
  		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m45>0">
            <span class="bold">{{slotCostDtlObj.m45}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d20>0">
            <span class="bold">{{slotCostDtlObj.d20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d40>0">
            <span class="bold">{{slotCostDtlObj.d40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d45>0" >
            <span class="bold">{{slotCostDtlObj.d45}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r20>0" >
            <span class="bold">{{slotCostDtlObj.r20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.r40>0">
            <span class="bold">{{slotCostDtlObj.r40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog20>0">
            <span class="bold">{{slotCostDtlObj.oog20}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.oog40>0">
            <span class="bold">{{slotCostDtlObj.oog40}}</span>            
         </td>

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI20>0">
            <span class="bold">{{slotCostDtlObj.rI20}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.rI40>0">
            <span class="bold">{{slotCostDtlObj.rI40}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.flexi20>0" >
            <span class="bold">{{slotCostDtlObj.flexi20}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.flexi40>0">
            <span class="bold">{{slotCostDtlObj.flexi40}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.im20>0">
            <span class="bold">{{slotCostDtlObj.im20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.im40>0">
            <span class="bold">{{slotCostDtlObj.im40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oogSlotLoss>0">
            <span class="bold">{{slotCostDtlObj.oogSlotLoss}}</span>            
         </td>
  		

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m20Rate>0">
            <span class="bold">{{slotCostDtlObj.m20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m40Rate>0">
            <span class="bold">{{slotCostDtlObj.m40Rate}}</span>            
         </td>
  		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m45Rate>0">
            <span class="bold">{{slotCostDtlObj.m45Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d20Rate>0">
            <span class="bold">{{slotCostDtlObj.d20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d40Rate>0">
            <span class="bold">{{slotCostDtlObj.d40Rate}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d45Rate>0">
            <span class="bold">{{slotCostDtlObj.d45Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r20Rate>0">
            <span class="bold">{{slotCostDtlObj.r20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r40Rate>0">
            <span class="bold">{{slotCostDtlObj.r40Rate}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog20Rate>0">
            <span class="bold">{{slotCostDtlObj.oog20Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog40Rate>0">
            <span class="bold">{{slotCostDtlObj.oog40Rate}}</span>            
         </td>

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI20Rate>0">
            <span class="bold">{{slotCostDtlObj.rI20Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI40Rate>0">
            <span class="bold">{{slotCostDtlObj.rI40Rate}}</span>            
         </td>
<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.rev>0">
            <span class="bold">{{slotCostDtlObj.rev}}</span>            
         </td>
<td class="width_6 padding-number-align-right text-right "  ng-if="slotCostDtlObj.rebate>0">
            <span class="bold">{{slotCostDtlObj.rebate}}</span>            
         </td>
  			<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.totalCost>0">
            <span class="bold">{{slotCostDtlObj.totalCost}}</span>            
         </td>
	
        </tr>
       </tbody>
 
    </table>
<br>
 <span style="width: 15px; height: 15px; float: left; background-color:#98fb98 !important"></span><span>
           * VERESK LOADING.</span>
<br>
   </div> 
  </div>
 </div> 
</div> 
	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
</div>
 <div class="col-sm-12 col-md-12 col-lg-12 ">
<table class="table table-striped table-hover dataTable no-footer">
<thead class="dataTables-Main-Head">
       <tr>
        <th class="text-left" colspan="1">Invoice No</th>
        <th class="text-right" colspan="1">Amount</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body" ng-repeat="charges in invList">
		<td align="left">{{charges.invoiceNo}}</td>
		<td align="right" class="form-control input-sm text-right">{{charges.bcAmount| number :3}}</td>
   </tbody>
</table>
</div>
         	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b> Allocated Amount</b></label>
		<div class="col-md-7 padding-left-0">

			<input type="text"  class="form-control input-sm text-right" ng-model="allAmount | number:3" disabled>
		</div>
	</div>

         	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b> Balance Amount</b></label>
		<div class="col-md-7 padding-left-0">

			<input type="text"  class="form-control input-sm text-right" ng-model="balAmount | number:3" disabled>
		</div>
	</div>


<div class="modal-footer">

 
 <button class="btn btn-danger" align="middle" type="button" ng-click="closeDialog()">Cancel</button>
</div>
 </script>
 <script type="text/ng-template" id="chargesInfo1">  
 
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
       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>{{charges.invoiceNo}}</td>
		<td>{{charges.remarks}}</td>
		<td>{{charges.estBcAmountTotal | number:3}}</td>
       </tr>
      </tbody>
     </table>   
    </div>
	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
		<div class="col-md-7 padding-left-0">
			<input type="text" class="form-control input-sm" ng-model="estTotal" disabled>
		</div>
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
  
  <script type="text/ng-template" id="ittCharges">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
<tr>		<legend class="text-center" colspan="6" >{{head}}</legend>
</tr>
		
       <tr>
        <th class="text-center">Container Type</th>
        <th class="text-center">Count</th>
        <th class="text-center">Rate</th>
		<th class="text-center">Amount</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">20 Con</td>
		<td align="center">{{charges.d20itt}}</td>
		<td align="center">{{charges.itt20Container}}</td>	
        <td align="center">{{charges.d20totalitt}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">40 Con</td>
		<td align="center">{{charges.d40itt}}</td>
		<td align="center">{{charges.itt40Container}}</td>
        <td align="center">{{charges.d40totalitt}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">45 Con</td>
		<td align="center">{{charges.d45itt}}</td>
		<td align="center">{{charges.itt45Container}}</td>		
        <td align="center">{{charges.d45totalitt}}</td>
       </tr>
 	

      </tbody>
     </table>   
    </div>
	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
		<div class="col-md-7 padding-left-0">
			<input type="text" align="right" class="form-control input-sm text-right" ng-model="totalitt | number:3"  disabled>
		</div>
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
  
  <script type="text/ng-template" id="lashingUnlashing">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
	<legend class="text-center"> Lashing/Unlashing Charges </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
<tr>
        <th></th>
        <th class="text-center" colspan="2">Regular</th>
</th>
		<th></th>
       </tr>		
<tr>
        <th></th>
        <th class="text-center" colspan="1">Load</th>
        <th class="text-center" colspan="1">Discharge</th>
        
		<th></th>

       </tr>
       <tr>
        <th class="text-center">Container Type</th>
        <th class="text-center">Load Moves</th>
        <th class="text-center">Discharge Moves</th>
      
		<th class="text-center">Total Moves</th>

       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">

<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">M20</td>
		<td align="center">{{charges.m20l}}</td>
		<td align="center">{{charges.m20d}}</td>	
        <td align="center">{{charges.m20l+charges.m20d}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">M40</td>
		<td align="center">{{charges.m40l}}</td>
		<td align="center">{{charges.m40d}}</td>
        <td align="center">{{charges.m40l+charges.m40d}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">M45</td>
		<td align="center">{{charges.m45l}}</td>
		<td align="center">{{charges.m45d}}</td>
        <td align="center">{{charges.m45l+charges.m45d}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">D20</td>
		<td align="center">{{charges.d20l}}</td>
		<td align="center">{{charges.d20d}}</td>
        <td align="center">{{charges.d20l+charges.d20d}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">D40</td>
		<td align="center">{{charges.d40l}}</td>
		<td align="center">{{charges.d40d}}</td>
        <td align="center">{{charges.d40l+charges.d40d}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">D45</td>
		<td align="center">{{charges.d45l}}</td>
		<td align="center">{{charges.d45d}}</td>
        <td align="center">{{charges.d45l+charges.d45d}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">R20</td>
		<td align="center">{{charges.r20l}}</td>
		<td align="center">{{charges.r20d}}</td>
        <td align="center">{{charges.r20l+charges.r20d}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">R40</td>
		<td align="center">{{charges.r40l}}</td>
		<td align="center">{{charges.r40d}}</td>
        <td align="center">{{charges.r40l+charges.r40d}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">OOG20</td>
		<td align="center">{{charges.oog20l}}</td>
		<td align="center">{{charges.oog20d}}</td>
        <td align="center">{{charges.oog20l+charges.oog20d}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">OOG40</td>
		<td align="center">{{charges.oog40l}}</td>
		<td align="center">{{charges.oog40d}}</td>
        <td align="center">{{charges.oog40l+charges.oog40d}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">IMCO20</td>
		<td align="center">{{charges.imco20l}}</td>
		<td align="center">{{charges.imco20d}}</td>
        <td align="center">{{charges.imco20l+charges.imco20d}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">IMCO40</td>
		<td align="center">{{charges.imco40l}}</td>
		<td align="center">{{charges.imco40d}}</td>
        <td align="center">{{charges.imco40l+charges.imco40d}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">FLEXI20</td>
		<td align="center">{{charges.flexi20l}}</td>
		<td align="center">{{charges.flexi20d}}</td>
        <td align="center">{{charges.flexi20l+charges.flexi20d}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">FLEXI40</td>
		<td align="center">{{charges.flexi40l}}</td>
		<td align="center">{{charges.flexi40d}}</td>
        <td align="center">{{charges.flexi40l+charges.flexi40d}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">DI20</td>
		<td align="center">{{charges.di20l}}</td>
		<td align="center">{{charges.di20d}}</td>
        <td align="center">{{charges.di20l+charges.di20d}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td align="center">DI40</td>
		<td align="center">{{charges.di40l}}</td>
		<td align="center">{{charges.di40d}}</td>
        <td align="center">{{charges.di40l+charges.di40d}}</td>
       </tr>

      </tbody>
     </table>   
    </div>
	
	</div><div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
		<div class="col-md-7 padding-left-0">
			
  <input type="text" align="right" class="form-control input-sm text-right" ng-model="total  | number:2"  disabled>

		</div>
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
  
  <script type="text/ng-template" id="FrightchargesInfo1">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
	<legend> Charges Info </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
       <tr>
        <th>POL</th>
        <th>POD</th>
        <th>LOADING ID</th>
		<th>20's</th>
		<th>40's</th>
		<th>TOTAL TEUS</th>
		<th>Rate</th>
		<th>Sector Wise Rate</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>{{charges.pol}}</td>
		<td>{{charges.pod}}</td>
		<td>{{charges.loading_id}}</td>
		<td class="text-right">{{charges.twenty_s}}</td>
		<td class="text-right">{{charges.forty_s}}</td>
		<td class="text-right">{{charges.no_of_teus}}</td>
		<td class="text-right">{{charges.tax_rate}}</td>
		<td class="text-right">{{charges.sector_wise_rate}}</td>
       </tr>
      </tbody>
     </table>   
    </div>
<div class="col-sm-12 col-md-6 col-lg-7 col-md-offset-2 col-lg-offset-5 padding-top-10">
		<label class="col-md-8 text-right padding-top-5"><b>Total Sector Wise Rate:</b></label>
		<div class="col-md-4 padding-left-0">
			<input class="text-right" class="form-control input-sm" ng-model="totalteus" disabled>
		</div>
	</div>
<div class="col-sm-12 col-md-6 col-lg-7 col-md-offset-2 col-lg-offset-5 padding-top-10"">
		<label class="col-md-8 text-right padding-top-5"><b>Invoice Amount:</b></label>
		<div class="col-md-4 padding-left-0">
			<input class="text-right" class="form-control input-sm" ng-model="invoiceAmtDouble | number:3" disabled>
		</div>
	</div>
<div class="col-sm-12 col-md-6 col-lg-7 col-md-offset-2 col-lg-offset-5 padding-top-10"">
		<label class="col-md-8 text-right padding-top-5"><b>TotalAmount* (Total Sector Wise Rate+Invoice Amount):</b></label>
		<div class="col-md-4 padding-left-0">
			<input class="text-right" class="form-control input-sm" ng-model="totalAmount | number:3" disabled>
		</div>
	</div>
<div class="col-sm-12 col-md-6 col-lg-7 col-md-offset-2 col-lg-offset-5 padding-top-10"">
		<label class="col-md-8 text-right padding-top-5"><b>FreightTax Amount* (TotalAmount*1.5%):</b></label>
		<div class="col-md-4 padding-left-0">
			<input class="text-right" class="form-control input-sm" ng-model="freightTaxAmt | number:3" disabled>
		</div>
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