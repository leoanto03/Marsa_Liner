<style>
p {
	text-align: center;
	margin-right: 41%;
	font-size: 15px;
	font-weight: bold;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Master</a></li>
				<li><a>PHC</a></li>
				<li><a>Exclusion</a></li>
				<li><a>Add</a></li>

			</ol>
		</div>

		<div class="wrapper-md">
			<div class="panel panel-default">
				<input type="hidden" value="${form_code}" id="form_code_id">
				<div class="panel-body">
					<form class="form-horizontal" name="phcExcAddForm" role="form"
						novalidate method="post">
						<div class="row">
							<div class="col-sm-12 col-md-10 col-lg-5 col-lg-offset-3">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label">Sector</label>
										<div class="col-md-7">
											<div class="input-group">
												<selectivity list="sectorList"
													property="phcExclusion.sectorName" name="sectorName"
													ng-model="phcExclusion.sectorName" id="sectorName"
													object="sectorName"></selectivity>
												<span class="input-group-btn ">
													<button class="btn btn-info input-sm" type="button"
														ng-click="clearData1('sectorName','sectorName')"
														style="margin-top: -4px">
														<i class="fa fa-times"></i>
													</button>
												</span>
											</div>

										</div>

									</div>
									<div class="form-group">
										<label class="col-md-5 control-label">Customer</label>
										<div class="col-md-7">
											<div class="input-group">
												<selectivity list="mloList"
													property="phcExclusion.mloshtname" id="mloshortname_id"
													ng-model="phcExclusion.mloshtname"></selectivity>
												<span class="input-group-btn ">
													<button class="btn btn-info input-sm" type="button"
														ng-click="clearData('mloshortname_id','mloshtname')"
														style="margin-top: -4px">
														<i class="fa fa-times"></i>
													</button>
												</span>
											</div>
										</div>
									</div>


									<div class="form-group">
										<label for="inputPassword" class="col-md-5 control-label">Start
											Date </label>

										<div class="col-md-7">
											<div class='input-group date datetimepick' id="tb_fromDate">
												<input type="text" class="form-control"
													placeholder="dd/mm/yyyy" id="fromDate" name="fromDate"
													ng-model="phcExclusion.fromDate"
													value="{{phcExclusion.fromDate}}" ng-blur
													validation="date_picker" friendly-name="From Date" /> <span
													class="input-group-addon"> <span
													class="glyphicon glyphicon-calendar"> </span>
												</span>
											</div>

										</div>
									</div>

									<div class="form-group">
										<label for="inputPassword" class="col-md-5 control-label">End
											Date </label>

										<div class="col-md-7">
											<div class='input-group date datetimepick' id="tb_toDate">
												<input type="text" class="form-control"
													placeholder="dd/mm/yyyy" id="toDate" name="toDate"
													ng-model="phcExclusion.toDate"
													value="{{phcExclusion.toDate}}" ng-blur
													validation="date_picker" friendly-name="To Date" /> <span
													class="input-group-addon"> <span
													class="glyphicon glyphicon-calendar"> </span>
												</span>
											</div>

										</div>
									</div>

									<div class="form-group">
										<label for="inputPassword" class="col-md-5 control-label">Ports to be included </label>

										<div class="col-md-7">
											<div class="input-group">
												<ui-select multiple ng-model="phcExclusion.inclusionPortList"
													ng-property="phcExclusion.inclusionPortList"
													search-enabled="searchEnabled" 
													id="vessellist" friendly-name="Voyage"
													validation="required" theme="select2" name="portList"
													style="width: 300px;"> <ui-select-match
													placeholder="Select...">{{$item.id}} </ui-select-match> <ui-select-choices
													repeat="r.id as r in portList| filter: $select.search">{{r.text}}
												</ui-select-choices> </ui-select>
											</div>
										</div>
									</div>
								</fieldset>
							</div>
						</div>
						<br>
						<p>PHC Voyage Inclusion</p>
						<div class="wrapper-md"
							style="width: 66% !important; margin-left: 22%;">
							<div class="panel panel-default">

								<input type="hidden" value="${form_code}" id="form_code_id">
								<div class="panel-body">
									<div class="row">
										<div class="">
											<table class="table table-striped b-t b-light">
												<!-- 					ng-repeat="(trIndex, row) in objCBReceipt.cshBankDetail"> -->
												<thead>
													<tr>
														<th colspan=1 class="width_1 text-center"></th>
														<th colspan=1 class="width_18 text-center">Vessel</th>
														<th colspan=1 class="width_7 text-center">Voyage</th>

														<!-- 							<th colspan=1 class="width_1"></th> -->
													</tr>
												</thead>
												<tbody
													ng-repeat="(trIndex, exc) in phcExclusion.inclusionList"
													ng-controller="tableCtrl">
													<!-- 					              ng-repeat="(trIndex, row) in phcExclusion.Detail" ng-controller="tableCtrl"> -->

													<tr>
														<td><label class="i-checks m-b-none"> <input
																type="checkbox" ng-model="exc.id" id="id{{trIndex}}">
																<i></i>
														</label></td>
														<td><selectivity list="vesselList"
																property="exc.vesselCode" ng-model="exc.vesselCode"
																id="vesselCode{{trIndex}}"></selectivity>
														<td><ui-select multiple ng-model="exc.voyageId"
																ng-property="exc.voyageId"
																search-enabled="searchEnabled" ng-disabled="disabled"
																id="vessellist{{trIndex}}" friendly-name="Voyage"
																validation="required" theme="select2" name="voyageList"
																style="width: 300px;"> <ui-select-match
																placeholder="Select...">{{$item.id}} </ui-select-match>
															<ui-select-choices
																repeat="r.id as r in exc.voyageList| filter: $select.search">{{r.text}}
															</ui-select-choices> </ui-select>
													</tr>
												</tbody>
											</table>
											<button ng-click="phcexclusionAdd()"
												class="btn btn-sm btn-info" type="button">
												<!-- 						ng-disabled="subForm.$invalid"  -->
												<i class="fa fa-plus"></i>
											</button>
											<button ng-click="phcexclusionRemove()"
												class="btn btn-sm btn-danger" type="button">
												<!-- 						 ng-disabled="userForm{{$index}}.$invalid" -->
												<i class="fa  fa-trash-o"></i>
											</button>
										</div>
									</div>
								</div>

							</div>
						</div>
					</form>
				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<div class="row text-center" style="margin-left: 8% !important;">
								<button class="btn btn-success" ng-if="!phcExclusion.edit"
									ng-click="submit(phcExclusion,phcExcAddForm)">
									<i class="fa fa-save"></i> Save
								</button>
								<button class="btn btn-success"
									ng-click="submit(phcExclusion,phcExcAddForm)"
									ng-if="phcExclusion.edit" type="submit">
									<i class="fa fa-save"></i> Update
								</button>

								<button class="btn btn-info" ng-if="!phcExclusion.edit"
									type="reset" ng-click="reset()">
									<i class="fa fa-reply"></i> Reset
								</button>


								<button class="btn btn-danger" type="reset"
									class="btn btn-success" ng-click="cancel()">
									<i class="fa fa-close"></i> Cancel
								</button>
							</div>

						</div>
					</div>
				</div>


			</div>
		</div>
	</div>
</div>
