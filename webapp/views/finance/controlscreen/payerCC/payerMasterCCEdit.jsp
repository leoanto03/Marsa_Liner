<style type="text/css">
.nav-justified>li, .nav-tabs.nav-justified>li{background-color:#3B8A8A;}
.ngdialog-content{
	width: 50% !important;
  	bottom: 160px !important;
  	margin: 0 auto !important;
}


.table {
 height: 40px !important;
}

.contDiv {
 width: 100%;
 padding: auto;
 margin: auto;
 height: 400px;
}

.heaaderDiv {
 width: 100%;
 overflow: auto;
 height: 400px;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
	<%@include file="/views/layout/panel-header-form.jsp"%>
	 	</div>
		<tabset justified="true" class="tab-container">
   			<tab heading="{{tabs[0].title}}">
				<div class="panel-body">
				  <form name="customerMasterForm" class="form-horizontal" novalidate>
				    <div class="row">
				     <div class="col-sm-12 col-md-12 col-lg-6">
				      <fieldset>
					       <div class="form-group">
					        <label class="col-md-4 control-label">
					         Payer Name
					        </label>
					        <div class="col-md-5">		
				           		<label  class="control-label col-md-12">{{CustomerMasterData.customerName}}
				            	</label>
					        </div>
					       </div>
					       
				 			<div class="form-group">
					           	<label  class="control-label col-md-4">Address</label>
				         		<div class="col-md-5">
				           			<label  class="control-label col-md-12">{{CustomerMasterData.address}}
				         		</div>
				          </div>
				      
				       
				       <div class="form-group">
					        <label class="col-md-4 control-label">
					         Payment Country
					        </label>
					        <div class="col-md-5">
					             <selectivity list="countryList" id="countryName" name="countryName" data-ng-model="CustomerMasterData.countryName"
					             property="CustomerMasterData.countryName" object="countryName" friendly-name="Country Name" 
					             form-name="customerMasterForm" maxlength="50" disabled="true"></selectivity> 
					        </div>
				       </div>
				       
				       <div class="form-group">
					        <label class="col-md-4 control-label">Currency</label>
					        <div class="col-md-5">
					    		<selectivity list="currencyList" ng-model="CustomerMasterData.currency"
					             property="CustomerMasterData.currency" id="currency"  object="currency"  name="currency"
					             validation="required" friendly-name="Currency" form-name="customerMasterForm" disabled="true"></selectivity> 
					        </div>
				       </div>
				       
				       <div class="form-group">
				        <label class="col-md-4 control-label">Payment Center
				         </label>
				        <div class="col-md-5">      
				            <selectivity list="paymentCenterList" ng-model="CustomerMasterData.paymentCenter"
				             property="CustomerMasterData.paymentCenter" id="paymentCenter"  object="paymentCenter"  name="paymentCenter"
				            validation = "required" friendly-name="Payment Center" form-name="customerMasterForm" disabled="true"></selectivity> 
				        </div>
				       </div>
				        <div class="form-group">
					        <label class="col-md-4 control-label">
					         Payment Location
					        </label>
					        <div class="col-md-5">
					             <selectivity list="locationList" id="Location" name="Location" data-ng-model="CustomerMasterData.location"
					             property="CustomerMasterData.location" object="Location" friendly-name="Location" 
					             form-name="customerMasterForm" maxlength="50" disabled="true"></selectivity> 
					        </div>
				       </div>
				 	   <div class="form-group">
				        <label class="col-md-4 control-label">Active
				         </label>
				        <div class="col-md-5">
				           <div class="checkbox">
				          <label class="i-checks">
				           <input type="checkbox" class="checkbox style-0"  name="active" ng-model="CustomerMasterData.active"
				            ng-true-value="'Y'" ng-false-value="'N'" disabled="true">
				           <i></i>
				          </label>
				         </div>
				        </div>
				       </div>

				      </fieldset>
				     </div>
				     <div class="col-sm-12 col-md-12 col-lg-6">
				      <fieldset>
				      
				      <div class="form-group" ng-if="customerMasterEditData.conIdEdit">
        <label class="col-md-4 control-label">
        </label>
        <div class="col-md-5">
        </div>
       </div>
				       <div class="form-group">
				        <label class="col-md-4 control-label">Payer ShortName
				        </label>
				         <div class="col-md-5">
				           		<label  class="control-label col-md-12">{{CustomerMasterData.customerShortName}}
				         </div>
				       </div>
				        <input type="hidden" class="text-right form-control input-sm pull-right"  id="typeofCustomer_id" value="PAYER" disabled />
				
				   		<div class="form-group">
				        <label class="col-md-4 control-label">Tel Office No
				        </label>
				         <div class="col-md-5">
				           		<label  class="control-label col-md-12">{{CustomerMasterData.telOfficeNum}}
				         </div>
				       </div>
				          		<div class="form-group">
				        <label class="col-md-4 control-label">Telex No
				        </label>
				         <div class="col-md-5">
				           		<label  class="control-label col-md-12">{{CustomerMasterData.telexNum}}
				         </div>
				       </div>
				
				          		<div class="form-group">
				        <label class="col-md-4 control-label">Cr-Limit(USD)
				        </label>
				         <div class="col-md-5">
				           		<label  class="control-label col-md-12">{{CustomerMasterData.crLimit}}
				         </div>
				       </div>
				
				        		<div class="form-group">
				        <label class="col-md-4 control-label">Exchange Rate
				        </label>
				         <div class="col-md-5">
				           		<label  class="control-label col-md-12">{{CustomerMasterData.exchangeRate}}
				         </div>
				       </div>

				     <div class="form-group">
				        <label class="col-md-4 control-label">Type Of Payer
				         <span style="color: red;">*</span>
				        </label>
				        <div class="col-md-7">
				          <div class="radio radio-inline" style="padding-left: 0px;">
				           <label class="i-checks">
				           <input type="radio" class="radiobox style-0" ng_model="CustomerMasterData.typeOfCustGrp" value="C" name="typeOfCustGrp"
				            checked="checked"  >
				           <i></i>Credit
				          </label>
				          </div>
				          <div class="radio radio-inline">
				          <label class="i-checks">
				           <input type="radio" class="radiobox style-0" ng_model="CustomerMasterData.typeOfCustGrp" value="P" name="typeOfCustGrp"
				            checked="checked" >
				           <i></i>Prior Loading
				          </label>
				          </div>
				          <div class="radio radio-inline">
				          <label class="i-checks">
				           <input type="radio" class="radiobox style-0" ng_model="CustomerMasterData.typeOfCustGrp" value="D" name="typeOfCustGrp"
				            checked="checked" >
				           <i></i>Deposit Cheque
				          </label>
				          </div>
				        </div>
				       </div>
                 <div class="form-group" ng-if="CustomerMasterData.typeOfCustGrp=='C' || CustomerMasterData.typeOfCustGrp=='D'">
       <div class="col-md-6">
        <label class="col-md-7 control-label">
         Credit Amount
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
        <input type="text" class="form-control input-sm" id="creditLimitAmt" name="creditLimitAmt"  
       ng-model="CustomerMasterData.creditLimitAmt" 
        validation="required" friendly-name="Credit Amount" form-name="customerMasterForm" placeholder="0.00"
        >
        
         <!-- <input type="text" class="text-right form-control input-sm"  form-name="customerMasterForm" friendly-name="Credit Amount" id="creditLimitAmt" validator="required" placeholder="0.00" name="Credit Amount" ng-model="CustomerMasterData.creditLimitAmt"> -->
        </div>
       </div>
       <div class="col-md-6">
        <label class="col-md-7 control-label">
         Credit Days
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-5">
        <input type="text" class="form-control input-sm" id="creditLimitDays" name="creditLimitDays"  
       ng-model="CustomerMasterData.creditLimitDays" 
        validation="required" friendly-name="Credit Days" form-name="customerMasterForm" placeholder="0"
        >
        
         <!-- <input type="text" class="text-right form-control input-sm"  form-name="customerMasterForm" friendly-name="Credit Days" id="creditLimitDays" validator="required" placeholder="0" name="Credit Days" ng-model="CustomerMasterData.creditLimitDays"> -->
        </div>
       </div>
      </div>
				        <div class="form-group" ng-if="CustomerMasterData.typeOfCustGrp=='D'">
				        <label class="col-md-4 control-label">
				       Deposit Amount
				           <span style="color: red;">*</span>
				        </label>
				        <div class="col-md-5">
				         <input type="text" class="text-right form-control input-sm" placeholder="0.00" 
				         name="Deposit Amount" ng-model="CustomerMasterData.depositAmt"
				         friendly-name="Deposit Amount" id="depositAmt" validation="required" />
				        </div>
				       </div>
				      </fieldset>
				     </div>
            <div class="wrapper-md"  ng-if="customerMasterEditData.isEdit">
    <div class="panel panel-default">
     <section widget-grid id="widget-grid">
      <div class="row ">
       <article class="col-sm-12">
        <div>
         <div class="" st-table="displayedCollection" st-safe-src="ConnectedCustomerData">
          <div class="widget-body no-padding ">
          <div>
           <!-- <div class=" " style="overflow: scroll;overflow-x: scroll;overflow-y: scroll ; height: 260px; width: 100%"> -->                  
            <table class="table table-striped table-hover dataTable no-footer ">
                          
             <thead class="dataTables-Main-Head" >
              <tr>
               <th class="width_10 text-center">Customer Code</th>
               <th class="width_15 text-center">Customer Short Name</th>
               <th class="width_15 text-center">Currency</th>
               <th class="width_15 text-center">Country Name</th>
                   <th class="width_15 text-center">Pol</th>
                       <th class="width_15 text-center">Pod</th>
              </tr>
             </thead>
  <tbody class="dataTables-Main-Body"  >
           <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objCustomerItem in displayedCollection"  ng-if=" displayedCollection.length > 0">
            <td class="sorting width_10 text-center">{{objCustomerItem.customerCode}}</td>
            <td class="sorting width_15 text-center">{{objCustomerItem.customerName}}</td>
            <td class="sorting width_15 text-center">{{objCustomerItem.currency}}</td>
            <td class="sorting width_5 text-center">{{objCustomerItem.countryName}}</td>
                   <td class="sorting width_15 text-center">{{objCustomerItem.pol}}</td>
            <td class="sorting width_5 text-center">{{objCustomerItem.pod}}</td>
   
           </tr>
          </tbody>
          <tbody class="dataTables-Main-Body"  ng-if=" displayedCollection.length == 0" >
         <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"  >       <tr>
    <td><B>No Customers Mapped for the selected payer</B></td>
    </tr>
           </tbody>
            </table>

           </div>
          </div>
         </div>
        </div>
       </article>
      </div>
     </section>
    </div>
   </div>
				    </div>
				    <br>
				    <div class="form-actions">
				     	<div class="row">
				      		<div class="col-md-12">
				       			<button class="btn btn-success" ng-click=saveData(customerMasterForm,CustomerMasterData) type="button">
				        			<i class="fa fa-save"></i> Save
				       			</button>
				 
				        		<button class="btn btn-danger" type="reset" class="btn btn-success" ng-click="cancel()">
				        			<i class="fa fa-close"></i>Cancel
				       			</button>
				      		</div>
				     	</div>
				    </div>
				  	</form>
				</div>
			</tab>
		</tabset>
	</div>