 <style>
.ngdialog.ngdialog-theme-plain .ngdialog-content {
	max-width: 50%;	
	position: center;	
	margin-top: 10%;
	margin-left: 20%;
}
.ngdialog-overlay{
z-index: -1;
}
.ngdialog{
 z-index: 999 !important;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">	
		<div class="panel panel-default panel-default-form ">
			<%@include file="/views/layout/panel-header-form.jsp"%>
		</div>
		<div class="panel-body">
			<form class="form-horizontal"
				name="deprecationAppreciationMethodForm" method="post" novalidate>
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<fieldset>
							<div class="col-sm-6 col-md-6 col-lg-6">
								<div class="form-group"
									ng-init="depreciationMethod.valuationType='A'">
									<label class="col-md-5 control-label">Valuation Type<span
										style="color: red;">*</span></label>
									<div class="radio radio-inline">
										<label class="i-checks"> <input 
											type="radio" class="" name="valuationType"
											ng-click="setComputationMethod()" value="A"
											id="valuationTypeId"
											ng-model="depreciationMethod.valuationType"
											validation="required" friendly-name="Valuation type">
											<i></i> Appreciation
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input 
											type="radio" class="" name="valuationType"
											ng-click="setComputationMethod()" value="D"
											id="valuationTypeId"
											ng-model="depreciationMethod.valuationType"
											validation="required" friendly-name="Valuation type">
											<i></i> Depreciation
										</label>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-5 control-label">Computation Method<span
										style="color: red;">*</span></label>
									<div class="col-md-6">
										<select class="form-control journalVoucher-textBox"
											ng-model="depreciationMethod.computationMethodId"
											name="computationMethodId"
											data-message-id="Computation Method" id="computationMethodId"
											validation="required" friendly-name="Computation method"
											ng-options="d.id as d.computationMethod for d in computationMethodList">
											<option value="" selected="selected">Select</option>
										</select>
									</div>
								</div>
								<div class="form-group" id="depFactor">
									<!-- id="depFactor" style = "display: none" -->
									<label class="col-md-5 control-label"
										ng-if="depreciationMethod.valuationType=='D'">Degressive Factor<span
										style="color: red;">*</span>
									</label> <label class="col-md-5 control-label"
										ng-if="depreciationMethod.valuationType=='A'">Aggressive Factor<span
										style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<input type="number" class="form-control input-sm text-right"
											name="Degressive Factor"
											data-ng-model="depreciationMethod.aggressiveFactor" min=0
											max=100 validation="max:100|numeric|required"
											friendly-name="Factor">
									</div>
									%
								</div>

							</div>
							<div class="col-sm-6 col-md-6 col-lg-6">
								<div class="form-group">
									<label class="col-md-5 control-label">Method<span
										style="color: red;">*</span></label>
									<div class="col-md-6 inputGroupContainer">
										<select class="form-control journalVoucher-textBox"
											ng-model="depreciationMethod.methodId" id="methodId"
											name="methodId" data-message-id="methodId"
											ng-options="d.id as d.method for d in methodsList"
											validation="required" friendly-name="Method">
											<option value="" selected="selected">Select</option>
										</select>
									</div>
								</div>
								<div class="form-group" id="methodNoDepric"
									ng-if="(depreciationMethod.methodId=='159' && depreciationMethod.valuationType=='D') || (depreciationMethod.methodId=='157' && depreciationMethod.valuationType=='A')">
									<label class="col-md-5 control-label"
										ng-if="depreciationMethod.methodId=='159'  && depreciationMethod.valuationType=='D'">
										No of Valuation<span
										style="color: red;">*</span>
									</label> <label class="col-md-5 control-label"
										ng-if="depreciationMethod.methodId=='157'  && depreciationMethod.valuationType=='A'">
										No of Valuation<span
										style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm text-right"
											name="no of val" id="noofDep" ng-pattern-restrict="^[0-9.]*$"
											data-ng-model="depreciationMethod.noOfDepreciation"
											validation="numeric|required" friendly-name="No of Valuation">
									</div>
								</div>

								<div class="form-group" id="periodLen"
									ng-if="depreciationMethod.methodId=='157' || depreciationMethod.methodId=='159'">
									<label class="col-md-5 control-label"> Period Length<span
										style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm text-right"
											name="Name" ng-pattern-restrict="^[0-9.]*$"
											data-ng-model="depreciationMethod.periodLength"
											validation="numeric|required" friendly-name="Period Length">
										(In months)
									</div>
								</div>
								<div class="form-group" id="depricEndingDate"
									ng-if="depreciationMethod.methodId=='158' || depreciationMethod.methodId=='160'">
									<label class="col-md-5 control-label">Ending Date<span
										style="color: red;">*</span></label>
									<div class="col-md-6">
										<ng-bs3-datepicker data-ng-model="depreciationMethod.endingDate" id="date"
											name="date" form-name="toForm" friendly-name="date"
											validation="required" />								
										
									</div>
								</div>
							</div>
						</fieldset>
					</div>
				</div>
				<br>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" type="button"
								data-ng-click="validateDepreciation(deprecationAppreciationMethodForm,depreciationMethod)"
								data-ng-if="!isEditDepreciation">
								<i class="fa fa-save"></i>
								Save
							</button>
							<button class="btn btn-success" type="button"
								data-ng-click="updateDepreciation(deprecationAppreciationMethodForm,depreciationMethod)"
								data-ng-if="isEditDepreciation == true">
								<i class="fa fa-save"></i>
								Update
							</button>
							<button class="btn btn-danger" type="button"
								data-ng-click="cancelDepreciationAppreciation();">
								<i class="fa fa-close"></i>
								Cancel
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>

