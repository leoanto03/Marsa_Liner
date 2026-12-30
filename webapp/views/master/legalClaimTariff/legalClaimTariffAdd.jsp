<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form name="legalAgreementForm" class="form-horizontal" novalidate>
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<fieldset>
							<div class="col-sm-6 col-md-6 col-lg-6">
								<div class="form-group">
									<label class="col-md-4 control-label">Agent <span style="color: red">*</span></label>
									<div class="col-md-6 inputGroupContainer">
										<selectivity list="agentList" ng-model="legal.agent"
											property="legal.agent" id="agent" name="agent" validation="required"
											form-name="legalAgreementForm" friendly-name="Agent"></selectivity>
									</div>
								</div>
								
								<div class="form-group">
									<label class="col-md-4 control-label">Valid From <span style="color: red">*</span></label>
									<div class="col-md-6 inputGroupContainer">
										<ng-bs3-datepicker data-ng-model="legal.validFrom"
											id="validFrom" name="validFrom" date-format="DD/MM/YYYY" validation="required" form-name="legalAgreementForm"
											friendly-name="Valid From" title="{{legal.validFrom}}" />
									</div>
								</div>
							</div>
							
							<div class="col-sm-6 col-md-6 col-lg-6">
								<div class="form-group">
									<label class="col-md-4 control-label">Terminal <span style="color: red">*</span></label>
									<div class="col-md-6 inputGroupContainer">
										<selectivity list="terminalList" ng-model="legal.terminal"
											property="legal.terminal" id="terminal" name="terminal" validation="required"
											form-name="legalAgreementForm" friendly-name="Terminal"></selectivity>
									</div>
								</div>
								
								<div class="form-group">
									<label class="col-md-4 control-label">Valid Till <span style="color: red">*</span></label>
									<div class="col-md-6 inputGroupContainer">
										<ng-bs3-datepicker data-ng-model="legal.validTill"
											id="validTill" name="validTill" date-format="DD/MM/YYYY" validation="required" form-name="legalAgreementForm"
											friendly-name="Valid Till" title="{{legal.validTill}}" />
									</div>
								</div>
							</div>
						</fieldset>
					</div>

					<div class="col-sm-12 col-md-12 col-lg-12">
						<br>
						<div class="panel panel-default" style="padding:20px; border-radius:10px; border:1px solid #dcdcdc;">
							<div class="col-sm-12 col-md-12 col-lg-12">
								<fieldset>
									<div class="form-group" style="font-weight: bold;">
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
											<input type="checkbox" ng-model="row.select">
										</div>
										<div class="col-md-1">
											<label class="col-md-1 control-label text-left">{{$index + 1}}</label>
										</div>
										<div class="col-md-2">
											<selectivity list="containerTypeList" property="row.containerType" id="containerType{{trIndex}}" ng-model="row.containerType"></selectivity>
										</div>
										<div class="col-md-2">
											<selectivity list="claimTypeList" property="row.claimType" id="claimType{{trIndex}}" ng-model="row.claimType"></selectivity>
										</div>
										<div class="col-md-2">
											<selectivity list="currencyList" property="row.currency" id="currency{{trIndex}}" ng-model="row.currency"></selectivity>
										</div>
										<div class="col-md-2">
											<input type="text" class="form-control input-sm" property="row.freeDays" ng-model="row.freeDays" id="freeDays{{trIndex}}" name="freeDays{{trIndex}}" ng-pattern-restrict="^[0-9]*$">
										</div>
										<div class="col-md-2">
											<input type="text" class="form-control input-sm" property="row.rate" ng-model="row.rate" id="rate{{trIndex}}" name="rate{{trIndex}}" ng-pattern-restrict="^\d+(?:\.\d{0,4})?$">
										</div>
									</div>
								</fieldset>
							</div>
							
							<div class="col-sm-12 col-md-12 col-lg-12">
								<div class="col-sm-10"></div>
								<div class="col-sm-2 text-right">
									<button ng-click="addRow()" class="btn btn-sm btn-info" tooltip="Add Row" type="button">
										<i class="fa fa-plus"></i>
									</button>
									<button ng-click="removeRow()" class="btn btn-sm btn-danger" type="button" tooltip="Delete">
										<i class="fa fa-trash-o"></i>
									</button>
								</div>
							</div>
							<div class="form-group" style="margin-top:15px;"></div>
						</div>
					</div>
				</div>

				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" type="button" ng-click="save(legalAgreementForm)" ng-if="!isEdit" id="save_btn">
								<i class="fa fa-save"></i> Save
							</button>
							<button class="btn btn-success" type="button" ng-click="update(legalAgreementForm)" ng-if="isEdit" id="update_btn">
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