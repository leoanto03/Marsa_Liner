<style>
.multiselect {
	width: 244px !important
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body" style="margin-left: -5%;">
			<form class="form-horizontal" name="loadingAvgReportForm" role="form">
				<div class="row">

					<div class="form-group" style="text-align: center;padding-left: 41%;">
						<div class="col-md-5">
							<div class="radio radio-inline" style="padding-left: 0px;">
								<label class="i-checks"> <input type="radio"
									class="radiobox style-0" name="type" ng-model="loadingAvgReport.method"
									value="N" ng-checked="true" /> <i></i> Quotation
								</label>
							</div>
							<div class="radio radio-inline">
								<label class="i-checks"> <input type="radio"
									class="radiobox style-0" name="type" ng-model="loadingAvgReport.method"
									value="DF" /> <i></i> DF Quotation
								</label>
							</div>
						</div>
					</div>

					<div class="col-sm-12 col-md-6 col-lg-6">
						<div class="form-group form-group-label-left">
							<label class="col-md-4 col-md-offset-1 control-label">POL</label>
							<div class="col-md-7">
								<select id="pol_id" multiple="multiple" name="pol_id"
									ng-model="pol"
									ng-options="option.id as option.text  for option in podList"
									data-dropdownmultiselect>
									<option data-ng-repeat="option in podList"
										value="{{getpodId(option)}}"
										data-ng-bind-template="{{option.pod}}"></option>
								</select>

							</div>
						</div>

					</div>

					<div class="col-sm-12 col-lg-6 col-lg-6">
						<div class="form-group form-group-label-left">
							<label class="col-md-4 col-md-offset-1 control-label">POD</label>
							<div class="col-md-7">
								<select id="pod_id" multiple="multiple" name="pod_id"
									ng-model="pod"
									ng-options="option.id as option.text  for option in potList"
									data-dropdownmultiselect>
									<option data-ng-repeat="option in potList"
										value="{{getfpodId(option)}}"
										data-ng-bind-template="{{option.fpod}}"></option>
								</select>
							</div>
						</div>
					</div>

				</div>
				<div class="row">
					<div class="col-sm-12 col-lg-6 col-lg-6">
						<div class="form-group form-group-label-right">
							<label class="col-md-4 col-md-offset-1 control-label"
								id="validFromDate" placeholder='dd/mm/yyyy'>VALID FROM</label>
							<div class="col-md-5">
								<ng-bs3-datepicker ng-model="loadingAvgReport.validFrom" />
							</div>
						</div>
					</div>

					<div class="col-sm-12 col-lg-6 col-lg-6">
						<div class="form-group form-group-label-right">
							<label class="col-md-4 col-md-offset-1 control-label"
								id="validToDate" placeholder='dd/mm/yyyy'>VALID TO</label>
							<div class="col-md-5">
								<ng-bs3-datepicker ng-model="loadingAvgReport.validTo" />
							</div>
						</div>
					</div>

				</div>

			</form>
			<div class="excelexportdata"></div>
			<div class="form-actions">
				<div class="row" style="padding-left: 5%;">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<security:authorize access="hasRole('${form_code}_${view}')">
							<button class="btn btn-success" type="submit"
								ng-click="viewMonthReport(loadingAvgReport)">
								<i class="fa fa-search"></i>View Report
							</button>

						</security:authorize>

						<security:authorize access="hasRole('${form_code}_${export}')">
							<button class="btn btn-primary" ng-click="reportexcelexport()">
								Export Excel</button>
						</security:authorize>

					</div>
				</div>
			</div>


		</div>
	</div>
</div>


<div class="panel-body" st-table="displayedCollection"
	st-safe-src="rowCollection">
	<div class="table-responsive ">
		<table id="dt_basic"
			class="table table-striped table-bordered table-hover dataTable no-footer"
			width="100%" role="grid" aria-describedby="dt_basic_info">
			<thead class="dataTables-Main-Head">
				<tr role="row">
					<th class="text-center">POL</th>
					<th class="text-center">POD</th>
					<th class="text-center">M20</th>
					<th class="text-center">M40</th>
					<th class="text-center">M45</th>
					<th class="text-center">D20</th>
					<th class="text-center">D40</th>
					<th class="text-center">D45</th>
					<th class="text-center">BOUND</th>
					<th class="text-center">SECTOR</th>
				</tr>
			</thead>
			<tbody class="dataTables-Main-Body">
				<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
					ng-repeat="objTranslationItem in displayedCollection">
					<td colspan=1><span class="tool-tip-span">{{objTranslationItem.pol}}</span></td>
					<td colspan=1><span class="tool-tip-span">{{objTranslationItem.pod}}</span>
					</td>

					<td colspan=1><span class="tool-tip-span text-right">{{objTranslationItem.m20}}</span>
					</td>
					<td colspan=1><span class="tool-tip-span text-right">{{objTranslationItem.m40}}</span>
					</td>
					<td colspan=1><span class="tool-tip-span text-right">{{objTranslationItem.m45}}</span></td>
					<td colspan=1><span class="tool-tip-span text-right">{{objTranslationItem.d20}}</span></td>
					<td colspan=1><span class="tool-tip-span text-right">{{objTranslationItem.d40}}</span></td>
					<td colspan=1><span class="tool-tip-span text-right">{{objTranslationItem.d45}}</span></td>
					<td colspan=1><span class="tool-tip-span text-right">{{objTranslationItem.bound}}</span></td>
					<td colspan=1><span class="tool-tip-span text-right">{{objTranslationItem.sector}}</span></td>
				</tr>
			</tbody>
		</table>
	</div>
	<footer class="panel-footer">
		<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
	</footer>
</div>

