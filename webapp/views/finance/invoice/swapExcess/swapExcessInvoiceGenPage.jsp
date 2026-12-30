<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb padding-left-0">
				<li><a>Finance</a></li>
				<li><a x-ui-sref="app.finance.invoice">Invoice</a></li>
				<li><a x-ui-sref="app.finance.invoice.swapExcessInvoiceGen">Swap Excess Invoice Generate</a></li>
			</ol>
		</div>
		<div class="panel body">
		<form class="form-horizontal" name="SwapGI" role="form"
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
							<label class="col-md-4 col-md-offset-1 control-label ">Customer</label>
							<div class="col-md-6">
									<selectivity list="customerList"
										property="invoiceGenerateData.customer" id="customer"></selectivity>
								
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
			   
		<div class="panel-body float-left padding-0" st-table="displayedCollection"
			st-safe-src="rowCollection">
			<div class="table-responsive">
				<table
					class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="sorting width_10" style="text-align: center;">Swap Declaration</th>
							<th class="sorting width_10" style="text-align: center;">Voyage</th>
							<th class="sorting width_8" style="text-align: center;">Customer</th>
							<th class="sorting width_8" style="text-align: center;">Payer</th>
							<th class="sorting width_5" style="text-align: center;">Excess</th>
							<th class="sorting width_5" style="text-align: center;">Surcharges</th>
							<th class="sorting width_8" style="text-align: center;">Total Excess</th>
							<th class="sorting width_8" style="text-align: center;">Invoice No</th>
							<th class="sorting width_8" style="text-align: center;">Invoice Status</th>
							<th class="sorting width_8" style="text-align: center;"> Generate Invoice </th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body" ng-repeat="objTranslationItem in displayedCollection"
						ng-if="displayedCollection.length>0">
						<tr>							
							<td class="width_10" style="text-align: left;">{{objTranslationItem.swapDec}}</td>
							<td class="width_10" style="text-align: left;">{{objTranslationItem.voyage}}</td>
							<td class="width_15" style="text-align: left;">{{objTranslationItem.customer}}</td>
							<td class="width_15" style="text-align: left;">{{objTranslationItem.payer}}</td>
							<td class="width_5" style="text-align: right;">{{objTranslationItem.excAmt}}</td>
							<td class="width_5" style="text-align: right;">{{objTranslationItem.surAmt}}</td>
							<td class="width_8" style="text-align: right;">{{objTranslationItem.totAmt}}</td>
							<td class="width_10" style="text-align: center;">{{objTranslationItem.invoiceNo}}</td>
							<td class="width_10" style="text-align: center;">{{objTranslationItem.status}}</td>
							<td class="width_5" style="text-align: left;"><button class="btn btn-success" type="submit" style="margin-top: -1%;" ng-if = "objTranslationItem.verified == 'Y' && objTranslationItem.status == 'Pending'"
							ng-click="generateExcessInv(objTranslationItem)">Generate Invoice</button></td>
						</tr>
					</tbody>
				</table>
				
			</div>
				<footer class="panel-footer">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
			
		</div>
		</form>
		</div>
	</div>
</div>