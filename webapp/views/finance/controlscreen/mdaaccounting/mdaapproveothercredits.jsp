<%-- <%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md" style="height: 200px;">
	<div class="panel-body padding-0">
		<legend>Other Credits</legend>
 <div class="row">
     	<div class="col-sm-12 col-md-12 col-lg-12 ">
			<label class="col-md-5 control-label line-height-30 text-right">Account Head<span style="color:red;"> *</span></label>
			<div class="col-md-4">
			<selectivity list="accountList"
									property="mdaAccounting.description" id="description"
									object="account" ng-model="mdaAccounting.description"
									name="accountHeadCode"></selectivity>

			</div>   
   		 </div>
<div ng-if="view">
		<div class="row">
     	<div class="col-sm-12 col-md-12 col-lg-12 ">
			<label class="col-md-5 control-label line-height-30 text-right">Sub Account Head<span style="color:red;"> *</span></label>
			<div class="col-md-4">
			<selectivity list="subAccountCodeList"
									property="mdaAccounting.subaccountHeadCode" id="subaccountHeadCode"
									object="account" ng-model="mdaAccounting.subaccountHeadCode"
									name="subaccountHeadCode"></selectivity>

			</div>   
   		 </div>
		</div>

	<div class="row">
     	<div class="col-sm-12 col-md-12 col-lg-12 ">
			<label class="col-md-5 control-label line-height-30 text-right">Currency<span style="color:red;"> *</span></label>
			<div class="col-md-5">
			<selectivity list="currencyList" 
														id="vendorCurrencyCod" object="vendorCurrencyCode"
														name="vendorCurrencyCode"
														friendly-name="vendorCurrencyCode"
														ng-model="mdaAccounting.vendorCurrencyCode" property="mdaAccounting.vendorCurrencyCode"
													 disabled="true"></selectivity>




			</div>   
   		 </div>
		</div>

<div class="row">
     	<div class="col-sm-12 col-md-12 col-lg-12 ">
			<label class="col-md-5 control-label line-height-30 text-right">Exchange Rate<span style="color:red;"> *</span></label>
			<div class="col-md-5">
			<input type="text" class="form-control input-sm text-left"
														id="exgRate" ng-model="mdaAccounting.exgRate"
														ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"
														name="exgRate" ng-blur="amountCalculationexchange(mdaAccounting.exgRate)"
														friendly-name="Exchange Rate" >




			</div>   
   		 </div>
		</div>


	</div>
<div class="col-sm-12 col-md-12 col-lg-12 ">
		<label class="col-md-5 control-label line-height-30 text-right">Approval Date<span style="color:red;"> *</span></label>
		<div class="col-md-4">
			<div class="input-group input-append date" id="invoiceApprovedDate">
				<input type="text" class="form-control input-sm" name="approveDate" id="approvedDate"
				ng-model="mdaAccounting.approveDate" placeholder='dd/mm/yyyy' disabled = "true" />
				<span class="input-group-addon add-on">
				<span class="glyphicon glyphicon-calendar"></span>
				</span>
		    </div>
		</div>   
    </div>

<div class="col-sm-12 col-md-12 col-lg-12 ">
		<label class="col-md-5 control-label line-height-30 text-right">Approval Voyage<span style="color:red;"> *</span></label>
		<div class="col-md-4">
			<selectivity list="voyageList"
									property="mdaAccounting.voyageNo" id="voyageNo"
									object="account" ng-model="mdaAccounting.voyageNo"
									name="accountHeadCode"></selectivity>
		</div>   
    </div>

<div class="col-sm-12 col-md-12 col-lg-12 ">
		<label class="col-md-5 control-label line-height-30 text-right">Approval Narration</label>
		<div class="col-md-4">
			<textarea id="narration" ng-model="mdaAccounting.narration" name="narration" friendly-name="narration" validation="required" 
			        class="custom-scroll width_100" rows="1"></textarea>
		</div>   
    </div>
			
            <button class="btn btn-info" align="right" type="button" id="approveBtn" ng-click="confirmDialogOCR()" style="margin-left: 325px;">OK</button>
      		<button class="btn btn-danger" align="right" ng-click="cancel()" >Cancel</button>           
          
  </div>
  
 </div>
 </div>
 --%>
 
 
 <%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="wrapper-md">
 			<div class="panel panel-default panel-default-form">
  <div class="panel-body">
  <div class="row">
  <div class="col-xs-1">Approval Date <span style="color:red;">*</span></div>
	<div class="col-xs-2">
			<div class="input-group input-append date" id="invoiceApprovedDate">
				<input type="text" class="form-control input-sm" name="approveDate" id="approvedDate"
				ng-model="mdaAccounting.approveDate" placeholder='dd/mm/yyyy' disabled = "true" />
				<span class="input-group-addon add-on">
				<span class="glyphicon glyphicon-calendar"></span>
				</span>
		    </div>
		</div>	
  </div>
    <div class="table-responsive clear">
      <table class="table table-striped b-t b-light">
        <thead>
          <tr>
            <th colspan=1 class="width_1"></th>
            <th colspan=1 class="width_10 text-center">Account Head<span style="color:red;"> *</span></th>
            <th colspan=1 class="width_10 text-center">Sub Account</th>
            <!-- <th colspan=1 class="width_10 text-center">Currency</th> -->
            <th colspan=1  class="width_10 text-center">Voyage<span style="color:red;"> *</span></th>
            <th colspan=1 class="width_10 text-center">Narration<span style="color:red;"> *</span></th>
            <th colspan=1 class=" width_5 text-center">Rate<span style="color: red;">*</span></th>
            <th colspan=1 class="width_5 text-center">TC Amt<span style="color:red;"> *</span></th>
            <th colspan=1 class=" width_5 text-center">BC Amt({{companyCurrency}})<span style="color:red;"> *</span></th>
          </tr>
        </thead>
        <tbody ng-repeat="(trIndex, row) in mdaAccounting.otherCreditDetail" ng-controller="othercredittableCtrl">
        <tr>
        <td><label class="i-checks m-b-none"> <input type="checkbox" ng-model="row.select" id="section{{trIndex}}"><i></i></label></td>
		  <td>
		              		<selectivity list="accountList" property="row.accountHeadCode" id="accountHeadCode{{trIndex}}" object="accHead"
		              		ng-model="row.accountHeadCode" name ="accountHeadCode{{trIndex}}" validation="required"
										friendly-name="{{ 'Row' + $index + '(Account Head)'}}" form-name = "purchaseCreditNoteForm"></selectivity>
	       </td>
	     <td>
			<div class="row">
	            <div class="col-xs-12">
	            <selectivity list="subAccountCodeList" property="row.subaccountHeadCode" id="subaccountHeadCode{{trIndex}}"
                          ng-model="row.subaccountHeadCode" name ="subaccountHeadCode{{trIndex}}" disabled="row.subAcctDisable"></selectivity>
	            </div>
	        </div>
           </td>  
           <!-- <td>
			<div class="row">
	            <div class="col-xs-12">
	            <selectivity list="currencyList" 
														id="vendorCurrencyCod{{trIndex}}" object="vendorCurrencyCode"
														name="vendorCurrencyCode{{trIndex}}"
														friendly-name="vendorCurrencyCode"
														ng-model="row.vendorCurrencyCode" property="row.vendorCurrencyCode"
													 disabled="true"></selectivity>
	            </div>
	        </div>
           </td> -->
           <td>
         	<selectivity list="voyageList" property="row.voyageNo" id="voyageNo{{trIndex}}" ng-model="row.voyageNo" name ="voyageNo{{trIndex}}" validation="required"></selectivity>
         </td>
       <td class="width_10">
	          		<div class="row" >
	            		<div class="col-xs-12">
	         	  	<textarea ng-model="row.narration" id = "narration{{trIndex}}" name ="narration"
									  class="form-control custom-scroll width_100 textareath"
									  rows="2" maxlength="200" friendly-name="{{ 'Row' + $index + '(Narration)'}}"  validation="required" 
									  form-name = "purchaseCreditNoteForm" disabled = "true">
			            </textarea>
	              </div>
	            </div>
	      </td> 
	     <td> <div class="row">
								            <div class="col-xs-12">
									             <input type="text" class="form-control input-sm text-right" id="exchangeRate{{trIndex}}" ng-model="row.exchangeRate"  
									              ng-blur="amountCalculationexchange(row.exchangeRate,trIndex,row)" ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"
									             name="exchangeRate{{trIndex}}" validation="required" friendly-name="{{ 'Row' + $index + '(Exchange rate)'}}" disabled = "true">
									             
									              <input type="hidden" class="form-control input-sm text-right" id="txtFromCurrency{{trIndex}}" ng-model="row.fromCurrency"  
								           		 name="From Currency{{trIndex}}" ng-pattern-restrict="^\d+(?:\.\d{0,3})?$" readonly />
								           		 <input type="hidden" class="form-control input-sm text-right" id="txtToCurrency{{trIndex}}" ng-model="row.toCurrency"  
								           		 name="To Currency{{trIndex}}" ng-pattern-restrict="^\d+(?:\.\d{0,3})?$" readonly />
									        </div>
								        </div>
							        </td>       
	   <td> 
	   <div class="row">
		<div class="col-xs-12">
			<input type="text" class="form-control input-sm text-right" id="tcAmount{{trIndex}}" ng-model="row.tcAmount"  name="tcAmount{{trIndex}}"
					 ng-keyup="amountCalculationTCTable(row.tcAmount,trIndex,row)"
					validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=TC Amount Should be 2 digit|required"  step="0.001" friendly-name="{{ 'Row' + $index + '(TC Amount)'}}">
		</div>
	 </div>
	</td>
	 <td> 
	  <div class="row">
		<div class="col-xs-12">
		<input type="text" class="form-control input-sm text-right"  id="bcAmount{{trIndex}}" ng-model="row.bcAmount" name="bcAmount{{trIndex}}"
		 ng-blur="amountCalculationBCTable(row.bcAmount,trIndex,row)"
			 validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=BC Amount Should be 2 digit|required"  step="0.001" friendly-name="{{ 'Row' + $index + '(BC Amount)'}}">
		</div>
		 </div>
	</td>         
        </tr>
     </tbody> 
   </table>
   <div class="padding-right-5" id="AddOrRmvebtn">
           <button ng-click="addCredRow(mdaAccounting.otherCreditDetail)" class="btn btn-sm btn-info" tooltip="Add Row" ng-disabled="" type="button">
            <i class="fa fa-plus"></i>
           </button>  
           <button ng-click="removeCredRow(mdaAccounting.otherCreditDetail)" class="btn btn-sm btn-danger" type="button" tooltip="Delete">
            <i class="fa  fa-trash-o"></i>
           </button>
      </div>
  </div>    
 <div class="row">
		<div class="col-md-12">
		<div class="col-sm-12">
		<div class="form-group pull-right">
		 <label class="col-md-3 control-label">Total TC Amt</label>
			<div class="col-md-3">
				<input type="text" class="form-control input-sm text-right" ng-model="totalTCAmount" readonly
					name="TC Total" placeholder="0.0">
			</div>						  
		        <label class="col-md-3 control-label">Total BC Amt</label>
		        <div class="col-md-3">
					<input type="text" class="form-control input-sm text-right" ng-model="totalBCAmount" readonly
						name="BC Total" placeholder="0.0">
				</div>

			</div>
			 </div>
	    </div>
	</div>
	<div class="row">
     <div class="col-sm-12 col-md-12 col-lg-12">
      <div class="content">
      	<div class="form-actions">
        <div class="row">
         <div class="col-md-12">
          <button class="btn btn-success" type="button" ng-click="confirmDialogOCR()" >
           <i class="fa fa-save"></i>
           Approve
          </button>
          <button class="btn btn-danger" ng-click="cancel()" type="button">
           <i class="fa fa-close"></i>
           Cancel
          </button>
         </div>
        </div>
       </div>
      </div>
     </div>
    </div>
  </div>
 </div>
</div>
</div>
</div>