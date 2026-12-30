<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
	</div>
	<div class="panel body">
		<form class="form-horizontal" name="dfPendinginvoiceGenerateForm" role="form"
			novalidate>
			<div class="row book-widget-row">
				<br />
				<div class="col-sm-12 col-md-5 ol-lg-4">
					<fieldset>
						<div class="form-group form-group-label-left">
							<label class="col-md-4 col-md-offset-1 control-label ">Vessel</label>
							<div class="col-md-6">
								<selectivity list="vesselList"
									property="invoiceGenerateData.vessel" id="vessel_code"></selectivity>
							</div>
						</div>
						<div class="form-group form-group-label-left">
							<label class="col-md-4 col-md-offset-1 control-label ">Voyage</label>
							<div class="col-md-6">
								<div id="voyage_select"
									class="selectivity-input example-input selectivity-slot voyage_sel">
									<selectivity list="voyageList"
										property="invoiceGenerateData.voyage" id="voyage_id"></selectivity>
								</div>
							</div>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12 col-md-5 ol-lg-4">
					<fieldset>
						<div class="form-group form-group-label-left">
							<label class="col-md-4 col-md-offset-1 control-label ">Supplier</label>
							<div class="col-md-6">
								<selectivity list="customerList"
									property="invoiceGenerateData.customer" id="mlo_short_name"></selectivity>
							</div>
						</div>
						<div class="form-group form-group-label-left">
							<label class="col-md-4 col-md-offset-1 control-label ">Status</label>
							<div class="col-md-6">

								<selectivity list="statusList"
									property="invoiceGenerateData.status" id="status"
									data-ng-model="invoiceGenerateData.status" name="status"
									friendly-name="status"> </selectivity>

							</div>
						</div>
					</fieldset>
				</div>
			</div>
				
				   <div class="form-actions">
			    <div class="row">
			     <div class="col-md-12">
			     <button class="btn btn-success" type="submit" ng-click="viewFilter(invoiceGenerateData)">View</button>
			      <button class="btn btn-info" type="button"  ng-click="reset()"> <i class="fa fa-undo"></i> Reset </button>
			     </div>
			    </div>
			   </div>
				<div class="panel panel-default panel-default-list"
					st-table="displayedCollection" st-safe-src="rowCollection">
					<div
						class="panel-heading panel-heading-list padding-right-0 padding-left-0 float-left font-bold">
						<%-- <%@include file="/views/layout/panel-header.jsp"%> --%>
					</div>
					<div class="panel-body float-left padding-0">
						<div class="table-responsive ">
							<table id="dt_basic"
								class="table table-striped table-bordered table-hover dataTable no-footer">
								<thead class="dataTables-Main-Head">
									<tr>
										<th class="width_1"></th>
										<th class="sorting width_10" st-sort="voyage">Voyage</th>
										<th class="sorting width_8" st-sort="customer">Customer</th>
										<th class="sorting width_10" st-sort="quotationNo">Quotation</th>
										<th class="sorting width_8" st-sort="type">Type</th>
										<th class="sorting width_8" st-sort="bcAmount">Amount</th>
										<th class="sorting width_8" st-sort="invoiceNo">Reference Number</th>
										<th class="sorting width_8" st-sort="status">Status</th>
										<th class="sorting width_8">Action</th>

									</tr>

								</thead>
								<tbody>
									<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
										ng-repeat="($index,objTranslationItem) in displayedCollection">
										<td class="width_1 text-center">
<!-- 										<label -->
<!-- 											class="i-checks m-b-none"> <input type="checkbox" -->
<!-- 												name="selectedTypes[]" ng-model="objTranslationItem.check"> -->
<!-- 												<i></i> -->
<!-- 										</label> -->
										</td>
										<td class="width_6" ng-bind="objTranslationItem.voyage"></td>
										<td class="width_6" ng-bind="objTranslationItem.supplier"></td>
										<td class="width_10"><a
											href="#/deadFreightQuotation/view/{{objTranslationItem.quotation}}"
											target="_blank"> <span
												tooltip="{{objTranslationItem.supplier}}"
												class="tool-tip-span">{{objTranslationItem.quotation}}</span>
										</a></td>
										<td class="width_6" ng-bind="objTranslationItem.showType"></td>
										<td class="width_8" ng-bind="objTranslationItem.inv_amount"></td>
										<td class="width_8" ng-bind="objTranslationItem.invoice"></td>
										<td class="width_8" ng-bind="objTranslationItem.status"></td>
										<td class="width_8"><button class="btn btn-primary" ng-if = "objTranslationItem.status == 'Pending'"
												type="submit" ng-click="generatePIA(objTranslationItem)">Modify</button></td>
									</tr>
								</tbody>
							</table>
						</div>
						<footer class="panel-footer panel-footer-list">
							<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
						</footer>
					</div>
				</div>
				<div class="form-actions">
    <!-- <div class="row">
     <div class="col-md-12" style="margin-top: 1%;">
      <button class="btn btn-success" type="submit" ng-click="generateInvoice()">Generate Invoice</button>
     </div>
    </div> -->
   </div>
		</form>
	</div>
</div>