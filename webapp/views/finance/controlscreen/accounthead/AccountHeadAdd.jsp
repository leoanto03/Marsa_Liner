<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<!-- <div class="panel-heading panel-heading-form font-bold"> -->
		<div class="panel panel-default panel-default-form ">
			<%@include file="/views/layout/panel-header-form.jsp"%>
			<!-- <ol class="breadcrumb inline-block padding-left-0">
				<li><a>Finance</a></li>
				<li><a x-ui-sref="app.master.controlscreen">Control Screen</a>
				</li>
				<li><a x-ui-sref="app.finance.controlscreen.subgroupaccount">Account
						Head</a></li>
				<li><a
					x-ui-sref="app.finance.controlscreen.subgroupaccountform">Add</a></li>
			</ol> -->
		</div>
		<input type="hidden" value="F0004" id="form_code_id">

		<div class="panel-body">
			<form class="form-horizontal" name="SubGroupAccountForm" novalidate
				method="POST">
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label">Group Name <span
										style="color: red;">*</span></label> <label
										class="col-md-4 control-label text-left"
										ng-if="accountHeadData.edit">{{accountHeadData.subGroupAccountName}}</label>
									<div class="col-md-5 inputGroupContainer">
										<selectivity list="subGroupHeadList" id="groupHeadCode"
											name="subGroupAccount"
											property="accountHeadData.subGroupAccountCode"
											ng-model="accountHeadData.subGroupAccountCode"
											ng-if="!accountHeadData.edit" object="getSubGroup"
											validation="required" friendly-name="Sub Group Account"
											form-name="SubGroupAccountForm"></selectivity>
									</div>
								</div>
								
									<div class="form-group" ng-if="accountHeadData.subGroupAccountCode.includes('40') || accountHeadData.subGroupAccountCode.includes('50')|| accountHeadData.subGroupAccountCode.includes('60') || accountHeadData.subGroupAccountCode.includes('70')  || accountHeadData.subGroupAccountCode.includes('80') || accountHeadData.subGroupAccountCode.includes('90')">
									<label class="col-md-4 control-label">P&L Grouping Name <span
										style="color: red;">*</span></label> 
									<div class="col-md-5 inputGroupContainer">
										<selectivity list="subGroupList" id="groupHeadCode"
											name="subGroupCode"
											property="accountHeadData.subGroupCode"
											ng-model="accountHeadData.subGroupCode"
											 object="getSubGroup"
											validation="required" friendly-name="PL Group"
											form-name="SubGroupAccountForm"></selectivity>
									</div>
								</div>
								
								<div class="form-group" ng-if="accountHeadData.accountHeadCode.startsWith('40') || accountHeadData.accountHeadCode.startsWith('50') || accountHeadData.accountHeadCode.startsWith('60') || accountHeadData.accountHeadCode.startsWith('70')  || accountHeadData.accountHeadCode.startsWith('80') || accountHeadData.accountHeadCode.startsWith('90') && accountHeadData.edit ">
									<label class="col-md-4 control-label">P&L Grouping Name <span
										style="color: red;">*</span></label> 
									<div class="col-md-5 inputGroupContainer">
										<selectivity list="subGroupList" id="groupHeadCode"
											name="subGroupCode"
											property="accountHeadData.subGroupCode"
											ng-model="accountHeadData.subGroupCode"
											 object="getSubGroup"
											validation="required" friendly-name="PL Group"
											form-name="SubGroupAccountForm"></selectivity>
									</div>
								</div>
							
								<div class="form-group" ng-if="accountHeadData.edit">
									<label class="col-md-4 control-label ">Account Head
										Code<span style="color: red;"></span>
									</label> <label class="col-md-1 control-label text-left"
										ng-if="accountHeadData.edit">{{accountHeadData.accountHeadCode}}</label>
									<div class="col-md-5">
										<input type="text" class="form-control input-sm"
											name="subGroupAcctCode"
											ng-model="accountHeadData.accountHeadCode"
											ng-if="!accountHeadData.edit">
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label">Account Head Name<span
										style="color: red;">*</span></label>
									<!-- <label
										class="col-md3 control-label" ng-if="accountHeadData.edit">{{accountHeadData.accountHeadName}}</label> -->
									<div class="col-md-5">
										<!-- <input type="text" class="form-control input-sm"
											name="subGrpAcctName"
											ng-model="accountHeadData.accountHeadName"
											ng-keyup="changeToUpperCase(accountHeadData.accountHeadName)"
											ng-if="!accountHeadData.edit"
											validation="required"
											friendly-name="Account Head Name"
											id="subGrpAcctName" /> -->

										<input type="text" class="form-control input-sm"
											id="txtAcctHeadName" name="Acct Head Name"
											ng-model="accountHeadData.accountHeadName"
											validation="required" friendly-name="Account Head Name"
											form-name="SubGroupAccountForm"
											typeahead="ac.accountHeadName as ac.accountHeadName for ac in acctHeadList| filter:$viewValue |limitTo:10 | concatAcctHeadName: $viewValue"
											typeahead-min-length='1'
											typeahead-input-formatter="fetchSelectedAccountHeadName($model,accountHeadData)" />
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Active </label>
									<div class="col-md-3">
										<div class="checkbox">
											<label class="i-checks"> <input type="checkbox"
												id="isActive" class="checkbox style-0" name="Active"
												ng-model="accountHeadData.acctHeadStatus" ng-true-value="true" ng-false-value="false" /> <i></i>
											</label>
										</div>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Is Mandatory </label>
									<div class="col-md-3">
										<div class="checkbox">
											<label class="i-checks"> <input type="checkbox"
												id="isMandatory" checked="checked" class="checkbox style-0"
												ng-true-value="'Y'" ng-false-value="'N'" name="isMandatory"
												ng-model="accountHeadData.isMandatory" /> <i></i> <!-- 												<input type="checkbox" class="checkbox style-0" checked="checked" ng-true-value = "'Y'" ng-false-value = "'N'" name="isActive" ng-model="designationData.isActive">
 -->
											</label>
										</div>
									</div>
								</div>


								<div class="form-group "
									ng-if="accountHeadData.subGroupAccountCode == '1003' || accountHeadData.subGroupAccountCode == '1002'  ">
									<label class="col-md-4 control-label">Company<span
										style="color: red;"> *</span></label>
									<div class="col-md-3">
										<selectivity list="companyList"
											property="accountHeadData.companyName" id="companyName"
											name="companyName" ng-model="accountHeadData.companyName"
											validation="required" friendly-name="Company Name"
											form-name="SubGroupAccountForm"></selectivity>
									</div>

								</div>
							</fieldset>
						</div>
						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label"> Type<span
										style="color: red;"> *</span>
									</label>
									<div class="col-md-5">
										<select class="form-control input-sm" name="type"
											ng-model="accountHeadData.type" validation="required"
											friendly-name="Type">
											<option value="">--Select--</option>
											<option value="A">Administrative Related</option>
											<option value="P">Operations Related</option>
											<option value="Q">Quantity Related</option>
											<option value="J">JV Related</option>
											<option value="O">Others</option>
										</select>
									</div>
								</div>
								<div class="form-group">
									<label for="inputPassword" class="control-label col-md-4">Account
										Head Description </label>
									<div class="col-md-5">
										<textarea ng-model="accountHeadData.description"
											name="description"
											class="custom-scroll width_100 resize-none" rows="2">
		          						</textarea>
									</div>
								</div>
								<div class="form-group">
									<label for="inputPassword" class="control-label col-md-4">Currency
										<span style="color: red;">*</span>
									</label>
									<div class="col-md-5">
										<selectivity list="currencyList"
											property="accountHeadData.currencyCode" id="currencyCode"
											ng-model="accountHeadData.currencyCode" validation="required"
											name="currencyCode" friendly-name="Currency"
											form-name="SubGroupAccountForm"></selectivity>

									</div>
								</div>

								<div class="form-group">
									<label class="col-md-4 control-label"> Service Type<span
										style="color: red;"> </span>
									</label>
									<div class="col-md-5">
										<select class="form-control input-sm" name="serviceType"
											ng-model="accountHeadData.serviceType"
											friendly-name="ServiceType">
											<option value="">--Select--</option>
											<option value="Freight Service">Freight Service</option>
											<option value="Freight Related Service">Freight
												Related Service</option>
											<option value="Agency Service">Agency Service</option>
											<option value="Miscellaneous Service">Miscellaneous
												Service</option>

										</select>
									</div>
								</div>
								
							<!-- 	<div class="form-group " ng-if="!accountHeadData.edit">
									<label for="inputPassword" class="control-label col-md-4">GUCOA
										<span style="color: red;">*</span>
									</label>
									<div class="col-md-5">
										<input type="text" class="form-control input-sm"
											name="subGroupAcctCode"
											ng-model="accountHeadData.gucoa"
											>

									</div>
								</div>
								
										<div class="form-group " ng-if="accountHeadData.edit">
									<label for="inputPassword" class="control-label col-md-4">GUCOA
										<span style="color: red;">*</span>
									</label>
									<div class="col-md-5">
										<input type="text" class="form-control input-sm"
											name="subGroupAcctCode"
											ng-model="accountHeadData.gucoa" disabled=true
											>

									</div>
								</div> -->

							</fieldset>
						</div>
					</div>
					<div class="col-sm-12">
						<label class="col-md-2 control-label">Attributes :</label>
					</div>
					<div class="col-sm-12">
						<br>
						<div class="col-sm-2"></div>
						<div class="col-sm-9" id="checkboxDiv">
							<div class="form-group">
								<div class="form-group">
									<label id="checkboxLabel" ng-repeat="obj in attributeList"
										class="col-sm-3"> <input type="checkbox"
										checklist-model="accountHeadData.lAttributes"
										checklist-value="obj.attributeName">
										{{obj.attributeName}}
									</label><br>
								</div>
							</div>
						</div>
					</div>
				</div>
				<!-- /row -->
				<br>

				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" ng-if="!accountHeadData.edit"
								ng-click="submit(accountHeadData,SubGroupAccountForm)">
								<i class="fa fa-save"></i> Save
							</button>
							<button class="btn btn-success"
								ng-click="submit(accountHeadData,SubGroupAccountForm)"
								ng-if="accountHeadData.edit" type="submit">
								<i class="fa fa-save"></i> Update
							</button>

							<button class="btn btn-info" ng-if="!accountHeadData.edit"
								type="reset" ng-click="reset()">
								<i class="fa fa-reply"></i> Reset
							</button>


							<button class="btn btn-danger" type="reset"
								class="btn btn-success" ng-click="cancel()">
								<i class="fa fa-close"></i> Cancel
							</button>


						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>

