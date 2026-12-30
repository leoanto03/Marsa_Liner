<div class="panel-body">
 <form novalidate class="form-horizontal" name="insformAWR" method="POST">
  <div class="row  ins-row-multi" data-ng-repeat="(trIndex, insuranceTypeAWRBean) in insuranceMasterBean.lInsuranceTypeAWRBean">
   <div class="col-md-6">
    <div class="form-group">
     <label class="col-md-6 control-label">From Date</label>
     <div class="col-md-6">
     <ng-bs3-datepicker data-ng-model="insuranceTypeAWRBean.fromDate" id="fromDateAWR{{trIndex}}" name="fromDateAWR{{trIndex}}" form-name="insformAWR"
       data-ng-change="checkDates(insuranceTypeAWRBean.toDate,insuranceTypeAWRBean.fromDate)" 
        friendly-name="{{ 'Row' + $index + '(From Date)'}}" validation="required"/>
        
    <!--  <ng-bs3-datepicker data-ng-model="insuranceTypeAWRBean.fromDate" id="fromDateA{{trIndex}}" name="fromDateA{{trIndex}}" form-name="insformAWR"
       data-ng-change="checkDates(insuranceTypeAWRBean.toDate,insuranceTypeAWRBean.fromDate)" friendly-name="{{ 'Row' + $index + '(From Date)'}}" validation="required"/> -->
       
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">Broker</label>
     <div class="col-md-6">
     <select class="form-control input-sm" ng-model="insuranceTypeAWRBean.brokerCode" id="brokerCode1{{trIndex}}" name="brokerCode1{{trIndex}}"
       ng-options="broker.brokerCode as broker.brokerName for broker in brokerList" friendly-name="{{ 'Row' + $index + '(Broker)'}}" validation="required"></select>
       
      <!-- <select class="form-control input-sm" ng-model="insuranceTypeAWRBean.brokerCode" id="brokerCode"
       ng-options="broker.brokerCode as broker.brokerName for broker in brokerList" name="brokerCode" friendly-name="Broker" validation="required"></select> -->
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">Allocation Type</label>
     <div class="col-md-6">
      <select class="form-control input-sm" ng-model="insuranceTypeAWRBean.allocationTypeCode" id="allocationTypeCode{{trIndex}}" name="allocationTypeCode{{trIndex}}"
       ng-options="allocationType.allocationTypeCode as allocationType.allocationTypeName for allocationType in allocationTypeList" 
       friendly-name="{{ 'Row' + $index + '(Allocation Type)'}}" validation="required"></select>
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">Port Rotation</label>
     <div class="col-md-6">
      <input type="text" class="form-control input-sm" name="portRotation{{trIndex}}" id="portRotation{{trIndex}}" ng-model="insuranceTypeAWRBean.portRotation" friendly-name="{{ 'Row' + $index + '(Port Rotation)'}}"
       validation="required">
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">Port</label>
     <div class="col-md-6">
       <selectivity list="portList" property="insuranceTypeAWRBean.port" id="port{{trIndex}}" ng-model="insuranceTypeAWRBean.port" 
										name="port{{trIndex}}"></selectivity>
     </div>
    </div>
    
   </div>
   <!-- FirstDiv -->
   <div class="col-md-6">
    <div class="form-group">
     <label class="col-md-6 control-label">To Date</label>
     <div class="col-md-6">
      <ng-bs3-datepicker data-ng-model="insuranceTypeAWRBean.toDate" data-ng-change="checkDates(insuranceTypeAWRBean.toDate,insuranceTypeAWRBean.fromDate)" id="toDateA{{trIndex}}" name="toDateA{{trIndex}}" form-name="insformAWR" friendly-name="{{ 'Row' + $index + '(To Date)'}}" validation="required"/>
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">Insurer</label>
     <div class="col-md-6">
      <select class="form-control input-sm" ng-model="insuranceTypeAWRBean.insurerCode" id="insurerCode{{trIndex}}" name="insurerCode{{trIndex}}"
       ng-options="insurer.insurerCode as insurer.insurerName for insurer in insurerList" friendly-name="{{ 'Row' + $index + '(Insurer)'}}" validation="required"></select>
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">Count</label>
     <div class="col-md-6">
      <input type="text" class="form-control input-sm" name="Count{{trIndex}}" ng-model="insuranceTypeAWRBean.count" friendly-name="{{ 'Row' + $index + '(Count)'}}" validation="integer|required"
       ng-pattern-restrict="{{numExp}}">
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-6 control-label">Premium</label>
     <div class="col-md-6">
     <input type="text" class="form-control input-sm text-right" name="premium{{trIndex}}" friendly-name="{{ 'Row' + $index + '(Premium)'}}"
       ng-model="insuranceTypeAWRBean.premium" validation="required" ng-pattern-restrict="^\d+(?:\.\d{0,5})?$"
        >
       
     <!--  <input type="text" class="form-control input-sm" name="Premium" ng-model="insuranceTypeAWRBean.premium" friendly-name="Premium" validation="required" ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"
       > -->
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
      <div text-angular ng-model="insuranceTypeAWRBean.remarksWithCalc" ta-text-editor-class="border-around" name="remarksWithCalc{{trIndex}}" id="remarksWithCalc{{trIndex}}"  ta-html-editor-class="border-around form-control"></div>
     </div>
    </div>
   </div>
  </div>
  <div class="form-actions">
   <div class="row">
    <div class="col-md-12">
     <button class="btn btn-success" ng-click=saveAWR(insuranceMasterBean,insformAWR) type="submit" data-ng-disabled="insuranceMasterBean.lInsuranceTypeAWRBean.length==0">
      <i class="fa fa-save"></i>
      Save
     </button>
     <button class="btn btn-info" ng-click=addAWR(insuranceMasterBean) type="submit">
      <i class="fa fa-save"></i>
      Add
     </button>
    </div>
   </div>
  </div>
 </form>
</div>