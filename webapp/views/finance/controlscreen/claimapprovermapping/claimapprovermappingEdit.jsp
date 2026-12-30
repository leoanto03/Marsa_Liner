<style type="text/css">
.textareath {
	resize: vertical;
	max-height: 124px;
}

.ngdialog-content {
	width: 80% !important;
	bottom: 60px !important;
	margin: 2 auto !important;
}
</style>

<style>

.approverMail .dropdown-menu{
    height: 300px;
    overflow: hidden;
    overflow-y: scroll;
}    

</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
	</div>
	<div class="panel-body">
		<form class="form-horizontal" method="POST"
			name="claimApproverMappingEditForm" novalidate>
			<div class="row">
				<div class="col-sm-12 col-md-12 col-lg-12">
					<fieldset>
						<div class="form-group">
							<label class="col-md-4 control-label"> Department 
							</label>
							<div class="col-md-5">
								<selectivity list="departmentList"	property="claimApproverMappingEdit.department" id="departmentEdit" validation="required" friendly-name="Department"
																form-name="claimApproverMappingEditForm" name="departmentEdit" ng-model="claimApproverMappingEdit.department" disabled="true"></selectivity>
						       
							</div>
						</div>

						<div class="form-group">
							<label class="col-md-4 control-label"> Approver Level
							</label>
							<div class="col-md-5 approverMail">
								
								<selectivity list="approverLevelList"	property="claimApproverMappingEdit.approverLevel" id="approverLevel" validation="required" 
						       					friendly-name="approverLevel" form-name="claimApproverMappingEditForm" name="approverLevel" ng-model="claimApproverMapping.approverLevel" ng-if="claimApproverMappingEdit.isApproved=='N'"></selectivity>
						       		
						       	<selectivity list="approverLevelList"	property="claimApproverMappingEdit.approverLevel" id="approverLevel" validation="required" 
						       					friendly-name="approverLevel" form-name="claimApproverMappingEditForm" name="approverLevel" ng-model="claimApproverMapping.approverLevel" ng-if="claimApproverMappingEdit.isApproved!='N'" disabled="true" ></selectivity>
						       		
								<!-- <input type="text" class="form-control input-sm" id="txtLevelOneApproverEdit" name="LevelOneApproverEdit"  
											ng-model="claimApproverMappingEdit.levelOneApprover" typeahead=" ac.text for ac in level1ApproverList| filter:$viewValue"  
												typeahead-min-length='0' typeahead-input-formatter="fetchSelectedlevel1Approver($model,claimApproverMappingEdit)" 
												pattern="[a-z0-9._%+-]+@[a-z0-9.-]+\.[a-z]{2,4}$" form-name="claimApproverMappingEditForm"/> -->
							</div>
						</div>
						
						<div class="form-group">
							<label class="col-md-4 control-label"> Employee
							</label>
							<div class="col-md-5 approverMail">
								 <selectivity list="employeeList"	property="claimApproverMappingEdit.employee" id="employee" validation="required" friendly-name="Employee"
																form-name="claimApproverMappingEditForm" name="employee" ng-model="claimApproverMappingEdit.employee" ng-if="claimApproverMappingEdit.isApproved=='N'"></selectivity>
																
								<selectivity list="employeeList"	property="claimApproverMappingEdit.employee" id="employee" validation="required" friendly-name="Employee"
																form-name="claimApproverMappingEditForm" name="employee" ng-model="claimApproverMappingEdit.employee" ng-if="claimApproverMappingEdit.isApproved!='N'" disabled="true"></selectivity>
						       		 
								<!-- <input type="text" class="form-control input-sm" id="txtLevelOneApproverEdit" name="LevelOneApproverEdit"  
											ng-model="claimApproverMappingEdit.levelOneApprover" typeahead=" ac.text for ac in level1ApproverList| filter:$viewValue"  
												typeahead-min-length='0' typeahead-input-formatter="fetchSelectedlevel1Approver($model,claimApproverMappingEdit)" 
												pattern="[a-z0-9._%+-]+@[a-z0-9.-]+\.[a-z]{2,4}$" form-name="claimApproverMappingEditForm"/> -->
							</div>
						</div>
						<div class="form-group">
							<label class="control-label col-md-4"> Email-Id <span
								style="color: red;">*</span>
							</label>
							<div class="col-md-5 approverMail">
								<input type="text" class="form-control input-sm" id="txtApproverLevel" name="txtApproverLevel"  
											ng-model="claimApproverMappingEdit.approverEmailId" typeahead=" ac.text for ac in level1ApproverList| filter:$viewValue"  
												typeahead-min-length='0' typeahead-input-formatter="fetchSelectedlevel1Approver($model,claimApproverMappingEdit)" 
												pattern="[a-z0-9._%+-]+@[a-z0-9.-]+\.[a-z]{2,4}$" form-name="claimApproverMappingEditForm"ng-if="claimApproverMappingEdit.isApproved=='N'" />
												
								<input type="text" class="form-control input-sm" id="txtApproverLevel" name="txtApproverLevel"  
											ng-model="claimApproverMappingEdit.approverEmailId" typeahead=" ac.text for ac in level1ApproverList| filter:$viewValue"  
												typeahead-min-length='0' typeahead-input-formatter="fetchSelectedlevel1Approver($model,claimApproverMappingEdit)" 
												pattern="[a-z0-9._%+-]+@[a-z0-9.-]+\.[a-z]{2,4}$" form-name="claimApproverMappingEditForm" ng-if="claimApproverMappingEdit.isApproved!='N'" disabled="true"/>
								<!-- <input type="text" class="form-control input-sm" id="txtLevelTwoApproverEdit" name="LevelTwoApproverEdit"  
											ng-model="claimApproverMappingEdit.levelTwoApprover" typeahead=" ac.text for ac in level2ApproverList| filter:$viewValue"  
												typeahead-min-length='0' typeahead-input-formatter="fetchSelectedlevel2Approver($model,claimApproverMappingEdit)" 
												pattern="[a-z0-9._%+-]+@[a-z0-9.-]+\.[a-z]{2,4}$" form-name="claimApproverMappingEditForm"/> -->
							</div>
						</div>
						
						
						<div class="form-group">
							<label class="control-label col-md-4"> Status <!-- <span
								style="color: red;">*</span> -->
							</label>
							<div class="col-md-5 approverMail">
								<selectivity list="statusList"	property="claimApproverMappingEdit.isActive" id="isActive" validation="required" friendly-name="Department"
																form-name="claimApproverMappingEditForm" name="isActive" ng-model="claimApproverMappingEdit.isActive"></selectivity>
								<!-- <input type="text" class="form-control input-sm" id="txtLevelTwoApproverEdit" name="LevelTwoApproverEdit"  
											ng-model="claimApproverMappingEdit.levelTwoApprover" typeahead=" ac.text for ac in level2ApproverList| filter:$viewValue"  
												typeahead-min-length='0' typeahead-input-formatter="fetchSelectedlevel2Approver($model,claimApproverMappingEdit)" 
												pattern="[a-z0-9._%+-]+@[a-z0-9.-]+\.[a-z]{2,4}$" form-name="claimApproverMappingEditForm"/> -->
							</div>
						</div>

					</fieldset>
				</div>
				 
			</div>

			<div class="form-actions">
				<div class="row">
					<div class="col-md-12">

						<button class="btn btn-success"
							ng-click=update(claimApproverMappingEdit)
							type="button">
							<i class="fa fa-save"></i> Update
						</button>

						<button class="btn btn-danger" type="reset"
							class="btn btn-success" ng-click="cancel()">
							<i class="fa fa-close"></i> Close
						</button>
					</div>
				</div>
			</div>
		</form>

	</div>
</div>

