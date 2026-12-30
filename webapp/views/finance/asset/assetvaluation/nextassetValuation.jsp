
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="assetCategoryAddForm" novalidate
				method="post">
				<div class="row">



					<div id="content">
						<section data-widget-grid id="widget-grid">
							<div class="row">
								<article class="col-sm-12">
									<div data-jarvis-widget id="standard-datatable-widget">
										<div role="content">
											<div class="widget-body no-padding">
												<div
													class="dataTables_wrapper form-inline dt-bootstrap no-footer ui-jqgrid ui-corner-all"
													data-st-table="displayedCollectionAppreciation"
													data-st-safe-src="rowCollectionAppreciation">
													<table id="dt_basic"
														class="table table-striped table-bordered table-hover dataTable no-footer"
														role="grid" aria-describedby="dt_basic_info">
														<thead class="dataTables-Main-Head">
															<tr>
																<th class="width_1 text-center table-heading"><label
																	class="i-checks m-b-none"> <input
																		type="checkbox" ng-model="selectedAll"
																		ng-change="checkAllDepreciation(rowCollectionAppreciation,selectedAll)">
																		<i></i>
																</label></th>
																<th class="sorting width_10" st-sort="">Asset</th>
																<th class="sorting width_10" st-sort="">Valuation
																	Type</th>
																<th class="sorting width_10" st-sort="">Current
																	Valuation</th>
																<th class="sorting width_10" st-sort="">After
																	Valuation</th>
																<th class="sorting width_10" st-sort="">Current
																	Valuation Date</th>
																<th class="sorting width_10" st-sort="">Next
																	Valuation Date</th>

															</tr>
														</thead>
														<tbody class="dataTables-Main-Body">
															<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
																ng-repeat="assetApprDetail in displayedCollectionAppreciation">
																<td><label class="i-checks m-b-none"> <input
																		type="checkbox" ng-model="assetApprDetail.select">
																		<i></i>
																</label></td>
																<td>{{assetApprDetail.assetName}}</td>
																<td>{{assetApprDetail.valType}}</td>
																<td>{{assetApprDetail.currValue}}</td>
																<td>{{assetApprDetail.afterValuation}}</td>
																<td>{{assetApprDetail.startDate}}</td>
																<td>{{assetApprDetail.endDate}}</td>
															</tr>
														</tbody>
													</table>
													<div class="dt-toolbar-footer"
														data-smart-include="views/layout/toolbar-footer.tpl"></div>
												</div>
											</div>

										</div>

									</div>

								</article>

							</div>
						</section>
					</div>

				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" type="submit"
								ng-click="save(rowCollectionAppreciation)">
								<i class="fa fa-save"></i> Valuate
							</button>
							<button class="btn btn-danger" type="button"
								class="btn btn-success" ng-click="cancel()">
								<i class="fa fa-close"></i> Cancel
							</button>
							<button class="btn btn-primary" type="button"
								class="btn btn-success" ng-click="exportfile(rowCollectionAppreciation)">
								Export Excel</button>

						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>