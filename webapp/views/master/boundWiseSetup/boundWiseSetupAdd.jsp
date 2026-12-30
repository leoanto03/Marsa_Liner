<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form class="form-horizontal" name="boundwiseForm" novalidate method="post">
    <div class="row">
     <div class="col-sm-12 col-md-4 col-lg-6">
      <fieldset>
       <div class="form-group">
        <label class="col-md-4 control-label">SECTOR<span style="color: red;"></span></label>
        <div class="col-md-5">
        <selectivity list="serviceList" property="Boundwise.sector" id="sector_id" ng-required="true"></selectivity>
        </div>
       </div>
       
       <div class="form-group">
        <label class="col-md-4 control-label">POL<span style="color: red;"></span></label>
        <div class="col-md-5">
        <selectivity list="portList" property="Boundwise.pol" id="pol_id" ng-required="true"></selectivity>
        </div>
       </div>
       
       <div class="form-group">
        <label class="col-md-4 control-label">POD<span style="color: red;"></span></label>
        <div class="col-md-5">
        <selectivity list="portList" property="Boundwise.pod" id="pod_id" ng-required="true"></selectivity>
        </div>
       </div>
       
       <div class="form-group">
        <label class="col-md-4 control-label">POL DIRECTION<span style="color: red;"></span></label>
        <div class="col-md-5">
        <selectivity list="poldir" property="Boundwise.poldir" id="poldir" ng-required="true"></selectivity>
        </div>
       </div>
       
      </fieldset>
     </div>
    </div>
    <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
       <button ng-model="update" class="btn btn-success" type="button" ng-click="save(boundwiseForm, Boundwise)">
        <i class="fa fa-save"></i>
        Save
       </button>
       <button class="btn btn-danger" type="reset" ng-click="cancel()">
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