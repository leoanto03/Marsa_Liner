<style type="text/css">
.nav-justified>li, .nav-tabs.nav-justified>li {
	background-color: #3B8A8A;
}

.tab-content {
	padding: 0px !important;
}

.p-b-50 {
	padding-bottom: 50px !important;
}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form" style="border: 0px solid Red">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <!--  <div class="panel-body"> -->
  <div class="panel-body">
   <form novalidate name="insuranceOtForm" method="POST" class="form-horizontal">
    <div class="row  book-widget-row">
     <div class="col-md-6">
      <div class="form-group">
       <label class="col-md-6 control-label">Name</label>
       <div class="col-md-6" ng-if="!isView">
      <input type="text" class="form-control input-sm" ng-model="insuranceMasterOtBean.name" name="Name" friendly-name="Name" validation="required">
       </div>
       <div class="col-md-6" ng-if="isView">
         <label class="control-label">{{insuranceMasterOtBean.name}}</label>
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-6 control-label">From Date</label>
       <div class="col-md-6" ng-if="!isView">
        <ng-bs3-datepicker data-ng-model="insuranceMasterOtBean.fromDate" data-ng-change="checkDates(insuranceMasterOtBean.toDate,insuranceMasterOtBean.fromDate)"
         name="fromDate" friendly-name="From Date" validation="required" />
       </div>
       <div class="col-md-6" ng-if="isView">
         <label class="control-label">{{insuranceMasterOtBean.fromDate}}</label>
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-6 control-label">To Date</label>
       <div class="col-md-6" ng-if="!isView">
        <ng-bs3-datepicker data-ng-model="insuranceMasterOtBean.toDate" data-ng-change="checkDates(insuranceMasterOtBean.toDate,insuranceMasterOtBean.fromDate)"
         name="toDate" friendly-name="To Date" validation="required" />
        />
       </div>
       <div class="col-md-6" ng-if="isView">
         <label class="control-label">{{insuranceMasterOtBean.toDate}}</label>
       </div>
      </div>
      <div class="form-group">
     <label class="col-md-6 control-label">Allocation Type</label>
     <div class="col-md-6" ng-if="!isView">
      <select class="form-control input-sm"
      ng-model="insuranceMasterOtBean.allocationTypeCode" 
      ng-options="allocationType.allocationTypeCode as allocationType.allocationTypeName for allocationType in allocationTypeList" 
      name="Allocation Type" friendly-name="Allocation Type" validation="required">
      </select> 
     </div>
     <div class="col-md-6" ng-if="isView">
         <label class="control-label">{{insuranceMasterOtBean.allocationTypeName}}</label>
       </div>
    </div>
     </div>
     <!-- FirstDiv -->
     <div class="col-md-6">
      <div class="form-group">
       <label class="col-md-6 control-label">Broker</label>
       <div class="col-md-6" ng-if="!isView">
        <select class="form-control input-sm" ng-model="insuranceMasterOtBean.brokerCode"
         ng-options="broker.brokerCode as broker.brokerName for broker in brokerList" 
         name="Broker Name" friendly-name="Broker Name" validation="required"></select>
       </div>
       <div class="col-md-6" ng-if="isView">
         <label class="control-label">{{insuranceMasterOtBean.brokerName}}</label>
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-6 control-label">Insurer</label>
       <div class="col-md-6" ng-if="!isView">
        <select class="form-control input-sm" ng-model="insuranceMasterOtBean.insurerCode"
         ng-options="insurer.insurerCode as insurer.insurerName for insurer in insurerList" name="Insurer Name" friendly-name="Insurer Name" validation="required"></select>
       </div>
       <div class="col-md-6" ng-if="isView">
         <label class="control-label">{{insuranceMasterOtBean.insurerName}}</label>
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-6 control-label">Premium</label>
       <div class="col-md-6" ng-if="!isView">
        <input type="text" class="form-control input-sm text-right" name="Premium" ng-model="insuranceMasterOtBean.premium" friendly-name="Premium" validation="required"
         validation="required" ng-pattern-restrict="^\d+(?:\.\d{0,5})?$">
       </div>
       <div class="col-md-6" ng-if="isView">
         <label class="control-label">{{insuranceMasterOtBean.premium}}</label>
       </div>
      </div>
       <div class="form-group">
     <label class="col-md-6 control-label">Number of Allocation</label>
     <div class="col-md-6" ng-if="!isView">
       <input type="text" class="form-control input-sm" ng-model="insuranceMasterOtBean.noOfAllocation" name="noOfAllocation" friendly-name="noOfAllocation" validation="required" ng-pattern-restrict="{{numExp}}">
     </div>
     <div class="col-md-6" ng-if="isView">
         <label class="control-label">{{insuranceMasterOtBean.noOfAllocation}}</label>
       </div>
    </div>
     </div>
     <div class="col-md-12">
      <div class="form-group">
       <label class="col-md-12 control-label text-center">Remarks/Calculation</label>
      </div>
     </div>
     <div class="col-md-12">
      <div class="form-group">
       <div class="col-md-12">
        <div text-angular ng-model="insuranceMasterOtBean.remarksWithCalc" ta-text-editor-class="border-around" ta-html-editor-class="border-around form-control"></div>
       </div>
      </div>
     </div>
     <!-- 2nd Div -->
    </div>
    <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
       <button class="btn btn-danger" ng-click="redirectToState('app.insurance.master.ot.list')" type="button">
        <i class="fa fa-close"></i>
        Cancel
       </button>
       <button class="btn btn-success" ng-click=saveIns(insuranceMasterOtBean) type="submit" ng-if="!isView">
        <i class="fa fa-save"></i>
        Save
       </button>
      </div>
     </div>
    </div>
   </form>
  </div>
 </div>
</div>