
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="wrapper-md">
			<div class="panel panel-default panel-default-form">
				<%@include file="/views/layout/panel-header-form.jsp"%>
				<div class="panel-body">
					<form name="sailingsReportForm" class="form-horizontal">
						<div class="row">
							<div class="col-sm-12 col-md-12 col-lg-12" style="display: flex; justify-content: center;">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label" style="text-align: center;"> Port<span
											style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<selectivity list="polList"
												property="portmemo.portName" id="portName"
												object="portName"> </selectivity>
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
						<!-- Form Action -->
						<div class="row text-center">
				<div class="col-sm-4 col-md-4 col-lg-12">
					<div class="form-group" style="    margin: 50px;">

						<button class="btn btn-info" type="button" ng-click="fileUpload()">
							<i class="fa fa-upload"></i> Upload File
						</button>
						<security:authorize access="hasRole('${form_code}_${export}')">
						<button id="exportXl" class="btn btn-primary"
							data-ng-click="export(vesselchar)" type="button">
							<i class="fa fa-print"></i> Export
						</button>
						<a id="vesselcharterExport" href="filePath/Port_memo.xlsx"
							download="Port_memo.xlsx"></a>
						</security:authorize>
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
														<th class="sorting width_5" st-sort="week">PORT</th>
														<th class="sorting width_10" st-sort="voyage">CREATED BY</th>
														<th class="sorting width_5" st-sort="pol">CREATED DATE</th> 
														<th class="sorting width_5" st-sort="pol">Version</th> 
														<th class="sorting width_10" st-sort="vesselOperator">ACTION</th>
													</tr>
												</thead>
												<tbody class="dataTables-Main-Body">
													<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
														ng-repeat="sailingsReport in displayedCollection" >

														<td>{{sailingsReport.portName}}</td>
														<td>{{sailingsReport.userName}}</td>
														<td>{{sailingsReport.createdDate}}</td>
														<td>{{sailingsReport.versionCount}}</td>
														<td class=" td-actions text-center"> 
 								            					  <a id="{{ 'tbnewExport' + $index }}" style="display:none" href="{{sailingsReport.filePath}}"
								                            	download="{{sailingsReport.filePath.substring(27)}}"></a>  
															<span > <i 
																	class="fa fa-file-excel-o text-success text"
																	data-ng-click="downloadNewFile($index)"></i>
															</span> 
															  <security:authorize access="hasRole('${form_code}_${delete}')">  
															<span> <i class="fa fa-trash-o text-danger-dker text"
																	data-ng-click="deleteRow(sailingsReport.id,$index)"></i>
															</span>
															  </security:authorize>  
														 </td>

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
   <a href="assets/docs/Port_memo_sample.xlsx" class="control-label">Download sample excel file <b style="color: red;font-size: 13px;">New!</b></a>
   <button class="btn btn-info" type="button" ng-click="uploadVesselCharter()">OK</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script>
 
 
 