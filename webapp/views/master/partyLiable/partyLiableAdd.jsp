<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">

		<form name="partyLiableForm" class="form-horizontal" novalidate>
			<div class="panel-body">
				<div class="row">
					<div class="col-md-6">
						<div class="form-group">
							<label class="col-md-5 control-label">
								Party Liable Name<span style="color: red;">*</span>
							</label>
							<div class="col-md-7 inputGroupContainer">
								<input type="text" class="form-control input-sm"
									validation="required" form-name="partyLiableForm"
									friendly-name="Party Liable Name"
									ng-model="partyLiable.partyLiableName" name="partyLiableName" />
							</div>
						</div>
					</div>

					<div class="col-md-6">
						<div class="form-group">
							<label class="col-md-5 control-label">Status</label>
							<div class="col-md-7">
								<div class="checkbox">
									<label class="i-checks">
										<input type="checkbox" id="status" class="checkbox style-0"
											name="status" ng-model="partyLiable.status" />
										<i></i>
									</label>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>

			<div class="form-actions">
				<div class="row">
					<div class="col-md-12 text-center" style="margin-bottom:15px;">
						<button class="btn btn-success" ng-if="!isEdit" ng-click="save(partyLiableForm)">
							<i class="fa fa-save"></i> Save
						</button>
						<button class="btn btn-success" ng-if="isEdit" ng-click="update(partyLiableForm)">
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
