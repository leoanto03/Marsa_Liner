<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<input type="hidden" value="${form_code}" id="form_code_id">
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel panel-default panel-default-list">
			<%@include file="/views/layout/panel-header-form.jsp"%>
		</div>

		<div class="panel-body">
			<form class="form-horizontal" name="productivityAnalysisForm">
				<div class="row">
					<div class="col-sm-12 col-md-6 col-lg-6">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label"
									style="margin-left: -100px;">Year</label>
								<div class="col-md-7">
									<selectivity list="yearList" property="paData.year"
										ng-model="paData.year" id="year" name="year"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-6 col-lg-6">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label"
									style="margin-left: -155px;">Week</label>
								<div class="col-md-7">
									<selectivity list="weekList" property="paData.week"
										ng-model="paData.week" id="week" name="week"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>

					<!-- <div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>

								<div class="form-group">
									<label class="col-md-5 control-label"> From Date </label>
									<div class="col-md-7 inputGroupContainer">
										<div class="input-group input-append date" id="validFromDate">

											<input type="text" class="form-control input-sm   text-left"
												style="background: white" name="validFrom" id="fromDate"
												ng-model="paData.fromDate" placeholder='dd/mm/yyyy'
												nextvalue="validToDate" /> <span
												class="input-group-addon add-on"> <span
												class="glyphicon glyphicon-calendar"></span>
											</span>
										</div>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-5 control-label">Sector</label>
									<div class="col-md-7 inputGroupContainer">
										<select id="sectorId" multiple="multiple" name="sectorId"
											ng-model="paData.lsector"
											ng-options="option.id for option in serviceList"
											data-dropdownmultiselect>
											<option data-ng-repeat="option in serviceList"
												value="{{getsectorId(option)}}"
												data-ng-bind-template="{{option.sectorId}}"></option>
										</select>
									</div>
								</div>
							</fieldset>
						</div>

						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label"> To Date </label>
									<div class="col-md-7 inputGroupContainer">
										<div class="input-group input-append date" id="validToDate">

											<input type="text" class="form-control input-sm   text-left"
												style="background: white" name="validToDate" id="toDate"
												ng-model="paData.toDate" placeholder='dd/mm/yyyy'
												nextvalue=search /> <span class="input-group-addon add-on">
												<span class="glyphicon glyphicon-calendar"></span>
											</span>
										</div>
									</div>
								</div>
								<div class="form-group form-group-label-left">
									<label class="col-md-5 control-label">POL</label>
									<div class="col-md-7 inputGroupContainer">
										<select id="pol" multiple="multiple" name="pol"
											ng-model="paData.lpol"
											ng-options="option.id for option in polList"
											data-dropdownmultiselect>
											<option data-ng-repeat="option in polList"
												value="{{getpolId(option)}}"
												data-ng-bind-template="{{option.pol}}"></option>
										</select>
									</div>
								</div>

							</fieldset>
						</div> -->

				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12 ">
							<!-- <button class="btn btn-success" ng-click="viewChart()">
		            	<i class="fa fa-search" ></i>View Chart
		           	</button> -->
							<button class="btn btn-primary" ng-click="excelExport(paData)">
								<i class="fa fa-search"></i>Export Excel
							</button>
							<a id="excelExportProductivity" style="display: none"
								ng-href={{paData.filePath}} download={{paData.fileName}}></a>
							<a href="" ng-click="showFormula = !showFormula"
								title="How the report values are calculated"> <i
								class="fa fa-info-circle fa-lg"></i> {{showFormula ? 'Hide' :
								'How are these values calculated?'}}
							</a>
						</div>
					</div>
				</div>

				<div class="row" ng-show="showFormula">
					<div class="col-md-12">
						<div class="panel panel-default">
							<div class="panel-heading">Column formulas &ndash; Productivity
								Analysis</div>
							<div class="panel-body table-responsive">
								<table class="table table-bordered table-condensed">
									<thead>
										<tr>
											<th>Column</th>
											<th>Source / Formula</th>
										</tr>
									</thead>
									<tbody>
										<tr ng-repeat="f in formulaList">
											<td>{{f.column}}</td>
											<td>{{f.formula}}</td>
										</tr>
									</tbody>
								</table>
								<small>All hour columns are the difference between the two
									timestamps, expressed in hours (rounded to 1 decimal). The
									<b>AVG.</b> line under each port block is the average of that
									block's port calls; the <b>Weekly Avg.</b> sheet averages every
									port call of the week.
								</small>
							</div>
						</div>
					</div>
				</div>
			</form>
		</div>
		<!-- /panel-body -->
	</div>
	<!-- /panel-default -->
</div>
<!-- /wrapper-md -->



