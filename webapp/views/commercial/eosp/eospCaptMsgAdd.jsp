<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <input type="hidden" value="${form_code}" id="form_code_id">
  <div class="panel-body">
   <form novalidate name="vesselRequestAddForm" method="POST" class="form-horizontal">
    <div>
     <div class="row">
      <div class=" col-lg-6">
       <div class="form-group">
        <label class="col-md-4 control-label">
         Vessel
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-4" ng-hide="!draft">
           <selectivity  list="vesselList" property="eospCaptMsgobj.vesselCode" id="vessel_code"></selectivity>
        </div>
        
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Port
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-4">
         <selectivity  list="portlist" property="eospCaptMsgobj.port" id="port"></selectivity>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         FW ROB
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-4">
         <input type="text" class="form-control input-sm text-right" name="fw_Rob" friendly-name="Fw Rob"
          ng-model="eospCaptMsgobj.fw_Rob" >
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Distance
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-4">
         <input type="text" class="form-control input-sm text-right" name="distanceCovered" friendly-name="Distance Covered"
          ng-model="eospCaptMsgobj.distanceCovered" >
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         HFO ROB
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-4">
         <input type="text" class="form-control input-sm text-right" name="hfo_Rob" friendly-name="Hfo Rob"
          ng-model="eospCaptMsgobj.hfo_Rob" >
        </div>
       </div>
      </div>
      <div class=" col-lg-6">
       <div class="form-group">
        <label class="col-md-4 control-label">
        Voyage
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-4">
        <fieldset>
        <div class="col-md-2" style="width:19.66% !important"  >
          {{eospCaptMsgobj.vesselCode}}
        </div>
       <div class="col-md-2" style="width:50% !important">
       <input type="text" class="form-control input-sm text-right" name="voyage" friendly-name="Voyage"
          ng-model="eospCaptMsgobj.voyage" >
        </div>
       </fieldset>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
        EOSP Date
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-4">
         <input type="text" class="form-control input-sm text-right" name="NominalTues" friendly-name="Nominal Tues"
          ng-model="eospCaptMsgobj.nominalTues" validation="integer|required" ng-readonly="approved||requestApproval">
        </div>
       </div>       
       <div class="form-group">
        <label class="col-md-4 control-label">
         Wind Force
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-4">
         <input type="text" class="form-control input-sm text-right" name="windforce" friendly-name="Wind Force"
          ng-model="eospCaptMsgobj.windforce">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         MGO ROB
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-4">
         <input type="text" class="form-control input-sm text-right" name="mgo_Rob" friendly-name="Mgo Rob"
          ng-model="eospCaptMsgobj.mgo_Rob" >
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
        Sea Condition
         <span style="color: red;">*</span>
        </label>
        <div class="col-md-4">
         <input type="text" class="form-control input-sm text-right" name="NominalTues" friendly-name="Nominal Tues"
          ng-model="eospCaptMsgobj.nominalTues" validation="integer|required" ng-readonly="approved||requestApproval">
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
       Save
       </button>
<!--        <button class="btn btn-primary" type="submit" ng-click="submit()" ng-show="showSubmit">
        <i class="fa fa-save"></i>
        {{textSubmit}}
       </button> -->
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
</div>