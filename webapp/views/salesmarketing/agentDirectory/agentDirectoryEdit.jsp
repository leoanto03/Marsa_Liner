<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form class="form-horizontal" name="agentForm" novalidate method="post">
    <div class="row">
     <div class="col-sm-12 col-md-4 col-lg-6">
      <fieldset>
<!--        <div class="form-group">
        <label class="col-md-4 control-label">Agent Code<span style="color: red;"></span></label>
        <div class="col-md-5">
         <label class="col-md-6 control-label">{{AgentData.agentCode}}</label>
        </div>
       </div> -->
       <div class="form-group">
        <label class="col-md-4 control-label">POL<span style="color: red;"></span></label>
        <div class="col-md-5">
        <selectivity list="portList" property="AgentData.pol" id="pol_id"></selectivity>
        <!--  <input type="text" class="form-control input-sm" name="pol" ng-model="AgentData.pol"> -->
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">Company Name<span style="color: red;"></span></label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="companyName" ng-model="AgentData.companyName">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">Name<span style="color: red;"></span></label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="name" ng-model="AgentData.name">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">Designation<span style="color: red;"></span></label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="designation" ng-model="AgentData.designation">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">Contact Number<span style="color: red;"></span></label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="contactNumber" ng-model="AgentData.contactNumber">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">Email ID<span style="color: red;"></span></label>
        <div class="col-md-5">
         <input type="text" class="form-control input-sm" name="emailId" ng-model="AgentData.emailId">
        </div>
       </div>
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-6">
      <fieldset>
       <div class="form-group">
        <label class="col-md-4 control-label">Remarks</label>
        <div class="col-md-5">
         <textarea class="form-control input-sm" name="remarks" ng-model="AgentData.remarks"></textarea>
        </div>
       </div>
      </fieldset>
     </div>
    </div>
    <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
       <button ng-model="update" class="btn btn-success" type="button" ng-click="update(agentForm, AgentData)">
        <i class="fa fa-save"></i>
        Update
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
