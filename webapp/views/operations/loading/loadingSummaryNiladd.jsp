<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Operation</a></li>
				<li><a x-ui-sref="app.operations.loading">Loading</a></li>
				<li><a x-ui-sref="app.operations.loading.loadingsummary">Loading
						Summary</a></li>
				<li><a x-ui-sref="">NIL Add</a></li>
			</ol>
		</div>
		<div class="panel-body">

			<section widget-grid id="widget-grid">
				<div class="row">
					<article class="col-sm-12">

						<div class="panel-body">
							<form class="form-horizontal" name="loadingSummaryForm"
								novalidate>
								<div class="row book-widget-row">
									<div class="col-lg-12">
										<div class="col-sm-12 col-md-3 col-lg-3">
											<div class="form-group">
												<label class="col-md-5 control-label">Vessel</label>
												<div class="col-md-7">
													<label class="padding-left-10 control-label">{{loadingSummaryAdd.vessel}}</label>
												</div>
											</div>
										</div>
										<div class="col-sm-12 col-md-3 col-lg-3">

											<div class="form-group">
												<label class="col-md-5 control-label">Voyage</label>
												<div class="col-md-7">
													<label class="col-md-15 control-label text-left">{{loadingSummaryAdd.voyage}}</label>
												</div>
											</div>


										</div>
										<div class="col-sm-12 col-md-3 col-lg-3">

											<div class="form-group">
												<label class="col-md-5 control-label">POL</label>
												<div class="col-md-7">
													<label class="col-md-15 control-label text-left">{{loadingSummaryAdd.pol}}</label>
												</div>
											</div>


										</div>
										<div class="col-sm-12 col-md-3 col-lg-3">

											<div class="form-group">
												<label class="col-md-5 control-label">Rotation No:</label>
												<div class="col-md-7"></div>
											</div>


										</div>

									</div>
									<div class="col-lg-12">
										<div class="col-sm-12 col-md-4 col-lg-4">
											<div class="form-group">
												<label class="col-md-4 control-label">Sailing Date</label>
												<div class="col-md-7">
													<div class="input-group input-append date">
														<ng-bs3-datepicker
															data-ng-model="loadingSummaryAdd.sailingDate"
															date-format="DD/MM/YYYY HH:mm" />
													</div>
												</div>

											</div>
										</div>
									</div>

									<div class="row">
										<div class="col-sm-12 col-md-12 col-lg-12" id="viewAddNILLoading">
											<div class="col-lg-12">
												<div class="col-sm-12 col-md-4 col-lg-4">
													<div class="form-group">
														<div class="col-md-7 p-t-6">
															<label class="i-checks m-b-none"> <input
																type="checkbox" data-ng-model="globalCheck"
																data-ng-click="globalCheckBox1(globalCheck)"> <i></i><span
																class="padder-md">Check All</span></label>
														</div>
													</div>
												</div>
											</div>

											<div class="well book-widget-well">
												<div
													style="overflow: scroll; height: 250px; width: 100%; overflow-x: hidden; overflow-y: hidden;">
													<div id="loadingSummaryAddNILHandson" class="handsontable"></div>
												</div>
											</div>
										</div>
									</div>
									<br>

									<div class="form-actions">
										<div class="row">
											<div class="col-md-12">
												<button class="btn btn-success" type="submit" ng-model="add"
													ng-click="loadSummaryNIL(loadingSummaryAdd)"> 
													<i class="fa fa-save"></i> Load
												</button>

												<button class="btn btn-danger"
													ng-click="cancelloadingsummary()" type="button">
													<i class="fa fa-close"></i> Cancel
												</button>
											</div>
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