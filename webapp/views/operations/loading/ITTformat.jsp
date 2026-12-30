<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form name="tscondetaForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-6 col-lg-6">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">INBOUND CARRIER</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										name="inboundCarrier" id="inboundCarrier"
										ng-model="itt.inboundCarrier" />

								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label">LINE CODE</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										name="lineCode" id="lineCode" ng-model="itt.lineCode" />

								</div>
							</div>


							<div class="form-group ">
								<label class="col-md-5 control-label">CONTAINER NO</label>
								<div class="col-md-7 ">

									<input type="text" class="form-control input-sm"
										name="containerNo" id="containerNo"
										ng-model="itt.containerNo" />
								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-6 col-lg-6">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">OUTBOUND CARRIER</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										name="outboundCarrier" id="outboundCarrier"
										ng-model="itt.outboundCarrier" />

								</div>
							</div>


							<div class="form-group">
								<label class="col-md-5 control-label">STACK CODE</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										name="stackCode" id="stackCode" ng-model="itt.stackCode" />

								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">ACCOUNT OF</label>
								<div class="col-md-7">
									<selectivity list="accountOfList" property="itt.accountof"
										id="accountof" ng-model="itt.accountof" name="accountof"></selectivity>
								</div>
							</div>

						</fieldset>
					</div>

				</div>
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content">
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
										<security:authorize access="hasRole('${form_code}_${search}')">
											<button class="btn btn-success" type="button"
												ng-click="getData()">
												<i class="fa fa-search"></i> Search
											</button>
										</security:authorize>

										<button class="btn btn-basic" type="reset"
											ng-click="resetData()">
											<i class="fa fa-refresh"></i> Reset
										</button>
										<security:authorize access="hasRole('${form_code}_${upload}')">
											<button class="btn btn-primary" type="button"
												ng-click="uploadpopup()"><i class="fa fa-upload"></i> Upload</button>
										</security:authorize>



										<security:authorize access="hasRole('${form_code}_${delete}')">
											<button class="btn btn-danger" data-ng-click="bulkDelete();"
												type="button">
												<i class="fa fa-trash"></i> Bulk Delete
											</button>
										</security:authorize>




<security:authorize access="hasRole('${form_code}_${export}')">
											<button class="btn btn-info" data-ng-click="excelExport();"
												type="button">
												<i class="fa fa-file-excel-o"></i> Excel Export
											</button>
											<div class="excelexport"></div>
										</security:authorize>

										<a id="tbnewExport" style="display: none"
											href="filePath/ITT_Transfer.xlsx"
											download="ITT_Transfer.xlsx"></a>

									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</form>
		</div>
		<div class="panel panel-default panel-default-list"
			st-table="displayedCollection" st-safe-src="rowCollection">
			<%@include file="/views/layout/panel-header.jsp"%>
			<div class="panel-body">
				<div class="table-responsive ">
					<table
						class="table table-striped b-t b-light table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr>
							 <th></th>
								<th class="width_12" st-sort="slno">Sr. No</th>
								<th class="width_12" st-sort="ittdate">Date</th>
								<th class="width_12" st-sort="dischargeDt">Line Code</th>
								<th class="width_12" st-sort="rotationNo">Stack Code</th>
								<th class="width_12" st-sort="rotationNo">Container no</th>
								<th class="width_12" st-sort="customer">Size</th>
								<th class="width_12" st-sort="payerName">Category</th>
								<th class="width_12" st-sort="pol">ITT Type</th>
								<th class="width_12" st-sort="pod">Inbound Carrier</th>
								<th class="width_12" st-sort="exvoyage">Outbound Carrier</th>
								<th class="width_12" st-sort="vesselname">Account Of</th>


							</tr>
						</thead>
						<tbody ng-repeat="data in displayedCollection ">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">

<td class="width_1"><label class="i-checks m-b-none">
												<input type="checkbox" ng-model="data.select"
												id="section{{trIndex}}"> <i></i>
										</label></td>

								<td class="width_12"><span tooltip="{{data.slno}}"
									class="tool-tip-span"> {{data.slno}}</span></td>

								<td class="width_12"><span tooltip="{{data.ittdate}}"
									class="tool-tip-span"> {{data.ittdate}}</span></td>
								<td class="width_12"><span tooltip="{{data.lineCode}}"
									class="tool-tip-span"> {{data.lineCode}}</span></td>
								<td class="width_12"><span tooltip="{{data.stackCode}}"
									class="tool-tip-span"> {{data.stackCode}}</span></td>
								<td class="width_12"><span tooltip="{{data.containerNo}}"
									class="tool-tip-span"> {{data.containerNo}}</span></td>
								<td class="width_12"><span tooltip="{{data.size}}"
									class="tool-tip-span"> {{data.size}}</span></td>
								<td class="width_12"><span tooltip="{{data.category}}"
									class="tool-tip-span"> {{data.category}}</span></td>

								<td class="width_12"><span tooltip="{{data.ittType}}"
									class="tool-tip-span"> {{data.ittType}}</span></td>

								<td class="width_12"><span
									tooltip="{{data.inboundCarrier}}" class="tool-tip-span">
										{{data.inboundCarrier}}</span></td>
								<td class="width_12"><span
									tooltip="{{data.outboundCarrier}}" class="tool-tip-span">
										{{data.outboundCarrier}}</span></td>


								<td class="width_12"><span tooltip="{{data.accountof}}"
									class="tool-tip-span"> {{data.accountof}}</span></td>

							</tr>
						</tbody>


					</table>


				</div>
				<table>
				</table>
				<footer class="panel-footer">
					<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
				</footer>

			</div>
		</div>
		<br>
		<br>

	</div>
</div>


<script type="text/ng-template" id="ittfileupload">
 <div class="modal-header"> File Upload</div>
  <div class="row">
   <div class="col-lg-12">
    <div class="col-lg-12">
     <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFile(this)"  accept=".xls,.xlsx,.xlsm" />
    </div>
   </div> 
  </div>
  <div class="modal-footer">
	<a ng-click="downloadNewFile()">Download sample excel file</a>
  
   <button class="btn btn-info" type="button" ng-click="upload()">OK</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script>
