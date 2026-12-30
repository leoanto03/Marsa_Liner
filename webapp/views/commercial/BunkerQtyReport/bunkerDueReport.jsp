<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Commercial</a></li>
				<li><a>Bunker</a></li>
				<li><a x-ui-sref="app.operation.report">Bunker Due</a></li>

			</ol>
		</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="bunkerDueForm" role="form"
				ng-submit="exportData(bunkerDueForm,bunkerDue)" novalidate>
			<div class="row">
				<div class="col-sm-12 col-md-12 col-lg-12">			         	
					<fieldset>

						<div class="col-sm-4 col-md-4 col-lg-4">
							<div class="form-group">
							<label class="control-label col-md-5"> Company </label>
							<div class="col-md-7">
								<selectivity list="companyList" property="bunkerDue.company"
									id="company" object="company"></selectivity>
							</div>
							</div>
						</div>

						<div class="col-sm-4 col-md-4 col-lg-4">
						<div class="form-group">
							<label class="control-label col-md-5"> Year </label>
							<div class="col-md-7">
								<selectivity list="yearList" property="bunkerDue.year"
									id="year" object="year"></selectivity>
							</div>
							</div>
						</div>


						<div class="col-sm-4 col-md-4 col-lg-4">
						<div class="form-group">
							<label class="control-label col-md-5"> Month </label>
							<div class="col-md-7">
								<selectivity list="monthList" property="bunkerDue.month"
									id="month" object="month"></selectivity>
							</div>
						</div>
						</div>
					</fieldset>
				</div>
			</div>
<div></div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
						<button id="exportXl" type="button" class="btn btn-primary btn-m"
								ng-click="exportData1(bunkerDue)">Export Bunker Report</button>
						
							<button id="exportXl" type="button" class="btn btn-primary btn-m"
								ng-click="exportData(bunkerDue)">Export To Excel</button>
								
							<button id="exportXl" type="button" class="btn btn-primary btn-m"
								ng-click="exportDataForPaidSupplied(bunkerDue)">Paid & Supplied</button>
							<a id="tbExcelExport" style="display: none"
								href={{bunkerDue.filePath}} download={{bunkerDue.fileName}}></a>

							<button class="btn btn-success" type="button"
								ng-click="sendmail(bunkerDue)">
								<i class="fa fa-mail"></i> Send Mail
							</button>
							<button class="btn btn-danger" type="reset" id="reset"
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
