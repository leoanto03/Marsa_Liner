<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="agentSoaSearchForm">
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">

						<div class="col-sm-3 col-md-3 col-lg-3">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label"> Company
										<span style="color: red;">*</span>
									</label>
									<div class="col-md-7">
										<select id="txtCompanyCode" multiple="multiple" name="multiselect[]"
											ng-model="agentSoa.objCompanyCodes"
											ng-options="option.id as option.text for option in companyList"
											data-dropdownmultiselect>
											<option data-ng-repeat="option in companyList" value="{{getOptionId(option)}}"
												ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option>
										</select>
									</div>
								</div>
							</fieldset>
						</div>

						<!-- ==== MULTI-SELECT SWITCH POINT : Agent ==================
						     To let several agents be picked at once, replace the
						     <selectivity> below with the same multiselect markup the
						     Company filter above uses:

						       <select id="txtAgentCode" multiple="multiple"
						               name="multiselect[]" ng-model="agentSoa.objAgentCodes"
						               ng-options="o.id as o.text for o in agentList"
						               data-dropdownmultiselect>
						         <option data-ng-repeat="o in agentList" value="{{getOptionId(o)}}"
						                 ng-selected="isOptionSelected(o)"
						                 data-ng-bind-template="{{o.text}}"></option>
						       </select>

						     then do the matching change in agentSoaCtrl.js (search for
						     the same marker there). Nothing in the database or the Java
						     layer needs to change - both already handle a comma
						     separated list of agents and one grid row per agent.
						     ========================================================= -->
						<div class="col-sm-3 col-md-3 col-lg-3">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label"> Agent
										<span style="color: red;">*</span>
									</label>
									<div class="col-md-7">
										<selectivity list="agentList" property="agentSoa.agentCode" id="agentCode"
											object="agentCode"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>

						<div class="col-sm-3 col-md-3 col-lg-3">
							<fieldset>
								<div class="form-group">
									<label class="control-label col-md-5">From Date
										<span style="color: red;">*</span>
									</label>
									<div class="col-md-7">
										<div class="input-group input-append date" id="agentSoa_fromDate">
											<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
												ng-model="agentSoa.fromDate" name="fromDate" id="fromDate">
											<span class="input-group-addon add-on">
												<span class="glyphicon glyphicon-calendar"></span>
											</span>
										</div>
									</div>
								</div>
							</fieldset>
						</div>

						<div class="col-sm-3 col-md-3 col-lg-3">
							<fieldset>
								<div class="form-group">
									<label class="control-label col-md-5">To Date
										<span style="color: red;">*</span>
									</label>
									<div class="col-md-7">
										<div class="input-group input-append date" id="agentSoa_toDate">
											<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
												ng-model="agentSoa.toDate" name="toDate" id="toDate">
											<span class="input-group-addon add-on">
												<span class="glyphicon glyphicon-calendar"></span>
											</span>
										</div>
									</div>
								</div>
							</fieldset>
						</div>

					</div>
				</div>

				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-3 col-md-3 col-lg-3">
							<fieldset>
								<div class="form-group">
									<label class="control-label col-md-5">Currency</label>
									<div class="col-md-7">
										<select class="form-control input-sm" id="currency" ng-model="agentSoa.currency">
											<option value="USD">USD</option>
											<option value="AED">AED</option>
										</select>
									</div>
								</div>
							</fieldset>
						</div>
					</div>
				</div>

				<a id="agentSoaExport" style="display: none" ng-href="{{ 'filePath/' + exportedFileName }}"
					download="{{ exportedFileName }}"></a>
				<a id="agentSoaStatementExport" style="display: none" ng-href="{{ 'filePath/' + exportedStatementName }}"
					download="{{ exportedStatementName }}"></a>

				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" ng-click="viewAgentSoa()" ng-disabled="isLoading">
								<i class="fa fa-search"></i>View Report
							</button>
							<button class="btn btn-primary" ng-click="exportAgentSoaExcel()" ng-disabled="isExporting">
								Export Excel
							</button>
							<button class="btn btn-info" type="reset" ng-click="formreset()">
								<i class="fa fa-undo"></i>Reset
							</button>
						</div>
					</div>
				</div>

				<!-- ============================================================
				     NET AGENT POSITION
				     ============================================================ -->
				<div class="row" ng-if="showReportSection">
					<div class="col-xs-12">
						<div class="panel panel-default panel-default-list agent-soa-net">
							<div class="panel-heading agent-soa-section-head">
								NET AGENT POSITION &nbsp;&ndash;&nbsp; {{summary.agentCode}} - {{summary.agentName}}
							</div>
							<div class="panel-body padding-0">
								<div class="table-responsive">
									<table class="table table-striped table-hover dataTable no-footer">
										<tbody class="dataTables-Main-Body">
											<tr>
												<td class="width_40">
													<span class="agent-soa-badge agent-soa-badge-payer">Payer</span>
													&nbsp;Receivable Outstanding
												</td>
												<td class="text-right">{{ (isAed ? summary.receivableBalanceAed : summary.receivableBalance) | number:2 }}</td>
												<td>{{ agentSoa.currency }}</td>
											</tr>
											<tr>
												<td>
													<span class="agent-soa-badge agent-soa-badge-supplier">Supplier</span>
													&nbsp;Payable Outstanding
												</td>
												<td class="text-right">{{ (isAed ? summary.payableBalanceAed : summary.payableBalance) | number:2 }}</td>
												<td>{{ agentSoa.currency }}</td>
											</tr>
											<tr class="agent-soa-net-total">
												<td>Net Agent Position</td>
												<td class="text-right">{{ (isAed ? summary.netBalanceAed : summary.netBalance) | number:2 }}</td>
												<td>{{ agentSoa.currency }}</td>
											</tr>
										</tbody>
									</table>
								</div>
							</div>
						</div>
					</div>
				</div>

				<!-- ============================================================
				     CONSOLIDATED - ONE row for the agent carrying BOTH sides.
				     Expanding it shows two colour coded breakup blocks: a blue
				     payer block with the SOA Customer columns and an amber
				     supplier block with the Payable AgeWise columns. Each party
				     code links to its own Statement Of Account popup.
				     ============================================================ -->
				<div class="row" ng-if="showReportSection">
					<div class="col-xs-12">
						<div class="panel panel-default panel-default-list">
							<div class="panel-heading agent-soa-section-head">
								CONSOLIDATED &nbsp;&ndash;&nbsp; Payer &amp; Supplier
							</div>
							<div class="panel-body padding-0 agent-soa-consolidated-body">
								<div class="table-responsive">
									<table class="table table-striped table-hover dataTable no-footer">
										<thead class="dataTables-Main-Head">
											<tr>
												<th class="agent-soa-toggle-col"></th>
												<th class="agent-soa-slno">Sl. No</th>
												<th class="agent-soa-th-payer">Payer</th>
												<th class="agent-soa-th-supplier">Supplier</th>
												<th class="text-right">Receivable Outstanding</th>
												<th class="text-right">Payable Outstanding</th>
												<th class="text-right">Net</th>
											</tr>
										</thead>
										<tbody class="dataTables-Main-Body">
											<tr ng-repeat-start="row in agentRows" class="agent-soa-row-agent">
												<td>
													<span class="agent-soa-toggle" ng-click="toggleBreakup(row)"
														title="Show transaction breakup">{{ row.expanded ? '&minus;' : '+' }}</span>
												</td>
												<td>{{$index + 1}}</td>
												<td class="agent-soa-party-cell agent-soa-cell-payer">
													<a href="javascript:void(0)" class="agent-soa-link"
														ng-repeat="p in row.payers"
														ng-click="openStatement(row, 'PAYER', p)"
														title="Open Statement Of Account">{{ p }}</a>
													<span ng-if="!row.payers.length" class="agent-soa-none">&ndash;</span>
												</td>
												<td class="agent-soa-party-cell agent-soa-cell-supplier">
													<a href="javascript:void(0)" class="agent-soa-link"
														ng-repeat="sp in row.suppliers"
														ng-click="openStatement(row, 'SUPPLIER', sp)"
														title="Open Statement Of Account">{{ sp }}</a>
													<span ng-if="!row.suppliers.length" class="agent-soa-none">&ndash;</span>
												</td>
												<td class="text-right"
													ng-class="{'agent-soa-amount-neg': (isAed ? row.receivableAmountAed : row.receivableAmount) < 0}">
													{{ (isAed ? row.receivableAmountAed : row.receivableAmount) | number:2 }}
												</td>
												<td class="text-right"
													ng-class="{'agent-soa-amount-neg': (isAed ? row.payableAmountAed : row.payableAmount) < 0}">
													{{ (isAed ? row.payableAmountAed : row.payableAmount) | number:2 }}
												</td>
												<td class="text-right agent-soa-net-cell"
													ng-class="{'agent-soa-amount-neg': (isAed ? row.netAmountAed : row.netAmount) < 0}">
													{{ (isAed ? row.netAmountAed : row.netAmount) | number:2 }}
												</td>
											</tr>

											<!-- two colour coded breakup blocks -->
											<tr ng-repeat-end ng-if="row.expanded">
												<td colspan="7" class="agent-soa-breakup-cell">
													<div class="agent-soa-breakup-wrap">

														<!-- PAYER block : SOA Customer column set -->
														<div class="agent-soa-breakup">
															<div class="agent-soa-breakup-title agent-soa-breakup-title-payer">
																PAYER &nbsp;&ndash;&nbsp; Receivable
															</div>
															<table class="table table-bordered table-condensed">
																<thead>
																	<tr>
																		<th>Payer</th>
																		<th>Transaction No.</th>
																		<th>Transaction Date</th>
																		<th>Transaction Amount</th>
																		<th>Received Amount</th>
																		<th>Balance Amount</th>
																		<th>Age in Days</th>
																		<th>Vessel</th>
																		<th>Voyage</th>
																		<th>POL</th>
																		<th>POD</th>
																		<th>Sailing Date</th>
																		<th>Service</th>
																		<th>Location</th>
																	</tr>
																</thead>
																<tbody>
																	<tr ng-repeat="d in row.payerBreakup">
																		<td>{{d.partyCode}}</td>
																		<td>{{d.transactionNo}}</td>
																		<td class="asoa-c">{{d.transactionDate}}</td>
																		<td class="text-right">{{ (isAed ? d.transactionAmountAed : d.transactionAmount) | number:2 }}</td>
																		<td class="text-right">{{ (isAed ? d.settledAmountAed : d.settledAmount) | number:2 }}</td>
																		<td class="text-right">{{ (isAed ? d.balanceAmountAed : d.balanceAmount) | number:2 }}</td>
																		<td class="text-right">{{d.ageInDays}}</td>
																		<td class="asoa-c">{{d.vessel}}</td>
																		<td class="asoa-c">{{d.voyage}}</td>
																		<td class="asoa-c">{{d.pol}}</td>
																		<td class="asoa-c">{{d.pod}}</td>
																		<td class="asoa-c">{{d.sailingDate}}</td>
																		<td class="asoa-c">{{d.service}}</td>
																		<td>{{d.location}}</td>
																	</tr>
																	<tr ng-if="!row.payerBreakup.length">
																		<td colspan="14" class="agent-soa-breakup-empty">
																			No payer transactions in the selected period.
																		</td>
																	</tr>
																</tbody>
															</table>
														</div>

														<!-- SUPPLIER block : Payable AgeWise column set -->
														<div class="agent-soa-breakup agent-soa-breakup-supplier">
															<div class="agent-soa-breakup-title agent-soa-breakup-title-supplier">
																SUPPLIER &nbsp;&ndash;&nbsp; Payable
															</div>
															<table class="table table-bordered table-condensed">
																<thead>
																	<tr>
																		<th>Supplier</th>
																		<th>Invoice No</th>
																		<th>Invoice Date</th>
																		<th>Invoice Amount</th>
																		<th>Paid Amount</th>
																		<th>Balance Amount</th>
																		<th>Age in Days</th>
																		<th>Below 15 Days</th>
																		<th>Days 30</th>
																		<th>Days 45</th>
																		<th>Days 90</th>
																		<th>Days 180</th>
																		<th>Above 180 Days</th>
																	</tr>
																</thead>
																<tbody>
																	<tr ng-repeat="d in row.supplierBreakup">
																		<td>{{d.partyCode}}</td>
																		<td>{{d.transactionNo}}</td>
																		<td class="asoa-c">{{d.transactionDate}}</td>
																		<td class="text-right">{{ (isAed ? d.transactionAmountAed : d.transactionAmount) | number:2 }}</td>
																		<td class="text-right">{{ (isAed ? d.settledAmountAed : d.settledAmount) | number:2 }}</td>
																		<td class="text-right">{{ (isAed ? d.balanceAmountAed : d.balanceAmount) | number:2 }}</td>
																		<td class="text-right">{{d.ageInDays}}</td>
																		<td class="text-right">{{d.below15Days | number:2}}</td>
																		<td class="text-right">{{d.days30 | number:2}}</td>
																		<td class="text-right">{{d.days45 | number:2}}</td>
																		<td class="text-right">{{d.days90 | number:2}}</td>
																		<td class="text-right">{{d.days180 | number:2}}</td>
																		<td class="text-right">{{d.above180Days | number:2}}</td>
																	</tr>
																	<tr ng-if="!row.supplierBreakup.length">
																		<td colspan="13" class="agent-soa-breakup-empty">
																			No supplier invoices in the selected period.
																		</td>
																	</tr>
																</tbody>
															</table>
														</div>

													</div>
												</td>
											</tr>

											<tr ng-if="!agentRows.length">
												<td colspan="7" class="text-center">
													Nothing mapped to this agent has activity in the selected period.
												</td>
											</tr>
										</tbody>
									</table>
								</div>
							</div>
						</div>
					</div>
				</div>

			</form>
		</div>
		<!-- /panel-body -->
	</div>
	<!-- /panel-default -->
</div>
<!-- /wrapper-md -->

<!-- ════════════════════════════════════════════════════════════════════
     PAYER STATEMENT OF ACCOUNT - same layout as the SOA Customer popup
     ════════════════════════════════════════════════════════════════════ -->
<script type="text/ng-template" id="agentPayerSoaModal">
	<div class="modal-header asoa-modal-header">
		<h4 class="modal-title asoa-modal-title">
			<i class="fa fa-list"></i> Payer Statement Of Account
			<button type="button" class="close asoa-modal-close" ng-click="closeStatement()">
				<span>&times;</span>
			</button>
		</h4>
	</div>

	<div class="modal-body asoa-modal-body">
		<div class="asoa-party-bar">
			<div class="row">
				<div class="col-md-4"><strong>Agent : </strong> {{stmtAgentDisplay}}</div>
				<div class="col-md-4"><strong>Payer Name : </strong> {{stmtPartyDisplay}}</div>
				<div class="col-md-4 text-right"><strong>As On Date : </strong> {{stmtAsOnDate}}</div>
			</div>
		</div>

		<div class="asoa-section-bar">
			<span>PAYER DETAILS</span>
			<span>As On Date : {{stmtAsOnDate}}</span>
		</div>

		<div class="table-responsive asoa-txn-scroll">
			<table class="table table-bordered table-condensed asoa-txn-table">
				<thead>
					<tr class="asoa-txn-head">
						<th colspan="10" class="asoa-split-border">INVOICE</th>
						<th colspan="6">VOUCHER NO</th>
					</tr>
					<tr class="asoa-txn-head asoa-txn-head-sub">
						<th>Voucher No</th>
						<th>Date</th>
						<th>Ageing<br/>(Days)</th>
						<th>Job No /<br/>Client Ref No</th>
						<th>Vessel</th>
						<th>Voyage</th>
						<th>POL</th>
						<th>POD</th>
						<th>Sailing Date</th>
						<th class="asoa-split-border">Cr ({{agentSoa.currency}})</th>
						<th>Voucher No</th>
						<th>Date</th>
						<th>Cheque No</th>
						<th>Description</th>
						<th>Dr ({{agentSoa.currency}})</th>
						<th>Balance ({{agentSoa.currency}})</th>
					</tr>
					<tr class="asoa-txn-banner">
						<td colspan="16"><strong>Transaction Details</strong></td>
					</tr>
				</thead>
				<tbody>
					<tr ng-repeat="line in stmtLines"
						ng-class="{'asoa-group-even': (line.receiptVoucherNo || line.receiptAmt) && (line.groupIndex % 2 === 0),
						           'asoa-group-odd' : (line.receiptVoucherNo || line.receiptAmt) && (line.groupIndex % 2 !== 0),
						           'asoa-group-top' : (line.receiptVoucherNo || line.receiptAmt) && ($index === 0 || stmtLines[$index-1].groupIndex !== line.groupIndex)}">
						<td>{{line.invoiceNo}}</td>
						<td class="asoa-c">{{line.invoiceDate}}</td>
						<td class="asoa-c">
							<span ng-if="line.ageingDays" class="asoa-age"
								ng-class="line.ageingDays > 90 ? 'asoa-age-high' : (line.ageingDays > 60 ? 'asoa-age-mid' : 'asoa-age-low')">
								{{line.ageingDays}}
							</span>
						</td>
						<td class="asoa-c">{{line.jobNo}}</td>
						<td class="asoa-c">{{line.vessel}}</td>
						<td class="asoa-c">{{line.voyage}}</td>
						<td class="asoa-c">{{line.pol}}</td>
						<td class="asoa-c">{{line.pod}}</td>
						<td class="asoa-c">{{line.sailingDate}}</td>
						<td class="text-right asoa-split-border-body">{{line.invoiceAmt | number:2}}</td>
						<td>{{line.receiptVoucherNo}}</td>
						<td class="asoa-c">{{line.receiptDate}}</td>
						<td class="asoa-c">{{line.chequeNo}}</td>
						<td>{{line.description}}</td>
						<td class="text-right"><span ng-if="line.receiptAmt">{{line.receiptAmt | number:2}}</span></td>
						<td class="text-right"><span ng-if="line.balance">{{line.balance | number:2}}</span></td>
					</tr>
					<tr ng-if="!stmtLines || stmtLines.length == 0">
						<td colspan="16" class="asoa-c">No transactions for this payer as on {{stmtAsOnDate}}.</td>
					</tr>
				</tbody>
			</table>
		</div>

		<div ng-if="stmtAgeing" class="asoa-bucket-wrap">
			<table class="table table-bordered table-condensed asoa-bucket-table">
				<thead>
					<tr class="asoa-bucket-head">
						<th>0-7</th>
						<th>8-15</th>
						<th>16-30</th>
						<th>31-60</th>
						<th>61-90</th>
						<th>91-120</th>
						<th>121-150</th>
						<th>151 &amp; Above</th>
						<th>Un Adjusted</th>
						<th>Total Amt</th>
					</tr>
				</thead>
				<tbody>
					<tr class="text-right">
						<td>{{stmtAgeing.days0to7     | number:2}}</td>
						<td>{{stmtAgeing.days8to15    | number:2}}</td>
						<td>{{stmtAgeing.days16to30   | number:2}}</td>
						<td>{{stmtAgeing.days31to60   | number:2}}</td>
						<td>{{stmtAgeing.days61to90   | number:2}}</td>
						<td>{{stmtAgeing.days91to120  | number:2}}</td>
						<td>{{stmtAgeing.days121to150 | number:2}}</td>
						<td>{{stmtAgeing.above150     | number:2}}</td>
						<td class="asoa-unadjusted">{{stmtAgeing.unAdjusted | number:2}}</td>
						<td>{{stmtAgeing.totalAmount  | number:2}}</td>
					</tr>
				</tbody>
				<tfoot>
					<tr class="asoa-ledger-row">
						<td colspan="9" class="text-right">Ledger Balance As on {{stmtAsOnDate}}</td>
						<td class="text-right">{{stmtAgeing.totalAmount | number:2}}</td>
					</tr>
				</tfoot>
			</table>
		</div>
	</div>

	<div class="modal-footer asoa-modal-footer">
		<button class="btn btn-sm btn-success" ng-click="exportStatement()">
			<i class="fa fa-file-excel-o"></i> Export Excel
		</button>
		<button class="btn btn-sm btn-default" ng-click="closeStatement()">
			<i class="fa fa-times"></i> Close
		</button>
	</div>
</script>

<!-- ════════════════════════════════════════════════════════════════════
     SUPPLIER STATEMENT OF ACCOUNT - same heading structure as the payer one
     ════════════════════════════════════════════════════════════════════ -->
<script type="text/ng-template" id="agentSupplierSoaModal">
	<div class="modal-header asoa-modal-header">
		<h4 class="modal-title asoa-modal-title">
			<i class="fa fa-list"></i> Supplier Statement Of Account
			<button type="button" class="close asoa-modal-close" ng-click="closeStatement()">
				<span>&times;</span>
			</button>
		</h4>
	</div>

	<div class="modal-body asoa-modal-body">
		<div class="asoa-party-bar">
			<div class="row">
				<div class="col-md-4"><strong>Agent : </strong> {{stmtAgentDisplay}}</div>
				<div class="col-md-4"><strong>Supplier Name : </strong> {{stmtPartyDisplay}}</div>
				<div class="col-md-4 text-right"><strong>As On Date : </strong> {{stmtAsOnDate}}</div>
			</div>
		</div>

		<div class="asoa-section-bar asoa-section-bar-supplier">
			<span>SUPPLIER DETAILS</span>
			<span>As On Date : {{stmtAsOnDate}}</span>
		</div>

		<div class="table-responsive asoa-txn-scroll">
			<table class="table table-bordered table-condensed asoa-txn-table">
				<thead>
					<tr class="asoa-txn-head-supplier">
						<th colspan="8" class="asoa-split-border">INVOICE</th>
						<th colspan="5">PAYMENT VOUCHER</th>
					</tr>
					<tr class="asoa-txn-head-supplier asoa-txn-head-sub">
						<th>Invoice No</th>
						<th>Inv Date</th>
						<th>Ageing<br/>(Days)</th>
						<th>Party Inv No</th>
						<th>Party Inv Date</th>
						<th>Currency</th>
						<th>Cr Amt</th>
						<th class="asoa-split-border">Paid Amt</th>
						<th>Pay Voucher No</th>
						<th>Pay Date</th>
						<th>Cheque No</th>
						<th>Description</th>
						<th>Balance</th>
					</tr>
					<tr class="asoa-txn-banner">
						<td colspan="13"><strong>Transaction Details</strong></td>
					</tr>
				</thead>
				<tbody>
					<tr ng-repeat="line in stmtLines">
						<td>{{line.invoiceNo}}</td>
						<td class="asoa-c">{{line.invoiceDate}}</td>
						<td class="asoa-c">
							<span ng-if="line.ageingDays" class="asoa-age"
								ng-class="line.ageingDays > 90 ? 'asoa-age-high' : (line.ageingDays > 60 ? 'asoa-age-mid' : 'asoa-age-low')">
								{{line.ageingDays}}
							</span>
						</td>
						<td class="asoa-c">{{line.partyInvoiceNo}}</td>
						<td class="asoa-c">{{line.partyInvoiceDate}}</td>
						<td class="asoa-c">{{line.currency}}</td>
						<td class="text-right">{{line.invoiceAmt | number:2}}</td>
						<td class="text-right asoa-split-border-body">{{line.paidAmount | number:2}}</td>
						<td>{{line.payVoucherNo}}</td>
						<td class="asoa-c">{{line.payDate}}</td>
						<td class="asoa-c">{{line.chequeNo}}</td>
						<td>{{line.description}}</td>
						<td class="text-right"><span ng-if="line.balance">{{line.balance | number:2}}</span></td>
					</tr>
					<tr ng-if="!stmtLines || stmtLines.length == 0">
						<td colspan="13" class="asoa-c">No transactions for this supplier as on {{stmtAsOnDate}}.</td>
					</tr>
				</tbody>
			</table>
		</div>

		<div ng-if="stmtAgeing" class="asoa-bucket-wrap">
			<table class="table table-bordered table-condensed asoa-bucket-table">
				<thead>
					<tr class="asoa-bucket-head asoa-bucket-head-supplier">
						<th>0-7</th>
						<th>8-15</th>
						<th>16-30</th>
						<th>31-60</th>
						<th>61-90</th>
						<th>91-120</th>
						<th>121-150</th>
						<th>151 &amp; Above</th>
						<th>Un Adjusted</th>
						<th>Total Amt</th>
					</tr>
				</thead>
				<tbody>
					<tr class="text-right">
						<td>{{stmtAgeing.days0to7     | number:2}}</td>
						<td>{{stmtAgeing.days8to15    | number:2}}</td>
						<td>{{stmtAgeing.days16to30   | number:2}}</td>
						<td>{{stmtAgeing.days31to60   | number:2}}</td>
						<td>{{stmtAgeing.days61to90   | number:2}}</td>
						<td>{{stmtAgeing.days91to120  | number:2}}</td>
						<td>{{stmtAgeing.days121to150 | number:2}}</td>
						<td>{{stmtAgeing.above150     | number:2}}</td>
						<td class="asoa-unadjusted">{{stmtAgeing.unAdjusted | number:2}}</td>
						<td>{{stmtAgeing.totalAmount  | number:2}}</td>
					</tr>
				</tbody>
				<tfoot>
					<tr class="asoa-ledger-row">
						<td colspan="9" class="text-right">Ledger Balance As on {{stmtAsOnDate}}</td>
						<td class="text-right">{{stmtAgeing.totalAmount | number:2}}</td>
					</tr>
				</tfoot>
			</table>
		</div>
	</div>

	<div class="modal-footer asoa-modal-footer">
		<button class="btn btn-sm btn-success" ng-click="exportStatement()">
			<i class="fa fa-file-excel-o"></i> Export Excel
		</button>
		<button class="btn btn-sm btn-default" ng-click="closeStatement()">
			<i class="fa fa-times"></i> Close
		</button>
	</div>
</script>
