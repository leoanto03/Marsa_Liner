<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form class="form-horizontal" name="locationAddForm" role="form" novalidate method="post">
    <div class="row">
     <div class="col-sm-12 col-md-12 col-lg-6 col-lg-offset-3">
      <fieldset>
      <!--  <div class="form-group">
        <label class="col-md-4 control-label"> Location Code <span style="color: red;">*</span>
        </label> <label class="col-md-1 control-label"> </label>
        <div class="col-md-5">
        <input type="text"  ng-model="locationData.locationCode" 
           form-name="locationAddForm" validation="required" friendly-name="Location Code" id="locationcode" name="locationcode">
           
         <selectivity list="portList" property="distanceData.fromPort" id="fromPort" name="fromPort" form-name="distanceAddForm" ng-model="distanceData.fromPort" validation="required" friendly-name="From Port"></selectivity>
        </div>
       </div> -->
       <div class="form-group">
        <label class="col-md-4 control-label"> Location Name <span style="color: red;">*</span>
        </label> <label class="col-md-1 control-label"> </label>
        <div class="col-md-5">
        <input type="text" ng-model="locationData.locationName" 
          form-name="locationAddForm"  validation="required" friendly-name="Location Name" id="locationName" name="locationName">
           
<!--           <selectivity list="portList" property="distanceData.toPort" id="toPort" name="toPort" form-name="distanceAddForm" ng-model="distanceData.toPort" validation="required" friendly-name="To Port"></selectivity>
 -->        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label"> Country <span style="color: red;">*</span>
        </label> <label class="col-md-1 control-label"> </label>
        <div class="col-md-4">
          <selectivity list="countryList" property="locationData.countryId" id="countryId" ng-model="locationData.countryId" name="countryId"
          form-name="locationAddForm" validation="required" friendly-name="Country Name"></selectivity>
        </div>
       </div>
      </fieldset>
     </div>
    </div>
    <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
       <button class="btn btn-success" ng-if="!locationData.isEdit" ng-click="save(locationAddForm,locationData)" type="button">
        <i class="fa fa-save"></i> Save
       </button>
       <button class="btn btn-success" ng-if="locationData.isEdit" ng-click="update(locationAddForm,locationData)" type="button">
        <i class="fa fa-save"></i> Update
       </button>
       <button class="btn btn-info" type="button" ng-if="!locationData.isEdit" ng-click="reset()">
               <i class="fa fa-undo"></i>
               Reset
              </button>
              <button class="btn btn-info" type="button" ng-if="locationData.isEdit" ng-click="reset1()">
               <i class="fa fa-undo"></i>
               Reset
              </button>
       <button class="btn btn-danger" ng-click="cancel()" type="button">
        <i class="fa fa-close"></i> Cancel
       </button>
      </div>
     </div>
    </div>
   </form>
  </div>
 </div>
</div>
</div>
</div>
