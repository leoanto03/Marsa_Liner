<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>

		<form name="vivForm" class="form-horizontal" novalidate>
			<div class="panel-body">
				<div class="row">
					<div class="col-md-6">
						<div class="form-group">
							<label class="col-md-5 control-label">Code</label>
							<div class="col-md-7">
								<input type="text" class="form-control input-sm" ng-model="viv.vivCode" disabled="disabled" />
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-5 control-label">Vessel</label>
							<div class="col-md-7">
								<input type="text" class="form-control input-sm" ng-model="viv.vesselName" disabled="disabled" />
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-5 control-label">H&amp;M Amount (USD)</label>
							<div class="col-md-7">
								<input type="number" class="form-control input-sm text-right" ng-model="viv.hnmValue" disabled="disabled" />
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-5 control-label">IV Amount (USD)</label>
							<div class="col-md-7">
								<input type="number" class="form-control input-sm text-right" ng-model="viv.ivValue" disabled="disabled" />
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-5 control-label">TIV (USD)</label>
							<div class="col-md-7">
								<input type="number" class="form-control input-sm text-right" ng-model="viv.tiv" disabled="disabled" />
							</div>
						</div>
					</div>

					<div class="col-md-6">
						<div class="form-group">
							<label class="col-md-5 control-label">Status</label>
							<div class="col-md-7">
								<div class="checkbox">
									<label class="i-checks">
										<input type="checkbox" ng-model="viv.status" disabled="disabled" />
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
						<button class="btn btn-danger" ng-click="cancel()" type="button">
							<i class="fa fa-close"></i> Back
						</button>
					</div>
				</div>
			</div>
		</form>
	</div>
</div>
