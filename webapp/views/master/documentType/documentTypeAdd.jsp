<style>
/* New Project Custom Styles */
.ui-select-bootstrap .pull-left {
	float: left !important;
}

.book-widget-row {
	margin: auto;
	padding-top: 20px;
}

/* Checkbox alignment fix */
.mt-checkbox {
	margin-top: 10px;
}

/* Responsive layout */
@media (max-width: 768px) {
  .col-md-4, .col-md-2 {
    margin-bottom: 15px;
  }
}
</style>

<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md"> <!-- NEW: MARSALINER Wrapper -->
	<div class="panel panel-default panel-default-form">
		
		<!-- NEW: Updated Header Path for Form -->
		<%@include file="/views/layout/panel-header-form.jsp"%>
		
		<div class="panel-body">
			<form name="legalAgreementForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					
					<!-- First Row: Claim Type & Document Type -->
					<div class="col-sm-12">
						<div class="form-group">
							<label class="col-md-2 control-label">Claim Type <span style="color: red">*</span></label>
							<div class="col-md-4">
								<selectivity list="claimTypeList" ng-model="legal.claimType"
									property="legal.claimType" id="claimType" name="claimType" 
									form-name="legalAgreementForm" friendly-name="Claim Type"
									validation="required"></selectivity>
							</div>
							
							<label class="col-md-2 control-label">Document Type <span style="color: red">*</span></label>
							<div class="col-md-4">
								<selectivity list="documentTypeList" ng-model="legal.documentType"
									property="legal.documentType" id="documentType" name="documentType" 
									form-name="legalAgreementForm" friendly-name="Document Type"
									validation="required"></selectivity>
							</div>
						</div>
					</div>
					
					<!-- Second Row: Mandatory Checkbox -->
					<div class="col-sm-12">
						<div class="form-group">
							<label class="col-md-2 control-label">Mandatory</label>
							<div class="col-md-4">
								<div class="checkbox mt-checkbox">
									<label class="i-checks">
										<input type="checkbox" ng-model="legal.isMandatory" id="isMandatory">
										<i></i>
									</label>
								</div>
							</div>
						</div>
					</div>
				</div>

				<!-- Button Actions Section -->
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12 text-center">
							<button class="btn btn-success" type="button" 
								ng-click="save(legalAgreementForm, legal)" ng-if="!isEdit">
								<i class="fa fa-save"></i> Save
							</button>
							
							<button class="btn btn-success" type="button" 
								ng-click="update(legalAgreementForm, legal)" ng-if="isEdit">
								<i class="fa fa-save"></i> Update
							</button>
							
							<button class="btn btn-danger" ng-click="cancel()"
												type="button">
												<i class="fa fa-close"></i> Back
						   </button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>