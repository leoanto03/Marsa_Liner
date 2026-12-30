<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form name="quoteinvForm" class="form-horizontal" novalidate>


					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">Quotation No <span
											style="color: red;">*</span></label>
								<div class="col-md-7">
									<selectivity list="Quotationnolist" property="quoteinv.quoteno"
										id="quoteno" ng-model="quoteinv.quoteno" name="quoteno"
										friendly-name="type" form-name="quoteinvForm" validation="required"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>

					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">GeneralInvoice No<span
											style="color: red;">*</span></label>
								<div class="col-md-7">
									<selectivity list="generalinvoiceList"
										property="quoteinv.general" id="general"
										ng-model="quoteinv.general" name="general"
										friendly-name="Slot Operator" form-name="quoteinvForm" validation="required"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>			
				
				
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content">
							<div class="form-actions">
								<div class="row">
									
										<button class="btn btn-success" type="button""
											ng-click="saveForm()">
											<i class="fa fa-save"></i> Map
										</button>
										
										<button class="btn btn-sm btn-info" id="QuotationExport"
										ng-click="exportExcel()">
										<span class="fa fa-file-excel-o">Export Excel</span>
									</button>
										
									</div>
								</div>
							</div>
						</div>
					</div>
			</form>
		</div>
	</div>
	</div>
	