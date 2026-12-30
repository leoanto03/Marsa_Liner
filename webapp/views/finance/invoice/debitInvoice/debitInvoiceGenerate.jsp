<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
.table>tbody>tr>td, .table>tfoot>tr>td {
	padding: 4px 12px;
	font-size: 14px;
	vertical-align: middle;
}

.table>thead>tr>th {
	padding: 0px 14px 0px 14px;
	font-size: 12px;
}
/*  .tempColor>th {
  background: #4caf50 !important;
}	 */
.tempColor>th {
	padding: 0px 14px 0px 14px !important;
	font-size: 12px !important;
	background: #42a5f5 !important;
	vertical-align: bottom !important;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Finance</a></li>
				<li><a x-ui-sref="app.operations.loading">Invoice</a></li>
				<li><a x-ui-sref="app.operations.loading.loadingsummary">Debit
						For Invoice</a></li>
			</ol>
		</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="wrapper-md">
			<div class="panel panel-default panel-default-form">
				<div class="panel-body">
					<form name="summaryObjensesForm" class="form-horizontal">
						<div class="row">
							<div class="col-xs-4 col-md-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-4 control-label">Vessel</label>
										<div class="col-md-7">
											<selectivity list="defaultvesselist"
												property="debitInv.vessel" id="vesselId"></selectivity>

										</div>
									</div>
								</fieldset>
							</div>
							<div class="col-xs-4 col-md-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-4 control-label">Voyage</label>
										<div class="col-md-7">
											<selectivity list="voyageList" property="debitInv.voyage"
												name="voyage" data-ng-model="debitInv.voyage"
												object="voyage"></selectivity>
										</div>

									</div>
								</fieldset>
							</div>
							<div class="col-xs-4 col-md-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-4 control-label">Customer</label>
										<div class="col-md-7">
											<selectivity list="mloList" property="debitInv.mloCode"
												name="mlo"></selectivity>
										</div>
									</div>
								</fieldset>
							</div>
						</div>
						<div class="row">
							<div class="col-xs-4 col-md-4">
								<fieldset>
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-4">From
											Date </label>
										<div class="col-md-7">
											<ng-bs3-datepicker data-ng-model="debitInv.validFrom"
												date-format="DD/MM/YYYY" id="sch_start_date" />
										</div>
									</div>
								</fieldset>
							</div>
							<div class="col-xs-4 col-md-4">
								<fieldset>
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-4">To
											Date </label>
										<div class="col-md-7">
											<ng-bs3-datepicker data-ng-model="debitInv.validTill"
												date-format="DD/MM/YYYY" id="sch_start_date" />
										</div>
									</div>
								</fieldset>
							</div>
							<div class="col-xs-4 col-md-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-4 control-label">Debit Quotation
											No.</label>
										<div class="col-md-7">
											<selectivity list="quoteList" property="debitInv.quotationNo"
												name="quoteNo"></selectivity>
										</div>
									</div>
								</fieldset>
							</div>
						</div>
					</form>
					<div class="form-actions">
						<div class="row">
							<div class="col-md-12 ">
								<security:authorize access="hasRole('${form_code}_${search}')">
									<button class="btn btn-success" type="button"
										ng-click="getInvoiceList()">
										<i class="fa fa-search"> </i> Get Invoice
									</button>
								</security:authorize>
								<security:authorize access="hasRole('${form_code}_${search}')">
									<button id="exportDtlxl" class="btn btn-primary"
										data-ng-click="viewDnList();" type="button">
										<i class="fa fa-search"></i> View
									</button>
								</security:authorize>
							</div>
						</div>
					</div>
				</div>
				<div class="panel-body">
					<div class="wrapper-md">
						<div class="panel panel-default panel-default-list"
							st-table="displayedCollection" st-safe-src="rowCollection">
							<div class="panel-body padding-0">
								<div class="table-responsive ">
									<br>
									<table
										class="table table-striped table-hover dataTable no-footer">
										<thead class="dataTables-Main-Head">
											<tr>
												<th class="width_1 text-center">Select</th>
												<th class="width_7 text-center">Invoice No</th>
												<th class="width_7 text-center">Vessel</th>
												<th class="width_7 text-center">Voyage</th>
												<th class="width_7 text-center">MLO</th>
												<th class="width_7 text-center">POL</th>
												<th class="width_7 text-center">POD</th>
												<th class="width_7 text-center">Payer</th>
												<th class="width_7 text-center">Invoice Dt</th>
												<th class="width_7 text-center">Invoice Amount</th>
											</tr>
										</thead>
										<tbody class="dataTables-Main-Body"
											data-ng-class="$index % 2 == 0? 'even' : 'odd'"
											data-ng-repeat="obj in displayedCollection">
											<tr>
												<td class="width_1 text-center"><label
													class="i-checks m-b-none"> <input type="checkbox"
														name="selectedTypes[]" ng-model="obj.select">
														<i></i>
												</label></td>
												<td class="text-center">{{obj.invoiceNo}}</td>
												<td class="sorting ">{{obj.vessel}}</td>
												<td class="w-s-no">{{obj.voyage}}</td>
												<td class="w-s-no">{{obj.customer}}</td>
												<td class="w-s-no">{{obj.pol}}</td>
												<td class="w-s-no">{{obj.pod}}</td>
												<td class="sorting ">{{obj.payerName}}</td>
												<td class="sorting ">{{obj.invoiceDate}}</td>
												<td class="sorting ">{{obj.usdamount | number:2}}</td>
											</tr>
										</tbody>
									</table>
								</div>
								<footer class="panel-footer panel-footer-list">
									<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
								</footer>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>
</div>
