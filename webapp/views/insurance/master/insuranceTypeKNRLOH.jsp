<div class="panel-body">
 <form novalidate class="form-horizontal" name="insformKNRLOH" method="POST">
  <div class="row ins-row-multi" data-ng-repeat="(trIndex, insuranceTypeKNRLOHBean) in insuranceMasterBean.lInsuranceTypeKNRLOHBean">
   <div class="col-md-6">
    <div class="form-group">
     <label class="col-md-6 control-label">From Date</label>
     <div class="col-md-6">
      <ng-bs3-datepicker data-ng-model="insuranceTypeKNRLOHBean.fromDate" id="fromDateK{{trIndex}}" name="fromDateK{{trIndex}}" form-name="insformKNRLOH"
       data-ng-change="checkDates(insuranceTypeKNRLOHBean.toDate,insuranceTypeKNRLOHBean.fromDate)" friendly-name="{{ 'Row' + $index + '(From Date)'}}" validation="required" />
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">Broker</label>
     <div class="col-md-6">
      <select class="form-control input-sm" ng-model="insuranceTypeKNRLOHBean.brokerCode" id="brokerCodeK{{trIndex}}" name="brokerCodeK{{trIndex}}"
       ng-options="broker.brokerCode as broker.brokerName for broker in brokerList" name="Broker Name" friendly-name="{{ 'Row' + $index + '(Broker)'}}"
       validation="required"></select>
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">Allocation Type</label>
     <div class="col-md-6">
      <select class="form-control input-sm" ng-model="insuranceTypeKNRLOHBean.allocationTypeCode" id="allocationTypeCodeK{{trIndex}}" name="allocationTypeCodeK{{trIndex}}"
       ng-options="allocationType.allocationTypeCode as allocationType.allocationTypeName for allocationType in allocationTypeList"
       name="Allocation Type" friendly-name="{{ 'Row' + $index + '(Allocation Type)'}}" validation="required"></select>
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">Port Rotation</label>
     <div class="col-md-6">
      <input type="text" class="form-control input-sm" name="portRotationK{{trIndex}}" id="portRotationK{{trIndex}}" friendly-name="{{ 'Row' + $index + '(Port Rotation)'}}"
       ng-model="insuranceTypeKNRLOHBean.portRotation" validation="required">
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">LOH Premium</label>
     <div class="col-md-6">
      <input type="text" class="form-control input-sm text-right" friendly-name="{{ 'Row' + $index + '(LOH Premium)'}}" name="lohPremium{{trIndex}}" id="lohPremium{{trIndex}}"
       ng-model="insuranceTypeKNRLOHBean.lohPremium" validation="required"
       ng-pattern-restrict="^\d+(?:\.\d{0,5})?$"
       data-ng-change="calculateKNRLOHPremiumValue(insuranceTypeKNRLOHBean)" >
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">Port</label>
     <div class="col-md-6">
      <selectivity list="portList" property="insuranceTypeKNRLOHBean.port" id="port{{trIndex}}" ng-model="insuranceTypeAWRBean.port" 
										name="port{{trIndex}}"></selectivity>
     </div>
    </div>
   </div>
   <!-- FirstDiv -->
   <div class="col-md-6">
    <div class="form-group">
     <label class="col-md-6 control-label">To Date</label>
     <div class="col-md-6"> 
      <ng-bs3-datepicker data-ng-model="insuranceTypeKNRLOHBean.toDate" id="toDateK{{trIndex}}" name="toDateK{{trIndex}}" form-name="insformKNRLOH"
       data-ng-change="checkDates(insuranceTypeKNRLOHBean.toDate,insuranceTypeKNRLOHBean.fromDate)" friendly-name="{{ 'Row' + $index + '(To Date)'}}" validation="required"/>
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">Insurer</label>
     <div class="col-md-6">
      <select class="form-control input-sm" ng-model="insuranceTypeKNRLOHBean.insurerCode" id="insurerCodeK{{trIndex}}" name="insurerCodeK{{trIndex}}"
       ng-options="insurer.insurerCode as insurer.insurerName for insurer in insurerList" friendly-name="{{ 'Row' + $index + '(Insurer)'}}"
       validation="required"></select>
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">Count</label>
     <div class="col-md-6">
      <input type="text" class="form-control input-sm" friendly-name="{{ 'Row' + $index + '(Count)'}}" name="CountK{{trIndex}}" ng-model="insuranceTypeKNRLOHBean.count"
       validation="required" ng-pattern-restrict="{{numExp}}">
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">K&R Premium</label>
     <div class="col-md-6">
      <input type="text" class="form-control input-sm text-right" name="knrPremium{{trIndex}}" id="knrPremium{{trIndex}}" friendly-name="{{ 'Row' + $index + '(K&R Premium)'}}"
       ng-model="insuranceTypeKNRLOHBean.knrPremium"validation="required"
       ng-pattern-restrict="^\d+(?:\.\d{0,5})?$"
       data-ng-change="calculateKNRLOHPremiumValue(insuranceTypeKNRLOHBean)" >
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">Total Premium</label>
     <div class="col-md-6">
      <input type="text" class="form-control input-sm text-right" name="Total Premium" ng-model="insuranceTypeKNRLOHBean.totalPremium" readonly>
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
      <div text-angular ng-model="insuranceTypeKNRLOHBean.remarksWithCalc" ta-text-editor-class="border-around"
       ta-html-editor-class="border-around form-control" name="remarksWithCalc{{trIndex}}" ></div>
     </div>
    </div>
   </div>
   <!-- 2nd Div -->
  </div>
  <!-- whole DIv -->
  <div class="form-actions">
   <div class="row">
    <div class="col-md-12">
     <button class="btn btn-success" ng-click=saveKNRLOH(insuranceMasterBean,insformKNRLOH) type="submit"
      data-ng-disabled="insuranceMasterBean.lInsuranceTypeKNRLOHBean.length==0">
      <i class="fa fa-save"></i>
      Save
     </button>
     <button class="btn btn-info" ng-click=addKNRLOH(insuranceMasterBean) type="submit">
      <i class="fa fa-save"></i>
      Add
     </button>
    </div>
   </div>
  </div>
 </form>
</div>