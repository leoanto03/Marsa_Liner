<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">

		<form name="riskReferenceForm" class="form-horizontal" novalidate>
			<div class="panel-body">
				<div class="row">
					<!-- Risk Reference Name -->
					<div class="col-md-6">
						<div class="form-group">
							<label class="col-md-5 control-label">
								Risk Reference Name<span style="color: red;">*</span>
							</label>
							<div class="col-md-7 inputGroupContainer">
								<input type="text" class="form-control input-sm"
									validation="required" form-name="riskReferenceForm"
									friendly-name="Risk Reference Name"
									ng-model="riskReference.riskReferenceName" name="riskReferenceName" />
							</div>
						</div>
					</div>

					<!-- Status -->
					<div class="col-md-6">
						<div class="form-group">
							<label class="col-md-5 control-label">Status</label>
							<div class="col-md-7">
								<div class="checkbox">
									<label class="i-checks">
										<input type="checkbox" id="status" class="checkbox style-0"
											name="status" ng-model="riskReference.status" />
										<i></i>
									</label>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>

			<!-- Buttons -->
			<div class="form-actions">
				<div class="row">
					<div class="col-md-12 text-center" style="margin-bottom:15px;">
						<button class="btn btn-success" ng-if="!isEdit" ng-click="save(riskReferenceForm)">
							<i class="fa fa-save"></i> Save
						</button>

						<button class="btn btn-success" ng-if="isEdit" ng-click="update(riskReferenceForm)">
							<i class="fa fa-save"></i> Update
						</button>

						<button class="btn btn-info" type="button" ng-click="reset()">
							<i class="fa fa-undo"></i> Reset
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
