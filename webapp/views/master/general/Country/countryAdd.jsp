<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
     <form class="form-horizontal" name="countryAddForm" role="form">
      <div class="row">
       <div class="col-sm-12 col-md-12 col-lg-6 col-lg-offset-3">
        <fieldset>
         <div class="form-group" ng-if="countryHideData.conIdEdit">
          <label class="col-md-4 control-label">Country ID<span style="color: red;"></span></label>
          <div class="col-md-5">
           <label class="col-md-6 control-label" ng-if="countryData.isEdit">{{countryData.conId}}</label>
          </div>
         </div>
         <div class="form-group">
          <label class="col-md-4 control-label"> Country Name <span style="color: red;">*</span>
          </label> <label class="col-md-1 control-label"> </label>
          <div class="col-md-5">
           <input type="text" class="text-left form-control input-sm" name="Country Name"  validation="required" friendly-name="Country Name" id="conName" ng-model="countryData.conName" typeahead="r.conName for r in countryList | filter:$viewValue | limitTo:10" typeahead_min_length="1">
          </div>
         </div>
         <div class="form-group">
          <label class="col-md-4 control-label"> Country Abbreviation </label> <label class="col-md-1 control-label">
          </label>
          <div class="col-md-5">
           <input type="text" class="text-left form-control input-sm" name="conAbb" ng-model="countryData.conAbb">
          </div>
         </div>
        
         		 
				                 <div class="form-group">
				                    <label class="col-md-4 control-label"> Region </label>
				                    <label class="col-md-1 control-label">
          </label>
				                  <div class="col-md-5">
				                    <selectivity list="regionlist" property="countryData.region" id="region"
									  ng-model="countryData.region" validation="required" name="region"
									  friendly-name="Region" ></selectivity>
				                  </div>
				              </div>
		     	       
      
         
         <div class="form-group">
          <label class="col-md-4 control-label"> Port Abbreviation </label> <label class="col-md-1 control-label">
          </label>
          <div class="col-md-5">
           <input type="text" class="text-left form-control input-sm" name="portAbb" ng-model="countryData.portAbb">
          </div>
         </div>
         <div class="form-group">
           <label class="col-md-4 control-label">Client Type</label>
           <label class="col-md-1 control-label">
          </label>
           <div class="col-md-5">
            <select class="form-control journalVoucher-textBox"
             ng-model="countryData.clientType" name="clientType"
             validation="required" friendly-name="clientType">
             <option value="Local">Local</option>
             <option value="GCC">GCC</option>
             <option value="NON GCC">Non GCC</option>
            </select>

           </div>
          </div>
        </fieldset>
       </div>
      </div>
      <div class="form-actions">
       <div class="row">
        <div class="col-md-12">
         <button class="btn btn-success" type="button"  ng-click="save(countryAddForm,countryData)" ng-if="!countryData.isEdit">
          <i class="fa fa-save"></i> Save
         </button>
         <button class="btn btn-success" type="button" ng-if="countryData.isEdit"  ng-click="update(countryAddForm,countryData)">
          <i class="fa fa-save"></i> Update
         </button>
          <button class="btn btn-info" type="button" ng-if="!countryData.isEdit" ng-click="reset()">
               <i class="fa fa-undo"></i>
               Reset
              </button>
               <button class="btn btn-info" type="button" ng-if="countryData.isEdit" ng-click="reset1()">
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
