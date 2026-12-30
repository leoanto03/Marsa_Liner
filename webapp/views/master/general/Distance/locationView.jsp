<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form class="form-horizontal" name="locationAddForm" role="form" novalidate method="post">
    <div class="row">
     <div class="col-sm-12 col-md-12 col-lg-6 col-lg-offset-3">
      <fieldset>
      
       <div class="form-group">
        <label class="col-md-4 control-label"> Location Name <span style="color: red;">*</span>
        </label> <label class="col-md-1 control-label"> </label>
        <div class="col-md-5">
        <input type="text" ng-model="locationData.locationName" 
          form-name="locationAddForm"  validation="required" friendly-name="Location Name" id="locationName" name="locationName" disabled="true">
           
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label"> Country <span style="color: red;">*</span>
        </label> <label class="col-md-1 control-label"> </label>
        <div class="col-md-4">
          <selectivity list="countryList" property="locationData.countryId" id="countryId" ng-model="locationData.countryId" name="countryId"
          form-name="locationAddForm" validation="required" friendly-name="Country Name"  disabled="true"></selectivity>
        </div>
       </div>
      </fieldset>
     </div>
    </div>
    <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
       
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
