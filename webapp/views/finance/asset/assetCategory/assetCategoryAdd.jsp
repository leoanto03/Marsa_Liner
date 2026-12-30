
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="assetCategoryAddForm" novalidate
				method="post">
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<fieldset>
							<div class="col-md-6">
								<div class="form-group">
									<label class="col-md-4 control-label">Category Name<span
										class="font-red">*</span></label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm"
											name="categoryName" id="categoryName"
											data-ng-model="assetCategoryObj.assetCategoryName"
											validation="required" friendly-name="Category Name"
											ng-blur="checkCategoryName(assetCategoryObj.categoryName)">
									</div>
								</div>
								<div class="form-group"
									ng-init="depreciationMethod.valuationType='A'" ng-if="!isEdit">
									<label class="col-md-4 control-label">Valuation Type<span
										style="color: red;">*</span></label>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio" class=""
											name="valuationType" ng-click="setComputationMethod()"
											value="A" id="valuationTypeId"
											ng-model="depreciationMethod.valuationType"
											validation="required" friendly-name="Valuation type">
											<i></i> Appreciation
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio" class=""
											name="valuationType" ng-click="setComputationMethod()"
											value="D" id="valuationTypeId"
											ng-model="depreciationMethod.valuationType"
											validation="required" friendly-name="Valuation type">
											<i></i> Depreciation
										</label>
									</div>
								</div>
								<div class="form-group"
									ng-init="depreciationMethod.valuationType='A'" ng-if="isEdit">
									<label class="col-md-4 control-label">Valuation Type</label>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio" class=""
											name="valuationType" ng-click="setComputationMethod()"
											value="A" id="valuationTypeId"
											ng-model="depreciationMethod.valuationType">
											<i></i> Appreciation
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio" class=""
											name="valuationType" ng-click="setComputationMethod()"
											value="D" id="valuationTypeId"
											ng-model="depreciationMethod.valuationType">
											<i></i> Depreciation
										</label>
									</div>
								</div>
								<div class="form-group" ng-if="!isEdit">
									<label class="col-md-4 control-label">Computation
										Method<span style="color: red;">*</span>
									</label>
									<div class="col-md-7">
										<select class="form-control journalVoucher-textBox"
											ng-model="depreciationMethod.computationMethodId"
											name="computationMethodId"
											data-message-id="Computation Method" id="computationMethodId"
											validation="required" friendly-name="Computation method"
											ng-options="d.id as d.computationMethod for d in computationMethodList">
											<option value="" selected="selected">Select</option>
										</select>
									</div>
								</div>
								<div class="form-group" ng-if="isEdit">
									<label class="col-md-4 control-label">Computation
										Method</label>
									<div class="col-md-7">
										<select class="form-control journalVoucher-textBox"
											ng-model="depreciationMethod.computationMethodId"
											name="computationMethodId"
											data-message-id="Computation Method" id="computationMethodId"											
											ng-options="d.id as d.computationMethod for d in computationMethodList">
											<option value="" selected="selected">Select</option>
										</select>
									</div>
								</div>
								<div class="form-group" id="depFactor" ng-if="!isEdit">
									<label class="col-md-4 control-label"
										ng-if="depreciationMethod.valuationType=='D'">Degressive
										Factor<span style="color: red;">*</span>
									</label> <label class="col-md-4 control-label"
										ng-if="depreciationMethod.valuationType=='A'">Aggressive
										Factor<span style="color: red;">*</span>
									</label>
									<div class="col-md-4">
										<input type="number" class="form-control input-sm text-right"
											name="Degressive Factor"
											data-ng-model="depreciationMethod.aggressiveFactor" min=0
											max=100 validation="max:100|numeric|required"
											friendly-name="Factor">
									</div>
									%
								</div>
								<div class="form-group" id="depFactor" ng-if="isEdit">
									<label class="col-md-4 control-label"
										ng-if="depreciationMethod.valuationType=='D'">Degressive
										Factor</label> <label class="col-md-4 control-label"
										ng-if="depreciationMethod.valuationType=='A'">Aggressive
										Factor</label>
									<div class="col-md-4">
										<input type="number" class="form-control input-sm text-right"
											name="Degressive Factor"
											data-ng-model="depreciationMethod.aggressiveFactor" min=0
											max=100>
									</div>
									%
								</div>
							</div>
							<div class="col-md-6" ng-if="!isEdit">
								<div class="form-group">
									<label class="col-md-5 control-label">Method<span
										style="color: red;">*</span></label>
									<div class="col-md-6 inputGroupContainer">
										<select class="form-control journalVoucher-textBox"
											ng-model="depreciationMethod.methodId" id="methodId"
											name="methodId" data-message-id="methodId"
											ng-options="d.id as d.method for d in methodsList"
											validation="required" friendly-name="Method">
											<option value="" selected="selected">Select</option>
										</select>
									</div>
								</div>
								<div class="form-group" id="methodNoDepric"
									ng-if="(depreciationMethod.methodId=='159' && depreciationMethod.valuationType=='D') || (depreciationMethod.methodId=='157' && depreciationMethod.valuationType=='A')">
									<label class="col-md-5 control-label"
										ng-if="depreciationMethod.methodId=='159'  && depreciationMethod.valuationType=='D'">
										No of Valuation<span style="color: red;">*</span>
									</label> <label class="col-md-5 control-label"
										ng-if="depreciationMethod.methodId=='157'  && depreciationMethod.valuationType=='A'">
										No of Valuation<span style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm text-right"
											name="no of val" id="noofDep" ng-pattern-restrict="^[0-9.]*$"
											data-ng-model="depreciationMethod.noOfDepreciation"
											validation="numeric|required" friendly-name="No of Valuation">
									</div>
								</div>
								<div class="form-group" id="periodLen"
									ng-if="depreciationMethod.methodId=='157' || depreciationMethod.methodId=='159'">
									<label class="col-md-5 control-label"> Period Length<span
										style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm text-right"
											name="Name" ng-pattern-restrict="^[0-9.]*$"
											data-ng-model="depreciationMethod.periodLength"
											validation="numeric|required" friendly-name="Period Length">
										(In months)
									</div>
								</div>
								<div class="form-group" id="depricEndingDate"
									ng-if="depreciationMethod.methodId=='158' || depreciationMethod.methodId=='160'">
									<label class="col-md-5 control-label">Ending Date<span
										style="color: red;">*</span></label>
									<div class="col-md-6">
										<ng-bs3-datepicker
											data-ng-model="depreciationMethod.endingDate" id="date"
											name="date" form-name="assetCategoryAddForm" friendly-name="date"
											validation="required" />

									</div>
								</div>
							</div>
							<div class="col-md-6" ng-if="isEdit">
								<div class="form-group">
									<label class="col-md-5 control-label">Method</label>
									<div class="col-md-6 inputGroupContainer">
										<select class="form-control journalVoucher-textBox"
											ng-model="depreciationMethod.methodId" id="methodId"
											name="methodId" data-message-id="methodId"
											ng-options="d.id as d.method for d in methodsList">
											<option value="" selected="selected">Select</option>
										</select>
									</div>
								</div>
								<div class="form-group" id="methodNoDepric"
									ng-if="(depreciationMethod.methodId=='159' && depreciationMethod.valuationType=='D') || (depreciationMethod.methodId=='157' && depreciationMethod.valuationType=='A')">
									<label class="col-md-5 control-label"
										ng-if="depreciationMethod.methodId=='159'  && depreciationMethod.valuationType=='D'">
										No of Valuation</label> <label class="col-md-5 control-label"
										ng-if="depreciationMethod.methodId=='157'  && depreciationMethod.valuationType=='A'">
										No of Valuation</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm text-right"
											name="no of val" id="noofDep" ng-pattern-restrict="^[0-9.]*$"
											data-ng-model="depreciationMethod.noOfDepreciation"
											validation="numeric" friendly-name="No of Valuation">
									</div>
								</div>
								<div class="form-group" id="periodLen"
									ng-if="depreciationMethod.methodId=='157' || depreciationMethod.methodId=='159'">
									<label class="col-md-5 control-label"> Period Length</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm text-right"
											name="Name" ng-pattern-restrict="^[0-9.]*$"
											data-ng-model="depreciationMethod.periodLength"
											validation="numeric" friendly-name="Period Length">
										(In months)
									</div>
								</div>
								<div class="form-group" id="depricEndingDate"
									ng-if="depreciationMethod.methodId=='158' || depreciationMethod.methodId=='160'">
									<label class="col-md-5 control-label">Ending Date</label>
									<div class="col-md-6">
										<ng-bs3-datepicker
											data-ng-model="depreciationMethod.endingDate" id="date"
											name="date" form-name="assetCategoryAddForm"/>

									</div>
								</div>
							</div>
						</fieldset>
						<div align="center">
							<button class="btn btn-success" type="button"
								data-ng-click="validateDepreciation(assetCategoryAddForm,depreciationMethod)"
								data-ng-if="!isEditDepreciation">
								<i class="fa fa-save"></i> Add
							</button>

						</div>

					</div>
					<tabset> <br>
					<tab heading="Appreciation/Depreciation"> <br>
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
													<div class="padding-left-10 padding-top-5">
														<button ng-click="removeApprRow()"
															class="btn btn-sm btn-danger" type="button"
															tooltip="Delete">
															<i class="fa  fa-trash-o"></i>
														</button>
													</div>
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
																<th class="sorting width_10" st-sort="valuationType">Valuation
																	Type</th>
																<th class="sorting width_10" st-sort="computationMethod">Computation
																	Method</th>
																<th class="sorting width_10" st-sort="aggressiveFactor">Aggressive/
																	Degressive Factor</th>
																<th class="sorting width_10" st-sort="method">Method</th>
																<th class="sorting width_10" st-sort="noOfDepreciation">No.Of
																	Depreciation/ Appreciation</th>
																<th class="sorting width_10" st-sort="periodLength">Period
																	Length</th>
																<th class="sorting width_10" st-sort="endingDate">Ending
																	Date</th>

															</tr>
														</thead>
														<tbody class="dataTables-Main-Body">
															<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
																ng-repeat="assetApprDetail in displayedCollectionAppreciation">
																<td><label class="i-checks m-b-none"> <input
																		type="checkbox" ng-model="assetApprDetail.select">
																		<i></i>
																</label></td>
																<td
																	ng-if="assetApprDetail.valuationType=='Depreciation'">Depreciation</td>
																<td ng-if="assetApprDetail.valuationType=='D'">Depreciation</td>
																<td
																	ng-if="assetApprDetail.valuationType=='Appreciation'">Appreciation</td>
																<td ng-if="assetApprDetail.valuationType=='A'">Appreciation</td>
																<td ng-if="assetApprDetail.computationMethodId=='154'">Aggressive</td>
																<td ng-if="assetApprDetail.computationMethodId=='156'">Degressive</td>
																<td>{{assetApprDetail.aggressiveFactor}}</td>
																<td ng-if="assetApprDetail.methodId=='158'">Ending
																	Date</td>
																<td ng-if="assetApprDetail.methodId=='160'">Ending
																	Date</td>
																<td ng-if="assetApprDetail.methodId=='159'">Number
																	of Valuation</td>
																<td ng-if="assetApprDetail.methodId=='157'">Number
																	of Valuation</td>
																<td>{{assetApprDetail.noOfDepreciation}}</td>
																<td>{{assetApprDetail.periodLength}}</td>
																<td>{{assetApprDetail.endingDate}}</td>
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
					</tab> </tabset>
				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" ng-if="!isEdit" type="submit"
								ng-click="validate(assetCategoryAddForm,assetCategoryObj,assetApprDetail)">
								<i class="fa fa-save"></i> Save
							</button>
							<button class="btn btn-success" ng-if="isEdit" type="submit"
								ng-click="validate(assetCategoryAddForm,assetCategoryObj,assetApprDetail)">
								<i class="fa fa-save"></i> Update
							</button>
							<button class="btn btn-info ng-scope" type="submit"
								ng-click="reset(assetCategoryAddForm)" class="btn btn-success">
								<i class="fa fa-undo"></i> Reset
							</button>
							<button class="btn btn-danger" type="button"
								class="btn btn-success" ng-click="cancelAsset()">
								<i class="fa fa-close"></i> Cancel
							</button>							
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>