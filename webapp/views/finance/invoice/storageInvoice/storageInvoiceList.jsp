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
		<div class="form-body form-horizontal">
			<div class="row m-t-sm">
				<div class="col-sm-12 col-md-12 col-lg-12">

					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label  vessel-text"><span style="color: red;">*</span>Line Code</label>
								<div class="col-md-7">
									<selectivity list="linecodeList" id="linecode"
										name="linecode" property="storageInvoice.linecode"
										ng-model="storageInvoice.linecode" validation="required"
										friendly-name="Line Code"
										form-name="linecode"></selectivity>

									<!-- 									<selectivity list="fromToPurInvList" property="bulkPurInvoice.toPurInvoiceNo" id="txtToPurInvoiceNo"></selectivity> -->
								</div>
							</div>

						</fieldset>

					</div>
					<!-- <div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">Customer</label>
								<div class="col-md-7">

									<selectivity list="mlomastershortname"
										property="storageInvoice.mloshtname" id="mloshortname_id"
										ng-model="storageInvoice.mloshtname"></selectivity>


								</div>
							</div>
						</fieldset>

					</div> -->
					<div class="col-sm-12 col-md-3 col-lg-3">
					<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label"><span style="color: red;">*</span>Rotation</label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm" id="rotation"
											ng-model="storageInvoice.rotation"  name="rotation" placeholder="Please enter the Rotation No" 
										ng-pattern-restrict="^[0-9.]*$" maxlength="6">
									</div>
								</div>
						</fieldset>
							</div>
							
					
					<div class="col-sm-12 col-md-3 col-lg-3">
					<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label"><span style="color: red;">*</span>DPW Invoice No</label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm" id="invoice"
											ng-model="storageInvoice.invoice"  name="Invoice"  placeholder="Please enter the DPW Inv No" >
									</div>
								</div>
						</fieldset>
							</div>
					
					<!-- <div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Activity Type</label>
								<div class="col-md-7">

									<selectivity list="activityTypeList"
										property="storageInvoice.activityType" id="activityType"
										ng-model="storageInvoice.activityType"></selectivity> 
										
							 <input type="text" class="form-control" ng-model="storageInvoice.activityType" 
							    id="activityType" />
								</div>
							</div>
						</fieldset>
					</div> -->



					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<%-- <div class="col-md-7">


									<security:authorize access="hasRole('${form_code}_${approve}')">
									<button class="btn btn-primary" type="button"
										ng-click="uploadall()" tooltip="File Upload">
										<i class="fa fa-upload"></i> Upload
									</button>
									<a id="containerExport" stype="display:none"
										href="filePath/InvalidContainers.xlsx"
										download="InvalidContainers.xlsx"></a>
										</security:authorize> --%>
									
									<button class="btn btn-success" type="button"
            							class="btn btn-success" id="excel"
            							data-ng-click="fileUpload()">
           									<i class="fa fa-upload"></i> Storage Invoice Upload
           								</button>
           								<!--TGX start -->	
								<button class="btn btn-default" type="button" tooltip="Reset"
									ng-click="storagediscr()">Discrepancy Report</button>
									<a id="alertExportt" style="display:none" href="filePath/storagediscrepancycheck.xlsx" download="storagediscrepancycheck.xlsx"></a>
								<!-- TGX end -->

								</div>
							</div>
						</fieldset>

					</div>
					
					
					<div class="col-sm-12 col-md-12 col-lg-12">
				 <div class="panel panel-default">
		<div class="panel-heading font-bold">Separate Invoice Discrepancy Check</div>
		<div class="form-body form-horizontal">
			<div class="row m-t-sm"> 
				
				  <div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label  vessel-text"><span style="color: red;">*</span>Line Code</label>
								<div class="col-md-7">
									<selectivity list="linecodeList" id="linecode1"
										name="linecode" property="storageInvoice.linecode1"
										ng-model="storageInvoice.linecode1" validation="required"
										friendly-name="Line Code"
										form-name="linecode1"></selectivity>

									</div>
							</div>

						</fieldset>

					</div>
						
				 <div class="col-sm-12 col-md-3 col-lg-3">
					<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label"><span style="color: red;">*</span>Rotation</label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm" id="rotation1"
											ng-model="storageInvoice.rotation1"  name="rotation1" placeholder="Please enter the Rotation No" 
										ng-pattern-restrict="^[0-9.]*$" maxlength="6">
									</div>
								</div>
						</fieldset>
							</div>
					
					<div class="col-sm-12 col-md-3 col-lg-3">
					<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label"><span style="color: red;">*</span>DPW Invoice No</label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm" id="invoice1"
											ng-model="storageInvoice.invoice1"  name="Invoice1"  placeholder="Please enter the DPW Inv No" >
									</div>
								</div>
						</fieldset>
							</div>
					
					
						
					   <div class="col-sm-12 col-md-3 col-lg-3">
					   <div class="col-md-6">				 				
						 <button class="btn btn-primary"   type="button"
							id="exportXlReport1" ng-click="sepDiscReport()" >
      						<span class="fa fa-file-excel-o"></span> Separate Inv Discrepancy Report
      					</button> <a id="alertExportt1" style="display:none" href="filePath/sep_inv_storage_discrepancy_check.xlsx" download="sep_inv_storage_discrepancy_check.xlsx"></a>
      				  </div>
      				  															
		</div>
				</div>
				</div>
				</div>
				</div>
					
					<!-- <div class="form-group">
								<label class="col-md-5 control-label">Port Invoice No</label>
								<div class="col-md-7">
								<input type="text" class="form-control input-sm"
										name="port_invoice_no" id="port_invoice_no"
										ng-model="translo.port_invoice_no" placeholder="Please enter the Port Invoice No" 
										ng-pattern-restrict="^[0-9.]*$" maxlength="8"/>
								</div>
								
								<label class="col-md-5 control-label">Rotation No</label>
								<div class="col-md-7">																
								<input type="text" class="form-control input-sm"
										name="rotation_no" id="rotation_no"
										ng-model="translo.rotation_no" placeholder="Please enter the Rotation No" 
										ng-pattern-restrict="^[0-9.]*$" maxlength="6"/>	
								
								<span><button class="btn btn-success" type="button"
            							class="btn btn-success" id="excel"
            							data-ng-click="fileUpload()">
           									Port Invoice Upload
           								</button></span>
           						</div>
					</div> -->
					<!-- <div class="col-sm-12 col-md-12 col-lg-12">

					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Reference No</label>
								<div class="col-md-7">

									<input type="text" class="form-control input-sm"
										id="referenceNo" name="referenceNo"
										ng-model="storageInvoice.referenceNo"/>


									<selectivity list="referenceList"
										property="storageInvoice.referenceNo" id="referenceNo"
										ng-model="storageInvoice.referenceNo"></selectivity>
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
									
									<div class="col-md-7">
									<div class="input-group">
									<button class="btn btn-success" type="button"
									ng-click="upload(viewInvoiceHeader.referenceNo)"
									style="margin-left: 170px;">
									<i class="fa fa-save"></i> Upload
								</button>
								</div>
								</div>
								
								</div>
							</div>

							<div class="col-sm-12 col-md-3 col-lg-3">
								<div class=""
									ng-repeat="(tIndex, filelist) in viewInvoiceHeader.files">
									<a id="tbnewExport{{tIndex}}" style="display: block"
										href="filePath1/{{storageInvoice.referenceNo}}/{{filelist.filename}}"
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
				</div> -->
				
				
				<!-- <div class="col-sm-12 col-md-12 col-lg-12">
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
											name="fromDate" id="fromDate" property="storageInvoice.fromDate"
											ng-model="storageInvoice.fromDate" placeholder='dd/mm/yyyy' /> 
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
											name="toDate" id="toDate" ng-model="storageInvoice.toDate"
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
										property="storageInvoice.customer" id="customer"
										ng-model="storageInvoice.customer"></selectivity>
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
				
				
				
  <!-- <div class="col-sm-12 col-md-12 col-lg-12">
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
											name="frDate" id="frDate" property="storageInvoice.frDate"
											ng-model="storageInvoice.frDate" placeholder='dd/mm/yyyy' /> 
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
											name="tDate" id="tDate" ng-model="storageInvoice.tDate"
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
										property="storageInvoice.customerName" id="customerName"
										ng-model="storageInvoice.customerName"></selectivity>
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
		<br> <br> 
		<div class="col-sm-12 col-md-12 col-lg-12 ">
			<div class="panel panel-default panel-default-list">


				<!-- <div class="panel-body float-left padding-0"> -->

				<div class="table-responsive ">

					<table
						class="table table-striped table-bordered table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="width_1"></th>
								<!-- <th class="sorting" st-sort="puchaseInvoiceNo">Reference No</th> -->
								<th class="sorting" st-sort="storageInvoiceNO">DPW Invoice</th>
								<th class="sorting" st-sort="rotation">Rotation</th>
								<th class="sorting" st-sort="line">Line</th>
								<th class="sorting" st-sort="container_no">Containers</th>
								<th class="sorting" st-sort="check_digit">Check Digit</th> 
								<th class="sorting" st-sort="charge_no">Charge No</th>
								<th class="sorting" st-sort="container_type">Container Type</th>
								<th class="sorting" st-sort="con_category">Container Category</th>
								<th class="sorting" st-sort="con_status">Container Status</th>
								<th class="sorting" st-sort="qty">Qty</th>
								<th class="sorting" st-sort="rate">Rate</th>
								<th class="sorting" st-sort="net_amount">Net Amount</th>
								<th class="sorting" st-sort="total_amount">Total Amount</th>
								<th class="sorting" st-sort="condetail">Container Detail</th>
								<th class="sorting" st-sort="fromdt">From Date</th>
								<th class="sorting" st-sort="todt">To Date</th>
								<th class="sorting" st-sort="days">Days Diff</th>
								<th class="sorting" st-sort="uploadedDt">Uploaded Dt</th>
								<th class="sorting" st-sort="uploadePic">Uploaded PIC</th>
								<!-- <th class="sorting" st-sort="createdBy">Action</th> -->

							</tr>
						</thead>



						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="objPuInvHdrLstBean in displayedCollection">
								<td class=""><label class="i-checks m-b-none"> <input
										type="checkbox" name="post[]"> <i></i>
								</label>
								<!-- <td class="sorting " align="center">{{objPuInvHdrLstBean.refernceNo}}</td> -->
								<td class="sorting " align="center">{{objPuInvHdrLstBean.invoice}}</td>
								<td class="sorting " align="center">{{objPuInvHdrLstBean.rotation}}</td>
								<td class="sorting " align="center">{{objPuInvHdrLstBean.linecode}}</td> 
								<td class="sorting " align="center">{{objPuInvHdrLstBean.container_no}}</td>
								<td class="sorting " align="center">{{objPuInvHdrLstBean.check_digit}}</td>
								<td class="sorting " align="center">{{objPuInvHdrLstBean.charge_no}}</td>
								<td class="sorting " align="center">{{objPuInvHdrLstBean.container_type}}</td>
								<td class="sorting " align="center">{{objPuInvHdrLstBean.con_category}}</td> 
								<td class="sorting " align="center">{{objPuInvHdrLstBean.con_status}}</td>
								<td class="sorting " align="center">{{objPuInvHdrLstBean.qty}}</td>
								<td class="sorting " align="center">{{objPuInvHdrLstBean.rate}}</td>
								<td class="sorting " align="center">{{objPuInvHdrLstBean.net_amount}}</td>
								<td class="sorting " align="center">{{objPuInvHdrLstBean.total_amount}}</td>
								<td class="sorting " align="center">{{objPuInvHdrLstBean.condetail}}</td>
								<td class="sorting " align="center">{{objPuInvHdrLstBean.fromdt}}</td>
								<td class="sorting " align="center">{{objPuInvHdrLstBean.todt}}</td>
								<td class="sorting " align="center">{{objPuInvHdrLstBean.days}}</td>
								<td class="sorting " align="center">{{objPuInvHdrLstBean.uploadedDt}}</td>
								<td class="sorting " align="center">{{objPuInvHdrLstBean.uploadePic}}</td>
								
								 
								 <div>
								 <!-- <td class="fileName "> 
								 <span tooltip=" {{objPuInvHdrLstBean.fileName}}" 
								 ng-bind="objPuInvHdrLstBean.fileName"> </span>
								<button class="btn btn-primary"  
								data-ng-click="download(objPuInvHdrLstBean.refernceNo, objPuInvHdrLstBean.fileName)">
								&nbsp;&nbsp;&nbsp;&nbsp;
								<span class="fa fa-download text-dark text" style="color: #10DA10;" id="containerExport1"
								data-ng-click="download(objPuInvHdrLstBean.refernceNo, objPuInvHdrLstBean.fileName)"> 
								</span>
								<a id="containerExport1" stype="display:none" 
								></a>	
												</button>		
												class="tool-tip-span font-blue"		
								</td>  -->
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



								<td class=" td-actions text-center" >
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
	       </td>
							</tr>
						</tbody>
					</table>
					<!--     </div> -->
				</div>
				<footer class="panel-footer">
					<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
				</footer>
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
 <a  href="assets/docs/MiscInvoiceRequest.xlsx" class="control-label">Download sample file</a>
 <button class="btn btn-info" type="button" ng-click="uploadcontainerall()">OK</button>
 <button class="btn btn-danger" ng-click="closeThisDialogall()">Cancel</button>
</div>

 </script>
 
 <script type="text/ng-template" id="fileModal"> 
<div class="modal-header"> File Upload</div> 
 <div class="row">   
<div class="col-lg-12">    
<div class="col-lg-12">     
<input type="file" class="form-control btn-primary" name="pdffile" 
onchange="angular.element(this).scope().uploadFile(this)"  accept=".pdf" />    
</div>   </div>  </div>  
<div class="modal-footer">    
 
<button class="btn btn-info" type="button" ng-click="uploadMaterialIssueRecord()">OK</button>  
 <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>  
</div> </script>   

