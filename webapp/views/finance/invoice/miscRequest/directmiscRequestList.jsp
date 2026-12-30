<style>
.tableinvoice {
	height: 400px;
}
.ngdialog {
	z-index: 1000;
}

.ngdialog.ngdialog-theme-plain .ngdialog-content {
	max-width: 100%;
	width: 85%;
	position: absolute;
	top: 20%;
	left: 7%;
	margin: 0 auto;
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id" />
		<%--   	<div class="row text-center">
						<div class="row">
							<div class="col-md-12 ">
							
								<security:authorize access="hasRole('${form_code}_${approve}')">
								<button class="btn btn-primary" type="button" 
									ng-click="uploadall()" tooltip="File Upload"
									>
									<i class="fa fa-upload"></i> Upload - Modify
								</button>
								<a id="containerExport" stype="display:none"
					href="filePath/InvalidContainers.xlsx" download="InvalidContainers.xlsx"></a>
								</security:authorize>
									
						</div>
						</div>
					</div> --%>
		<div class="form-body form-horizontal">
			<div class="row m-t-sm">
				<div class="col-sm-12 col-md-12 col-lg-12">

		<!-- 			<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label  vessel-text">PIC</label>
								<div class="col-md-7">
									<selectivity list="picList" id="groupHeadCode"
										name="subGroupAccount" property="miscInvoice.pic"
										ng-model="miscInvoice.pic" validation="required"
										friendly-name="Sub Group Account"
										form-name="SubGroupAccountForm"></selectivity>

																		<selectivity list="fromToPurInvList" property="bulkPurInvoice.toPurInvoiceNo" id="txtToPurInvoiceNo"></selectivity>
								</div>
							</div>

						</fieldset>

					</div> -->
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">Customer</label>
								<div class="col-md-7">

									<selectivity list="mlomastershortname"
										property="miscInvoice.mloshtname" id="mloshortname_id"
										ng-model="miscInvoice.mloshtname"></selectivity>


								</div>
							</div>
						</fieldset>

					</div>
					
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Activity Type</label>
								<div class="col-md-7">

									<selectivity list="activityTypeList"
										property="miscInvoice.activityType" id="activityType"
										ng-model="miscInvoice.activityType"></selectivity> 
										
							 <!-- <input type="text" class="form-control" ng-model="miscInvoice.activityType" 
							    id="activityType" /> -->
								</div>
							</div>
						</fieldset>
					</div>



					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<div class="col-md-7">


									<%-- <security:authorize access="hasRole('${form_code}_${approve}')"> --%>
									<button class="btn btn-primary" type="button"
										ng-click="uploadall()" tooltip="File Upload">
										<i class="fa fa-upload"></i> Upload
									</button>
									<a id="containerExport" stype="display:none"
										href="filePath/InvalidContainers.xlsx"
										download="InvalidContainers.xlsx"></a>
									<%-- 	</security:authorize> --%>

								</div>
							</div>
						</fieldset>

					</div>
					</div>
					<div class="col-sm-12 col-md-12 col-lg-12">

					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Reference No</label>
								<div class="col-md-7">

								<!-- 	<input type="text" class="form-control input-sm"
										id="referenceNo" name="referenceNo"
										ng-model="miscInvoice.referenceNo"/> -->


									<selectivity list="referenceList"
										property="miscInvoice.referenceNo" id="referenceNo"
										ng-model="miscInvoice.referenceNo"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>



					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group" align="center">
								<label class="col-md-5 control-label">File Upload </label>
								<div class="col-md-7">
									<div class="input-group">
										<input type="file" class="form-control btn-primary"
											class="form-control input-sm" name="excelfile"
											onchange="angular.element(this).scope().uploadFile(this)" />

										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-click="adduploadfiles()" data-toggle="tooltip"
												title="Add File">
												<i class="fa fa-plus"></i>
											</button>
										</span>
									
									</div>
									
								<!-- 	<div class="col-md-7">
									<div class="input-group">
									<button class="btn btn-success" type="button"
									ng-click="upload(viewInvoiceHeader.referenceNo)"
									style="margin-left: 170px;">
									<i class="fa fa-save"></i> Upload
								</button>
								</div> 
								</div>-->
								
								</div>
							</div>

							<div class="col-sm-12 col-md-3 col-lg-3">
								<div class=""
									ng-repeat="(tIndex, filelist) in viewInvoiceHeader.files">
									<a id="tbnewExport{{tIndex}}" style="display: block"
										href="filePath1/{{miscInvoice.referenceNo}}/{{filelist.filename}}"
										download="{{filelist.filename}}"></a>
									<div ng-if="filelist.viewInvoiceHeader==''">
									{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
										style="color: green">{{filelist.filename}}</a>
									<button class="btn btn-default input-sm" type="button"
										ng-click="deleteuploadfiles(filelist.filename)"
										data-toggle="tooltip" title="Delete file">
										<i class="fa fa-trash" style="font-size: 24px; color: red"></i>
									</button>
									</div>

								</div>
								
								<div class="col-sm-12 col-md-3 col-lg-3">
								<button class="btn btn-success" type="button"
									ng-click="upload(viewInvoiceHeader.referenceNo)"
									style="margin-left: 230px;">
									<i class="fa fa-save"></i> Upload
								</button>
								</div>


							</div>
						</fieldset>
					</div>
				</div> 
				
				
			<!-- 	<div class="col-sm-12 col-md-12 col-lg-12">
				 <div class="panel panel-default">
		<div class="panel-heading font-bold">Misc Customer & Activity Summary</div>
		<div class="form-body form-horizontal">
			<div class="row m-t-sm"> 
				
				  <div class="col-sm-12 col-md-3 col-lg-3">
					   <fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">From Dt </label>
								<div class="col-md-7 inputGroupContainer">
									<div class="input-group input-append date" id="validFromDate">
										<input type="text" class="form-control input-sm"
											name="fromDate" id="fromDate" property="miscInvoice.fromDate"
											ng-model="miscInvoice.fromDate" placeholder='dd/mm/yyyy' /> 
											<span class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
							
						</fieldset>
						</div>
						
				 <div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>						
							<div class="form-group">
								<label class="col-md-5 control-label">To Dt</label>
								<div class="col-md-7 inputGroupContainer">
									<div class="input-group input-append date" id="validToDate">
										<input type="text" class="form-control input-sm"
											name="toDate" id="toDate" ng-model="miscInvoice.toDate"
											placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
							
						</fieldset>
					</div>
					
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Customer</label>
								<div class="col-md-7">
									<selectivity list="mlomastershortname"
										property="miscInvoice.customer" id="customer"
										ng-model="miscInvoice.customer"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
					
					
						
					   <div class="col-sm-12 col-md-3 col-lg-3">
					   <div class="col-md-6">				 				
						 <button class="btn btn-primary"   type="button"
							id="exportXlReport" ng-click="excelReport()" >
      						<span class="fa fa-file-excel-o"></span> Export Excel
      					</button>	
      				  </div>
      				  															
		</div>
				</div>
				</div>
				</div>
				</div> -->
				
				
	<!-- 			
  <div class="col-sm-12 col-md-12 col-lg-12">
				 <div class="panel panel-default">
		<div class="panel-heading font-bold">Summary Of Outbound Carrier</div>
		<div class="form-body form-horizontal">
			<div class="row m-t-sm"> 
				
				  <div class="col-sm-12 col-md-3 col-lg-3">
					   <fieldset>
						
							<div class="form-group">
								<label class="col-md-5 control-label">From Dt </label>
								<div class="col-md-7 inputGroupContainer">
									<div class="input-group input-append date" id="validFromDate1">
										<input type="text" class="form-control input-sm"
											name="frDate" id="frDate" property="miscInvoice.frDate"
											ng-model="miscInvoice.frDate" placeholder='dd/mm/yyyy' /> 
											<span class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
						</fieldset>
						</div>
						
				 <div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>						
							<div class="form-group">
								<label class="col-md-5 control-label">To Dt</label>
								<div class="col-md-7 inputGroupContainer">
									<div class="input-group input-append date" id="validToDate1">
										<input type="text" class="form-control input-sm"
											name="tDate" id="tDate" ng-model="miscInvoice.tDate"
											placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
							
						</fieldset>
					</div>
					
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Customer</label>
								<div class="col-md-7">
									<selectivity list="mlomastershortname"
										property="miscInvoice.customerName" id="customerName"
										ng-model="miscInvoice.customerName"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
					
					
						
					   <div class="col-sm-12 col-md-3 col-lg-3">
					   <div class="col-md-6">				 				
						 <button class="btn btn-primary"   type="button"
							id="exportXl" ng-click="excelExport()" >
      						<span class="fa fa-file-excel-o"></span> Export Excel
      					</button>	
      				  </div>
      				  															
		</div>
				</div>
				</div>
				</div>
				</div>
				
				</div> -->
				
				
				
			</div>
				

		</div>
		<!-- <br> <br> -->
		<div class="col-sm-12 col-md-12 col-lg-12 ">
			<div class="panel panel-default panel-default-list">


				<!-- <div class="panel-body float-left padding-0"> -->

				<div class="table-responsive ">

					<table
						class="table table-striped table-bordered table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="width_1"></th>
								<th class="sorting" st-sort="puchaseInvoiceNo">Reference No</th>
								<th class="sorting" st-sort="puchaseInvoiceDate">Customer</th>
								<!-- <th class="sorting" st-sort="supplier">Container No</th> -->
								<!-- <th class="sorting" st-sort="description">POL</th>
								<th class="sorting" st-sort="Reverse">POD</th>
								<th class="sorting" st-sort="createdBy">PIC</th> -->
								<!-- <th class="sorting" st-sort="createdBy">Load Rotation</th> -->
																<th class="sorting" st-sort="file_name">Container No</th>
								
								 <th class="sorting" st-sort="createdBy">Discharge Rotation</th> 
								 								 <th class="sorting" st-sort="createdBy">Mail File</th> 
								 
								<!-- <th class="sorting" st-sort="createdBy">Action</th> -->

							</tr>
						</thead>



						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="objPuInvHdrLstBean in displayedCollection">
								<td class=""><label class="i-checks m-b-none"> <input
										type="checkbox" name="post[]"> <i></i>
								</label>
								<td class="sorting " align="center">{{objPuInvHdrLstBean.refernceNo}}</td>
								<td class="sorting " align="center">{{objPuInvHdrLstBean.customerCode}}</td>
								<!-- <td class="sorting ">{{objPuInvHdrLstBean.containerNo}}</td> -->
								<!-- <td class="sorting " align="center">{{objPuInvHdrLstBean.pol}}</td>
								<td class="sorting " align="center">{{objPuInvHdrLstBean.pod}}</td> -->
								 <td class="sorting " align="center">{{objPuInvHdrLstBean.containerNo}}</td> 
								
								<td class="sorting " align="center">{{objPuInvHdrLstBean.disc_rotation | number:2}}</td>
								<!-- <td class="sorting ">{{objPuInvHdrLstBean.load_rotation}}</td> -->
								 
								 <div>
								 <td class="fileName "> 
								 <span tooltip=" {{objPuInvHdrLstBean.fileName}}" 
								 ng-bind="objPuInvHdrLstBean.fileName"> </span>
					<!-- 			<button class="btn btn-primary"  
								data-ng-click="download(objPuInvHdrLstBean.refernceNo, objPuInvHdrLstBean.fileName)">
 -->								&nbsp;&nbsp;&nbsp;&nbsp;
								<span class="fa fa-download text-dark text" style="color: #10DA10;" id="containerExport1"
								data-ng-click="download(objPuInvHdrLstBean.refernceNo, objPuInvHdrLstBean.fileName)"> 
								</span>
								<!-- <a id="containerExport1" stype="display:none" 
								></a>	
												</button>		
												class="tool-tip-span font-blue"		 -->
								</td> 
								</div> 
								
								
								
											
											

								<!-- <td><a
									ng-click="download(objPuInvHdrLstBean.refernceNo, objPuInvHdrLstBean.fileName)"
									id="exportXl"> <span
										tooltip="{{objPuInvHdrLstBean.fileName}}"
										class="tool-tip-span font-blue"
										ng-bind="objPuInvHdrLstBean.fileName"></span>
								</a> </span></td> -->

								<!-- <td align="center"><span> <i
										class="fa fa-trash-o text-danger-dker text" 
										data-ng-click="deleteRow(objPuInvHdrLstBean.refernceNo,$index)"></i>
								</span></td> -->
								<!-- <td class="sorting " ng-if = "!objPuInvHdrLstBean.verified && objPuInvHdrLstBean.loginId == 'E108'">
	       <button ng-model="add" class="btn btn-success" 
														 class="btn btn-success" ng-click="verified(objPuInvHdrLstBean)">
														Verify
													</button>
													</td> -->



								<%-- <td class=" td-actions text-center" >
	        <security:authorize access="hasRole('${form_code}_${modify}')">
	         <span ng-if="objPuInvHdrLstBean.urIsEdit=='true'">
	          <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objPuInvHdrLstBean.puchaseInvoiceNo,$index)"></i>
	         </span>
	        </security:authorize>
	        <security:authorize access="hasRole('${form_code}_${delete}')">
	         <span ng-if="objPuInvHdrLstBean.urIsDelete=='true'">
	          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objPuInvHdrLstBean.puchaseInvoiceNo,$index)"></i>
	         </span>
	        </security:authorize>
	       </td> --%>
							</tr>
						</tbody>
					</table>
					<!--     </div> -->
				</div>
				<footer class="panel-footer">
					<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
				</footer>
				<!-- 	   <footer class="panel-footer panel-footer-list"> -->
				<%-- 	    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%> --%>
				<!-- 	   </footer> -->
			</div>
			<!-- /panel-body -->
		</div>
	</div>
</div>
<script type="text/ng-template" id="containerfileuploadall">

<div class="modal-header" > File Upload</div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">
   <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFileall(this)"  accept=".xls,.xlsx,.xlsm" />
  </div>
 </div> 
</div>
<div class="modal-footer">
 <a  href="assets/docs/DirectMiscInvoice.xlsx" class="control-label">Download sample file</a>
 <button class="btn btn-info" type="button" ng-click="uploadcontainerall()">OK</button>
 <button class="btn btn-danger" ng-click="closeThisDialogall()">Cancel</button>
</div>

 </script>
