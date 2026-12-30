<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form name="legalAgreementFormView" class="form-horizontal" novalidate>
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<fieldset>
							<div class="form-group">
								<label class="col-md-3 control-label text-right">Agent :</label>
								<label class="col-md-3 control-label text-left">{{legal.agentName}}</label>
								
								<label class="col-md-3 control-label text-right">Terminal :</label>
								<label class="col-md-3 control-label text-left">{{legal.terminalName}}</label>
							</div>
						</fieldset>
					</div>

					<div class="col-sm-12 col-md-12 col-lg-12">
						<fieldset>
							<div class="form-group">
								<label class="col-md-3 control-label text-right">Valid From :</label>
								<label class="col-md-3 control-label text-left">{{legal.validFrom}}</label>
								
								<label class="col-md-3 control-label text-right">Valid Till :</label>
								<label class="col-md-3 control-label text-left">{{legal.validTill}}</label>
							</div>
						</fieldset>
					</div>

					<div class="col-sm-12 col-md-12 col-lg-12">
						<br>
						<div class="panel panel-default" style="padding:20px; border-radius:10px; border:1px solid #dcdcdc;">
							<div class="col-sm-12 col-md-12 col-lg-12">
								<fieldset>
									<div class="form-group" style="font-weight:bold;">
										<label class="col-md-1 control-label text-left">Select</label>
										<label class="col-md-1 control-label text-left">S.No</label>
										<label class="col-md-2 control-label text-left">Container Type</label>
										<label class="col-md-2 control-label text-left">Claim Type</label>
										<label class="col-md-2 control-label text-left">Currency</label>
										<label class="col-md-2 control-label text-left">Free Days</label>
										<label class="col-md-2 control-label text-left">Rates</label>
									</div>
								</fieldset>
							</div>
							<div class="col-sm-12 col-md-12 col-lg-12"><hr></div>
							
							<div class="col-sm-12 col-md-12 col-lg-12" ng-repeat="(trIndex,row) in legal.detailList track by trIndex">
								<fieldset>
									<div class="form-group">
										<div class="col-md-1">
											<input type="checkbox" ng-model="row.select" disabled>
										</div>
										<div class="col-md-1">
											<label class="col-md-1 control-label text-left">{{$index + 1}}</label>
										</div>
										<div class="col-md-2">
											<selectivity list="containerTypeList" property="row.containerType" id="containerType{{trIndex}}" ng-model="row.containerType" disabled="true"></selectivity>
										</div>
										<div class="col-md-2">
											<selectivity list="claimTypeList" property="row.claimType" id="claimType{{trIndex}}" ng-model="row.claimType" disabled="true"></selectivity>
										</div>
										<div class="col-md-2">
											<selectivity list="currencyList" property="row.currency" id="currency{{trIndex}}" ng-model="row.currency" disabled="true"></selectivity>
										</div>
										<div class="col-md-2">
											<input type="number" class="form-control input-sm" property="row.freeDays" ng-model="row.freeDays" id="freeDays{{trIndex}}" disabled="true">
										</div>
										<div class="col-md-2">
											<input type="number" class="form-control input-sm" property="row.rate" ng-model="row.rate" id="rate{{trIndex}}" disabled="true">
										</div>
									</div>
								</fieldset>
							</div>
							<div class="form-group" style="margin-top:15px;"></div>
						</div>
					</div>
				</div>

				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-danger" ng-click="cancel()" type="button">
								<i class="fa fa-close"></i> Back
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>