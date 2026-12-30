
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Finance</a></li>
				<li><a>Reports</a></li>
				<li><a x-ui-sref="app.salesmarketing.vesselallocation">Analytical</a>
				</li>
				<li><a x-ui-sref="">Operation Budget & Projection</a></li>
			</ol>
		</div>
		<div class="panel-body">
			<section widget-grid id="widget-grid">
				<div class="row">
					<article class="col-sm-12">
						<div class="panel-body">
							<form class="form-horizontal" name="operationBudgetForm"
								novalidate>
								<div class="row">
									<div class="col-lg-12">
										<fieldset>
											<div class="col-lg-4">
												<div class="form-group">
													<label class="col-md-4 control-label">Vessel</label>
													<div class="col-md-6">
														<selectivity list="vesselList"
															property="operationBudget.vesselCode" id="vesselCode"
															object="vessel"></selectivity>
													</div>
												</div>
											</div>
											<div class="col-lg-4">
												<div class="form-group">
													<label class="col-md-4 control-label">Voyage</label>
													<div class="col-md-6">
														<selectivity list="voyageList"
															property="operationBudget.voyageId" id="voyage_id"></selectivity>
													</div>
												</div>
											</div>
											<div class="col-lg-4">
												<div class="form-group">
													<label class="col-md-4 control-label">Sector</label>
													<div class="col-md-6">
														<selectivity list="sectorList"
															property="operationBudget.sectorCode" id="sector_id"></selectivity>
													</div>
												</div>
											</div>
										</fieldset>
									</div>
									<div class="col-lg-12">
										<fieldset>
											<div class="col-lg-4">
												<div class="form-group">
													<label class="col-md-4 control-label">From Date</label>
													<div class="col-md-6">
														<bootstrapdatepicker  property="operationBudget.fromDate" id="from_date"></bootstrapdatepicker>
													</div>
												</div>
											</div>
											<div class="col-lg-4">
												<div class="form-group">
													<label class="col-md-4 control-label">To Date</label>
													<div class="col-md-6">
															<bootstrapdatepicker  property="operationBudget.toDate" id="to_date"></bootstrapdatepicker>
													</div>
												</div>
											</div>
											<div class="col-lg-4">
												<div class="form-group">
													<label class="col-md-4 control-label">Account Head</label> <label
														class="col-md-1 control-label"
														ng-if="vesselAllocation.isEdit"></label>
													<div class="col-md-6">
														<selectivity list="sectorList"
															property="operationBudget.sectorCode" id="sector_id"></selectivity>
													</div>
												</div>
											</div>
										</fieldset>
									</div>
									<div class="col-lg-9 div-center">
										<table class="table table-striped b-t b-light">
											<thead>
												<tr>
													<th colspan=1 class="width_30"></th>
													<th colspan=1 class="width_35 text-center">Current
														Year</th>
													<th colspan=1 class="width_35 text-center">Previous
														Year</th>

												</tr>
											</thead>
											<tbody>
												<tr>
													<td>Revenue</td>
													<td class="width_20">
														<div class="col-xs-8 div-center">
															<input type="text" class="form-control input-sm"
																data-ng-model="operationBudget.cYearRevenue" />
														</div>
													</td>
													<td class="width_20">
														<div class="col-xs-8 div-center">
															<input type="text" class="form-control input-sm"
																data-ng-model="operationBudget.pYearRevenue" />
														</div>
													</td>
												</tr>
												<tr>
													<td>Volume Expectation</td>
													<td class="width_20">
														<div class="col-xs-8 div-center">
															<input type="text" class="form-control input-sm"
																data-ng-model="operationBudget.cYearVolumeExpectation" />
														</div>
													</td>
													<td class="width_20">
														<div class="col-xs-8 div-center">
															<input type="text" class="form-control input-sm"
																data-ng-model="operationBudget.pYearVolumeExpectation" />
														</div>
													</td>

												</tr>
												<tr>
													<td>Utilization</td>
													<td class="width_20">
														<div class="col-xs-8 div-center">
															<input type="text" class="form-control input-sm"
																data-ng-model="operationBudget.cYearUtilization" />
														</div>
													</td>
													<td class="width_20">
														<div class="col-xs-8 div-center">
															<input type="text" class="form-control input-sm"
																data-ng-model="operationBudget.pYearUtilization" />
														</div>
													</td>
												</tr>
													<tr>
													<td>Variance Expected</td>
													<td class="width_20">
														<div class="col-xs-8 div-center">
															<input type="text" class="form-control input-sm"
																data-ng-model="operationBudget.cYearVarianceExpected" />
														</div>
													</td>
													<td class="width_20">
														<div class="col-xs-8 div-center">
															<input type="text" class="form-control input-sm"
																data-ng-model="operationBudget.pYearVarianceExpected" />
														</div>
													</td>
												</tr>
												<tr>
													<td>Per Teu Cost</td>
													<td class="width_20">
														<div class="col-xs-8 div-center">
															<input type="text" class="form-control input-sm"
																data-ng-model="operationBudget.cYearPerTeuCost" />
														</div>
													</td>
													<td class="width_20">
														<div class="col-xs-8 div-center">
															<input type="text" class="form-control input-sm"
																data-ng-model="operationBudget.cYearPerTeuCost" />
														</div>
													</td>
												</tr>
												<tr>
													<td>Total (Voyage Wise)</td>
													<td class="width_20">
														<div class="col-xs-8 div-center">
															<input type="text" class="form-control input-sm"
																data-ng-model="operationBudget.cYearVoyageTotal" />
														</div>
													</td>
													<td class="width_20">
														<div class="col-xs-8 div-center">
															<input type="text" class="form-control input-sm"
																data-ng-model="operationBudget.pYearVoyageTotal" />
														</div>
													</td>
												</tr>
												<tr>
													<td>Total (Sector Wise)</td>
													<td class="width_20">
														<div class="col-xs-8 div-center">
															<input type="text" class="form-control input-sm"
																data-ng-model="operationBudget.cYearSectorTotal" />
														</div>
													</td>
													<td class="width_20">
														<div class="col-xs-8 div-center">
															<input type="text" class="form-control input-sm"
																data-ng-model="operationBudget.pYearSectorTotal" />
														</div>
													</td>
												</tr>
												<tr>
													<td>Total (Period Wise)</td>
													<td class="width_20">
														<div class="col-xs-8 div-center">
															<input type="text" class="form-control input-sm"
																data-ng-model="operationBudget.cYearPeriodTotal" />
														</div>
													</td>
													<td class="width_20">
														<div class="col-xs-8 div-center">
															<input type="text" class="form-control input-sm"
																data-ng-model="operationBudget.pYearPeriodTotal" />
														</div>
													</td>
												</tr>
											</tbody>
										</table>
									</div>
									</div>
									<div class="form-actions">
									<div class="row">
				<div class="col-md-12 text-center">
					<button ng-model="add" class="btn btn-success" 
						class="btn btn-success">
						 Generate
					</button>
				</div>
			</div></div>
									
								
							</form>
						</div>
					</article>
				</div>
			</section>
		</div>
	</div>
</div>