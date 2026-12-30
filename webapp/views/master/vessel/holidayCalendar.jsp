<style>
.switch {
  position: relative;
  display: inline-block;
  width: 60px;
  height: 34px;
}

.switch input { 
  opacity: 0;
  width: 0;
  height: 0;
}
.slider {
  position: absolute;
  cursor: pointer;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background-color: #ccc;
  -webkit-transition: .4s;
  transition: .4s;
}

.slider:before {
  position: absolute;
  content: "";
  height: 26px;
  width: 26px;
  left: 4px;
  bottom: 4px;
  background-color: white;
  -webkit-transition: .4s;
  transition: .4s;
}

input:checked + .slider {
  background-color: #2196F3;
}

input:focus + .slider {
  box-shadow: 0 0 1px #2196F3;
}

input:checked + .slider:before {
  -webkit-transform: translateX(26px);
  -ms-transform: translateX(26px);
  transform: translateX(26px);
}

/* Rounded sliders */
.slider.round {
  border-radius: 34px;
}

.slider.round:before {
  border-radius: 50%;
}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form class="form-horizontal" name="HolidayForm" ng-submit="save(HolidayForm,HolidayData,HolidayDataValidateData)" novalidate>
    <div class="row">
     <div class="col-sm-12 col-md-12 col-lg-6 col-lg-offset-3">
      <fieldset>
      <div class="form-group " style="text-align: center;"> 
									     <div class="col-md-5">
 										    <label>
										        <input type="radio" data-ng-model="HolidayData.option" ng-click="showField('1')" name="holiday" value="1"> Holiday
										    </label>
										    </div>
										    <div class="col-md-5"  ng-if="commercialFlag">
 										    <label>
										        <input type="radio" data-ng-model="HolidayData.option" ng-click="showField('2')"name="commercial" value="2"> Commercial
										    </label>
										    </div>
	   </div>
      <!-- Holiday  -->
      <div id="Holiday" > 
       <div class="form-group">
										<label for="inputPassword" class="control-label col-md-4">From
											Date <span style="color: red;">*</span>
										</label>
										<div class="col-md-4">
										<div class="input-group input-append date" id="tb_fromDate">
						          <input type="text" class="form-control input-sm"
						           placeholder="dd/mm/yyyy" ng-model="HolidayData.fromDate"
						           name="fromDate" id="fromDate" >
						          <span class="input-group-addon add-on"> <span
						           class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
         </div> 
		 </div>
		 <div class="form-group">
										<label for="inputPassword" class="control-label col-md-4">To
											Date <span style="color: red;">*</span></label>
											<div class="col-md-4">
										<div class="input-group input-append date" id="tb_toDate">
							          <input type="text" class="form-control input-sm"
							           placeholder="dd/mm/yyyy" ng-model="HolidayData.toDate"
							           name="toDate" id="toDate" >
							          <span class="input-group-addon add-on"> <span
							           class="glyphicon glyphicon-calendar"></span>
							          </span>
         </div>
         </div> 
		 </div>
		 <div class="form-group">
										 <label
											class="col-md-4 control-label"> Port <span style="color: red;">*</span>
										</label>
										<div class="col-md-4">
										<selectivity list="polList"
												property="HolidayData.port" id="port"
												object="port"> </selectivity>  
										</div>
									</div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Description
         <span style="color: red;"> *</span>
        </label>
        <div class="col-md-6">
         <div class="checkbox">
         <textarea rows="3" cols="25" ng-model="HolidayData.description"></textarea>
         </div>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Office Functioning
        </label>
        <div class="col-md-6"> 
        <label class="switch"> 
			 <input type="checkbox" name="OfficeFunction"  ng-model="HolidayData.officeFunction" ng-true-value="'Y'" ng-false-value="'N'">
			 <span class="slider"></span>
		 </label>  
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Port Functioning
        </label>
        <div class="col-md-6"> 
        <label class="switch"> 
			 <input type="checkbox" name="activeFlag"  ng-model="HolidayData.activeFlag" ng-true-value="'Y'" ng-false-value="'N'">
			 <span class="slider"></span>
		 </label>  
        </div>
       </div>
       </div>
       
       <!-- Commercial -->
       <div id="Commercial"> 
       <div class="form-group">
										<label for="inputPassword" class="control-label col-md-4">From
											Date <span style="color: red;">*</span>
										</label>
										<div class="col-md-4">
										<div class="input-group input-append date" id="tb_fromDate1">
						          <input type="text" class="form-control input-sm"
						           placeholder="dd/mm/yyyy" ng-model="HolidayData.fromDate"
						           name="fromDate" id="fromDate1" >
						          <span class="input-group-addon add-on"> <span
						           class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
         </div> 
		 </div>
		 <div class="form-group">
										<label for="inputPassword" class="control-label col-md-4">To
											Date <span style="color: red;">*</span></label>
											<div class="col-md-4">
										<div class="input-group input-append date" id="tb_toDate1">
							          <input type="text" class="form-control input-sm"
							           placeholder="dd/mm/yyyy" ng-model="HolidayData.toDate"
							           name="toDate" id="toDate1" >
							          <span class="input-group-addon add-on"> <span
							           class="glyphicon glyphicon-calendar"></span>
							          </span>
         </div>
         </div> 
		 </div>
		 <div class="form-group">
										 <label
											class="col-md-4 control-label"> Port <span style="color: red;">*</span>
										</label>
										<div class="col-md-4">
										<selectivity list="polList"
												property="HolidayData.port" id="port"
												object="port"> </selectivity>  
										</div>
									</div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Commercial Remarks
         <span style="color: red;"> *</span>
        </label>
        <div class="col-md-6">
         <div class="checkbox">
         <textarea rows="3" cols="25" ng-model="HolidayData.description"></textarea>
         </div>
        </div>
       </div> 
       </div>
      </fieldset>
     </div>
    </div>
    <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
       <button class="btn btn-success" ng-if="!HolidayDataValidateData.isEdit" type="submit">
        <i class="fa fa-save"></i>
        Save
       </button>
       <button class="btn btn-success" ng-if="HolidayDataValidateData.isEdit" type="submit">
        <i class="fa fa-save"></i>
        Update
       </button>
       <button class="btn btn-info" type="button" ng-click="reset()">
        <i class="fa fa-undo"></i>
        Reset
       </button>
       <button class="btn btn-danger" ng-click="cancelb()" type="button">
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