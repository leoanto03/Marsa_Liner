<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<%--  <div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%> --%>
			<ol class="breadcrumb padding-left-0">
				<li><a>Invoice Audit</a></li>
				<li><a>Report</a></li>
				<li>List</li>
			</ol>
		</div>
		<div class="panel-body">
			<form class="form-horizontal">
				<div class="row">
					<div class="col-xs-4 col-md-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label">Voyage</label>
								<div class="col-md-7">
									<selectivity list="voyageList" property="excelMaster.voycode"
										id="voycode" ng-model="excelMaster.voycode" name="voycode"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-xs-4 col-md-4">
						<fieldset>
							<div class="form-group">
								<label for="inputPassword" class="control-label col-md-4">Service
								</label>
								<div class="col-md-7">
									<selectivity list="sectorList"
										property="excelMaster.serviceCode" id="serviceCode"
										ng-model="excelMaster.serviceCode" name="servicecode"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-xs-4 col-md-4">
						<fieldset>
							<div class="form-group">
								<label for="inputPassword" class="control-label col-md-4">Customer</label>
								<div class="col-md-7">
									<selectivity list="mloList" property="excelMaster.customerCode"
										id="customerCode" ng-model="excelMaster.customerCode"
										name="customerCode"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12 ">
							<div class="col-md-1 "></div>
							<button class="btn btn-info" type="button"
								class="btn btn-success" tooltip="Reset" ng-click="resetData()">
								<i class="fa fa-undo"></i> Reset
							</button>
							<security:authorize access="hasRole('${form_code}_${export}')">
								<button id="exportXl" type="button"
									class="btn btn-primary btn-m" ng-click="exportExcel()">Export
									To Excel</button>
								<a id="tbExcelExport" style="display: none"
									href="filePath/Inv_Audit_Rpt.xlsx" download="Inv_Audit_Rpt.xlsx"></a>
							</security:authorize>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
