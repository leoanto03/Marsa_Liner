<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="wrapper-md">
			<div class="panel panel-default panel-default-form">
				<%@include file="/views/layout/panel-header-form.jsp"%>
				<input type="hidden" value="${form_code}" id="form_code_id">
				<div class="panel-body">
					<form name="accountSettledInvoicesForm" class="form-horizontal">
						<div class="row">
							<div class="col-sm-12 col-md-12 col-lg-5">
								<fieldset>
									<div class="form-group">
										<label class="col-md-6 control-label"> Supplier</label>
										<div class="col-md-6">
											<selectivity list="vendorList"
												property="accountSettledInvoices.vendorCode" id="txtVendorCode"
												object="vendorCode"> </selectivity>
										</div>
									</div>
									
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-6">From
											Date </label>
										<div class="col-md-6">
											<div class="input-group input-append date" id="tb_fromDate">
												<input type="text" class="form-control input-sm"
													placeholder="dd/mm/yyyy" ng-model="accountSettledInvoices.fromDate"
													name="fromDate" id="fromDate"> <span
													class="input-group-addon add-on"> <span
													class="glyphicon glyphicon-calendar"></span>
												</span>
											</div>
										</div>
									</div>
									
									<div class="form-group">
										<label class="col-md-6 control-label"> Company <span
											style="color: red;">*</span>
										</label>
										<div class="col-md-6">
											<selectivity list="companyList"
												property="accountSettledInvoices.companyCode" id="companyCode"
												object="companyCode"> </selectivity>
										</div>
									</div>
								</fieldset>
							</div>
							
								<div class="col-sm-12 col-md-12 col-lg-5">
								<fieldset>
							
									<div class="form-group">
										<label class="col-md-6 control-label"> Invoice </label>
										<div class="col-md-6">
											<selectivity list="invoiceList"
												property="accountSettledInvoices.invoice" id="invoice"
												object="invoice"> </selectivity>
										</div>
									</div>
									
									
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-6">To
											Date </label>
										<div class="col-md-6">
											<div class="input-group input-append date" id="tb_toDate">
												<input type="text" class="form-control input-sm"
													placeholder="dd/mm/yyyy" ng-model="accountSettledInvoices.toDate"
													name="toDate" id="toDate"> <span
													class="input-group-addon add-on"> <span
													class="glyphicon glyphicon-calendar"></span>
												</span>
											</div>
										</div>
									</div>
							 
								</fieldset>
							</div>
						</div>
						<a id="AccountSettledInvoicesExport" stype="display:none"
							href="filePath/AccountPayableSettledInvoices.xlsx" download="AccountPayableSettledInvoices.xlsx"></a>
						<!-- Form Action -->
						<div class="form-actions">
							<div class="row">
								<div class="col-md-12 ">
								 <security:authorize access="hasRole('${form_code}_${view}')">
									<button class="btn btn-success"
										ng-click="ViewaccountSettledInvoicesReport()">
										<i class="fa fa-search"></i>View Report
									</button>
								</security:authorize>
								 <security:authorize access="hasRole('${form_code}_${export}')">
									<button class="btn btn-primary" ng-click="exportaccountSettledInvoicesExcel()">
										<i class="fa fa-search"></i>Export Excel
									</button>
								</security:authorize>
									<button class="btn btn-info" type="reset"
										class="btn btn-success" ng-click="formreset()">
										<i class="fa fa-undo"></i>Reset
									</button>
								</div>
							</div>
						</div>
						<br>
						<div class="row">
							<div class="col-xs-12">


								<div class="panel panel-default panel-default-list"
									st-table="displayedCollection" st-safe-src="rowCollection">
									<%--   <%@include file="/views/layout/panel-header.jsp"%> --%>
									<div class="col-md-4  p-l-0 p-r-0 pull-right">
										<input type="text" st-search=""
											class="form-control input-sm p-tb-14 bg-white rounded padder"
											placeholder="Search">
									</div>
									<div class="panel-body jarvis-content col-sm-12 col-md-12 col-lg-12">
									  <div class="widget-body no-padding ">
										<div class="table-responsive">
											<table
												class="table table-striped table-hover dataTable no-footer">
												<thead class="dataTables-Main-Head">
													<tr style="text-wrap-mode: nowrap">
														<th class="sorting width_15 text-center" st-sort="vendorCode">Vendor</th>
														<th class="sorting width_10 text-center" st-sort="docNo">PIN No</th>
														<th class="sorting width_10 text-center" st-sort="docDate">PIN Dt</th>
														
														<th class="sorting width_10 text-center" st-sort="pinBCAmount">PIN BC Amt</th>
														<th class="sorting width_10 text-center" st-sort="pinTCAmount">PIN TC Amt</th>
														<th class="sorting width_10 text-center" st-sort="pinLocalAmountAed">PIN Local Amt AED</th>
														
														<th class="sorting width_15 text-center" st-sort="recNo">Payment No</th>
														<th class="sorting width_15 text-center" st-sort="recDt">Payment Dt</th>
														<th class="sorting width_15 text-center" st-sort="chqNo">Chq No</th>
														<th class="sorting width_15 text-center" st-sort="chqDt">Chq Dt</th>
														<th class="sorting width_15 text-center" st-sort="localAmt">Paid TC Amount</th>
														<th class="sorting width_15 text-center" st-sort="usdAmt">Paid BC Amount</th>
														<th class="sorting width_15 text-center" st-sort="localAmtAed">Paid Local Amount AED</th>
														<th class="sorting width_10 text-center" st-sort="lpoNo">LPO No</th>
														<th class="sorting width_10 text-center" st-sort="lpoTCAmount">LPO TC Amount</th>
														<th class="sorting width_10 text-center" st-sort="lpoBCAmount">LPO BC Amount</th>
													</tr>
												</thead>
												<tbody class="dataTables-Main-Body">
													<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
														ng-repeat="accountSettledInvoices in displayedCollection"
														data-ng-click="CheckboxSelect({{$index}})">

														<td class="width_15 w-s-no" ng-bind="accountSettledInvoices.vendorCode"></td>
														<td class="width_10 w-s-no" ng-bind="accountSettledInvoices.docNo"></td>
														<td class="width_10 w-s-no" ng-bind="accountSettledInvoices.docDate"></td>
														<td class="width_10 w-s-no" ng-bind="accountSettledInvoices.pinBCAmount | number:2"></td>
														<td class="width_10 w-s-no" ng-bind="accountSettledInvoices.pinTCAmount | number:2"></td>														
														<td class="width_10 w-s-no" ng-bind="accountSettledInvoices.pinLocalAmountAed | number:2"></td>														
														<td class="width_15 w-s-no" ng-bind="accountSettledInvoices.recNo"></td>
														<td class="width_15 w-s-no" ng-bind="accountSettledInvoices.recDt"></td>
														<td class="width_15 w-s-no" ng-bind="accountSettledInvoices.chqNo"></td>
														<td class="width_15 w-s-no" ng-bind="accountSettledInvoices.chqDt"></td>													
														<td class="width_15 w-s-no" ng-bind="accountSettledInvoices.localAmt | number:2"></td>
														<td class="width_15 w-s-no" ng-bind="accountSettledInvoices.usdAmt | number:2"></td>														
														<td class="width_15 w-s-no" ng-bind="accountSettledInvoices.localAmtAed | number:2"></td>
														<td class="width_10 w-s-no" ng-bind="accountSettledInvoices.lpoNo"></td>
														<td class="width_10 w-s-no" ng-bind="accountSettledInvoices.lpoTCAmount | number:2"></td>
														<td class="width_10 w-s-no" ng-bind="accountSettledInvoices.lpoBCAmount | number:2"></td>
													</tr>
												</tbody>
											</table>
										</div>
										<footer class="panel-footer panel-footer-list">
											 <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
										</div> <!-- /widget-body -->
									</div> <!-- /panel-body -->
								</div>
							</div>
						</div>		
					</form>
				</div>
				<!-- /panel-body -->
			</div>
			<!-- /panel-default -->
		</div>
	</div>
</div>