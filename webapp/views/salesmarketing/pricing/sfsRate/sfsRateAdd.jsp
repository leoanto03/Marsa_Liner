<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="breadcrumb-wrapper ng-scope">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>

		<div class="panel-body">

			<form name="sfsRateForm" class="form-horizontal" novalidate>

				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group row" ng-if="edit">
								<label class="col-md-5 col-form-label text-right">SFS No</label>
								<div class="col-md-7 d-flex align-items-center">
									<span>{{sfsRate.sfsNo}}</span>
								</div>
							</div>
							<div class="form-group row">
								<label class="col-md-5 col-form-label text-right"> Customer
									<span style="color: red">*</span>
								</label>
								<div class="col-md-7">
									<selectivity list="mloList" property="sfsRate.mloCode"
										id="mloCode" ng-model="sfsRate.mloCode" validation="required"
										name="mloCode" friendly-name="Customer" form-name="sfsRateForm"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
				</div>

				<table class="table table-striped table-hover dataTable no-footer">
					<thead>
						<tr>
							<th colspan=1 class="width_1 text-center"></th>
							<th colspan=1 class="width_15 text-center">POL</th>
							<th colspan=1 class="width_15 text-center">POD</th>
							<th colspan=1 class="width_13 text-center">SECTOR</th>
							<th colspan=1 class="width_13 text-center">VALID FROM</th>
							<th colspan=1 class="width_13 text-center">VALID TILL</th>
							<th colspan=1 class="width_20 text-center">REMARKS</th>
							<th colspan=1 class="width_1"></th>
						</tr>
					</thead>
					<tbody ng-repeat="(trIndex, row) in sfsRate.portPairs"
						ng-init="trIndex = trIndex">
						<tr>
							<td><br> <label class="i-checks m-b-none"> <input
									type="checkbox" ng-model="row.select" id="section{{trIndex}}">
									<i></i>
							</label></td>
							<td class="width_15"><br> <selectivity list="portList"
									property="row.pol" id="pol{{trIndex}}" ng-model="row.pol"
									validation="required" name="pol{{trIndex}}"
									friendly-name="{{ 'Row' + ($index+1) + '(Pol)'}}"
									form-name="sfsRateForm"></selectivity></td>
							<td class="width_15"><br> <selectivity list="portList"
									property="row.pod" id="pod{{trIndex}}" ng-model="row.pod"
									validation="required" name="pod{{trIndex}}"
									friendly-name="{{ 'Row' + ($index+1) + '(Pod)'}}"
									form-name="sfsRateForm"></selectivity></td>
							<td class="width_13"><br> <selectivity list="sectorList"
									property="row.sector" id="sector{{trIndex}}"
									ng-model="row.sector" name="sector{{trIndex}}"
									placeholder="Any sector"></selectivity></td>
							<td class="width_13"><br>
								<div class="input-group input-append date"
									id="validFromDate{{trIndex}}">
									<input type="text" class="form-control input-sm"
										name="validFrom{{trIndex}}" id="validFrom{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(VALID FROM)'}}"
										ng-model="row.validFrom" placeholder='dd/mm/yyyy'
										validation="date_picker" /> <span
										class="input-group-addon add-on"> <span
										class="glyphicon glyphicon-calendar"></span>
									</span>
								</div>
							</td>
							<td class="width_13"><br>
								<div class="input-group input-append date"
									id="validTillDate{{trIndex}}">
									<input type="text" class="form-control input-sm"
										name="validTill{{trIndex}}" id="validTill{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(VALID TILL)'}}"
										ng-model="row.validTill" placeholder='dd/mm/yyyy'
										validation="date_picker" /> <span
										class="input-group-addon add-on"> <span
										class="glyphicon glyphicon-calendar"></span>
									</span>
								</div>
							</td>
							<td class="width_20"><br> <input type="text"
								class="form-control input-sm" ng-model="row.remarks"
								name="remarks{{trIndex}}" maxlength="500" /></td>
							<td class="width_1"><br>
								<button ng-click="showCharges(trIndex, row)"
									class="btn btn-sm btn-primary" type="button"
									data-toggle="tooltip" title="Charges">
									<i class="fa fa-bolt"></i>
								</button>
							</td>
						</tr>
						<tr>
							<td colspan="12">
								<div class="col-sm-2 col-md-2 col-lg-2"></div>
								<div class="col-sm-8 col-md-8 col-lg-8">
									<div id="handsondiv{{trIndex}}" style="display: none"
										ng-show="addindex==trIndex">
										<div
											style="width: 100%; height: 220px; overflow: inherit; z-index: 9999999-trIndex;">
											<div id="handson{{trIndex}}" class="handsontable"></div>
										</div>
									</div>
								</div>
								<div class="col-sm-2 col-md-2 col-lg-2"></div>
							</td>
						</tr>
					</tbody>
				</table>

				<button ng-click="addRow()" class="btn btn-sm btn-info" type="button">
					<i class="fa fa-plus"></i>
				</button>
				<button ng-click="removeRow()" class="btn btn-sm btn-danger"
					type="button">
					<i class="fa fa-trash-o"></i>
				</button>

				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content">
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
										<button class="btn btn-success" type="button" ng-if="!edit"
											ng-click="submit(sfsRateForm)" id="sfsRateSave">
											<i class="fa fa-save"></i> Save
										</button>
										<button class="btn btn-success" type="button" ng-if="edit"
											ng-click="submitUpdate(sfsRateForm)">
											<i class="fa fa-save"></i> Update
										</button>
										<button class="btn btn-danger" ng-click="cancel()"
											type="button">
											<i class="fa fa-close"></i> Back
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
