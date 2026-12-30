<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<!-- <div class="panel-heading panel-heading-form font-bold"> -->
		<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
			<!-- <ol class="breadcrumb inline-block padding-left-0">
				<li><a>Commercial</a></li>
				<li><a x-ui-sref="app.finance.controlscreen">Bunker Rate Surveyor</a></li>
				<li><a x-ui-sref="app.finance.controlscreen.assetmaster">Manage Surveyor </a></li>
				<li><a>Add</a></li>
			</ol> -->
		</div>
		<div class="panel-body">
			<form class="form-horizontal" name="manageVendorForm"  novalidate method="post"> 
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-6">
						<fieldset>
						<div class="form-group" style=" display: none; ">
								<label class="col-md-4 control-label">BMV Id<span style="color: red;">*</span></label>
								<div class="col-md-5">
									<input type="text" class="text-left form-control input-sm" name="bmId"  ng-model="manageVendorData.bmId" >
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Vendor Name<span style="color: red;">*</span></label>
								<div class="col-md-5">
									<!-- <input type="text" class="form-control input-sm"
									ng-model="manageSurveyData.name" name="Surveyor Name"
									validation="required" friendly-name="Surveyor Name" /> -->
									
									<selectivity  list="supplierList" property="manageVendorData.name" id="txtManageName" name="Vendor Name"
									ng-model="manageVendorData.name" validation="required" friendly-name="Vendor Name"
									form-name="manageVendorForm"></selectivity>										
								</div>
							</div>          
							<div class="form-group">
								<label class="col-md-4 control-label">Email Id<span style="color: red;"></span></label>
								<div class="col-md-5">
									<input type="text" class="text-left form-control input-sm" name="emailId" ng-model="manageVendorData.emailId">
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Contact person</label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm"
									ng-model="manageVendorData.contactperson" name="Contact Person" />
									
								</div>
							</div>  	                               		 									        
						</fieldset>
					</div>    
					<div class="col-sm-12 col-md-12 col-lg-6">
						<fieldset>     					  
						<div class="form-group">
								<label class="col-md-4 control-label">Address<span style="color: red;"></span></label>
								<div class="col-md-5">
									<textarea ng-model="manageVendorData.address" name="address" class="form-control input-sm resize-none"
          							></textarea>
								</div>
							</div>														
							<div class="form-group">
       							<label class="col-md-4 control-label">Port</label>
		      				    <div class="col-md-5 inputGroupContainer">
									<!-- <selectivity  list="portNameList" property="manageSurveyData.ports" 
									ng-model="manageSurveyData.ports" id="ports" ></selectivity> -->	
									 <select id="txtPort" multiple="multiple"  name="Port" ng-model="manageVendorData.ports"
									
									data-dropdownmultiselect>    
									<option ng-repeat="obj in portNameList" value="{{obj.id}}" >{{obj.text}}</option>
									  <!--  <option data-ng-repeat="option in portNameList" value="{{getPortOptionId(option)}}" 
									   ng-selected="isVesselOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option> -->
									</select> 	
								</div>
							</div>														
				        </fieldset>
					</div>
				</div>
				<br>   
				<div class="form-actions">
					<div class="row">					
						<div class="col-md-12">
							<button class="btn btn-success" type="button"
								ng-click="save(manageVendorForm,manageVendorData)"
								ng-if="!edit">
								<i class="fa fa-save"></i> Save
							</button>

							<button class="btn btn-success" type="button"
								ng-if="edit"
								ng-click="update(manageVendorForm,manageVendorData)">
								<i class="fa fa-save"></i> Update
							</button>
							<button class="btn btn-info" type="button"
								ng-if="!edit" ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>

							<button class="btn btn-info" type="button"
								ng-if="edit" ng-click="reset1()">
								<i class="fa fa-undo"></i> Reset
							</button>
							<button class="btn btn-danger" type="reset" ng-click="cancel()">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>



					</div>
				</div>
			</form>
		</div>
	</div>
</div>      