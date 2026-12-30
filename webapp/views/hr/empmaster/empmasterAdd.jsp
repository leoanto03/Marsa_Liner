<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="empmasterForm" novalidate>
				<div class="row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group" ng-if="empmasterValidateData.empIdEdit">
								<label class="control-label col-md-6 col-lg-6">User ID</label> <label
									class="col-md-1 control-label"
									ng-if="empmasterValidateData.isEdit">{{empmasterData.empId}}</label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="empId"
										ng-model="empmasterData.empId"
										ng-if="!empmasterValidateData.isEdit" maxlength="20">
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6"> User Name <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-6" style="border: 0px solid red">
									<input type="text" class="form-control"
										ng-model="empmasterData.empName" id="empName"
										validation="required" name="empName"
										friendly-name="Employee Name"
										typeahead="r.empName for r in empList | filter:$viewValue | limitTo:10"
										typeahead_min_length="1" maxlength="30" />
								</div>
							</div>
							<div class="form-group" ng-if="!empmasterValidateData.pswdEdit">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6"> Password <span
									style="color: red;">*</span>
								</label> <label class="col-md-1 control-label"
									ng-if="empmasterValidateData.isEdit"></label>
								<div class="col-md-6">
									<input type="password" class="form-control text-left"
										ng-model="empmasterData.pswd" id="pswd" name="pswd"
										friendly-name="PassWord" validation="required" name="pswd" />
								</div>
							</div>
							<!-- <div class="form-group" ng-if="empmasterValidateData.pass">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6"> Password <span
									style="color: red;">*</span>
								</label> 
								<div class="col-md-6">
									<input type="text" class="form-control text-left"
										ng-model="empmasterData.pswd" id="pswd" name="pswd"
										friendly-name="PassWord" validation="required"
										name="pswd" />
								</div>
							</div> -->
							<div class="form-group">
								<label class="col-md-6 control-label"> Date Of Birth <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-6">
									<div class="input-group input-append date" id="dobDate">
										<input type="text" class="form-control input-sm"
											placeholder="dd/mm/yyyy" ng-model="empmasterData.dob"
											name="dob" id="dob" friendly-name="Date Of Birth"
											validation="required"> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
									<!--          <ng-bs3-datepicker data-ng-model="empmasterData.dob" name="dob" -->

									<!--           id="dob" friendly-name="Date Of Birth" validation="required" /> -->
									<!--    friendly-name="Mode Of Payment"  id="moPay"  name="moPay"  validation="required"
 -->
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-6 control-label"> Date of Joining <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-6">
									<div class="input-group input-append date" id="dojDate">
										<input class="form-control input-sm" placeholder="dd/mm/yyyy"
											ng-model="empmasterData.doj" name="doj" id="doj"
											friendly-name="Date Of Joining" validation="required">
										<span class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
										<!--           <bootstrapdatetimepicker -->
										<!--            property="empmasterData.doj" id="doj"></bootstrapdatetimepicker> -->
									</div>
									<!--          <ng-bs3-datepicker data-ng-model="empmasterData.doj" name="doj" -->
									<!--           id="doj" friendly-name="Date Of Joining" validation="required" /> -->
								</div>
							</div>
							<!--        <div class="form-group">
        <label for="inputPassword" class="control-label col-md-6 col-lg-6">Designation</label>
        <div class="col-md-6">
         <selectivity list="designationList" property="empmasterData.dsgn" id="dsgn"></selectivity>
        </div>
       </div> -->
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6"> Designation <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-6">
									<selectivity list="designationList"
										ng-model="empmasterData.dsgn" property="empmasterData.dsgn"
										id="dsgn" object="dsgn" name="dsgn" validation="required"
										friendly-name="Designation" form-name="empmasterForm"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6"> Department <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-6">
									<selectivity list="departmentList"
										ng-model="empmasterData.dept" property="empmasterData.dept"
										id="dept" object="dept" name="dept" validation="required"
										friendly-name="Department" form-name="empmasterForm"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6">Mode Of Payment</label>
								<div class="col-md-6">
									<select class="form-control" ng-model="empmasterData.moPay">
										<option value="CE">Credit To Employee</option>
										<option value="TS">Transfer To SCB</option>
										<option value="C">Cash</option>
										<option value="TH">Transfer To HSBC</option>
									</select>
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6">Access Rights</label>
								<!-- <div class="checkbox col-md-6">
         <label> <input type="checkbox" class="checkbox style-0" checked="checked" ng-true-value="'Y'"
          ng-false-value="'N'" name="accessRights" ng-model="empmasterData.accessRights"> <span></span>
         </label>
        </div> -->
								<div class="col-md-5">
									<div class="checkbox">
										<label class="i-checks"> <input type="checkbox"
											class="checkbox style-0" checked="checked"
											ng-true-value="'Y'" ng-false-value="'N'" name="accessRights"
											ng-model="empmasterData.accessRights"> <i></i>
										</label>
									</div>
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6">Service
									Location </label>
								<!-- <div class="col-md-6">     
          <select id="serviceLocww" multiple="multiple"  name="serviceLoc" ng-model="empmasterData.lserviceLoc"
      ng-options="option.text for option in companyLocationList" data-dropdownmultiselect>    
        <option data-ng-repeat="option in companyLocationList" value="{{getcompanyLocationListId(option)}}"
         data-ng-bind-template="{{option.serviceLoc}}"></option>
     </select>           
       </div> -->

								<div class="col-md-6 inputGroupContainer">
									<!--  <select id="serviceLocww" multiple="multiple"  name="serviceLoc" ng-model="empmasterData.lserviceLoc"									
									data-dropdownmultiselect>    
									<option ng-repeat="option in companyLocationList" value="{{option.id}}" >{{option.text}}</option>
									</select>  -->

									<select id="serviceLocww" multiple="multiple"
										name="multiselect[]" ng-model="empmasterData.lserviceLoc"
										ng-options="option.text for option in companyLocationList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in companyLocationList"
											value="{{getOptionId(option)}}"
											ng-selected="isOptionSelected(option)"
											data-ng-bind-template="{{option.text}}"></option>
									</select>

								</div>

							</div>

							<!-- Attachment Upload -->


							<!-- Attachment Upload Section - Show only when unchecked -->
							<!-- Upload Section - Only if Inactive -->
							<!-- File Upload section: only visible when checkbox is 'N' -->
<div class="form-group">
	<label for="attachment"
		class="control-label col-md-6 col-lg-6">
		Attachment <span style="color: red">*</span>
	</label>
	<div class="col-md-5">
		<!-- Hidden dummy input for validation -->
		

		<!-- Actual file input -->
		<input type="file"
			class="form-control"
			id="csaLogo"
			name="csaLogo"
			onchange="angular.element(this).scope().uploadFile(this)"
			multiple />
	</div>
	<div class="col-md-1">
		<button type="button" class="btn btn-primary"
			ng-click="addImage()">Add</button>
	</div>
</div>




							<!-- Display Uploaded Files (also wrapped in ng-if) -->
							<div
								style="padding-left: 53%;"
								ng-repeat="(tIndex, filelist) in csalogoFiles">
								<!-- <a id="tbnewExport{{tIndex}}" style="display: none"
									ng-href="{{filelist.filepath}}" download></a> -->


								<div ng-if="isEdit && filelist.filename"
									style="margin-left: -100px;">
									{{tIndex+1}} ) 
										<a href="empPath/Employee/{{filelist.empId}}/{{filelist.filename}}"
								download="{{filelist.filename}}" style="color: green">{{filelist.filename}}</a>
									<!-- <button class="btn btn-default input-sm" type="button"
										ng-click="deleteuploadfiles1(filelist.filename)"
										data-toggle="tooltip" title="Delete file">
										<i class="fa fa-trash-o"></i>
									</button> -->
								</div>

								<div ng-if="!isEdit && filelist.filename">
									{{tIndex+1}} ) 
									<!-- <a href="{{filelist.filepath}}" target="_blank"
										style="color: green">{{filelist.filename}}</a> -->
										<a href="empPath/Employee/{{filelist.empId}}/{{filelist.filename}}"
								download="{{filelist.filename}}" style="color: green">{{filelist.filename}}</a>
									<button class="btn btn-default input-sm" type="button"
										ng-click="deleteuploadfiles(filelist.filename)"
										data-toggle="tooltip" title="Delete file">
										<i class="fa fa-trash-o"></i>
									</button>
								</div>
							</div>


							<!-- Attachment Upload -->
						<br>
						<div class="form-group">
						    <label style="padding-left: 134px;">
						        Notes: 
						        <span style="color: red;">
<!-- 						            Please attach the request mail or a screenshot (if received via chat) for future reference.-->	
					            Please attach the request mail or a screenshot (if received via chat) while creating or deactivating for future reference.
						        </span>
						    </label>
						</div>

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-6 control-label"> Probation Period
									From </label>
								<div class="col-md-6">
									<div class="input-group input-append date" id="ppfdate">
										<input type="text" class="form-control input-sm"
											placeholder="dd/mm/yyyy" ng-model="empmasterData.ppf"
											name="ppf" id="ppf" friendly-name="Probation Period From">
										<span class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
									<!--          <ng-bs3-datepicker data-ng-model="empmasterData.ppf" date-format="DD/MM/YYYY HH:mm"  name="ppf" name="ppf" id="ppf" object="ppf"  -->
									<!--           friendly-name="Probation Period From" /> -->
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-6 control-label"> Probation Period
									To </label>
								<div class="col-md-6">
									<div class="input-group input-append date" id="pptdate">
										<input type="text" class="form-control input-sm"
											placeholder="dd/mm/yyyy" ng-model="empmasterData.ppt"
											name="ppt" id="ppt"> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
									<!--          <ng-bs3-datepicker data-ng-model="empmasterData.ppt" date-format="DD/MM/YYYY" name="ppt" id="ppt" object="ppt" friendly-name="Probation Period To" /> -->
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6">Birth/Identification
									Mark</label>
								<div class="col-md-6">
									<textarea rows="1" cols="35" class="form-control text-left"
										ng-model="empmasterData.biMark" maxlength="200" name="biMark"></textarea>
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6"> Company <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-6">
									<!--          <selectivity list="companyList" property="empmasterData.company" id="company"></selectivity> -->
									<selectivity list="companyList"
										ng-model="empmasterData.company"
										property="empmasterData.company" id="company" object="company"
										name="company" validation="required" friendly-name="Company"
										form-name="empmasterForm"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6">Blood Group</label>
								<div class="col-md-6">
									<select class="form-control" ng-model="empmasterData.bldGrp"
										name="bldGrp" required>
										<option value="A">A+</option>
										<option value="B">A-</option>
										<option value="C">A1+</option>
										<option value="D">A1-</option>
										<option value="E">A1B+</option>
										<option value="F">A1B-</option>
										<option value="G">A2+</option>
										<option value="H">A2-</option>
										<option value="I">A2B+</option>
										<option value="J">A2B-</option>
										<option value="K">AB+</option>
										<option value="L">AB-</option>
										<option value="M">B+</option>
										<option value="N">B-</option>
										<option value="O">O+</option>
										<option value="P">O-</option>
									</select>
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6">Basic pay</label>
								<div class="col-md-6">
									<input type="text" class="form-control text-right"
										placeholder="0.0" ng-model="empmasterData.bPay" maxlength="20"
										name="bPay" />
								</div>
							</div>
							<div class="form-group" id="leaveDate">
								<label class="col-md-6 control-label">Date Of Leave</label>
								<div class="col-md-6">
									<div class="input-group input-append date" id="leavedat">
										<input type="text" class="form-control input-sm"
											placeholder="dd/mm/yyyy" ng-model="empmasterData.leaveDate"
											name="leaveDate" id="dateOfLeave"
											friendly-name="Date Of Leave"> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
									<!--          <ng-bs3-datepicker data-ng-model="empmasterData.leaveDate" -->
									<!--           name="leaveDate" /> -->
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6">Agent</label>
								<!--  <div class="col-md-5">
          <div class="checkbox">
         <label class="i-checks"> <input type="checkbox" class="checkbox style-0" checked="checked" ng-true-value="'Y'"
          ng-false-value="'N'" name="agent" ng-model="empmasterData.agent"> <span></span>
         </label>
         </div>
        </div> -->
								<div class="col-md-5">
									<div class="checkbox">
										<label class="i-checks"> <input type="checkbox"
											class="checkbox style-0" checked="checked"
											ng-true-value="'Y'" ng-click="openPort()"
											ng-false-value="'N'" name="agent"
											ng-model="empmasterData.agent"
											data-ng-click="openPort(empmasterData.agent)"> <i></i>
										</label>
									</div>
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6">Port</label>
								<div class="col-md-6">
									<ui-select multiple ng-model="empmasterData.mulPort"
										ng-property="empmasterData.mulPort"
										search-enabled="searchEnabled" ng-disabled="disabled"
										id="mulPort" friendly-name="Port" validation="required"
										theme="select2" name="mulPort" style="width: 300px;">
									<ui-select-match placeholder="Select...">{{$item.portName}}
									</ui-select-match> <ui-select-choices
										repeat="r.portId as r in portList| filter: $select.search">{{r.portId}}
									</ui-select-choices> </ui-select>
								</div>
							</div>


							<div class="form-group" ng-if="empmasterData.isActive !== 'Y'">
								<label class="control-label col-md-6 col-lg-6"> Deactivated Remark </label>
								<div class="col-md-6">
									<textarea rows="1" cols="35" class="form-control text-left"
										ng-model="empmasterData.fileRemarks" maxlength="200"
										name="reMark"></textarea>
								</div>
							</div>

							<div class="form-group" 
							     ng-if="empmasterValidateData.isEdit">
							  <label class="col-md-6 control-label">Created On</label>
							  <div class="col-md-6">
							    <p class="form-control-static">{{ empmasterData.createdOn }}</p>
							  </div>
							</div>





						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6">Bank Account
									Number</label>
								<div class="col-md-6">
									<input type="text" class="form-control text-right"
										ng-model="empmasterData.acNo" maxlength="20" name="acNo" />
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6">Contact Number</label>
								<div class="col-md-6">
									<input type="text" class="form-control text-right"
										ng-model="empmasterData.contactNo" maxlength="15"
										name="contactNo" />
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6">Email Id</label>
								<div class="col-md-6">
									<input type="email" class="form-control"
										ng-model="empmasterData.emailId" maxlength="60" name="emailId" />
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6">Passport No</label>
								<div class="col-md-6">
									<input type="text" class="form-control"
										ng-model="empmasterData.passNo" maxlength="20" name="passNo" />
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6">Place Of Issue</label>
								<div class="col-md-6">
									<input type="text" class="form-control"
										ng-model="empmasterData.placeIssue" maxlength="100"
										name="placeIssue" />
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6"> Contact
									Address <span style="color: red;">*</span>
								</label>
								<div class="col-md-6">
									<textarea rows="1" cols="35" class="form-control text-left"
										ng-model="empmasterData.contactAddr"
										property="empmasterData.contactAddr" id="contactAddr"
										object="contactAddr" name="contactAddr" validation="required"
										friendly-name="Contact Address" form-name="empmasterForm"
										maxlength="200"></textarea>
								</div>
								-
							</div>
							<div class="form-group" id="confDate">
								<label class="col-md-6 control-label">Date Of
									Confirmation</label> <label class="col-md-1 control-label"></label>
								<div class="col-md-6">
									<div class="input-group input-append date" id="confDat">
										<input type="text" class="form-control input-sm"
											placeholder="dd/mm/yyyy" ng-model="empmasterData.confDate"
											name="confDate" id="confirmationDate"
											friendly-name="Date Of Confirmation"> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
									<!--          <ng-bs3-datepicker data-ng-model="empmasterData.confDate" -->
									<!--           name="confDate" /> -->
								</div>
							</div>
							<!-- 							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6">Active</label>
								<div class="col-md-5">
									<div class="checkbox">
										<label class="i-checks"> <input type="checkbox"
											class="checkbox style-0" checked="checked"
											ng-true-value="'Y'" ng-false-value="'N'" name="isActive"
											ng-model="empmasterData.isActive"> <i></i>
										</label>
									</div>
								</div>
							</div> -->
							<!-- Active Checkbox -->
							<div class="form-group">
								<label class="control-label col-md-6 col-lg-6">Active</label>
								<div class="col-md-5">
									<div class="checkbox">
										<label class="i-checks"> <input type="checkbox"
											class="checkbox style-0" ng-true-value="'Y'"
											ng-false-value="'N'" name="isActive"
											ng-model="empmasterData.isActive"> <i></i>
										</label>
									</div>
								</div>
							</div>
							
							<div class="form-group" ng-if="empmasterData.isActive == 'N'">
								<label for="assignedSupportUser"
									class="control-label col-md-6 col-lg-6"> Deactivated By
									Support <span style="color: red">*</span>
								</label>
								<div class="col-md-6">
									<!-- <selectivity list="supportTeamUserList"
										ng-model="empmasterData.assignedSupportUser"
										property="empmasterData.assignedSupportUser"
										id="assignedSupportUser" object="assignedSupportUser"
										name="assignedSupportUser" validation="required"
										friendly-name="Assigned Support User"
										form-name="empmasterForm"> </selectivity> -->
										
										
										<selectivity list="supportTeamUserList"
										ng-model="empmasterData.assignedSupportUser"
										property="empmasterData.assignedSupportUser" id="assignedSupportUser" object="assignedSupportUser"
										name="assignedSupportUser" friendly-name="assignedSupportUser"
										form-name="empmasterForm"></selectivity>
								</div>
							</div>
							
							<div class="form-group" 
							     ng-if="empmasterData.isActive !== 'Y' && empmasterValidateData.isEdit && empmasterData.deactiveDate && empmasterData.deactiveDate.trim() !== ''">
							  <label class="col-md-6 control-label">Deactivated On</label>
							  <div class="col-md-6">
							    <p class="form-control-static">{{ empmasterData.deactiveDate }}</p>
							  </div>
							</div>




						</fieldset>
					</div>
				</div>
				
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button ng-model="add" class="btn btn-success"
								ng-if="!empmasterValidateData.isEdit"
								data-ng-click="validate(empmasterForm,empmasterData,empmasterValidateData)"
								type="submit">
								<i class="fa fa-save"></i> Save
							</button>
							<button class="btn btn-success"
								ng-if="empmasterValidateData.isEdit" id="update"
								data-ng-click="validate(empmasterForm,empmasterData,empmasterValidateData)"
								type="submit">
								<i class="fa fa-save"></i> Update
							</button>
							<button class="btn btn-danger" type="reset"
								class="btn btn-success" ng-click="cancel()">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>
				<div class="info"">
					<br> <span> &nbsp;&nbsp;&nbsp;Notes <br> <span>
							&nbsp;&nbsp;&nbsp; *Must have at least one numeric character <br>
							<span> &nbsp;&nbsp;&nbsp; *Must have at least one
								lowercase character <br> <span> &nbsp;&nbsp;&nbsp;
									*Must have at least one uppercase character <br> <span>
										&nbsp;&nbsp;&nbsp; *Must have at least one specialsymbol among
										@#$% <br> <span> &nbsp;&nbsp;&nbsp; *Password
											length should be 8 and 20 <br>
				</div>
			</form>
		</div>
	</div>
</div>