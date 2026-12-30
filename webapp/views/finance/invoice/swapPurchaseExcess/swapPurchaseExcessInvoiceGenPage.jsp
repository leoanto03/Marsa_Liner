<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb padding-left-0">
				<li><a>Finance</a></li>
				<li><a x-ui-sref="app.finance.invoice">Invoice</a></li>
				<li><a
					x-ui-sref="app.finance.invoice.swapPurchaseExcessInvoiceGen">Swap
						Purchase Excess Invoice Generate</a></li>
			</ol>
		</div>
		<div class="panel body">
		<form class="form-horizontal" name="SwapPIA" role="form"
			novalidate>
		<div class="row book-widget-row" style="margin-left: -5%;display: flex;justify-content: center;padding-top: 2%;">
				<br />
				<div class="col-sm-12 col-md-5 ol-lg-4">
					<fieldset>
						<div class="form-group form-group-label-left">
							<label class="col-md-4 col-md-offset-1 control-label ">Swap Declaration</label>
							<div class="col-md-6">
								<selectivity list="swapdecList"
									property="invoiceGenerateData.swapDec" id="swapDec"></selectivity>
							</div>
						</div>
						<div class="form-group form-group-label-left">
							<label class="col-md-4 col-md-offset-1 control-label ">Partner</label>
							<div class="col-md-6">
									<selectivity list="supplierList"
										property="invoiceGenerateData.supplier" id="partners"></selectivity>
								
							</div>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12 col-md-5 ol-lg-4">
					<fieldset>
						<div class="form-group form-group-label-left">
							<label class="col-md-4 col-md-offset-1 control-label ">From Date</label>
							<div class="col-md-6">
<!-- 								<div class='input-group date datetimepick'> -->
											<ng-bs3-datepicker data-ng-model="invoiceGenerateData.fromdate"
												id="fromdate" name="fromdate" friendly-name="From date" />
											</span>
<!-- 										</div> -->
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
			     <button class="btn btn-success" type="button" data-ng-click="search();"><i class="fa fa-search"></i> Search</button>
				<button class="btn btn-success" type="submit" ng-click="exportExcel(invoiceGenerateData)">Excel Export</button>
			     <a id="excelExport1" style="display: none" ng-href={{invoiceGenerateData.filePath}} download={{invoiceGenerateData.fileName}}></a>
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
							<th class="sorting width_8" st-sort="swap" style="vertical-align: middle;text-align: center;">JV No.</th>
								<th class="sorting width_10" st-sort="swap" style="vertical-align: middle;text-align: center;">Swap
									Declaration</th>
								<th class="sorting width_8" st-sort="voyage" style="vertical-align: middle;text-align: center;">Voyage</th>
								<th class="sorting width_15" st-sort="supplier" style="vertical-align: middle;text-align: center;">Supplier</th>
								<th class="sorting width_10" st-sort="excAmt" style="vertical-align: middle;text-align: center;">Excess</th>
								<th class="sorting width_5" st-sort="type" style="vertical-align: middle;text-align: center;">Surcharge</th>
								<th class="sorting width_5" st-sort="bcAmount" style="vertical-align: middle;text-align: center;">Total Excess</th>
								<th class="sorting width_8" st-sort="invoiceNo" style="vertical-align: middle;text-align: center;">PIA No.</th>
								<th class="sorting width_8" st-sort="status" style="vertical-align: middle;text-align: center;">PIA Status</th>
								<th class="sorting width_10" st-sort="" style="vertical-align: middle;text-align: center;">PIA Allocation</th>
							</tr>

						</thead>
						<tbody>
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="($index,objTranslationItem) in displayedCollection" style="height: 42px">
								<td class="width_8" ng-bind="objTranslationItem.jvno" style="vertical-align: middle;text-align: center;"></td>
								<td class="width_10" ng-bind="objTranslationItem.swapDec" style="vertical-align: middle;text-align: center;"></td>
								<td class="width_8" ng-bind="objTranslationItem.voyage" style="vertical-align: middle;text-align: center;"></td>
								<td class="width_15" ng-bind="objTranslationItem.supplier" style="vertical-align: middle;text-align: center;"></td>
								<td class="width_5" ng-bind="objTranslationItem.excAmt" style="vertical-align: middle;text-align: center;"></td>
								<td class="width_5" ng-bind="objTranslationItem.surAmt" style="vertical-align: middle;text-align: center;"></td>
								<td class="width_5" ng-bind="objTranslationItem.totAmt" style="vertical-align: middle;text-align: center;"></td>
								<td class="width_8" ng-bind="objTranslationItem.invoiceNo" style="vertical-align: middle;text-align: center;"></td>
								<td class="width_8" ng-bind="objTranslationItem.status" style="vertical-align: middle;text-align: center;"></td>
								<td class="width_10"
									ng-if="objTranslationItem.verified == '' && objTranslationItem.status == 'Pending'">
									<a href="#/swapexcessreport" target="_blank" class="col-md-6 text-left control-label" 
									style="width: max-content;color: blue;margin-top: 4%;" >Please Verify the report</a></td>
								<td class="width_8"
									ng-if="objTranslationItem.verified == 'Y' && objTranslationItem.status == 'Pending'" style="padding-left: 3%;"><button
										class="btn btn-success" type="submit" style="width: max-content;margin-top: 2%;"
										ng-click="generateExcessInv(objTranslationItem)">Generate
										PIA</button></td>
								<td class="width_8"
									ng-if="objTranslationItem.verified == 'Y' && objTranslationItem.status == 'Approved'" style="vertical-align: middle;text-align: center;">PIA Alloted.</td>
							</tr>
						</tbody>
					</table>
				</div>
				<footer class="panel-footer panel-footer-list">
					<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
				</footer>
			</div>
		</div>
		</form>
		</div>
	</div>
</div>