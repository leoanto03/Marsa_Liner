<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form class="form-horizontal" name="custMasterForm" novalidate method="post">
    <div class="row">
     <div class="col-sm-12 col-md-4 col-lg-6">
      <fieldset>
       <div class="form-group">
	          <label class="col-md-4 control-label">Customer Code<span style="color: red;"></span></label>
	          <div class="col-md-5">
	           <label class="col-md-6 control-label">{{CustomerMasterData.customerCode}}</label>
	          </div>
	         </div>
       <div class="form-group">
	          <label class="col-md-4 control-label">Customer Name<span style="color: red;"></span></label>
	          <div class="col-md-5">
	           <label class="col-md-6 control-label">{{CustomerMasterData.customerName}}</label>
	          </div>
	         </div>
      <div class="form-group">
	          <label class="col-md-4 control-label">Customer Short Name<span style="color: red;"></span></label>
	          <div class="col-md-5">
	           <label class="col-md-6 control-label">{{CustomerMasterData.customerShortName}}</label>
	          </div>
	         </div>
	          <div class="form-group">
	            <label class="col-md-4 control-label">Type<span style="color: red;"></span></label>
	          <div class="col-md-7">
	          <div class="checkbox">
          <label class="i-checks checkbox-inline">
           <input type="checkbox" class="checkbox style-0 ng-pristine ng-untouched ng-valid"  name="shipper" ng-model="CustomerMasterData.shipper">
           <i></i>Shipper
          </label>


          <label class="i-checks checkbox-inline">
           <input type="checkbox" class="checkbox style-0 ng-pristine ng-untouched ng-valid"  name="consignee" ng-model="CustomerMasterData.consignee">
           <i></i>Consignee
          </label>


          <label class="i-checks checkbox-inline">
           <input type="checkbox" class="checkbox style-0 ng-pristine ng-untouched ng-valid"  name="notifyParty" ng-model="CustomerMasterData.notifyParty">
           <i></i>Notify Party
          </label>

             <label class="i-checks checkbox-inline" style="margin-left: 0px;">
           <input type="checkbox" class="checkbox style-0 ng-pristine ng-untouched ng-valid"  name="agreementParty" ng-model="CustomerMasterData.agreementParty">
           <i></i>Agreement Party
          </label>
             <label class="i-checks checkbox-inline">
           <input type="checkbox" class="checkbox style-0 ng-pristine ng-untouched ng-valid"  name="jVPartner" ng-model="CustomerMasterData.jVPartner">
           <i></i>JV Partner
          </label>
        </div>
	          </div>
	          </div>
	           <!-- <div class="form-group">
	          <label class="col-md-4 control-label">Finance Attn<span style="color: red;"></span></label>
	          <div class="col-md-5">
	           <label class="col-md-6 control-label">{{CustomerMasterData.financeAttn}}</label>
	          </div>
	                   <div class="col-md-5">
	           <input type="text" class="form-control input-sm  "  name="financeAttn" ng-model="CustomerMasterData.financeAttn">
	           </div>
	         </div> -->
	         
	               <!-- <div class="form-group">
	          <label class="col-md-4 control-label">Invoice Email Id<span style="color: red;"></span></label>
	          <div class="col-md-5">
	           <label class="col-md-6 control-label">{{CustomerMasterData.invoiceEmailId}}</label>
	          </div>
	          
	                   <div class="col-md-5">
	           <input type="text" class="form-control input-sm  "  name="invoiceEmailId" ng-model="CustomerMasterData.invoiceEmailId">
	           </div>
	         </div> -->
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-6">
      <fieldset>
	           <div class="form-group">
	          <label class="col-md-4 control-label">Schedule Email ID</label>
	           <div class="col-md-5">
	           <input type="text" class="form-control input-sm  "  name="consignee" ng-model="CustomerMasterData.email">
	           </div>
	          </div>
	           <div class="form-group">
	          <label class="col-md-4 control-label">Arrival Notice Contact Person Email</label>
	           <div class="col-md-5">
	           <input type="text" class="form-control input-sm  "  name="consignee" ng-model="CustomerMasterData.bookingCntctPrsnEmail">
	           </div>
	          </div>
	           <!-- <div class="form-group">
	          <label class="col-md-4 control-label">Pricing/Sales Contact Person Email</label>
	           <div class="col-md-5">
	           <input type="text" class="form-control input-sm  "  name="consignee" ng-model="CustomerMasterData.pricingCntctPrsnEmail">
	           </div>
	          </div> -->
	           <!-- <div class="form-group">
	          <label class="col-md-4 control-label">Operations Contact Person Email</label>
	           <div class="col-md-5">
	           <input type="text" class="form-control input-sm  "  name="consignee" ng-model="CustomerMasterData.operationsCntctPrsnEmail">
	           </div>
	          </div> -->
	           <!-- <div class="form-group">
	          <label class="col-md-4 control-label">Finance Contact Person Email</label>
	           <div class="col-md-5">
	           <input type="text" class="form-control input-sm  "  name="consignee" ng-model="CustomerMasterData.financeCntctPrsnEmail">
	           </div>
	          </div> -->
	          <div class="form-group">
	          <label class="col-md-4 control-label">TDR Contact Email</label>
	           <div class="col-md-5">
	           <input type="text" class="form-control input-sm  "  name="consignee" ng-model="CustomerMasterData.arrivalnoticeEmail">
	           </div>
	          </div>
      </fieldset>
     </div>
    </div>
    <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
       <button ng-model="add" class="btn btn-success" type="button" class="btn btn-success"  ng-click="update(custMasterForm,CustomerMasterData)">
        <i class="fa fa-save"></i>
        Update
       </button>
          <!--  <button class="btn btn-primary" type="button"  ng-click="reset()">
               <i class="fa fa-undo"></i>
               Reset
              </button>
              -->
       <button class="btn btn-danger" type="reset" class="btn btn-success"   ng-click="cancel()">
        <i class="fa fa-close"></i>
        Cancel
       </button>
       
      </div>
     </div>
    </div>
   </form>
  </div>
 </div>
</div>