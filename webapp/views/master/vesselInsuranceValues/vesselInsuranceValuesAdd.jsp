<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">

		<form name="vivForm" class="form-horizontal" novalidate>
			<div class="panel-body">
				<div class="row">

					<!-- Vessel -->
					<div class="col-md-6">
						<div class="form-group">
							<label class="col-md-5 control-label">Vessel<span style="color:red">*</span></label>
							<div class="col-md-7">
								<selectivity list="vesselList" ng-model="viv.vesselCode"
									property="viv.vesselCode" id="vesselCode" name="vesselCode"
									validation="required" friendly-name="Vessel"
									form-name="vivForm"></selectivity>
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
										<input type="checkbox" ng-model="viv.status" />
										<i></i>
									</label>
								</div>
							</div>
						</div>
					</div>
				</div>

				<hr/>
				<h5 style="margin-top:0;"><strong>Insurance Values</strong></h5>

				<div class="row">
					<div class="col-md-6">
						<div class="form-group">
							<label class="col-md-5 control-label">H&amp;M Amount (USD)<span style="color:red">*</span></label>
							<div class="col-md-7">
								<input type="number" class="form-control input-sm text-right"
									ng-model="viv.hnmValue" ng-change="recomputeTiv()"
									validation="required" form-name="vivForm" friendly-name="H&amp;M Amount" name="hnmValue" />
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-5 control-label">IV Amount (USD)</label>
							<div class="col-md-7">
								<input type="number" class="form-control input-sm text-right"
									ng-model="viv.ivValue" ng-change="recomputeTiv()" name="ivValue" />
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-5 control-label">TIV (USD)</label>
							<div class="col-md-7">
								<input type="number" class="form-control input-sm text-right"
									ng-model="viv.tiv" name="tiv" readonly
									title="Auto = H&amp;M Amount + IV Amount" />
							</div>
						</div>
					</div>
				</div>
			</div>

			<div class="form-actions">
				<div class="row">
					<div class="col-md-12 text-center" style="margin-bottom:15px;">
						<button class="btn btn-success" ng-if="!isEdit" ng-click="save(vivForm)">
							<i class="fa fa-save"></i> Save
						</button>
						<button class="btn btn-success" ng-if="isEdit" ng-click="update(vivForm)">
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
