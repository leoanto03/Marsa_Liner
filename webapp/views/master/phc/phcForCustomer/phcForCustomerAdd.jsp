<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <input type="hidden" value="${form_code}" id="form_code_id">
  <div class="panel-body">
   <form name="phcForCustomerForm" class="form-horizontal" novalidate>
    <div class="row book-widget-row">
     <div class="col-sm-12">
	    <div class="col-sm-6">	     	
	        <div class="form-group">
		        <label class="col-md-4 control-label">Customer<span style="color:red;"> *</span></label>
		        <div class="col-md-6">
		         	 <selectivity list="customerList" property="phcForCustomer.customerCode" id="customerCode"
			        form-name="phcForCustomerForm"  validation="required" friendly-name="Customer"
			        name="customerCode" ng-model="phcForCustomer.customerCode"></selectivity>			 
		        </div>
		    </div>
		</div>
	    <div class="col-sm-6">
	     	<div class="form-group" >
		        <label class="col-md-4 control-label">Payer<span style="color:red;"> *</span></label>
		        <div class="col-md-6">
		        <!-- <select ng-model="phcForCustomer.payerList" multiple="multiple"
              							id="txtPayerCode"  name="txtPayerCode" ng-options="payer.id as payer.text for payer in payerList"
              						></select> -->
		        <select id="txtPayerCode" multiple="multiple" name="multiselect[]" ng-model="phcForCustomer.payerList"
							 ng-options="payer.id as payer.text for payer in payerList" data-dropdownmultiselect >    
							   <option data-ng-repeat="payer in payerList" value="{{getPayerId(payer)}}" 
							   ng-selected="isOptionSelected(payer)" data-ng-bind-template="{{payer.text}}"></option>
							</select>    
		        	 	 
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
          <button class="btn btn-success" type="button" ng-if="edit==false" ng-click="save(phcForCustomerForm,phcForCustomer)" >
           <i class="fa fa-save"></i>
           Save
          </button>
        <button class="btn btn-success" type="button" ng-if="edit==true" ng-click="update(phcForCustomerForm,phcForCustomer)" >
           <i class="fa fa-save"></i>
           Update
          </button>
          <!-- <button class="btn btn-info ng-scope" type="button"
            class="btn btn-success" ng-click="reset()">
            <i class="fa fa-undo"></i>
            Reset
           </button> -->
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
	 
   </form>
  </div>
 </div>
</div>