<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style>

</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form name="commercialInvoiceForm" method="post"
				class="form-horizontal" novalidate>
				<div class="row pl2pc pr10pc">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-md-4">
							<div class="form-group">
								<label class="col-md-5 control-label"> Year </label>
								<div class="col-md-7">
									<select class="form-control input-sm"
										data-ng-model="commercialInvoice.finYear"
										data-ng-options="yr.id as yr.text for yr in finYearList" data-ng-change="getCommercialInvList(commercialInvoice.finYear)"
										name="FinYear" friendly-name="FinYear" validation="required">
									</select>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Company</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm" name="company"
										data-ng-model="commercialInvoice.company"
										friendly-name="company" validation="required" />
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Details</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										friendly-name="Details" name="Details"
										data-ng-model="commercialInvoice.details"
										validation="required">
								</div>
							</div>
						</div>
						<div class="col-md-4">

							<div class="form-group">
								<label class="col-md-5 control-label">Invoice No</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm "
										friendly-name="Invoice No" name="invoiceNo"
										data-ng-model="commercialInvoice.invoiceNo"
										validation="required">
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Amount</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm text-right"
										friendly-name="Amount" name="amount"
										data-ng-model="commercialInvoice.amount" validation="required"  data-ng-pattern-restrict="^\d+(?:\.\d{0,2})?$">
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label">Section</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm "
										friendly-name="Section" name="Section"
										data-ng-model="commercialInvoice.section"
										validation="required">
								</div>
							</div>


						</div>
						<div class="col-md-4">
							<div class="form-group">
								<label class="col-md-5 control-label">Vessel / Marsa
									Company</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm "
										friendly-name="Vessel / Marsa Company" name="vessel"
										data-ng-model="commercialInvoice.vessel" validation="required">
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label"> Date Received</label>
								<div class="col-md-7">
									<ng-bs3-datepicker
										data-ng-model="commercialInvoice.dateReceived" 
										friendly-name="Date Received" name="dateReceived" validation="required"
										/>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Remarks</label>
								<div class="col-md-7">
									<textarea rows="5" cols="5" class="form-control input-sm"
										data-ng-model="commercialInvoice.remarks" name="remarks"
										friendly-name="Remarks" validation="required"></textarea>
								</div>
							</div>
						</div>
					</div>
					<!-- /col-sm-12, col-md-12, col-lg-12 -->
				</div>
				<!-- /row -->
				<div class="form-actions">
					<div class="row">
						<div class="row text-center">
							<button data-ng-if="!isUpdate" class="btn btn-success"
								type="button"
								data-ng-click="save(commercialInvoiceForm,commercialInvoice)">
								<i class="fa fa-save"></i> Save
							</button>
							<button data-ng-if="isUpdate" class="btn btn-success"
								type="button"
								data-ng-click="update(commercialInvoiceForm,commercialInvoice)">
								<i class="fa fa-save"></i> Update
							</button>
							<button id="exportXl" class="btn btn-primary"
							data-ng-click="exportCommercialReport()"
							type="button">
							<i class="fa fa-print"></i> Export
							</button>
							<button class="btn btn-danger" type="reset"
								data-ng-click="cancel()">
								<i class="fa fa-undo"></i> Clear
							</button>
						</div>
					</div>
				</div>
			</form>
			<div class="table-responsive " style="border: 0px solid red"
				data-st-table="displayedCollection" data-st-safe-src="rowCollection">
				<table
					class="table table-striped b-t b-light table-hover dataTable no-footer"
					style="border: 0px solid Red">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="sorting width_10" data-st-sort="dateReceived1">Date Received</th>
							<th class="sorting width_8" data-st-sort="invoiceNo">Invoice No</th>
							<th class="sorting width_8" data-st-sort="amount">Amount</th>
							<th class="sorting width_12" data-st-sort="company">Company</th>
							<th class="sorting width_12" data-st-sort="vessel">Vessel / Marsa Ocean Company</th>
							<th class="sorting width_15" data-st-sort="details">Details</th>
							<th class="sorting width_15" data-st-sort="section">Section</th>
							<th class="sorting width_15" data-st-sort="remarks">Remarks</th>
							<th class="width_5">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							data-ng-repeat="objItem in displayedCollection">
							<td class="width_8" data-ng-bind="objItem.dateReceived"></td>
							<td class="width_8" data-ng-bind="objItem.invoiceNo"></td>
							<td class="width_5 text-right" data-ng-bind="objItem.amount"></td>
							<td class="width_8"  data-ng-bind="objItem.company"></td>
							<td class="width_12" data-ng-bind="objItem.vessel"></td>
							<td class="width_15" data-ng-bind="objItem.details"></td>
							<td class="width_10" data-ng-bind="objItem.section"></td>
							<td class="width_15" data-ng-bind="objItem.remarks"></td>
							<td class="td-actions width_5 text-left">
									<span> <i class="fa  fa-pencil text-success text"
										data-ng-click="editRow(objItem.ciNo)"></i>
									</span>
									<span> <i class="fa  fa-trash-o text-danger text"
										data-ng-click="deleteRow(objItem.ciNo)"></i>
									</span>
								</td>
						</tr>
					</tbody>
				</table>
			</div>
		</div>
	</div>
</div>