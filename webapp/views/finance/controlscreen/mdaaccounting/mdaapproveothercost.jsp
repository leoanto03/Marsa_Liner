<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md" style="height:200px;">
  <div class="panel-body padding-0">
	<legend>Claim Approval</legend>
    <div class="row">
     	<div class="col-sm-12 col-md-12 col-lg-12 ">
			<label class="col-md-5 control-label line-height-30 text-right">Account Head<span style="color:red;"> *</span></label>
			<div class="col-md-5">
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
			<div class="col-md-5">
			<selectivity list="subAccountCodeList"
									property="mdaAccounting.subaccountHeadCode" id="subaccountHeadCode"
									object="account" ng-model="mdaAccounting.subaccountHeadCode"
									name="subaccountHeadCode"></selectivity>




			</div>   
   		 </div>
		</div>

<div class="row" ng-if="!currencyEnabled">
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
		
<div class="row" ng-if="currencyEnabled">
     	<div class="col-sm-12 col-md-12 col-lg-12 ">
			<label class="col-md-5 control-label line-height-30 text-right">Currency<span style="color:red;"> *</span></label>
			<div class="col-md-5">
			<selectivity list="currencyList" 
														id="vendorCurrencyCod" object="vendorCurrencyCode"
														name="vendorCurrencyCode"
														friendly-name="vendorCurrencyCode"
														ng-model="mdaAccounting.vendorCurrencyCode" property="mdaAccounting.vendorCurrencyCode"></selectivity>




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
		<label class="col-md-5 control-label line-height-30 text-right">Approval Narration</label>
<div class="col-md-4">
		   <input type="text" class="form-control input-sm" name="narrat" id="narrat"
				ng-model="mdaAccounting.narrat">
</div>
    </div>


		
            <button class="btn btn-info" type="button" id="approveBtn" style="margin-left: 350px;" ng-click="confirmDialog()" ng-disabled="mdaAccounting.isCheckCost">OK</button>
      		<button class="btn btn-danger" ng-click="cancel()">Cancel</button>           
  </div>
 </div>
 </div>