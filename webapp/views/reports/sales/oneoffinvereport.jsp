<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel panel-default panel-default-form">
			<!--  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb inline-block padding-left-10">
    <li>
     <a>Sales & Marketing</a>
    </li>
    <li>
     <a>Reports</a>
    </li>
    <li>
     <a x-ui-sref="app.operation.report">Voyage P & L</a>
    </li>
    
   </ol> -->
		</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="voyagePLForm" role="form"
				ng-submit="exportData(voyagePLForm,voyagePL)" novalidate>

				<div class="row book-widget-row">
					<div class="col-sm-10 col-md-5 col-lg-5">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label ">Vessel</label>
								<div class="col-md-7">
									<selectivity list="vesselList" property="voyagePL.vesselId"
										id="vesselId" object="vessel"></selectivity>
								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-10 col-md-5 col-lg-5">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label ">Voyage</label>
								<div class="col-md-7">
									<selectivity list="voyageList" property="voyagePL.voyageNo"
										id="voyageNo"></selectivity>
								</div>
							</div>

						</fieldset>
					</div>
				</div>

				<div class="form-actions">
					<div class="row">
						<div id="exportXl" class="col-md-12">
							<security:authorize access="hasRole('${form_code}_${export}')">


								<button id="exportXl" class="btn btn-primary"
									data-ng-click="exportData(vesselchar)" type="button">
									<i class="fa fa-print"></i> Export To Excel
								</button>
								<a id="oneoffinverpt" href="filePath/OneOffInvoiceReport.xlsx"
									download="OneOffInvoiceReport.xlsx"></a>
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
