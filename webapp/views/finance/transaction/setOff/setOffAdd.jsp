<div class="wrapper-md">
	<div class="panel panel-default">
		<div class="panel-heading font-bold">Set off</div>
		<div class="form-body form-horizontal">
			<div class="row m-t-sm">
				<input type="hidden" value="${form_code}" id="form_code_id">
				<div class="col-sm-12 col-md-4 col-lg-4 ">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label  vessel-text">Company</label>
							<div class="col-md-6">
								<selectivity list="companyList" property="objSetOff.companyCode"
									id="companyCode"></selectivity>
							</div>
						</div>
					</fieldset>
				</div>

				<div class="col-sm-12 col-md-4 col-lg-4 ">
					<fieldset>
						<div class="form-group" ng-if="objSetOff.paytosupflag && !objSetOff.paytopaydisputedflag && !objSetOff.paytopayfrereceivedflag">
							<label class="col-md-5 control-label  vessel-text">Payer</label>
							<div class="col-md-6">
								<selectivity list="customerList" property="objSetOff.payerCode"
									id="payerCode"></selectivity>
							</div>
						</div>
						
							<div class="form-group" ng-if="objSetOff.paytopayflag && !objSetOff.paytopaydisputedflag && !objSetOff.paytopayfrereceivedflag">
							<label class="col-md-5 control-label  vessel-text">Payer</label>
							<div class="col-md-6">
								<selectivity list="customerList" property="objSetOff.payerCode"
									id="payerCode"></selectivity>
							</div>
						</div>
						
							<div class="form-group" ng-if="objSetOff.paytopaydisputedflag && !objSetOff.paytopayfrereceivedflag">
							<label class="col-md-5 control-label  vessel-text">Payer</label>
							<div class="col-md-6">
								<selectivity list="customerList" property="objSetOff.payerCode"
									id="payerCode"></selectivity>
							</div>
						</div>
						
							<div class="form-group" ng-if="objSetOff.paytopayfrereceivedflag">
							<label class="col-md-5 control-label  vessel-text">Payer</label>
							<div class="col-md-6">
								<selectivity list="customerList" property="objSetOff.payerCode"
									id="payerCode"></selectivity>
							</div>
						</div>
						
					</fieldset>
				</div>



				<div class="col-sm-12 col-md-4 col-lg-4 ">
					<fieldset>
						<div class="form-group" ng-if="objSetOff.paytosupflag && !objSetOff.paytopaydisputedflag">
							<label class="col-md-5 control-label  vessel-text">Supplier</label>
							<div class="col-md-6">
								<selectivity list="supplierList"
									property="objSetOff.supplierCode" id="supplierCode"></selectivity>
							</div>
						</div>
						
						<div class="form-group" ng-if="objSetOff.paytopayflag && !objSetOff.paytopaydisputedflag">
							<label class="col-md-5 control-label  vessel-text">Payer</label>
							<div class="col-md-6">
								<selectivity list="customerListFilter" property="objSetOff.payerCodefil"
									id="payerCode"></selectivity>
							</div>
						</div>
						
							<div class="form-group" ng-if="objSetOff.paytopaydisputedflag && !objSetOff.paytopayfrereceivedflag">
							<label class="col-md-5 control-label  vessel-text">Payer</label>
							<div class="col-md-6">
								<selectivity list="customerListFilter" property="objSetOff.payerCodefildis"
									id="payerCode"></selectivity>
							</div>
						</div>		
						
						<div class="form-group" ng-if="!objSetOff.paytopaydisputedflag && objSetOff.paytopayfrereceivedflag">
							<label class="col-md-5 control-label  vessel-text">Payer</label>
							<div class="col-md-6">
								<selectivity list="customerListFilter" property="objSetOff.payerCodefilfre"
									id="payerCode"></selectivity>
							</div>
						</div>		
						
									
									<!-- <div class="form-group">
										<label class="control-label col-md-5 ">Payer to Supplier</label>
										<div class="col-md-7">
											<input type="checkbox" class="checkbox style-0"
												checked="checked" name="ttl" ng-model="objSetOff.paytosupflag">
											<i></i>
										</div>
									</div> -->
					</fieldset>
					
				
				</div>
				<div class="col-sm-12 col-md-4 col-lg-4 ">
					<fieldset>
					
<!-- 					<div class="form-group">
										<label class="control-label col-md-5 ">Payer to Payer</label>
										<div class="col-md-7">
											<input type="checkbox" class="checkbox style-0"
												checked="checked" name="ttl" ng-model="objSetOff.paytopayflag">
											<i></i>
										</div>
									</div> -->
									
					<div class="form-group">
										<label class="control-label col-md-5 ">Payer to Supplier</label>
										<div class="col-md-7">
											<input type="checkbox" class="checkbox style-0"
												checked="checked" name="ttl" ng-model="objSetOff.paytosupflag">
											<i></i>
										</div>
									</div> 
									
										<!-- 	<div class="form-group">
										<label class="control-label col-md-5 ">Payer to Payer with Dispute Revenue</label>
										<div class="col-md-7">
											<input type="checkbox" class="checkbox style-0"
												checked="checked" name="ttl" ng-model="objSetOff.paytopaydisputedflag">
											<i></i>
										</div>
									</div>
									
									<div class="form-group">
										<label class="control-label col-md-5 ">Payer to Payer with Freight Received</label>
										<div class="col-md-7">
											<input type="checkbox" class="checkbox style-0"
												checked="checked" name="ttl" ng-model="objSetOff.paytopayfrereceivedflag">
											<i></i>
										</div>
									</div> -->
					</fieldset>
					</div>

				<div class="col-sm-12 col-md-4 col-lg-4 ">
					<fieldset>


						<div class="form-group">
							<label for="inputPassword" class="control-label col-md-5">Set
								Off Date <span style="color: red;">*</span>
							</label>
							<div class="col-md-6">
								<ng-bs3-datepicker data-ng-model="objSetOff.setOffDate"
									id="setOffDate" name="setOffDate" friendly-name="Set Off Date"
									validation="required" />

							</div>
						</div>
					</fieldset>
				</div>



				<div class="col-sm-12 col-md-4 col-lg-4 ">
					<fieldset>

						<div class="form-group">
							<label class="col-md-5 control-label">File Upload</label>
							<div class="col-md-6">
								<div class="input-group">
									<input type="file" class="form-control input-sm"
										name="excelfile" ng-model="excelfile"
										onchange="angular.element(this).scope().uploadFile(this)" />

									<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
										ng-disabled="objSetOff.addblock"	ng-click="adduploadfiles()" data-toggle="tooltip"
											title="Add File">
											<i class="fa fa-plus"></i>
										</button>
									</span>
								</div>
							</div>


						</div>
						
				

					</fieldset>
				</div>

				<div class="col-sm-12 col-md-4 col-lg-4c">
					<div class="" ng-repeat="(tIndex, filelist) in objSetOff.files">
						<a id="tbnewExport{{tIndex}}" style="display: none"
							href="{{filelist.filepath}}/{{filelist.filename}}"
							download="{{filelist.filename}}"></a>
						<div ng-if="filelist.invoiceno!=''">
							{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
								style="color: green">{{filelist.filename}}</a>
						</div>

						<div ng-if="filelist.invoiceno==''">
							{{tIndex+1}} ) <a style="color: green">{{filelist.filename}}</a>
							<button class="btn btn-default input-sm" type="button"
								ng-click="deleteuploadfiles(filelist.filename)"
								data-toggle="tooltip" title="Delete file">
								<i class="fa fa-trash"></i>
							</button>
						</div>

					</div>
				</div> 




			</div>
		</div>
	</div>

	<div class="row" >
		<div class="panel-body float-left padding-0">
			<div class="col-md-6" ng-if="objSetOff.paytopayflag || objSetOff.paytosupflag || objSetOff.paytopaydisputedflag || objSetOff.paytopayfrereceivedflag">
				<div class="table-responsive">
					<table
						class="table table-striped table-bordered table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr role="row">
								<th>Payer Invoices</th>
							</tr>
						</thead>
					</table>
					<table id="dt_basic"
						class="table table-striped table-bordered table-hover dataTable no-footer"
						width="100%" role="grid" aria-describedby="dt_basic_info">
						<thead class="dataTables-Main-Head">
							<tr role="row">
								<th class="width_1"></th>

								<th class="sorting width_8 padding-both-side-2">Inv No</th>
								<th class="sorting width_4 padding-both-side-2">Cur</th>
								<th class="sorting width_5 padding-both-side-2">Ex-Rt</th>
								<th class="sorting width_9 padding-both-side-2">Bal Amt</th>
								<th class="sorting width_12 padding-both-side-2">Local Amt(AED)</th>
								<th class="sorting width_12 padding-both-side-2">TC Amt</th>
								<th class="sorting width_12 padding-both-side-2">BC Amt</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="(trIndex, objpendingPayerInvoice) in pendingPayerInvoices">
								<td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="objpendingPayerInvoice.select"
										id="select{{trIndex}}"
										ng-change="calculatePayerTotalAmountForIA();"><i></i></label></td>
								<td><span tooltip="{{objpendingPayerInvoice.invoiceNo}}"
									class="tool-tip-span"
									ng-bind="objpendingPayerInvoice.invoiceNo"></span></td>
								<td><span tooltip="{{objpendingPayerInvoice.currencyCode}}"
									class="tool-tip-span"
									ng-bind="objpendingPayerInvoice.currencyCode"></span></td>
								<td><span tooltip="{{objpendingPayerInvoice.exchangeRate}}"
									class="tool-tip-span"
									ng-bind="objpendingPayerInvoice.exchangeRate"></span></td>
								<td><span
									tooltip="{{objpendingPayerInvoice.balanceAmount}}"
									class="tool-tip-span"
									ng-bind="objpendingPayerInvoice.balanceAmount"></span></td>
								<td><span
									tooltip="{{objpendingPayerInvoice.localAmount}}"
									class="tool-tip-span" disabled="true"
									ng-bind="objpendingPayerInvoice.localAmount"></span></td>
								<td><input type="text"
									class="form-control input-sm input-remarks"
									name="paidTCAmount{{trIndex}}" id="paidTCAmount{{trIndex}}"
									ng-model="objpendingPayerInvoice.paidTCAmount"
									ng-keyup="$event.keyCode !== 9 && calculatePayerBCAmountForIA(objpendingPayerInvoice)" />
								</td>
								<td><input type="text"
									class="form-control input-sm input-remarks"
									name="paidBCAmount{{trIndex}}" id="paidBCAmount{{trIndex}}"
									ng-model="objpendingPayerInvoice.paidBCAmount"
									ng-keyup="$event.keyCode !== 9 && calculatePayerTCAmountForIA(objpendingPayerInvoice)" />
								</td>
							</tr>
						</tbody>
					</table>
				</div>
			</div>
			
			
			<div class="col-md-6" ng-if="objSetOff.paytopayflag && !objSetOff.paytopaydisputedflag && !objSetOff.paytopayfrereceivedflag">
				<div class="table-responsive">
					<table
						class="table table-striped table-bordered table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr role="row">
								<th>Payer Invoices</th>
							</tr>
						</thead>
					</table>
					<table id="dt_basic"
						class="table table-striped table-bordered table-hover dataTable no-footer"
						width="100%" role="grid" aria-describedby="dt_basic_info">
						<thead class="dataTables-Main-Head">
							<tr role="row">
								<th class="width_1"></th>

								<th class="sorting width_8 padding-both-side-2">Inv No</th>
								<th class="sorting width_4 padding-both-side-2">Cur</th>
								<th class="sorting width_5 padding-both-side-2">Ex-Rt</th>
								<th class="sorting width_9 padding-both-side-2">Bal Amt</th>
								<th class="sorting width_12 padding-both-side-2">Local Amt(AED)</th>
								<th class="sorting width_12 padding-both-side-2">TC Amt</th>
								<th class="sorting width_12 padding-both-side-2">BC Amt</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="(trIndex, objpendingPayerInvoice) in pendingPayerInvoicesfil">
								<td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="objpendingPayerInvoice.select"
										id="select{{trIndex}}"
										ng-change="calculatePayerTotalAmountForIA();"><i></i></label></td>
								<td><span tooltip="{{objpendingPayerInvoice.invoiceNo}}"
									class="tool-tip-span"
									ng-bind="objpendingPayerInvoice.invoiceNo"></span></td>
								<td><span tooltip="{{objpendingPayerInvoice.currencyCode}}"
									class="tool-tip-span"
									ng-bind="objpendingPayerInvoice.currencyCode"></span></td>
								<td><span tooltip="{{objpendingPayerInvoice.exchangeRate}}"
									class="tool-tip-span"
									ng-bind="objpendingPayerInvoice.exchangeRate"></span></td>
								<td><span
									tooltip="{{objpendingPayerInvoice.balanceAmount}}"
									class="tool-tip-span"
									ng-bind="objpendingPayerInvoice.balanceAmount"></span></td>
										<td><span
									tooltip="{{objpendingPayerInvoice.localAmount}}"
									class="tool-tip-span" disabled="true"
									ng-bind="objpendingPayerInvoice.localAmount"></span></td>
								<td><input type="text"
									class="form-control input-sm input-remarks"
									name="paidTCAmount{{trIndex}}" id="paidTCAmount{{trIndex}}"
									ng-model="objpendingPayerInvoice.paidTCAmount"
									ng-keyup="$event.keyCode !== 9 && calculatePayerBCAmountForIA(objpendingPayerInvoice)" />
								</td>
								<td><input type="text"
									class="form-control input-sm input-remarks"
									name="paidBCAmount{{trIndex}}" id="paidBCAmount{{trIndex}}"
									ng-model="objpendingPayerInvoice.paidBCAmount"
									ng-keyup="$event.keyCode !== 9 && calculatePayerTCAmountForIA(objpendingPayerInvoice)" />
								</td>
							</tr>
						</tbody>
					</table>
				</div>
				
				<br>
			<!-- 	<div class="form-group hidden-group">
					<div class="col-md-6">
						<selectivity list="accountList" property="objSetOff.accountCode"
							id="accountCode"></selectivity>
					</div>
					<div class="col-md-6">
						<input type="text"
							data-ng-model="objSetOff.payerDisputedRevenue"
							class="form-control input-sm ng-pristine ng-valid ng-touched"
							ng-keyup="calculatePayerTotalAmountForIA();"></input>
					</div>
				</div> -->
			</div>
			
			
			<div class="col-md-6" ng-if="objSetOff.paytosupflag && !objSetOff.paytopaydisputedflag  && !objSetOff.paytopayfrereceivedflag">
				<div class="table-responsive">
					<table
						class="table table-striped table-bordered table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr role="row">
								<th>Supplier Invoices</th>
							</tr>
						</thead>
					</table>
					<table id="dt_basic"
						class="table table-striped table-bordered table-hover dataTable no-footer"
						width="100%" role="grid" aria-describedby="dt_basic_info">
						<thead class="dataTables-Main-Head">
							<tr role="row">
								<th class="width_1"></th>

								<th class="sorting width_8 padding-both-side-2">Inv No</th>
								<th class="sorting width_4 padding-both-side-2">Cur</th>
								<th class="sorting width_5 padding-both-side-2">Ex-Rt</th>
								<th class="sorting width_9 padding-both-side-2">Bal Amt</th>
								<th class="sorting width_12 padding-both-side-2">Local Amt(AED)</th>
								<th class="sorting width_12 padding-both-side-2">TC Amt</th>
								<th class="sorting width_12 padding-both-side-2">BC Amt</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="(trIndex, objpendingSupplierInvoice) in pendingSupplierInvoices">
								<td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="objpendingSupplierInvoice.select"
										id="select{{trIndex}}"
										ng-change="calculateSupplierTotalAmountForIA()"><i></i></label></td>
								<td><span tooltip="{{objpendingSupplierInvoice.invoiceNo}}"
									class="tool-tip-span"
									ng-bind="objpendingSupplierInvoice.invoiceNo"></span></td>

								<td><span tooltip="{{objpendingSupplierInvoice.currency}}"
									class="tool-tip-span"
									ng-bind="objpendingSupplierInvoice.currency"></span></td>
								<td><span
									tooltip="{{objpendingSupplierInvoice.exchangeRate}}"
									class="tool-tip-span"
									ng-bind="objpendingSupplierInvoice.exchangeRate"></span></td>

								<td><span
									tooltip="{{objpendingSupplierInvoice.pendingAmount}}"
									class="tool-tip-span"
									ng-bind="objpendingSupplierInvoice.pendingAmount"></span></td>
									
									<td><span
									tooltip="{{objpendingSupplierInvoice.localAmountAed}}"
									class="tool-tip-span"
									ng-bind="objpendingSupplierInvoice.localAmountAed"></span></td>
									
								<td><input type="text"
									class="form-control input-sm input-remarks"
									name="tcAmount{{trIndex}}" id="tcAmount{{trIndex}}"
									ng-model="objpendingSupplierInvoice.tcAmount"
									ng-keyup="$event.keyCode !== 9 && calculateSupplierBCAmountForIA(objpendingSupplierInvoice)" />
								</td>
								<td><input type="text"
									class="form-control input-sm input-remarks"
									name="bcAmount{{trIndex}}" id="bcAmount{{trIndex}}"
									ng-model="objpendingSupplierInvoice.bcAmount"
									ng-keyup="$event.keyCode !== 9 && calculateSupplierTCAmountForIA(objpendingSupplierInvoice)" />
								</td>
							</tr>
						</tbody>
					</table>
				</div>


				<br>
				<div class="form-group hidden-group">
					<div class="col-md-6">
						<selectivity list="accountList" property="objSetOff.accountCode"
							id="accountCode"></selectivity>
					</div>
					<div class="col-md-6">
						<input type="text"
							data-ng-model="objSetOff.supplierDisputedRevenue"
							class="form-control input-sm ng-pristine ng-valid ng-touched"
							ng-keyup="calculateSupplierTotalAmountForIA();"></input>
					</div>
				</div>

			</div>
			
			
			<div class="col-md-6" ng-if="objSetOff.paytopaydisputedflag">
				<div class="table-responsive">
					<table
						class="table table-striped table-bordered table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr role="row">
								<th>Payer Invoices</th>
							</tr>
						</thead>
					</table>
					<table id="dt_basic"
						class="table table-striped table-bordered table-hover dataTable no-footer"
						width="100%" role="grid" aria-describedby="dt_basic_info">
						<thead class="dataTables-Main-Head">
							<tr role="row">
								<th class="width_1"></th>

								<th class="sorting width_8 padding-both-side-2">Inv No</th>
								<th class="sorting width_4 padding-both-side-2">Cur</th>
								<th class="sorting width_5 padding-both-side-2">Ex-Rt</th>
								<th class="sorting width_9 padding-both-side-2">Bal Amt</th>
								<th class="sorting width_12 padding-both-side-2">Local Amt(AED)</th>
								<th class="sorting width_12 padding-both-side-2">TC Amt</th>
								<th class="sorting width_12 padding-both-side-2">BC Amt</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="(trIndex, objpendingPayerInvoice) in pendingPayerInvoicesfildis">
								<td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="objpendingPayerInvoice.select"
										id="select{{trIndex}}"
										ng-change="calculatePayerTotalAmountForIA();"><i></i></label></td>
								<td><span tooltip="{{objpendingPayerInvoice.invoiceNo}}"
									class="tool-tip-span"
									ng-bind="objpendingPayerInvoice.invoiceNo"></span></td>
								<td><span tooltip="{{objpendingPayerInvoice.currencyCode}}"
									class="tool-tip-span"
									ng-bind="objpendingPayerInvoice.currencyCode"></span></td>
								<td><span tooltip="{{objpendingPayerInvoice.exchangeRate}}"
									class="tool-tip-span"
									ng-bind="objpendingPayerInvoice.exchangeRate"></span></td>
								<td><span
									tooltip="{{objpendingPayerInvoice.balanceAmount}}"
									class="tool-tip-span"
									ng-bind="objpendingPayerInvoice.balanceAmount"></span></td>
									
								<td><input type="text"
									class="form-control input-sm input-remarks"
									name="localAmount{{trIndex}}" id="localAmount{{trIndex}}"
									ng-model="objpendingPayerInvoice.localAmount" disabled="true" />
								</td>
								
								
								<td><input type="text"
									class="form-control input-sm input-remarks"
									name="paidTCAmount{{trIndex}}" id="paidTCAmount{{trIndex}}"
									ng-model="objpendingPayerInvoice.paidTCAmount"
									ng-keyup="$event.keyCode !== 9 && calculatePayerBCAmountForIA(objpendingPayerInvoice)" />
								</td>
								<td><input type="text"
									class="form-control input-sm input-remarks"
									name="paidBCAmount{{trIndex}}" id="paidBCAmount{{trIndex}}"
									ng-model="objpendingPayerInvoice.paidBCAmount"
									ng-keyup="$event.keyCode !== 9 && calculatePayerTCAmountForIA(objpendingPayerInvoice)" />
								</td>
							</tr>
						</tbody>
					</table>
				</div>
			</div>
			
			
			<div class="col-md-6" ng-if="!objSetOff.paytopayflag && !objSetOff.paytopaydisputedflag && objSetOff.paytopayfrereceivedflag">
				<div class="table-responsive">
					<table
						class="table table-striped table-bordered table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr role="row">
								<th>Payer Invoices</th>
							</tr>
						</thead>
					</table>
					<table id="dt_basic"
						class="table table-striped table-bordered table-hover dataTable no-footer"
						width="100%" role="grid" aria-describedby="dt_basic_info">
						<thead class="dataTables-Main-Head">
							<tr role="row">
								<th class="width_1"></th>

								<th class="sorting width_8 padding-both-side-2">Inv No</th>
								<th class="sorting width_4 padding-both-side-2">Cur</th>
								<th class="sorting width_5 padding-both-side-2">Ex-Rt</th>
								<th class="sorting width_9 padding-both-side-2">Bal Amt</th>
								<th class="sorting width_12 padding-both-side-2">Local Amt(AED)</th>
								<th class="sorting width_12 padding-both-side-2">TC Amt</th>
								<th class="sorting width_12 padding-both-side-2">BC Amt</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="(trIndex, objpendingPayerInvoice) in pendingPayerInvoicesfre">
								<td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="objpendingPayerInvoice.select"
										id="select{{trIndex}}"
										ng-change="calculatePayerTotalAmountForIA();"><i></i></label></td>
								<td><span tooltip="{{objpendingPayerInvoice.invoiceNo}}"
									class="tool-tip-span"
									ng-bind="objpendingPayerInvoice.invoiceNo"></span></td>
								<td><span tooltip="{{objpendingPayerInvoice.currencyCode}}"
									class="tool-tip-span"
									ng-bind="objpendingPayerInvoice.currencyCode"></span></td>
								<td><span tooltip="{{objpendingPayerInvoice.exchangeRate}}"
									class="tool-tip-span"
									ng-bind="objpendingPayerInvoice.exchangeRate"></span></td>
								<td><span
									tooltip="{{objpendingPayerInvoice.balanceAmount}}"
									class="tool-tip-span"
									ng-bind="objpendingPayerInvoice.balanceAmount"></span></td>
									
											<td><input type="text"
									class="form-control input-sm input-remarks"
									name="localAmount{{trIndex}}" id="localAmount{{trIndex}}"
									ng-model="objpendingPayerInvoice.localAmount" disabled="true" />
								</td>
								
								<td><input type="text"
									class="form-control input-sm input-remarks"
									name="paidTCAmount{{trIndex}}" id="paidTCAmount{{trIndex}}"
									ng-model="objpendingPayerInvoice.paidTCAmount"
									ng-keyup="$event.keyCode !== 9 && calculatePayerBCAmountForIA(objpendingPayerInvoice)" />
								</td>
								<td><input type="text"
									class="form-control input-sm input-remarks"
									name="paidBCAmount{{trIndex}}" id="paidBCAmount{{trIndex}}"
									ng-model="objpendingPayerInvoice.paidBCAmount"
									ng-keyup="$event.keyCode !== 9 && calculatePayerTCAmountForIA(objpendingPayerInvoice)" />
								</td>
							</tr>
						</tbody>
					</table>
				</div>
				
				<br>
			<!-- 	<div class="form-group hidden-group">
					<div class="col-md-6">
						<selectivity list="accountList" property="objSetOff.accountCode"
							id="accountCode"></selectivity>
					</div>
					<div class="col-md-6">
						<input type="text"
							data-ng-model="objSetOff.payerDisputedRevenue"
							class="form-control input-sm ng-pristine ng-valid ng-touched"
							ng-keyup="calculatePayerTotalAmountForIA();"></input>
					</div>
				</div> -->
			</div>
			
			


		</div>
	</div>

	<br>
	<div class="row">
		<div class="col-sm-12 col-md-12 col-lg-12">
			<div class="form-group" ng-if="objSetOff.paytopayflag || objSetOff.paytosupflag || objSetOff.paytopaydisputedflag || objSetOff.paytopayfrereceivedflag">

				<label class="col-md-3 control-label"> Payer's Total</label>
				<div class="col-md-3">
					<input type="text" class="form-control input-sm"
						ng-model="totalPayerBCAmount" readonly name="BC Total">
				</div>
				<div class="form-group" ng-if="objSetOff.paytopayflag && !objSetOff.paytopaydisputedflag && !objSetOff.paytopayfrereceivedflag">
				<label class="col-md-3 control-label"> Payer's Total</label>
				<div class="col-md-3" >
					<input type="text" class="form-control input-sm"
						ng-model="totalPayerfilBCAmount" readonly name="BC Total">
				</div>
</div>

	<!-- <div class="form-group" ng-if="!objSetOff.paytopayflag && !objSetOff.paytopaydisputedflag && objSetOff.paytopayfrereceivedflag">
				<label class="col-md-3 control-label"> Payer's Total</label>
				<div class="col-md-3" >
					<input type="text" class="form-control input-sm"
						ng-model="totalPayerfilBCAmount" readonly name="BC Total">
				</div>
</div> -->


<div class="form-group" ng-if="!objSetOff.paytopayflag && objSetOff.paytopaydisputedflag">
				<label class="col-md-3 control-label"> Payer's Total</label>
				<div class="col-md-3" >
					<input type="text" class="form-control input-sm"
						ng-model="totalPayerfildisBCAmount" readonly name="BC Total">
				</div>
</div>
<div class="form-group" ng-if="!objSetOff.paytopayflag && !objSetOff.paytopaydisputedflag && objSetOff.paytopayfrereceivedflag ">
				<label class="col-md-3 control-label"> Payer's Total</label>
				<div class="col-md-3" >
					<input type="text" class="form-control input-sm"
						ng-model="totalPayerfilfreBCAmount" readonly name="BC Total">
				</div>
</div>
<div class="form-group" ng-if="objSetOff.paytosupflag">
				<label class="col-md-3 control-label"> Supplier's Total</label>
				<div class="col-md-3" >
					<input type="text" class="form-control input-sm"
						ng-model="totalSupplierBCAmount" readonly name="BC Total">
				</div>
</div>
			</div>
		</div>
	</div>

	<div class="form-actions">
		<div class="row">
			<div class="col-md-12">
				<button class="btn btn-success"
					ng-click="setOff(displayedCollection)" type="button">Set
					off</button>

				<button class="btn btn-danger" ng-click="cancel()" type="button">Cancel</button>
			</div>
		</div>
	</div>
</div>
