<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-2 col-lg-2">
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label  vessel-text">Valid
									From </label>
								<div class="col-md-7">
									<ng-bs3-datepicker data-ng-model="invoicedelayRep.fromDate"
										id="fromDate" />
								</div>
							</div>
						</fieldset>
					</div>

					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label  vessel-text">Valid
									Till </label>
								<div class="col-md-7">
									<ng-bs3-datepicker data-ng-model="invoicedelayRep.toDate"
										id="fromDate" />
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-2 col-lg-2">
					</div>
				</div>
				<div class="row text-center" style="margin-top: 20px;">
					<div class="row">
						<div class="col-md-15 ">
							<security:authorize access="hasRole('${form_code}_${export}')">
								<button class="btn btn-success" type="button"
									ng-click="excelexport(invoicedelayRep)">
									<i class="fa fa-upload"></i> Excel Export
								</button>
								<a id="invoiceDealyRpt" href="filePath/InvoiceDelayReport.xlsx"
									download="InvoiceDelayReport.xlsx"></a>
							</security:authorize>
							<button class="btn btn-info" type="reset" id="reset"
								data-ng-click="resetAll()">
								<i class="fa fa-undo"></i> Reset
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
