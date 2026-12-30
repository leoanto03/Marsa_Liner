<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>

		<form name="claimTypeForm" class="form-horizontal" novalidate>
			<div class="panel-body">
				<div class="row">
					<div class="col-md-6">
						<div class="form-group">
							<label class="col-md-5 control-label">Code</label>
							<div class="col-md-7">
								<input type="text" class="form-control input-sm"
									ng-model="claimType.claimTypeCode" disabled="disabled" />
							</div>
						</div>
					</div>
					<div class="col-md-6">
						<div class="form-group">
							<label class="col-md-5 control-label">Claim Type Name</label>
							<div class="col-md-7">
								<input type="text" class="form-control input-sm"
									ng-model="claimType.claimTypeName" disabled="disabled" />
							</div>
						</div>
					</div>
				</div>

				<div class="row">
					<div class="col-md-6">
						<div class="form-group">
							<label class="col-md-5 control-label">Status</label>
							<div class="col-md-7">
								<div class="checkbox">
									<label class="i-checks">
										<input type="checkbox" disabled="disabled" ng-model="claimType.status" />
										<i></i>
									</label>
								</div>
							</div>
						</div>
					</div>
					<div class="col-md-6">
						<div class="form-group">
							<label class="col-md-5 control-label">Created By</label>
							<div class="col-md-7">
								<input type="text" class="form-control input-sm"
									ng-model="claimType.createdby" disabled="disabled" />
							</div>
						</div>
					</div>
				</div>
			</div>

			<div class="form-actions">
				<div class="row">
					<div class="col-md-12 text-center" style="margin-bottom:15px;">
						<button class="btn btn-danger" ng-click="cancel()" type="button">
							<i class="fa fa-close"></i> Back
						</button>
					</div>
				</div>
			</div>
		</form>
	</div>
</div>
