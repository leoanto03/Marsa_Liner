	<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" role="form" ng-submit="load()">
				<div class="row">
					<div class="col-sm-8 col-md-5 col-lg-4">
						<div class="form-group">
							<label class="col-md-4 control-label">Invoice No <span style="color: red;">*</span></label>
							<div class="col-md-8">
								<div class="input-group">
									<input type="text" class="form-control" ng-model="form.invoiceNo" maxlength="30" ng-disabled="busy" placeholder="MOS...">
									<span class="input-group-btn">
										<button class="btn btn-primary" type="submit" ng-disabled="busy"><i class="fa fa-search"></i> Load</button>
									</span>
								</div>
							</div>
						</div>
					</div>
				</div>
			</form>

			<div class="alert alert-info" ng-show="busy"><i class="fa fa-spinner fa-spin"></i> {{busyText}}</div>
			<div class="alert alert-danger" ng-if="data && !data.success">{{data.message}}</div>

			<div ng-if="data && data.success">
				<div class="alert alert-danger" ng-if="!data.expressAvailable">
					<strong>Express cannot be used now.</strong> {{data.expressError}}
				</div>

				<div class="row">
					<div class="col-sm-12 col-md-6">
						<table class="table table-condensed table-bordered">
							<tbody>
								<tr><th class="col-xs-4">Invoice No</th><td>{{data.invoice.docNo}}</td></tr>
								<tr><th>Invoice Date</th><td>{{data.invoice.docDate}}</td></tr>
								<tr><th>Created By</th><td>{{data.invoice.createdBy}} {{data.invoice.createdByName}}</td></tr>
								<tr><th>Agent Group</th>
									<td>{{data.agentGroups || 'None'}}
										<span class="label label-success" ng-if="data.creatorInGroup">{{data.requiredGroup}}</span>
										<span class="label label-danger" ng-if="!data.creatorInGroup">not in {{data.requiredGroup || 'the sync group'}}</span>
									</td></tr>
								<tr><th>Approval Status</th>
									<td><span class="label" ng-class="labelClass(data.invoice.approvalStatus)">{{data.invoice.approvalStatus}}</span></td></tr>
								<tr><th>Invoice Sync Status</th>
									<td><span class="label" ng-class="labelClass(data.invoice.syncStatus)">{{data.invoice.syncStatus}}</span>
										<strong ng-if="data.invoice.expressNo">{{data.invoice.expressNo}}</strong></td></tr>
							</tbody>
						</table>
					</div>
					<div class="col-sm-12 col-md-6">
						<table class="table table-condensed table-bordered">
							<tbody>
								<tr><th class="col-xs-4">Customer</th><td>{{data.customerName}}</td></tr>
								<tr><th>Payer</th><td>{{data.payerName}}</td></tr>
								<tr><th>BL No</th><td>{{data.blNo}}</td></tr>
								<tr><th>Currency / Ex. Rate</th><td>{{data.invoice.currency}} / {{data.exchangeRate}}</td></tr>
								<tr><th>Total BC / TC</th>
									<td>{{data.invoice.totalBc | number:2}} / {{data.invoice.totalTc | number:2}} {{data.invoice.currency}}</td></tr>
								<tr><th>Last Attempt</th>
									<td><span ng-if="data.invoice.attempts">{{data.invoice.lastAttemptAt}}, attempt {{data.invoice.attempts}}, by {{data.invoice.lastInitiatedBy}}</span>
										<span ng-if="!data.invoice.attempts">-</span></td></tr>
							</tbody>
						</table>
					</div>
				</div>

				<div class="alert alert-warning" ng-if="data.blockers.length">
					<strong>This invoice cannot be synced:</strong>
					<ul><li ng-repeat="b in data.blockers track by $index">{{b}}</li></ul>
				</div>
				<div class="alert alert-info" ng-if="data.notes.length">
					<ul><li ng-repeat="n in data.notes track by $index">{{n}}</li></ul>
				</div>

				<div class="table-responsive">
					<table class="table table-striped table-bordered table-condensed">
						<thead>
							<tr>
								<th>Document</th>
								<th>Document No</th>
								<th>Date</th>
								<th>Created By</th>
								<th class="text-right">Amount BC</th>
								<th class="text-right">Amount TC</th>
								<th>Approval Status</th>
								<th>Sync Status</th>
								<th>Express No</th>
								<th>Reason</th>
							</tr>
						</thead>
						<tbody>
							<tr ng-repeat="d in documents track by d.docType + d.docNo">
								<td>{{d.docType === 'INV' ? 'Invoice' : 'Credit Note'}}</td>
								<td>{{d.docNo}}</td>
								<td>{{d.docDate}}</td>
								<td>{{d.createdBy}} {{d.createdByName}}</td>
								<td class="text-right">{{d.totalBc | number:2}}</td>
								<td class="text-right">{{d.totalTc | number:2}}</td>
								<td><span class="label" ng-class="labelClass(d.approvalStatus)">{{d.approvalStatus}}</span></td>
								<td><span class="label" ng-class="labelClass(d.syncStatus)">{{d.syncStatus}}</span></td>
								<td>{{d.expressNo}}</td>
								<td><div ng-repeat="line in lines(d.reason) track by $index">{{line}}</div></td>
							</tr>
							<tr ng-if="!data.creditNotes.length">
								<td colspan="10" class="text-center text-muted">No credit note for this invoice.</td>
							</tr>
						</tbody>
					</table>
				</div>

				<div ng-if="data.results.length">
					<h4>{{resultTitle}}</h4>
					<div class="table-responsive">
						<table class="table table-bordered table-condensed">
							<thead>
								<tr>
									<th>Document</th>
									<th>Document No</th>
									<th>Result</th>
									<th>Express No</th>
									<th>Message</th>
								</tr>
							</thead>
							<tbody ng-repeat="r in data.results track by r.docType + r.docNo">
								<tr>
									<td>{{r.docType === 'INV' ? 'Invoice' : 'Credit Note'}}</td>
									<td>{{r.docNo}}</td>
									<td><span class="label" ng-class="labelClass(r.status)">{{resultText(r.status)}}</span></td>
									<td>{{r.status === 'CHECKED' ? '' : r.expressNo}}</td>
									<td>
										<div ng-repeat="line in lines(r.message) track by $index">{{line}}</div>
										<div class="text-warning" ng-repeat="w in r.warnings track by $index"><i class="fa fa-warning"></i> {{w}}</div>
										<a href="" ng-if="r.ledger.length" ng-click="r.showLedger = !r.showLedger">
											{{r.showLedger ? 'Hide' : 'Show'}} the Express ledger lines</a>
									</td>
								</tr>
								<tr ng-if="r.showLedger">
									<td colspan="5">
										<table class="table table-condensed">
											<thead>
												<tr>
													<th>Account</th>
													<th>Sub Account</th>
													<th class="text-right">Debit BC</th>
													<th class="text-right">Credit BC</th>
													<th class="text-right">Debit TC</th>
													<th class="text-right">Credit TC</th>
													<th class="text-right">Debit Local</th>
													<th class="text-right">Credit Local</th>
												</tr>
											</thead>
											<tbody>
												<tr ng-repeat="g in r.ledger track by $index">
													<td>{{g.account}} {{g.account_name}}</td>
													<td>{{g.sub_account}}</td>
													<td class="text-right">{{g.debit_bc | number:2}}</td>
													<td class="text-right">{{g.credit_bc | number:2}}</td>
													<td class="text-right">{{g.debit_tc | number:2}}</td>
													<td class="text-right">{{g.credit_tc | number:2}}</td>
													<td class="text-right">{{g.debit_local | number:2}}</td>
													<td class="text-right">{{g.credit_local | number:2}}</td>
												</tr>
											</tbody>
										</table>
									</td>
								</tr>
							</tbody>
						</table>
					</div>
				</div>
			</div>

			<div class="form-actions">
				<div class="row">
					<div class="col-md-12">
						<button class="btn btn-danger" type="button" ng-click="back()" ng-disabled="busy">
							<i class="fa fa-close"></i> Back
						</button>
						<button class="btn btn-default" type="button" ng-if="data.success" ng-click="check()" ng-disabled="busy || !data.canCheck">
							<i class="fa fa-check"></i> Check
						</button>
						<button class="btn btn-success" type="button" ng-if="data.success && data.syncRight" ng-click="sync()" ng-disabled="busy || !data.canSync">
							<i class="fa fa-exchange"></i> Sync to Express
						</button>
					</div>
				</div>
			</div>
		</div>
	</div>
</div>
