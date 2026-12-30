
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="assetValuationForm" method="post"
				novalidate>
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<fieldset>
							<div class="col-md-6">

								<div class="form-group">
									<label class="col-md-4 control-label">Item<span
										style="color: red;">*</span>
									</label>
									<div class="col-md-7">
										<selectivity list="MyItemList" disabled="edit"
											property="assetValue.itemCategoryId" id="itemCategoryId"
											ng-model="assetValue.itemCategoryId" object="itemCategoryId"
											name="itemCategoryId" validation="required"
											friendly-name="Item Category" form-name="assetValuationForm"></selectivity>
									</div>
								</div>
								<!-- <div class="form-group">
									<label class="col-md-4 control-label">Item<span
										style="color: red;">*</span>
									</label>
									<div class="col-md-7">
										<selectivity list="ItemList" ng-if="!edit"
											property="assetValue.itemId" id="itemId"
											ng-model="assetValue.itemId" name="itemId"
											validation="required" object="itemId"
											friendly-name="Item Name" form-name="assetValuationForm"></selectivity>
										<selectivity list="ItemList" ng-if="edit"
											property="assetValue.itemId" id="itemId"
											ng-model="assetValue.itemId" name="itemId"
											validation="required" object="itemId"
											friendly-name="Item Name" disabled="true"
											form-name="assetValuationForm"></selectivity>
									</div>
								</div> -->

								<div class="form-group">
									<label class="col-md-4 control-label">Valuation Type <span
										style="color: red;">*</span>
									</label>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio" class=""
											name="depAppre" value="A" id="valuationTypeId"
											ng-click="valType()" ng-model="assetValue.depAppre"
											ng-change="percentageAgg()"> <i></i> Appreciation
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks" style="margin-left: -11px;"> <input
											type="radio" class="" name="depAppre" value="D"
											id="valuationTypeDepId" ng-click="valType()"
											ng-model="assetValue.depAppre" ng-change="percentageDeg()">
											<i></i> Depreciation
										</label>
									</div>
								</div>
								<div class="form-group" style="display: none;">
									<label class="col-md-4 control-label">Number Of
										Valuation </label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm" name="Name"
											data-ng-model="assetValue.noa" object="Name" id="Name"
											readonly>
									</div>
								</div>


								<div class="form-group">
									<label class="col-md-4 control-label">Number Of
										Valuation </label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm" name="Name"
											data-ng-model="hidden.noa" readonly>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label">Valuation Date</label>
									<div class="col-md-7">
										<ng-bs3-datepicker data-ng-model="assetValue.startDate"
											id="From Date" placeholder="dd/mm/yyyy" name="From Date"
											form-name="assetValuationForm" friendly-name="Start Date" />
									</div>
								</div>

								<div class="form-group">
									<label class="col-md-4 control-label"> Next Period of
										Deprecation<span style="color: red;">*</span>
									</label>
									<div class="col-md-7">
										<ng-bs3-datepicker data-ng-model="assetValue.nextDate"
											id="nextdate" placeholder="dd/mm/yyyy" name="Next Date"
											form-name="assetValuationForm"
											friendly-name="Next Period Date" validation="required" />
									</div>
								</div>

								<div class="form-group" ng-show="endDate">
									<label class="col-md-4 control-label"> End Date </label>
									<div class="col-md-7">
										<ng-bs3-datepicker data-ng-model="assetValue.endDate"
											id="enddate" placeholder="dd/mm/yyyy" name="End Date"
											form-name="assetValuationForm" friendly-name="End Date" />
									</div>
								</div>

							</div>

							<div class="col-md-6">
								<div class="form-group">
									<label class="col-md-4 control-label">Current Purchase
										Value <span style="color: red;">*</span>
									</label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm text-right"
											id="currPurValue" object="currPurValue" name="currPurValue"
											validation="required" friendly-name="Purchase Value"
											form-name="assetValuationForm"
											ng-pattern-restrict="{{numExp}}"
											data-ng-model="assetValue.currPurValue"
											ng-change="currValue()" ng-disabled="edit">
									</div>
								</div>

								<div class="form-group">
									<label class="col-md-4 control-label">Amount Already
										Appreciated</label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm text-right"
											name="Name" data-ng-model="assetValue1.amtaggr"
											placeholder="0" readonly>
									</div>
								</div>


								<div class="form-group">
									<label class="col-md-4 control-label">Amount Already
										Depreciated </label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm text-right"
											name="Name" data-ng-model="assetValue1.amtdep"
											placeholder="0" "
														 readonly>
									</div>
								</div>

								<div class="form-group">
									<label class="col-md-4 control-label"> Current Value </label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm text-right"
											name="Degressive Factor"
											data-ng-model="assetValue1.currValue" readonly>
									</div>
								</div>



								<div class="form-group" id="depFactor" style="display: none"
									ng-if="!detailEdit>
													<label class="col-md-4 control-label">Degressive Factor</label>
													<div class="col-md-6">
														<input type="text"
															class="form-control input-sm text-right"
															name="Degressive Factor"
															data-ng-model="assetValue1.deggressiveFactor" readonly
															ng-change="percentageDeg()">
													</div>
													<div class="col-md-1">
														<label class="control-label">%</label>
													</div>
												</div>									

												<div class="form-group" id="aggFactor">
													<!-- style = "display:none" -->
									<label class="col-md-4 control-label"
										ng-if="assetValue.depAppre == 'A'">Aggressive Factor<span
										style="color: red;">*</span>
									</label> <label class="col-md-4 control-label"
										ng-if="assetValue.depAppre == 'D'">Degressive Factor<span
										style="color: red;">*</span>
									</label>
									<div class="col-md-7">
										<input type="number" class="form-control input-sm text-right"
											ng-if="assetValue.depAppre == 'A'" ng-disabled="disfac"
											name="Aggressive Factor"
											data-ng-model="assetValue1.aggressiveFactor"
											ng-change="percentageAgg()" min=0 max=100
											validation="max:100|numeric|required" friendly-name="Factor">
										<input type="number" class="form-control input-sm text-right"
											ng-if="assetValue.depAppre == 'D'" ng-disabled="disfac"
											name="Degressive Factor"
											data-ng-model="assetValue1.aggressiveFactor"
											ng-change="percentageDeg()" min=0 max=100
											validation="max:100|numeric|required" friendly-name="Factor">
									</div>
								</div>

								<div class="form-group">
									<label class="col-md-4 control-label">After Valuation</label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm text-right"
											name="Name" data-ng-model="assetValue1.afterValuation"
											readonly>
									</div>
								</div>
							</div>
						</fieldset>


						<div class="form-actions">
							<div class="row">
								<div class="col-md-12">
									<button class="btn btn-success" type="button"
										data-ng-if="!detailEdit" ng-disabled="addVal"
										data-ng-click="save(assetValuationForm,assetValue,assetValue1)">
										<i class="fa fa-save"></i> Add
									</button>
									<button class="btn btn-success" type="button"
										ng-if="detailEdit"
										data-ng-click="update(assetValuationForm,assetValue,assetValue1)">
										<i class="fa fa-save"></i> Update
									</button>
								</div>
							</div>
						</div>
						<br>
					</div>
				</div>
				<tabset> <br>
				<tab heading="Asset Valuation"> <br>
				<div
					class="dataTables_wrapper form-inline dt-bootstrap no-footer ui-jqgrid ui-corner-all padding-top-10"
					data-st-table="displayedCollection1"
					data-st-safe-src="rowCollection1">
					<table id="dt_basic"
						class="table table-striped table-bordered table-hover dataTable no-footer"
						role="grid" aria-describedby="dt_basic_info">
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="sorting width_7">Amount Appreciated</th>
								<th class="sorting width_7">Amount Depreciated</th>
								<th class="sorting width_7">Current Value</th>
								<th class="sorting width_7">Factor %</th>
								<th class="sorting width_7">After Valuation</th>
								<th class="sorting width_7">Check Valuation</th>
							</tr>
						</thead>
						<tbody>
							<tr ng-repeat="valuationDtl in assetValue.assetValuation">
								<td>{{valuationDtl.amtaggr}}</td>
								<td>{{valuationDtl.amtdep}}</td>
								<td>{{valuationDtl.currValue}}</td>
								<td>{{valuationDtl.aggressiveFactor}}</td>
								<td>{{valuationDtl.afterValuation}}</td>
								<td class="width_5">
									<button class="btn btn-sm ng-scope" type="button"
										class="btn btn-success"
										ng-click="EditVal(valuationDtl, $index)" ng-disabled="!$last">
										<i class="fa  fa-pencil text-success text"></i>
									</button> <span ng-if="$last"
									ng-init="addDepricate(valuationDtl.amtdep);"></span>
								</td>
							</tr>
						</tbody>
					</table>
				</div>
				</tab> <!-- <tab heading="Track Information"> <br>
				<div id="AssetTrackDetails">
					<div
						class="dataTables_wrapper form-inline dt-bootstrap no-footer ui-jqgrid ui-corner-all padding-top-10"
						data-st-table="displayedCollection"
						data-st-safe-src="rowCollection">
						<table id="dt_basic"
							class="table table-striped table-bordered table-hover dataTable no-footer"
							role="grid" aria-describedby="dt_basic_info">
							<thead class="dataTables-Main-Head">
								<tr>
									<th class="sorting width_7">Asset Track No</th>
									<th class="sorting width_7">Asset Name</th>
									<th class="sorting width_7">Serial No</th>
									<th class="sorting width_7">Asset Location</th>
									<th class="sorting width_7">Responsible</th>
									<th class="sorting width_7">Asset User</th>
								</tr>
								<tr data-ng-class="trIndex % 2 == 0? 'even' : 'odd'"
									data-ng-repeat="(trIndex, row) in displayedCollection">
									<td>{{row.assettrackNo}}</td>
									<td>{{row.assettrackName}}</td>
									<td>{{row.serialNo}}</td>
									<td>{{row.asstlocation}}</td>
									<td>{{row.resAsset}}</td>
									<td>{{row.user}}</td>
								</tr>
							</thead>
						</table>
					</div>
				</div>

				</tab> --> </tabset>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" type="button" ng-if="!edit"
								data-ng-click="saveAll(assetValuationForm,assetValue,assetValue1,rowCollection)">
								<i class="fa fa-save"></i> Save
							</button>
							<button class="btn btn-success" type="button" ng-if="edit"
								data-ng-click="saveAll(assetValuationForm,assetValue,assetValue1,rowCollection)">
								<i class="fa fa-save"></i> Update
							</button>
							<button class="btn btn-danger" type="button"
								class="btn btn-success" data-ng-click="cancel();">
								<i class="fa fa-close"></i> Cancel
							</button>
							<button class="btn btn-success" type="button"
								class="btn btn-success" ng-click="nextPage()">Asset Valuation
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
<%-- <%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<!-- #MAIN CONTENT -->
<div id="content">
	<!-- widget grid -->
	<section data-widget-grid id="widget-grid">
		<div class="row">
			<article class="col-sm-12">
				<div data-jarvis-widget id="standard-datatable-widget">
					<header>
						<span class="widget-icon"> <i class="fa fa-table"></i></span> <span><state-breadcrumbs></state-breadcrumbs>
						</span>
						<div class="widget-toolbar">
							<div>
								<span> <span class="button-icon" data-placement="bottom"
									data-reset-widgets rel="tooltip"
									title="<spring:message code='title.widget.reset'></spring:message>">
										<i class="fa fa-refresh"></i>
								</span>
								</span>
							</div>
						</div>
					</header>
					<div role="content">
						<div class="widget-body">
							<form class="form-horizontal" name="assetValuationForm"
								method="post" novalidate>
								<div class="row">
									<div class="col-sm-12 col-md-12 col-lg-12">
										<fieldset>
											<div class="col-md-6">

												<div class="form-group">
													<label class="col-md-4 control-label">Item Category
														<span style="color: red;">*</span>
													</label>
													<div class="col-md-7">
														<selectivity list="MyItemList" disabled="edit"
															property="assetValue.itemCategoryId" id="itemCategoryId"
															ng-model="assetValue.itemCategoryId"
															object="itemCategoryId" name="itemCategoryId"
															validation="required" friendly-name="Item Category"
															form-name="assetValuationForm"></selectivity>
													</div>
												</div>
												<div class="form-group">
													<label class="col-md-4 control-label">Item<span
														style="color: red;">*</span>
													</label>
													<div class="col-md-7">
														<selectivity list="ItemList" ng-if="!edit"
															property="assetValue.itemId" id="itemId"
															ng-model="assetValue.itemId" name="itemId"
															validation="required" object="itemId"
															friendly-name="Item Name" form-name="assetValuationForm"></selectivity>
														<selectivity list="ItemList" ng-if="edit"
															property="assetValue.itemId" id="itemId"
															ng-model="assetValue.itemId" name="itemId"
															validation="required" object="itemId"
															friendly-name="Item Name" disabled="true"
															form-name="assetValuationForm"></selectivity>
													</div>
												</div>

												<div class="form-group">
													<label class="col-md-4 control-label">Valuation
														Type <span style="color: red;">*</span>
													</label>
													<div class="radio radio-inline">
														<label class="i-checks"> <input type="radio"
															class="" name="depAppre" value="A" id="valuationTypeId"
															ng-click="valType()" ng-model="assetValue.depAppre"
															ng-change="percentageAgg()"> <i></i> Appreciation
														</label>
													</div>
													<div class="radio radio-inline">
														<label class="i-checks" style="margin-left: -11px;">
															<input type="radio" class="" name="depAppre" value="D"
															id="valuationTypeDepId" ng-click="valType()"
															ng-model="assetValue.depAppre"
															ng-change="percentageDeg()"> <i></i> Depreciation
														</label>
													</div>
												</div>
												<div class="form-group" style="display: none;">
													<label class="col-md-4 control-label">Number Of
														Valuation </label>
													<div class="col-md-7">
														<input type="text" class="form-control input-sm"
															name="Name" data-ng-model="assetValue.noa" object="Name"
															id="Name" readonly>
													</div>
												</div>


												<div class="form-group">
													<label class="col-md-4 control-label">Number Of
														Valuation </label>
													<div class="col-md-7">
														<input type="text" class="form-control input-sm"
															name="Name" data-ng-model="hidden.noa" readonly>
													</div>
												</div>
												<div class="form-group">
													<label class="col-md-4 control-label">Valuation
														Date</label>
													<div class="col-md-7">
														<ng-bs3-datepicker data-ng-model="assetValue.startDate"
															id="From Date" placeholder="dd/mm/yyyy" name="From Date"
															form-name="assetValuationForm" friendly-name="Start Date" />
													</div>
												</div>

												<div class="form-group">
													<label class="col-md-4 control-label"> Next Period
														of Deprecation<span style="color: red;">*</span>
													</label>
													<div class="col-md-7">
														<ng-bs3-datepicker data-ng-model="assetValue.nextDate"
															id="nextdate" placeholder="dd/mm/yyyy" name="Next Date"
															form-name="assetValuationForm"
															friendly-name="Next Period Date" validation="required" />
													</div>
												</div>

												<div class="form-group" ng-show="endDate">
													<label class="col-md-4 control-label"> End Date </label>
													<div class="col-md-7">
														<ng-bs3-datepicker data-ng-model="assetValue.endDate"
															id="enddate" placeholder="dd/mm/yyyy" name="End Date"
															form-name="assetValuationForm" friendly-name="End Date" />
													</div>
												</div>

											</div>

											<div class="col-md-6">
												<div class="form-group">
													<label class="col-md-4 control-label">Current
														Purchase Value <span style="color: red;">*</span>
													</label>
													<div class="col-md-7">
														<input type="text"
															class="form-control input-sm text-right"
															id="currPurValue" object="currPurValue"
															name="currPurValue" validation="required"
															friendly-name="Purchase Value"
															form-name="assetValuationForm"
															ng-pattern-restrict="{{numExp}}"
															data-ng-model="assetValue.currPurValue"
															ng-change="currValue()" ng-disabled="edit">
													</div>
												</div>

												<div class="form-group">
													<label class="col-md-4 control-label">Amount
														Already Appreciated</label>
													<div class="col-md-7">
														<input type="text"
															class="form-control input-sm text-right" name="Name"
															data-ng-model="assetValue1.amtaggr" placeholder="0"
															readonly>
													</div>
												</div>


												<div class="form-group">
													<label class="col-md-4 control-label">Amount
														Already Depreciated </label>
													<div class="col-md-7">
														<input type="text"
															class="form-control input-sm text-right" name="Name"
															data-ng-model="assetValue1.amtdep" placeholder="0"
															"
														 readonly>
													</div>
												</div>

												<div class="form-group">
													<label class="col-md-4 control-label"> Current
														Value </label>
													<div class="col-md-7">
														<input type="text"
															class="form-control input-sm text-right"
															name="Degressive Factor"
															data-ng-model="assetValue1.currValue" readonly>
													</div>
												</div>



												<div class="form-group" id="depFactor" style="display: none"
													ng-if="!detailEdit>
													<label class="col-md-4 control-label">Degressive Factor</label>
													<div class="col-md-6">
														<input type="text"
															class="form-control input-sm text-right"
															name="Degressive Factor"
															data-ng-model="assetValue1.deggressiveFactor" readonly
															ng-change="percentageDeg()">
													</div>
													<div class="col-md-1">
														<label class="control-label">%</label>
													</div>
												</div>									

												<div class="form-group" id="aggFactor">
													<!-- style = "display:none" -->
													<label class="col-md-4 control-label"
														ng-if="assetValue.depAppre == 'A'">Aggressive
														Factor<span style="color: red;">*</span>
													</label> <label class="col-md-4 control-label"
														ng-if="assetValue.depAppre == 'D'">Degressive
														Factor<span style="color: red;">*</span>
													</label>
													<div class="col-md-7">
														<input type="number"
															class="form-control input-sm text-right"
															ng-if="assetValue.depAppre == 'A'" ng-disabled="disfac"
															name="Aggressive Factor"
															data-ng-model="assetValue1.aggressiveFactor"
															ng-change="percentageAgg()" min=0 max=100
															validation="max:100|numeric|required"
															friendly-name="Factor"> <input type="number"
															class="form-control input-sm text-right"
															ng-if="assetValue.depAppre == 'D'" ng-disabled="disfac"
															name="Degressive Factor"
															data-ng-model="assetValue1.aggressiveFactor"
															ng-change="percentageDeg()" min=0 max=100
															validation="max:100|numeric|required"
															friendly-name="Factor">
													</div>
												</div>

												<div class="form-group">
													<label class="col-md-4 control-label">After
														Valuation</label>
													<div class="col-md-7">
														<input type="text"
															class="form-control input-sm text-right" name="Name"
															data-ng-model="assetValue1.afterValuation" readonly>
													</div>
												</div>
											</div>
										</fieldset>


										<div class="form-actions">
											<div class="row">
												<div class="col-md-12">
													<button class="btn btn-success" type="button"
														data-ng-if="!detailEdit" ng-disabled="addVal"
														data-ng-click="save(assetValuationForm,assetValue,assetValue1)">
														<i class="fa fa-save"></i> Add
													</button>
													<button class="btn btn-success" type="button"
														ng-if="detailEdit"
														data-ng-click="update(assetValuationForm,assetValue,assetValue1)">
														<i class="fa fa-save"></i> Update
													</button>
												</div>
											</div>
										</div>
										<br>
									</div>
								</div>
								<tabset> <br>
								<tab heading="Asset Valuation"> <br>
								<div
									class="dataTables_wrapper form-inline dt-bootstrap no-footer ui-jqgrid ui-corner-all padding-top-10"
									data-st-table="displayedCollection1"
									data-st-safe-src="rowCollection1">
									<table id="dt_basic"
										class="table table-striped table-bordered table-hover dataTable no-footer"
										role="grid" aria-describedby="dt_basic_info">
										<thead class="dataTables-Main-Head">
											<tr>
												<th class="sorting width_7">Amount Appreciated</th>
												<th class="sorting width_7">Amount Depreciated</th>
												<th class="sorting width_7">Current Value</th>
												<th class="sorting width_7">Factor %</th>
												<th class="sorting width_7">After Valuation</th>
												<th class="sorting width_7">Check Valuation</th>
											</tr>
										</thead>
										<tbody>
											<tr ng-repeat="valuationDtl in assetValue.assetValuation">
												<td>{{valuationDtl.amtaggr}}</td>
												<td>{{valuationDtl.amtdep}}</td>
												<td>{{valuationDtl.currValue}}</td>
												<td>{{valuationDtl.aggressiveFactor}}</td>
												<td>{{valuationDtl.afterValuation}}</td>
												<td class="width_5">
													<button class="btn btn-sm ng-scope" type="button"
														class="btn btn-success"
														ng-click="EditVal(valuationDtl, $index)"
														ng-disabled="!$last">
														<i class="fa  fa-pencil text-success text"></i>
													</button> <span ng-if="$last"
													ng-init="addDepricate(valuationDtl.amtdep);"></span>
												</td>
											</tr>
										</tbody>
									</table>
								</div>
								</tab> <tab heading="Track Information"> <br>
								<div id="AssetTrackDetails">
									<div
										class="dataTables_wrapper form-inline dt-bootstrap no-footer ui-jqgrid ui-corner-all padding-top-10"
										data-st-table="displayedCollection"
										data-st-safe-src="rowCollection">
										<table id="dt_basic"
											class="table table-striped table-bordered table-hover dataTable no-footer"
											role="grid" aria-describedby="dt_basic_info">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="sorting width_7">Asset Track No</th>
													<th class="sorting width_7">Asset Name</th>
													<th class="sorting width_7">Serial No</th>
													<th class="sorting width_7">Asset Location</th>
													<th class="sorting width_7">Responsible</th>
													<th class="sorting width_7">Asset User</th>
												</tr>
												<tr data-ng-class="trIndex % 2 == 0? 'even' : 'odd'"
													data-ng-repeat="(trIndex, row) in displayedCollection">
													<td>{{row.assettrackNo}}</td>
													<td>{{row.assettrackName}}</td>
													<td>{{row.serialNo}}</td>
													<td>{{row.asstlocation}}</td>
													<td>{{row.resAsset}}</td>
													<td>{{row.user}}</td>
												</tr>
											</thead>
										</table>
									</div>
								</div>

								</tab> </tabset>
								<div class="form-actions">
									<div class="row">
										<div class="col-md-12">
											<button class="btn btn-success" type="button" ng-if="!edit"
												data-ng-click="saveAll(assetValuationForm,assetValue,assetValue1,rowCollection)">
												<i class="fa fa-save"></i> Save
											</button>
											<button class="btn btn-success" type="button" ng-if="edit"
												data-ng-click="saveAll(assetValuationForm,assetValue,assetValue1,rowCollection)">
												<i class="fa fa-save"></i> Update
											</button>
											<button class="btn btn-danger" type="button"
												class="btn btn-success" data-ng-click="cancel();">
												<i class="fa fa-close"></i> Cancel
											</button>
										</div>
									</div>
								</div>
							</form>
						</div>
						<!-- end widget content -->
					</div>
					<!-- end widget div -->
				</div>
				<!-- end widget -->
			</article>
			<!-- WIDGET END -->
		</div>
	</section>
</div> --%>