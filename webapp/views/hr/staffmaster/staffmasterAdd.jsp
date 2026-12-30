<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="staffAddForm" role="form"
				novalidate method="post">
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<fieldset>
							<div class="col-md-6">
								<div class="form-group" ng-if="isEdit">
									<label class="col-md-4 control-label">Staff Code<span
										style="color: red;"></span></label>
									<div class="col-md-5">
										<label class="col-md-6 control-label" ng-if="isEdit">{{staffmodel.staffCode}}</label>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Staff Name <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-5">
										<input type="text" class="form-control"
											ng-model="staffmodel.staffName" id="staffName"
											form-name="staffAddForm" validation="required"
											friendly-name="Staff Name" name="staffName" />
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Department <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-5">
										<selectivity list="departmentList"
										ng-model="staffmodel.dept" property="staffmodel.dept"
										id="dept" object="dept" name="dept" validation="required"
										friendly-name="Department" form-name="staffAddForm"></selectivity>
									</div>
								</div>								
								<div class="form-group">
									<label class="col-md-4 control-label"> Position <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-5">

										<selectivity list="designationList"
										ng-model="staffmodel.dsgn" property="staffmodel.dsgn"
										id="dsgn" object="dsgn" name="dsgn" validation="required"
										friendly-name="Position" form-name="staffAddForm"></selectivity>
									</div>
								</div>
							</div>
							<div class="col-md-6">
								<div class="form-group">
									<label class="col-md-4 control-label"> Date of Joining
										<span style="color: red;">*</span>
									</label>
									<div class="col-md-5">
									<ng-bs3-datepicker
											data-ng-model="staffmodel.doj" id="doj"
											name="doj" form-name="staffAddForm" friendly-name="Date Of Joining"
											validation="required" />
											
										<!-- <div class="input-group input-append date" id="doj">
											<input class="form-control input-sm" placeholder="dd/mm/yyyy"
												ng-model="staffmodel.doj" name="doj" id="doj"
												friendly-name="Date Of Joining" validation="required">
											<span class="input-group-addon add-on"> <span
												class="glyphicon glyphicon-calendar"></span>
											</span>
										</div> -->
									</div>
								</div>
								<div class="form-group">
									<label for="inputPassword" class="control-label col-md-4">Employee Code</label>
									<div class="col-md-5">
										<input type="text" class="form-control" 
											ng-model="staffmodel.employeeCode"  name="employeeCode" />
									</div>
								</div>

								<div class="form-group">
									<label for="inputPassword" class="control-label col-md-4">
										Company Code <span style="color: red;">*</span>
									</label>
									<div class="col-md-5">
										<selectivity list="comapnyList"
											ng-model="staffmodel.companyCode"
											property="staffmodel.companyCode" id="companyCode"
											name="companyCode" validation="required"
											friendly-name="Company Code" form-name="staffAddForm"></selectivity>
									</div>
								</div>


								<div class="form-group">
									<label class="col-md-4 control-label"> Action </label>
									<div class="col-md-5">
										<div class="checkbox">
											<label class="i-checks"> <input type="checkbox"
												class="checkbox style-0" ng-true-value="'Y'"
												ng-false-value="'N'" name="isActive"
												ng-model="staffmodel.isActive"> <i></i>
											</label>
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
							<button class="btn btn-success" ng-if="!isEdit" type="button"
								ng-click="save(staffAddForm,staffmodel,staffmodelValidateData)">
								<i class="fa fa-save"></i> Save
							</button>
							<button class="btn btn-success" ng-if="isEdit" type="button"
								ng-click="update(staffAddForm,staffmodel,staffmodelValidateData)">
								<i class="fa fa-save"></i> Update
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
