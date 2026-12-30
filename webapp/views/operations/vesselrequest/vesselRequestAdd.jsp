<style>

 .ngdialog-content{
	width: 50% !important;
  	bottom: 160px !important;
  	margin: 0 auto !important;
}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form novalidate name="vesselRequestAddForm" method="POST" class="form-horizontal">
    <div>
     <div class="row">
      <div class=" col-lg-6">
       <div class="form-group">
        <label class="col-md-4 control-label">
         Service Name
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-4" ng-hide="!draft">
         <!-- <select chosen option="sectorList" ng-model="vesselRequestobj.sectorCode" ng-change="getPortRotation(vesselRequestobj.sectorCode)"
          ng-options="sector.sectorCode as sector.sectorCode for sector in sectorList" name="Service Name" friendly-name="Service Name"
          validation="required" ng-readonly="approved||requestApproval"></select> -->
         <input type="text" class="form-control input-sm" ng-model="vesselRequestobj.sectorCode"  friendly-name="Service Name" name="Service Name" validation="required"
          typeahead-min-length='1' typeahead="r.sectorCode for r in sectorList | filter:$viewValue | limitTo:10"  ng-readonly="approved||requestApproval">
        </div>
        <div class="col-md-4" ng-hide="draft">
         <input type="text" class="form-control input-sm" name="Service Name" ng-model="vesselRequestobj.sectorCode"
          friendly-name="Service Name" validation="required" ng-readonly="approved||requestApproval">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Period
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-4">
         <input type="text" class="form-control input-sm" name="period" ng-model="vesselRequestobj.period" friendly-name="Period"
          validation="required" ng-readonly="approved||requestApproval">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Hire Rate Expectation
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-4">
         <input type="text" class="form-control input-sm text-right" name="hireRateExpectation" friendly-name="Hire Rate Expectation"
          ng-model="vesselRequestobj.hireRateExpectation" validation="required" ng-readonly="approved||requestApproval">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Delivery Port
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-4">
        <!--  <input type="text" class="form-control input-sm" name="deliveryPort" name="Delivery Port" friendly-name="Delivery Port"
          ng-model="vesselRequestobj.deliveryPort" validation="required" ng-readonly="approved||requestApproval"> -->
             <selectivity list="portList" property="vesselRequestobj.deliveryPort" name="deliveryPort"
          ng-model="vesselRequestobj.deliveryPort" form-name="vesselRequestAddForm" validation="required"
          friendly-name="Delivery Port" id="deliveryPort"></selectivity>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">Remarks</label>
        <div class="col-md-4">
         <textarea type="text" class="form-control input-sm" rows="3" cols="12" name="remarks" friendly-name="Remarks"
          ng-model="vesselRequestobj.remarks" style="resize: none" ng-readonly="approved||requestApproval"></textarea>
        </div>
       </div>
      </div>
      <div class=" col-lg-6">
       <div class="form-group">
        <label class="col-md-4 control-label">
         Port Rotation
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-4">
         <textarea type="text" class="form-control input-sm" rows="3" cols="12" name="Port Rotation" friendly-name="Port Rotation"
          ng-model="vesselRequestobj.portRotation" style="resize: none" ng-readonly="approved||requestApproval"></textarea>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Nominal Teus
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-4">
         <input type="text" class="form-control input-sm text-right" name="NominalTues" friendly-name="Nominal Tues"
          ng-model="vesselRequestobj.nominalTues" validation="integer|required" ng-readonly="approved||requestApproval">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Effective Teus
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-4">
         <input type="text" class="form-control input-sm text-right" name="EffectiveTues" friendly-name="Effective Tues"
          ng-model="vesselRequestobj.effectiveTues" validation="integer|required" ng-readonly="approved||requestApproval">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Re Delivery Port
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-4">
       <!--   <input type="text" class="form-control input-sm" name="ReDeliveryPort" friendly-name="Re Delivery Port"
          ng-model="vesselRequestobj.reDeliveryPort" validation="required" ng-readonly="approved||requestApproval"> -->
            <selectivity list="reportList" property="vesselRequestobj.reDeliveryPort" name="reDeliveryPort"
          ng-model="vesselRequestobj.reDeliveryPort" form-name="vesselRequestAddForm"   validation="required"
          friendly-name="Re Delivery Port" id="reDeliveryPort"></selectivity>
          
       </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         LAYCAN
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-4">
         <input type="text" class="form-control input-sm" name="LAYCAN" friendly-name="LAYCAN" ng-model="vesselRequestobj.layCan"
          validation="required" ng-readonly="approved||requestApproval">
        </div>
       </div>
      </div>
     </div>
     <br>
     <div ng-if="approved||requestApproval" ng-include="'views/operations/vesselrequest/vesselRequestAddExtra'"></div>
    </div>
    <br>
    <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
       <button class="btn btn-success" type="submit" ng-click="save()" ng-show="showSave">
        <i class="fa fa-save"></i>
        {{textSave}}
       </button>
       <button class="btn btn-primary" type="submit" ng-click="submit()" ng-show="showSubmit">
        <i class="fa fa-save"></i>
        {{textSubmit}}
       </button>
       <button class="btn btn-danger" type="button" ng-click="cancel()">
        <i class="fa fa-close"></i>
        Cancel
       </button>
      </div>
     </div>
    </div>
   </form>
  </div>
 </div>
	<div class="row">
	 	<div class="col-sm-12 col-md-12 col-lg-12">
	        <span class ="padding-left-10">
		 		<a class="btn btn-primary btn-sm" data-ng-click="algorithmView()"> Algorithm </a>	         	
	        </span>
	       </div>
	</div> 
</div>
<script type="text/ng-template" id="algorithmModal">
<div class="modal-header"> Vessel Request Algorithm </div>
<div class="row">
<div class="width_90 m-n-auto">
	<iframe title='Vessel Request Algorithm' class='' 
        width='625' height='500' src='assets/algorithm_Docs/Vessel_Request_Algorithm.pdf'
         allowfullscreen='true' frameborder='0' align="center"></iframe>
</div>
</div>
<div class="modal-footer">
	<button class="btn btn-danger" ng-click="closeHelpDialog()">Close</button>
</div>
</script> 