<style>
.remarks-td {
	padding: 0px 0px !important;
}

.input-remarks {
	height: 28px !important;
}

.brk {
	width: 120px;
	display: block;
	word-break: break-all;
}

#myDIV {
	width: 103%;
	height: 38px;
	background-color: #27c24c21;
	border: 3px dashed blue;
	border-color: green;
	text-align: center;
	color: green;
	font-size: 15px;
	font-family: Arial, Helvetica, sans-serif;
	margin-top: -16px;
}
</style>


<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form name="paymentInformationForm" class="form-horizontal">
				<div class="row book-widget-row">

<div id="myDIV">
			<h4>Allocating invoice(s) Currency  should be same. Please select the same Currency</h4>
		</div>
					<div class="col-sm-12">
						<fieldset>
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">From Date </label>
									<div class="col-md-7 inputGroupContainer">
										<div class="input-group input-append date" id="fromDate">
											<input type="text" class="form-control " name="piFromDate"
												id="piFromDate" ng-model="paymentInformation.piFromDate"
												placeholder='dd/mm/yyyy' /> <span
												class="input-group-addon add-on"> <span
												class="glyphicon glyphicon-calendar"></span>
											</span>
										</div>
									</div>
								</div>
							</div>

							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">To Date </label>
									<div class="col-md-7 inputGroupContainer">
										<div class="input-group input-append date" id="toDate">
											<input type="text" class="form-control " name="piToDate"
												id="piToDate" ng-model="paymentInformation.piToDate"
												placeholder='dd/mm/yyyy' /> <span
												class="input-group-addon add-on"> <span
												class="glyphicon glyphicon-calendar"></span>
											</span>
										</div>
									</div>
								</div>
							</div>

							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Supplier</label>
									<div class="col-md-7">
										<!-- <select class="form-control input-sm input-sm" id="supplierCode" name="supplierCode"
								ng-model="paymentInformation.supplierCode"
								data-ng-options="r.supplierCode as r.supplierName for r in supplierList">
								<option value="" selected="selected">Select</option>
							</select> -->
										<selectivity list="supplierList"
											property="paymentInformation.supplierCode" id="supplier_id"
											object="supplier"></selectivity>
									</div>
								</div>
							</div>
						</fieldset>
						<fieldset>
							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Advance To
										Supplier</label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm"
											id="outAmount" name="outAmount"
											ng-model="paymentInformation.outAmount" readonly format-number//>
									</div>
								</div>
							</div>

							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Trade Creditors</label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm"
											id="outAmount1" name="outAmount1"
											ng-model="paymentInformation.outAmount1" readonly format-number/>
									</div>
								</div>
							</div>


							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Agents Collection</label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm" id="agent"
											name="agent" ng-model="paymentInformation.agent" readonly format-number//>
									</div>
								</div>
							</div>
						</fieldset>
						<fieldset>

							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Total Amount</label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm"
											id="totalAmount" name="totalAmount"
											ng-model="paymentInformation.totalAmount" readonly format-number//>
									</div>
								</div>
							</div>

							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Company<span
										style="color: red;">*</span></label>

									<div class="col-md-7">

										<selectivity list="companyList" 
											property="paymentInformation.companyCode" id="company_id"
											object="company" form-name="paymentInformationForm"></selectivity>
									</div>
								</div>
							</div>
						</fieldset>

					</div>
				</div>

				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" type="button"
								ng-click="showPendingPaymentInformationList()">Submit</button>
							<button class="btn btn-info" ng-click="resetForm()" type="button">Reset</button>
							<button class="btn btn-info" type="button"
								data-ng-click="unallocatedAdvance();">Unallocated
								Advance</button>
								 <button  class="btn btn-primary" id="paymentexportXl"   data-ng-click="paymentinformationexcel();"type="button">
                    <i class="fa fa-print"></i> Export Excel
            </button>
            
          <!--  ng-click="checkalert(rowCrewCollection);"
             -->
            
						</div>
					</div>
				</div>
			</form>
		</div>

<!-- <div class="col-md-12" style="font-size: 14px;padding: 0;color:red;">
		<br>
      <span> &nbsp;&nbsp;&nbsp; *Allocating invoice(s) Currency and Ex.Rate should be same. Please select the same Currency & Ex.Rate</span><br>
     </div> -->
		<div class="panel-body float-left padding-0"
			st-table="displayedCollection" st-safe-src="rowCollection">
			<div class="table-responsive">

				<table id="dt_basic"
					class="table table-striped table-bordered table-hover dataTable no-footer"
					width="100%" role="grid" aria-describedby="dt_basic_info">
					<thead class="dataTables-Main-Head">
						<tr role="row">
							<th class="width_1"><label class="width_1 i-checks m-b-none">
									<input type="checkbox" ng-model="select" id="select"
									ng-change="SelectAll(select)"><i></i>
							</label></th>
							<th class="sorting width_9 padding-both-side-5"
								st-sort="Supplier">Supplier</th>
							<th class="sorting width_7 padding-both-side-8" st-sort="DueDt">Due
								Dt</th>
							<th class="sorting width_10 padding-both-side-5"
								st-sort="PartyInvno">Party Inv no.</th>
							<th class="sorting width_6 padding-both-side-8"
								st-sort="PartyInvDt">Party Inv Dt</th>
							<th class="sorting width_7 padding-both-side-5" st-sort="InvNo">Inv
								No.</th>
							<th class="sorting width_7 padding-both-side-8" st-sort="InvDt">Inv
								Dt.</th>
							<th class="sorting width_3 padding-both-side-5">Cur</th>
							<th class="sorting width_3 padding-both-side-5">Ex-Rt</th>

							<th class="sorting width_5 padding-both-side-5"
								st-sort="InvAmount">Inv TC Amt</th>
							<th class="sorting width_5 padding-both-side-5"
								st-sort="InvAmount">Inv BC Amt</th>
							<!--  <th class="sorting width_7 padding-both-side-5" st-sort="InvAmount">Paid Amt</th> -->
							<th class="sorting width_5 padding-both-side-5"
								st-sort="PayableAmount">Payable BC Amt</th>
							<th class="sorting width_5 padding-both-side-5"
								st-sort="InvAmount">Local Amt(AED)</th>	
							<th class="sorting width_7 padding-both-side-5"
								st-sort="PayAmount">Pay TC Amt</th>
							<th class="sorting width_7 padding-both-side-5"
								st-sort="PayAmount">Pay BC Amt</th>
						</tr>

					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="(trIndex, objPaymentInformationItem) in displayedCollection">
							<td><label class="width_1 i-checks m-b-none"> <input
									type="checkbox" ng-model="objPaymentInformationItem.select"
									id="select{{trIndex}}" ng-change="checkMultiSupplier()"><i></i></label></td>
							<td tooltip="{{objPaymentInformationItem.supplierName}}"
								class="width_9 tool-tip-span padding-both-side-2"
								ng-bind="objPaymentInformationItem.supplierName"></td>
							<td tooltip="{{objPaymentInformationItem.dueDate}}"
								class="width_7 tool-tip-span padding-both-side-2"
								ng-bind="objPaymentInformationItem.dueDate"></td>
							<td class="brk"
								tooltip="{{objPaymentInformationItem.partyInvoiceNo}}"
								class="width_10 tool-tip-span padding-both-side-2"
								ng-bind="objPaymentInformationItem.partyInvoiceNo"></td>
							<td tooltip="{{objPaymentInformationItem.partyInvoiceDate}}"
								class="width_6 tool-tip-span padding-both-side-2"
								ng-bind="objPaymentInformationItem.partyInvoiceDate"></td>
							<td tooltip="{{objPaymentInformationItem.invoiceNo}}"
								class="width_7 tool-tip-span padding-both-side-2"
								ng-bind="objPaymentInformationItem.invoiceNo"></td>
							<td tooltip="{{objPaymentInformationItem.invoiceDate}}"
								class="width_8 tool-tip-span padding-both-side-2"
								ng-bind="objPaymentInformationItem.invoiceDate"></td>
							<td tooltip="{{objPaymentInformationItem.currency}}"
								class="width_3 tool-tip-span"
								ng-bind="objPaymentInformationItem.currency"></td>
							<td tooltip="{{objPaymentInformationItem.exchangeRate}}"
								class="width_3 tool-tip-span"
								ng-bind="objPaymentInformationItem.exchangeRate"></td>
							<td tooltip="{{objPaymentInformationItem.tcAmount}}"
								class="width_5 tool-tip-span"
								ng-bind="objPaymentInformationItem.tcAmount  | number:2"></td>
							<td tooltip="{{objPaymentInformationItem.bcAmount}}"
								class="width_5 tool-tip-span"
								ng-bind="objPaymentInformationItem.bcAmount  | number:2"></td>
							<!-- <td  tooltip="{{objPaymentInformationItem.paidAmount}}" class="tool-tip-span" ng-bind="objPaymentInformationItem.paidAmount">
       </td> -->
							<td tooltip="{{objPaymentInformationItem.pendingAmount}}"
								class="width_5 tool-tip-span"
								ng-bind="objPaymentInformationItem.pendingAmount  | number:2"></td>
							<td class="width_7"><input type="text"
								class="form-control input-sm input-remarks padding-both-side-2"
								name="localAmountAed{{trIndex}}" id="localAmountAed{{trIndex}}"
								ng-model="objPaymentInformationItem.localAmountAed" disabled="true" format-number/>
							</td>
							<td class="width_7"><input type="text"
								class="form-control input-sm input-remarks padding-both-side-2"
								name="payTCAmount{{trIndex}}" id="payTCAmount{{trIndex}}"
								ng-model="objPaymentInformationItem.payTCAmount"
								ng-keyup="$event.keyCode !== 9 && calculateBCAmount(objPaymentInformationItem,objPaymentInformationItem.payTCAmount)" format-number/>
							</td>
							<td class="width_7"><input type="text"
								class="form-control input-sm input-remarks padding-both-side-2"
								name="payAmount{{trIndex}}" id="payAmount{{trIndex}}"
								ng-model="objPaymentInformationItem.payAmount"
								ng-keyup="$event.keyCode !== 9 && calculateTCAmount(objPaymentInformationItem,objPaymentInformationItem.payAmount)" format-number/>
							</td>

						</tr>
					</tbody>
				</table>
				<br>
				<div class="padding-right-5">
					<div class="col-md-6"></div>
					<div class="col-md-6">
						<div class="form-group">
							<div class="col-md-3">
								<label class="col-md-6 control-label ">Total </label>
							</div>
							<div class="col-md-3">
								<input type="text" class="form-control input-sm"
									ng-model="totalLocalAmount" readonly name="Local Total"
									placeholder="0.0">
							</div>
							<div class="col-md-3">
								<input type="text" class="form-control input-sm"
									ng-model="totalTCAmount" readonly name="TC Total"
									placeholder="0.0">
							</div>

							<div class="col-md-3">
								<input type="text" class="form-control input-sm"
									ng-model="totalBCAmount" readonly name="BC Total"
									placeholder="0.0">
							</div>

						</div>
					</div>
				</div>
			</div>

			<%-- <footer class="panel-footer">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer> --%>
			<div class="form-actions">
				<div class="row">
					<div class="col-md-12" ng-disabled="viewdisable">
						<button class="btn btn-success" id="savePOR"
							ng-click="savePaymentInformation(displayedCollection)"
							type="button">Save</button>
						<button class="btn btn-danger" ng-click="cancel()" type="button">Cancel</button>
					</div>
				</div>
			</div>
		</div>
	</div>
</div>