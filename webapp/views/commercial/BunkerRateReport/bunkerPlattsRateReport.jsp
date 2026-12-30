<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
.border-color {
	border-width: thin;
	border-bottom-style: solid;
	border-left-style: solid;
	border-right-style: solid;
	border-left-color: rgb(209, 208, 208);
	border-right-color: rgb(209, 208, 208);
	border-bottom-color: rgb(209, 208, 208);
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel panel-default panel-default-list">
			<%@include file="/views/layout/panel-header-form.jsp"%>
		</div>
		<div class="panel-body">
			<form class="form-horizontal">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Fin Year</label>
								<div class="col-md-7">
									<select class="form-control input-sm"
										ng-model="bunkerreportData.finYear"
										ng-options="yr.id as yr.text for yr in finYearList"
										name="FinYear" friendly-name="FinYear" validation="required">
										<option value="">Select</option>
									</select>
								</div>
							</div>
						</fieldset>
					</div>

					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Port</label>
								<div class="col-md-7">
									<selectivity list="portList" property="bunkerreportData.port"
										id="port" object=portID></selectivity>

								</div>
							</div>
						</fieldset>
					</div>

				</div>
				<div class="form-actions">
					<div class="row">
						<button class="btn btn-success"
							ng-click="viewReport(bunkerreportData)">
							<i class="fa fa-search"></i> View Report
						</button>
					</div>
				</div>
				<div class="table-responsive col-sm-12 col-md-12 col-lg-12 m-t-sm"
					st-table="displayedCollection" st-safe-src="rowCollection">
					<h3>Bunker - Platts Rate (USD)</h3>
					<table
						class="table table-striped b-t b-light table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="width_6">MONTH</th>
								<th class="width_6">MARSALINER FIXED</th>
								<th class="width_6">PLATTS</th>
							</tr>
						</thead>
						<tbody>
							<tr data-ng-repeat="reportObj in displayedCollection">
								<td>{{reportObj.month}}</td>
								<td class='text-right'>{{reportObj.rate | number : 2}}</td>
								<td class='text-right'>{{reportObj.market_Rate | number : 2}}</td>
							</tr>
						</tbody>
					</table>

					<footer class="panel-footer">
						 <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
					</footer>
				</div>
			</form>
		</div>
	</div>
</div>
