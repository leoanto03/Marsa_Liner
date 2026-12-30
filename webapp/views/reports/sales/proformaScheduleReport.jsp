
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
	<!-- Edited  -->
<style>
	.table-striped tr:nth-child(2n) {
		background-color: #fcfbdc !important;
	}

	.custom-color-1 .table-hover>tbody>tr:hover {
		background-color: #abd4f7 !important;
	}

	.icon-margin-right {
		margin-right: 10px;
}
</style>
<!-- Edited  -->
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="wrapper-md">
			<div class="panel panel-default panel-default-form">
				<%@include file="/views/layout/panel-header-form.jsp"%>
				<div class="panel-body">
					<form name="sailingsReportForm" class="form-horizontal">

						<marquee ng-if="expireMsg != null" direction="left"
							style="background: #f5426ae0; color: white; font-size: 15px;">
							<label>{{expireMsg}}</label>
						</marquee>

						<div class="row">
							<div class="col-sm-12 col-md-12 col-lg-12"
								style="display: flex; justify-content: center;">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label"
											style="text-align: center;">Sector<span
											style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<selectivity list="serviceList" property="portmemo.sector"
												id="sector" object="sector"> </selectivity>
										</div>
									</div>
								</fieldset>
							</div>

							<div class="col-sm-12 col-md-3 col-lg-3">

								<fieldset></fieldset>
							</div>
							<div class="col-sm-12 col-md-3 col-lg-3">

								<fieldset></fieldset>
							</div>
						</div>
						<!-- Form Action -->
						<div class="row text-center">
							<div class="col-sm-4 col-md-4 col-lg-12">
								<div class="form-group" style="margin: 50px;">

									<button class="btn btn-info" type="button"
										ng-click="fileUpload()">
										<i class="fa fa-upload"></i> Upload File
									</button>
									<%-- <security:authorize access="hasRole('${form_code}_${export}')">
						<button id="exportXl" class="btn btn-primary"
							data-ng-click="export(vesselchar)" type="button">
							<i class="fa fa-print"></i> Export
						</button>
						<a id="vesselcharterExport" href="filePath/Port_memo.xlsx"
							download="Port_memo.xlsx"></a>
						</security:authorize> --%>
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
														<th class="sorting width_2" st-sort="sectorName">Sector</th>
														<th class="sorting width_3" st-sort="arrived">From
															Day</th>
														<th class="sorting width_3" st-sort="eta_sailed">To
															Day</th>
														<th class="sorting width_3" st-sort="createdBy">Created
															By</th>
														<th class="sorting width_3" st-sort="validFrom">Valid
															From</th>
														<th class="sorting width_3" st-sort="validTill">Valid
															Till</th>
														<th class="sorting width_2" st-sort="versionNo">Version
															No</th>
														<th class="sorting width_15" st-sort="vesselOperator">Action</th>
													</tr>
												</thead>
												<tbody class="dataTables-Main-Body">
													<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
														ng-repeat="sailingsReport in listdetails">

														<td>{{sailingsReport.sectorName}}</td>
														<td>{{sailingsReport.arrived}}</td>
														<td>{{sailingsReport.eta_sailed}}</td>
														<td>{{sailingsReport.createdBy}}</td>
														<td ng-if="sailingsReport.commenceDate == 'Y'">{{sailingsReport.validFrom}}</td>

														<td ng-if="sailingsReport.commenceDate == 'N'"
															style="color: #FF0000;" class="date-column"><ng-bs3-datepicker
																style="width: max-content;"
																ng-model="sailingsReport.validFrom"
																property="sailingsReport.validFrom"
																id="validFrom{{$index}}" /></td>

														<td ng-if="sailingsReport.completionDate == 'Y'">{{sailingsReport.validTill}}</td>
														<td ng-if="sailingsReport.completionDate == 'N'"
															style="color: #FF0000;" class="date-column"><ng-bs3-datepicker
																style="width: max-content;"
																ng-model="sailingsReport.validTill"
																property="sailingsReport.validTill"
																id="validTill{{$index}}" /></td>

														<td ng-if="sailingsReport.commenceDate == 'Y'">{{sailingsReport.versionNo}}</td>
														<td ng-if="sailingsReport.completionDate == 'N'"><input
															type="number" class="form-control text-right"
															name="versionNo" id="versionNo"
															ng-model="sailingsReport.versionNo" /></td>

														<td class=" td-actions text-center"><a id="excel"
															stype="display:none"
															href="filePath/PROFORMA_SCHEDULE.xlsx"
															download="PROFORMA_SCHEDULE.xlsx"></a> <span class="icon-margin-right"> <i
																class="fa fa-file-excel-o text-success text"
																data-ng-click="exportExcel(sailingsReport.id)"></i>
														</span> <security:authorize
																access="hasRole('${form_code}_${delete}')">
																<span class="icon-margin-right"> <i
																	class="fa fa-trash-o text-danger-dker text"
																	data-ng-click="deleteRow(sailingsReport.id,$index)"></i>
																</span>
															</security:authorize> <security:authorize
																access="hasRole('${form_code}_${modify}')">
																<span
																	ng-if="sailingsReport.commenceDate == 'N' && sailingsReport.completionDate == 'N'">
																	<i class="fa fa-save text-success text"
																	data-ng-click="save(sailingsReport,$index)"></i>
																</span>
															</security:authorize> <span
															ng-if="sailingsReport.filepath == null && sailingsReport.commenceDate == 'Y' && sailingsReport.completionDate == 'Y'">
																<div class="form-group">
																	<div class="col-md-7"
																		style="border: 0px solid red; margin-left: 95px">
																		<input type="file" class="form-control btn-primary"
																			class="form-control input-sm" name="excelfile"
																			onchange="angular.element(this).scope().uploadFile(this)" />
																	</div>
																	<div class="col-md-1">
																		<button class="btn btn-primary" type="button"
																			ng-click="addFile($index)">Add</button>
																	</div>
																</div>
																<div
																	ng-repeat="($index, filelist) in sailingsReport.files">
																	<a id="tbnewExport{{$index}}" style="display: block"
																		href="filePath/{{filelist.filename}}"
																		download="{{filelist.filename}}"></a> {{$index+1}} ) <a
																		 
																		style="color: green"> {{filelist.filename}}</a>
																	<button class="btn btn-default input-sm" type="button"
																		ng-click="deleteuploadfiles($index,filelist.filename)"
																		data-toggle="tooltip" title="Delete ">
																		<i class="fa fa-trash"></i>
																	</button>
																</div>

																<button style="width: 100px" class="text-success text"
																	data-ng-click="newUploadfun(sailingsReport.id,$index)"
																	tooltip="File Upload">Upload</button>
														</span> <span ng-if="sailingsReport.filepath != null">

																<div
																	ng-repeat="(trindex, filelist) in sailingsReport.files">
																	<a id="tbnewExport{{$index}}{{trindex}}" 
																		href="{{filelist.filepath}}"
																		download="{{filelist.filename}}"  style="color:green">{{filelist.filename}}</a> 
																	<!-- <button class="btn btn-default input-sm" type="button"
									ng-click="deleteuploadfiles($index,filelist.filename)" data-toggle="tooltip"
									title="Delete ">
									<i class="fa fa-trash"></i>
								</button> -->
																</div> <!--  <a id="{{ 'tbnewExport' + $index }}" style="display:none" href="{{sailingsReport.filepath}}"
								                            	download="{{sailingsReport.filepath.substring(35)}}"></a>  
															<span > <i 
																	class="fa fa-download text-success text"
																	data-ng-click="downloadNewFile($index)"></i>
															</span>    -->
														</span></td>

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
   <a href="assets/docs/sample_proforma_schedule.xlsx" class="control-label">Download sample excel file</a>
   <button class="btn btn-info" type="button" ng-click="uploadVesselCharter()">OK</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script>

<script type="text/ng-template" id="bookiFileUpload">

<div class="modal-header"> File Upload</div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">
   <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFile(this)"   />
  </div>
 </div> 
</div>
<div class="modal-footer">
 <button class="btn btn-info" type="button" ng-click="uploadBookFile()">OK</button>
 <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>
</div>
 </script>
