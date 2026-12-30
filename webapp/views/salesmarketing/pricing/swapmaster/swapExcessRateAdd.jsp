<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form name="swapExcessrateForm" class="form-horizontal" novalidate>
				<div class="panel-body">
					<div class="row book-widget-row">
						<div class="col-sm-12 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
									<label class="col-md-3 control-label">Swap</label>
									<div class="col-md-4">
										<!-- 										<selectivity list="swapList" property="swapExcess.swapDec" ng-if="!edit" -->
										<!-- 											id="swapDec" ng-model="swapExcess.swapDec" name="swapDec" -->
										<!-- 											validation="required" friendly-name="swapDec" -->
										<!-- 											form-name="swapExcessrateForm"></selectivity> -->

										<input type="text" class="form-control input-sm text-right"
											name="swapDec" id="swapDec" ng-model="swapExcess.swapDec"
											ng-disabled="true" />

									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12 col-md-4 col-lg-4"
							style="margin-left: -13%;">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label">Swap Type</label>
									<div class="col-md-4">
										<!-- 										<selectivity list="swaptypeList" ng-if="!edit" -->
										<!-- 											property="swapExcess.swapType" id="swapType" -->
										<!-- 											ng-model="swapExcess.swapType" name="swapType" -->
										<!-- 											validation="required" friendly-name="swapType" -->
										<!-- 											form-name="swapExcessrateForm"></selectivity> -->

										<input type="text" class="form-control input-sm text-right"
											name="swapType" id="swapType" ng-model="swapExcess.swapType"
											ng-disabled="true" />
									</div>
								</div>

							</fieldset>
						</div>
					</div>
					<div class="row book-widget-row">
						<div class="col-sm-12 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
									<label class="col-md-3 control-label">Cycle</label>
									<div class="col-md-4">
										<!-- 										<selectivity list="cyclefromList" -->
										<!-- 											property="swapExcess.cycleFrom" id="cycleFrom" -->
										<!-- 											ng-model="swapExcess.cycleFrom" name="cycleFrom" -->
										<!-- 											validation="required" friendly-name="cycleFrom" -->
										<!-- 											form-name="swapExcessrateForm"></selectivity> -->

										<select ng-model="swapExcess.cycleFrom" multiple="multiple"
											id="cycleFrom" name="cycleFrom"
											ng-options="option.id as option.text for option in cyclefromList">
										</select>

										<!-- 											<select id="cycleFrom" multiple="multiple" name="cycleFrom" -->
										<!-- 										ng-model="swapExcess.cycleFrom" -->
										<!-- 										ng-options="option.text for option in cyclefromList" -->
										<!-- 										data-dropdownmultiselect> -->
										<!-- 										<option data-ng-repeat="option in cyclefromList" -->
										<!-- 											value="{{getpolId(option)}}" -->
										<!-- 											data-ng-bind-template="{{option.cycleFrom}}"></option> -->
										<!-- 									</select>  -->

									</div>
								</div>

							</fieldset>
						</div>
					</div>

					<div>
						<div class="">
							<table class="table table-striped b-t b-light">
								<tr>
									<th colspan=12><span style="margin-left: 14%;">EXCESS
										PURCHASE RATES AND SURCHARGES - MARSALINER Operated Vessel</span> <span style="margin-left: 20%;">EXCESS
											PURCHASE RATES AND SURCHARGES - Partner Operated Vessel</span>
									</th>
								</tr>
								
								<tbody ng-repeat="(trIndex, row) in swapExcess.charges" ng-controller = "swapExcessRateDetailCtrl">
								<tr>
								    <th colspan=1 class="width_1 text-center"><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.select" id="section{{trIndex}}" > <i></i>
								</label></th>
									<th colspan=2 class="width_10 text-center">MARSALINER SERVICE</th>
									<th colspan=2 class="width_9 text-center">MARSALINER POL</th>
									<th colspan=2 class=" width_9 text-center">MARSALINER POD</th>


									<th colspan=2 class="width_10 text-center">Partners SERVICE</th>
									<th colspan=2 class="width_9 text-center">Partners POL</th>
									<th colspan=2 class=" width_9 text-center">Partners POD</th>
								</tr>

									<tr>
									<td colspan=1></td>
										<td colspan=2><selectivity list="sectorList"
												property="row.gfssector" id="gfssector{{trIndex}}"
												ng-model="row.gfssector" name="gfssector{{trIndex}}"
												friendly-name="{{ 'Row' + ($index+1) + '(Gfs Service )'}}"></selectivity>
										</td>
										<td colspan=2><selectivity list="row.polList"
												property="row.gfsPol" id="gfsPol{{trIndex}}" ng-model="row.gfsPol"
												validation="required" name="gfsPol{{trIndex}}"
												friendly-name="{{ 'Row' + ($index+1) + '(Pol)'}}"></selectivity></td>
										<td colspan=2><selectivity list="row.polList"
												property="row.gfsPod" id="gfsPod{{trIndex}}" ng-model="row.gfsPod"
												validation="required" name="gfsPod{{trIndex}}"
												friendly-name="{{ 'Row' + ($index+1) + '(Pod)'}}"></selectivity></td>

										<td colspan=2><selectivity list="sectorListNew"
												property="row.nongfssector" id="nongfssector{{trIndex}}"
												ng-model="row.nongfssector"
												name="nongfssector{{trIndex}}"
												friendly-name="{{ 'Row' + ($index+1) + '(Partner Service )'}}"></selectivity>
										</td>
										<td colspan=2><selectivity list="row.ppolList"
												property="row.nongfsPol" id="nongfsPol{{trIndex}}" ng-model="row.nongfsPol"
												name="nongfsPol{{trIndex}}"
												friendly-name="{{ 'Row' + ($index+1) + '(Pol)'}}"></selectivity></td>
										<td colspan=2><selectivity list="row.ppolList"
												property="row.nongfsPod" id="nongfsPod{{trIndex}}" ng-model="row.nongfsPod"
												name="nongfsPod{{trIndex}}"
												friendly-name="{{ 'Row' + ($index+1) + '(Pod)'}}"></selectivity></td>
												
												</tr>
												<tr>
												<th colspan=17>
										<button ng-click="doubleshowTable(trIndex,row)"
											class="btn btn-sm  btn-primary" type="button"
											data-toggle="tooltip" title="Charges">
											<i class="fa fa-bolt"></i>
										</button>
									<button ng-click="copyQuot(trIndex,row,swapExcess.charges)" ng-if="trIndex!=0"
										class="btn btn-sm  btn-primary" type="button"
										data-toggle="tooltip" title="Copy" ng-disabled="row.disabled">
										<i class="fa fa-copyright"></i>
									</button>
									</th></tr>
												
												<tr>

										<td colspan="8">
											<div id="handsondiv{{trIndex}}" style="display: none">
												<div
													style="width: 100%; height: 200px; overflow: inherit; z-index: 9999999-trIndex;">
													<div id="handsongfs{{trIndex}}" class="handsontable"></div>
												</div>
											</div>
<!-- 											<div id="handsondivswap{{trIndex}}" style="display: none" -->
<!-- 												ng-show="addindex==trIndex"> -->
<!-- 												<div -->
<!-- 													style="width: 100%; height: 200px; overflow: inherit; z-index: 9999999-trIndex;"> -->
<!-- 													<div id="handsonswap{{trIndex}}" class="handsontable"></div> -->
<!-- 												</div> -->
<!-- 											</div> -->
										</td>
										
										<td colspan="9">
<!-- 											<div id="handsondiv{{trIndex}}" style="display: none" -->
<!-- 												ng-show="addindex==trIndex"> -->
<!-- 												<div -->
<!-- 													style="width: 100%; height: 200px; overflow: inherit; z-index: 9999999-trIndex;"> -->
<!-- 													<div id="handsongfs{{trIndex}}" class="handsontable"></div> -->
<!-- 												</div> -->
<!-- 											</div> -->
											<div id="handsondivswap{{trIndex}}" style="display: none">
												<div
													style="width: 100%; height: 200px; overflow: inherit; z-index: 9999999-trIndex;">
													<div id="handsonswap{{trIndex}}" class="handsontable"></div>
												</div>
											</div>
										</td>

									</tr>

								</tbody>
							</table>
							<button ng-click="addRow()" class="btn btn-sm btn-info"
						ng-disabled="subForm.$invalid" type="button">
						<i class="fa fa-plus"></i>
					</button>
					<button ng-click="removeRow()" class="btn btn-sm btn-danger"
						ng-disabled="userForm{{$index}}.$invalid" type="button">
						<i class="fa  fa-trash-o"></i>
					</button>
						</div>
					</div>

				</div>
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content">
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
										<button class="btn btn-success" type="button"
											ng-click="onSubmit(swapExcessrateForm,swapExcess)">
											<i class="fa fa-save"></i> Save
										</button>
										<button class="btn btn-danger" ng-click="cancel()"
											type="button">
											<i class="fa fa-close"></i> Cancel
										</button>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>