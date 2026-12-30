<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="breadcrumb-wrapper ng-scope">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>

		<div class="panel-body">

			<div class="row book-widget-row">
				<div class="col-sm-12 col-md-6 col-lg-6">
					<fieldset>
						<div class="form-group row">
							<label class="col-md-5 col-form-label text-right">SFS No</label>
							<div class="col-md-7">
								<span>{{sfsRate.sfsNo}}</span>
							</div>
						</div>
						<div class="form-group row">
							<label class="col-md-5 col-form-label text-right">Customer</label>
							<div class="col-md-7">
								<span>{{sfsRate.mloShortName}} - {{sfsRate.mloName}}</span>
							</div>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12 col-md-6 col-lg-6">
					<fieldset>
						<div class="form-group row">
							<label class="col-md-5 col-form-label text-right">Created By</label>
							<div class="col-md-7">
								<span>{{sfsRate.createdBy}} &nbsp; {{sfsRate.createdDate}}</span>
							</div>
						</div>
						<div class="form-group row">
							<label class="col-md-5 col-form-label text-right">Modified
								By</label>
							<div class="col-md-7">
								<span>{{sfsRate.modifiedBy}} &nbsp; {{sfsRate.modifiedDate}}</span>
							</div>
						</div>
					</fieldset>
				</div>
			</div>

			<div class="table-responsive">
				<table
					class="table table-striped table-bordered table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="width_15 text-center">POL</th>
							<th class="width_15 text-center">POD</th>
							<th class="width_13 text-center">SECTOR</th>
							<th class="width_13 text-center">VALID FROM</th>
							<th class="width_13 text-center">VALID TILL</th>
							<th class="width_20 text-center">REMARKS</th>
							<th class="width_1"></th>
						</tr>
					</thead>
					<tbody ng-repeat="(trIndex, row) in sfsRate.portPairs">
						<tr>
							<td>{{row.pol}}</td>
							<td>{{row.pod}}</td>
							<td>{{row.sector || 'Any'}}</td>
							<td>{{row.validFrom}}</td>
							<td>{{row.validTill}}</td>
							<td>{{row.remarks}}</td>
							<td>
								<button ng-click="showCharges(trIndex, row)"
									class="btn btn-sm btn-primary" type="button"
									data-toggle="tooltip" title="Charges">
									<i class="fa fa-bolt"></i>
								</button>
							</td>
						</tr>
						<tr>
							<td colspan="7">
								<div id="handsondiv{{trIndex}}" style="display: none"
									ng-show="addindex==trIndex">
									<div
										style="width: 100%; height: 220px; overflow: inherit; z-index: 9999999-trIndex;">
										<div id="handson{{trIndex}}" class="handsontable"></div>
									</div>
								</div>
							</td>
						</tr>
					</tbody>
				</table>
			</div>

			<div class="row">
				<div class="col-md-12">
					<button class="btn btn-danger" ng-click="cancel()" type="button">
						<i class="fa fa-close"></i> Back
					</button>
				</div>
			</div>
		</div>
	</div>
</div>
