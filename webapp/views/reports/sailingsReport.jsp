<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="wrapper-md">
			<div class="panel panel-default panel-default-form">
				<%@include file="/views/layout/panel-header-form.jsp"%>
				<div class="panel-body">
					<form name="sailingsReportForm" class="form-horizontal">
						<div class="row">
							<div class="col-sm-12 col-md-3 col-lg-3">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label"> Company <span
											style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<selectivity list="companyList"
												property="sailingsReport.companyCode" id="companyCode"
												object="companyCode"> </selectivity>
										</div>
									</div>
								</fieldset>
							</div>


							<div class="col-sm-12 col-md-3 col-lg-3">
								<fieldset>
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-5">From
											Date <span style="color: red;">*</span>
										</label>
										<div class="col-md-7">
										<div class="input-group input-append date" id="tb_fromDate">
          <input type="text" class="form-control input-sm"
           placeholder="dd/mm/yyyy" ng-model="sailingsReport.fromDate"
           name="fromDate" id="fromDate" >
          <span class="input-group-addon add-on"> <span
           class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
         </div>
										
										<!-- <div class="col-md-7">
											<div class="input-group input-append date" id="tb_fromDate">
												<input type="text" class="form-control input-sm"
													placeholder="dd/mm/yyyy" ng-model="sailingsReport.fromDate"
													name="fromDate" id="fromDate"> <span
													class="input-group-addon add-on"> <span
													class="glyphicon glyphicon-calendar"></span>
												</span>
											</div>
										</div> -->
									</div>
									
									<div class="form-group ">
											<label class="col-md-5 control-label"> (OR) Year<span
											style="color: red;">*</span></label>
											<div class="col-md-7">
	<selectivity list="yearList" property="sailingsReport.year"
													id="year" name="year"
													ng-model="sailingsReport.week" validation="required"
													friendly-name="Year" ></selectivity>
	
											</div>
										</div>
								</fieldset>
							</div>

							<div class="col-sm-12 col-md-3 col-lg-3">
								<fieldset>
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-5">To
											Date </label>
											<div class="col-md-7">
										<div class="input-group input-append date" id="tb_toDate">
          <input type="text" class="form-control input-sm"
           placeholder="dd/mm/yyyy" ng-model="sailingsReport.toDate"
           name="toDate" id="toDate" >
          <span class="input-group-addon add-on"> <span
           class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
         </div>
											
										<!-- <div class="col-md-7">
											<div class="input-group input-append date" id="tb_toDate">
												<input type="text" class="form-control input-sm"
													placeholder="dd/mm/yyyy" ng-model="sailingsReport.toDate"
													name="toDate" id="toDate"> <span
													class="input-group-addon add-on"> <span
													class="glyphicon glyphicon-calendar"></span>
												</span>
											</div>
										</div> -->
									</div>
									
									<div class="form-group">
										 <label
											class="col-md-5 control-label"> Week 
										</label>
										<div class="col-md-7">
										<selectivity list="weekList"
												property="sailingsReport.week" id="week"
												object="week"> </selectivity>
											<!-- <div class='input-group date datetimepick' id='tb_week'>
												<input type="text" class="form-control"
													ng-model="sailingsReport.week" placeholder="dd/mm/yyyy"
													id="week" value="{{sailingsReport.week}}" /> <span
													class="input-group-addon"> <span
													class="glyphicon glyphicon-calendar"> </span>
												</span>
											</div> -->

										</div>
									</div>
								</fieldset>
							</div>

							<div class="col-sm-12 col-md-3 col-lg-3">

								<fieldset>
	
										
										</fieldset>
										</div>
										<div class="col-sm-12 col-md-3 col-lg-3">

								<fieldset>
	


									
								</fieldset>
							</div>
						</div>
						<a id="sailingExport" stype="display:none"
							href="filePath/SailingReport.xlsx" download="SailingReport.xlsx"></a>
						<!-- Form Action -->
						<div class="form-actions">
							<div class="row">
								<div class="col-md-12 ">
								<security:authorize access="hasRole('${form_code}_${view}')">
									<button class="btn btn-success"
										ng-click="viewTrialBalanceReport()">
										<i class="fa fa-search"></i>View Report
									</button>
									</security:authorize>
									<security:authorize access="hasRole('${form_code}_${export}')">
									<button class="btn btn-primary" ng-click="exportTBExcel()">
										<i class="fa fa-download"> </i>Export Excel
									</button>
									</security:authorize>
									<button class="btn btn-info" type="reset"
										class="btn btn-success" ng-click="formreset()">
										<i class="fa fa-undo"></i>Reset
									</button>
								</div>
							</div>
						</div>
						<br>
						<div class="row">
							<div class="col-xs-12">


								<div class="panel panel-default panel-default-list"
									st-table="displayedCollection" st-safe-src="rowCollection">
									<%--   <%@include file="/views/layout/panel-header.jsp"%> --%>
									<div class="col-md-4  p-l-0 p-r-0 pull-right">
										<input type="text" st-search=""
											class="form-control input-sm p-tb-14 bg-white rounded padder"
											placeholder="Search">
									</div>
									<div class="panel-body float-left padding-0">
										<div class="table-responsive ">
											<table
												class="table table-striped table-hover dataTable no-footer">
												<thead class="dataTables-Main-Head">
													<tr>
														<th class="sorting width_5" st-sort="week">WEEK</th>
														<th class="sorting width_10" st-sort="voyage">VOYAGE</th>
														<th class="sorting width_5" st-sort="pol">POL</th>
														<th class="sorting width_5" st-sort="pod">POD</th>
														<th class="sorting width_15" st-sort="sectorName">SECTOR
															NAME</th>
														<th class="sorting width_10" st-sort="sailingDate">SAILING
															DATE</th>
														<th class="sorting width_10" st-sort="thirdPartyOrSsf">3rd-PARTY/OWN</th>
														<th class="sorting width_15" st-sort="activityType">ACTIVITY
															TYPE</th>
														<th class="sorting width_10" st-sort="vesselOperator">VESSEL
															OPERATOR</th>
													</tr>
												</thead>
												<tbody class="dataTables-Main-Body">
													<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
														ng-repeat="sailingsReport in displayedCollection"
														data-ng-click="CheckboxSelect({{$index}})">

														<td>{{sailingsReport.week}}</td>
														<td>{{sailingsReport.voyage}}</td>
														<td>{{sailingsReport.pol}}</td>
														<td>{{sailingsReport.pod}}</td>
														<td>{{sailingsReport.sectorName}}</td>
														<td>{{sailingsReport.sailingDate}}</td>
														<td>{{sailingsReport.thirdPartyOrSsf}}</td>
														<td>{{sailingsReport.activityType}}</td>
														<td>{{sailingsReport.vesselOperator}}</td>

													</tr>
												</tbody>
											</table>
										</div>
										<footer class="panel-footer panel-footer-list">
											 <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
									</div>
								</div>
					</form>
				</div>
				<!-- /panel-body -->
			</div>
			<!-- /panel-default -->
		</div>
	</div>
</div>