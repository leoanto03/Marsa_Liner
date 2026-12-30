<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<section widget-grid id="widget-grid">
				<div class="row">
					<article class="col-sm-12">
						<div class="panel-body">
							<form class="form-horizontal" name="adminBudgetForm" novalidate method="post">
								<div class="row">
									<div class="col-lg-12">
										<fieldset>
											<div class="col-lg-6">
												<div class="form-group">
													<label class="col-md-4 control-label">From Date</label>
													<div class="col-md-6">
														<bootstrapdatepicker property="adminBudget.fromDate"
															id="from_date"></bootstrapdatepicker>
													</div>
												</div>
											</div>
											<div class="col-lg-6">
												<div class="form-group">
													<label class="col-md-4 control-label">To Date</label>
													<div class="col-md-6">
														<bootstrapdatepicker property="adminBudget.toDate"
															id="to_date"></bootstrapdatepicker>
													</div>
												</div>
											</div>
										</fieldset>
									</div>
									<div class="col-lg-12">
										<fieldset>
											<div class="col-lg-6">
												<div class="form-group">
													<label class="col-md-4 control-label">Cost Centre</label>
													<div class="col-md-6">
														<selectivity list="costCentreList"
															property="adminBudget.costCentre" id="cost_centre_id"></selectivity>
													</div>
												</div>
												<div class="form-group">
													<label class="col-md-4 control-label">Current Year</label>
													<div class="col-md-6">
														<input type="text" class="form-control text-right" 
														ng-model="adminBudget.currentYear" readonly />
													</div>
												</div>
											</div>
											<div class="col-lg-6">
												<div class="form-group">
													<label class="col-md-4 control-label">Account Head</label>
													<div class="col-md-6">
														<selectivity list="accountHeadList"
															property="adminBudget.accountHead" id="account_head_id"></selectivity>
													</div>
												</div>
											</div>
										</fieldset>
									</div>
									<div class="col-lg-12 col-md-12 col-sm-12">
										<table class="table table-striped b-t b-light">
											<thead>
												<tr>
													<th colspan=1 class="width_20"></th>
													<th colspan=1 class="width_30 text-center">Current Year</th>
													<th colspan=1 class="width_50 text-center">Previous Year</th>
												</tr>
											</thead>
											<tbody>
												<tr>
													<td>Volume Expectation</td>
													<td class="width_20">
														<div class="col-xs-8 div-center">
															<input type="text" class="form-control input-sm"
																data-ng-model="adminBudget.currentVolume" />
														</div>
													</td>
													<td class="width_20">
														<div class="row">
															<div class="col-xs-4">
																<input type="text" class="form-control input-sm text-right" 
																	name="Empty Tues"
																	data-ng-model="adminBudget.emptyTues" />
															</div>
															<div class="col-xs-4">
																<input type="text" class="form-control input-sm text-right"
																	name="Laden Tues"
																	data-ng-model="adminBudget.ladenTues" />
															</div>
															<div class="col-xs-4">
																<input type="text" class="form-control input-sm text-right"
																	name="Total Tues" data-ng-model="adminBudget.totalTues" />
															</div>
														</div>
													</td>

												</tr>
												<tr>
													<td>Variance Expected</td>
													<td class="width_20">
														<div class="col-xs-8 div-center">
															<input type="text" class="form-control input-sm" 
															data-ng-model="adminBudget.currentvariance" 
															ng-keyup="calculateCurrentVolume(adminBudget.currentvariance)" />
														</div>
													</td>
													<td class="width_20">
														<div class="col-xs-4 div-center">
															<input type="text" class="form-control input-sm"
																data-ng-model="adminBudget.previousVariance" />
														</div>
													</td>
												</tr>
												<tr>
													<td>Per Teu Cost</td>
													<td class="width_20">
														<div class="col-xs-8 div-center">
															<input type="text" class="form-control input-sm"
																data-ng-model="adminBudget.currentPerTeuCost" />
														</div>
													</td>
													<td class="width_20">
														<div class="col-xs-4 div-center">
															<input type="text" class="form-control input-sm"
																data-ng-model="adminBudget.previousPerTeuCost" />
														</div>
													</td>
												</tr>													
												<tr>
													<td>Total (Account Head Wise)</td>
													<td class="width_20">
														<div class="col-xs-8 div-center">
															<input type="text" class="form-control input-sm"
																data-ng-model="adminBudget.currentTotalAccount" />
														</div>
													</td>
													<td class="width_20">
														<div class="col-xs-4 div-center">
															<input type="text" class="form-control input-sm"
																data-ng-model="adminBudget.previousTotalAccount" />
														</div>
													</td>
												</tr>
												<tr>
													<td>Total (Cost Centre Wise)</td>
													<td class="width_20">
														<div class="col-xs-8 div-center">
															<input type="text" class="form-control input-sm"
																data-ng-model="adminBudget.currentTotalCostCentre" />
														</div>
													</td>
													<td class="width_20">
														<div class="col-xs-4 div-center">
															<input type="text" class="form-control input-sm"
																data-ng-model="adminBudget.previousTotalCostCentre" />
														</div>
													</td>
												</tr>
												<tr>
													<td>Total (Period Wise)</td>
													<td class="width_20">
														<div class="col-xs-8 div-center">
															<input type="text" class="form-control input-sm"
																data-ng-model="adminBudget.currentTotalPeriod" />
														</div>
													</td>
													<td class="width_20">
														<div class="col-xs-4 div-center">
															<input type="text" class="form-control input-sm"
																data-ng-model="adminBudget.previousTotalPeriod" />
														</div>
													</td>
												</tr>
												<tr>
													<td>Increase / Decrease</td>
													<td class="width_20">
														<div class="col-xs-8 div-center">
															<input type="text" class="form-control input-sm"
																data-ng-model="adminBudget.increaseDecrease"
																ng-keyup="calculateCurrentCurrentPerTueCost(adminBudget.increaseDecrease)" />
														</div>
													</td>
													<td></td>
												</tr>
											</tbody>
										</table>
									</div>
								</div>
								<div class="form-actions">
									<div class="row">
										<div class="col-md-12 text-center">
											<button ng-model="add" class="btn btn-success" ng-click="generateAdminBudgetProjection(adminBudgetForm,adminBudget)"
												class="btn btn-success"> Generate</button>
												<button ng-model="add" class="btn btn-danger" ng-click="cancel()"
												class="btn btn-success"><i class="fa fa-close"></i> Cancel</button>
										</div>
									</div>
								</div>
							</form>
						</div>
					</article>
				</div>
			</section>
		</div>
	</div>
</div>