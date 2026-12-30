<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="msaPageFilteringForm">
				<div class="row" style="padding-right: 51px";>
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
									<label class="control-label col-md-5"> Company <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-7">
										<selectivity list="companyList"
											property="msaPageFiltering.companyCode"
											ng-model="msaPageFiltering.companyCode" id="companyCode"
											name="companyCode" object="tempDropDownObj"
											validation="required" friendly-name="Company"
											form-name="msaPageFilteringForm"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
									<label class="control-label col-md-5"> Agent Name <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-7">
										<selectivity list="supplierList"
											property="msaPageFiltering.supplierCode"
											ng-model="msaPageFiltering.supplierCode" id="supplierCode"
											name="supplierCode" object="tempDropDownObj"
											validation="required" friendly-name="Supplier"
											form-name="msaPageFilteringForm"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
									<label class="control-label col-md-5"> Year <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-5">
										<selectivity list="yearList" property="msaPageFiltering.year"
											ng-model="msaPageFiltering.year" id="year" name="year"
											object="tempDropDownObj" validation="required"
											friendly-name="year" form-name="msaPageFilteringForm"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>
					</div>
				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12 ">
							<button class="btn btn-success" type="button"
								ng-click="submit(msaPageFiltering)">Submit</button>
							<button class="btn btn-info" type="reset" class="btn btn-success"
								ng-click="formreset()">
								<i class="fa fa-undo"> </i>Reset
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>