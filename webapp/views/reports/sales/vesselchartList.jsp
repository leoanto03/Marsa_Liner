<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollectionlist">
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel panel-default">

			<%@include file="/views/layout/panel-header.jsp"%>
			<form class="form-horizontal" novalidate>
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<fieldset>
							<div class="col-sm-5 col-md-5 col-lg-5">
								<div class="form-group">
									<label class="col-md-6 control-label">Charter From Date<!-- <span style="color: red;"> *</span> -->
									</label>
									<div class="col-md-6">
										<ng-bs3-datepicker data-ng-model="vesselchar.charterfromdate"
											id="charter_fromdate" name="charterfromdate"
											date-format="DD-MM-YYYY " />
									</div>
								</div>
							</div>

							<div class="col-sm-5 col-md-5 col-lg-5">
								<div class="form-group">
									<label class="col-md-6 control-label">Charter To Date<!-- <span style="color: red;"> *</span> -->
									</label>
									<div class="col-md-6">
										<ng-bs3-datepicker data-ng-model="vesselchar.chartertodate"
											id="charterto_date" date-format="DD-MM-YYYY " />
									</div>
								</div>
							</div>



						</fieldset>
					</div>
				</div>
			</form>
			<div class="row text-center">
				<div class="col-sm-4 col-md-4 col-lg-12">
					<div class="form-group">

						<security:authorize access="hasRole('${form_code}_${view}')">
							<button class="btn btn-success" ng-click="viewReport()">
								<i class="fa fa-search"></i>View Report
							</button>
						</security:authorize>

						<button id="exportXl" class="btn btn-primary"
							data-ng-click="export(vesselchar)" type="button">
							<i class="fa fa-print"></i> Export
						</button>
						<a id="vesselcharterExport" href="filePath/VesselCharterHire.xls"
							download="VesselCharterHire.xls"></a>

						<button class="btn btn-info" type="button" ng-click="reset()">
							<i class="fa fa-undo"></i> Reset
						</button>

						<security:authorize access="hasRole('${form_code}_${export}')">
							<button id="exportXlnew" class="btn btn-primary"
								data-ng-click="exportnew(vesselchar)" type="button">
								<i class="fa fa-print"></i> Charter Hire Export
							</button>
							<a id="vesselcharterExportnew"
								href="filePath/CHARTER_HIRE_DETAILS.xlsx"
								download="CHARTER_HIRE_DETAILS.xlsx"></a>
						</security:authorize>
					</div>

				</div>
			</div>

			<div class="panel-body float-left padding-0">

				<div class="table-responsive ">
					<table class="table table-striped table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="width_1"></th>
								<th class="sorting" st-sort="vesselCode">Vessel</th>
								<th class="sorting" st-sort="charterfromdate">Charter From
									Date</th>
								<th class="sorting" st-sort="chartertodate">Charter To Date</th>
								<th class="sorting" st-sort="charteramount">Charter Amount</th>
								<th class="text-center">Action</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="objBean in displayedCollection">
								<td></td>
								<td class="sorting ">{{objBean.vesselCode}}</td>
								<td class="sorting ">{{objBean.charterfromdate}}</td>
								<td class="sorting ">{{objBean.chartertodate}}</td>
								<td class="sorting ">{{objBean.charteramount}}</td>
								<td><security:authorize
										access="hasRole('${form_code}_${modify}')">
										<span> <i class="fa  fa-pencil text-success text"
											data-ng-click="editRow(objBean.charterid,$index)"></i>
										</span>
									</security:authorize> <security:authorize access="hasRole('${form_code}_${delete}')">
										<span> <i class="fa fa-trash-o text-danger-dker text"
											data-ng-click="deleteRow(objBean.charterid,$index)"></i></span>
									</security:authorize></td>
							</tr>
						</tbody>
					</table>
				</div>
				<footer class="panel-footer panel-footer-list">
					<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
				</footer>
			</div>
		</div>
	</div>

</div>
<script type="text/ng-template" id="fileModal">
 <div class="modal-header"> File Upload</div>
  <div class="row">
   <div class="col-lg-12">
    <div class="col-lg-12">
     <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFile(this)"  accept=".xls,.xlsx,.xlsm" />
    </div>
   </div> 
  </div>
  <div class="modal-footer">
   <a href="assets/docs/VesselCharterSampleNew.xlsx" class="control-label">Download sample excel file</a>
   <button class="btn btn-info" type="button" ng-click="uploadVesselCharter()">OK</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script>