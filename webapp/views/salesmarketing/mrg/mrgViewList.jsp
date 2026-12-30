<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">

	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		 <%@include file="/views/layout/panel-header.jsp"%> 
		<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
 <security:authorize access="hasRole('F6316_${add}')" var="isAdd" />
<security:authorize access="hasRole('F6316_${delete}')" var="isDelete" />
<security:authorize access="hasRole('F6316_${upload}')" var="isUpload" />
<security:authorize access="hasRole('F6316_${search}')" var="isSearch" />
<security:authorize access="hasRole('F6316_${export}')" var="isExport" />
<security:authorize access="hasRole('F6316_${mail}')" var="isMail" />
<security:authorize access="hasRole('F6316_${BulkMail}')" var="isBulkMail" /> 
 <div class="panel-heading panel-heading-list padding-right-0 padding-left-0">
<div class="panel-body">
			<form class="form-horizontal">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">MRG No</label>
								<div class="col-md-7">
									<div id="quotationNo"
										class="selectivity-input example-input selectivity-slot quotationNo">
										<input type="text"
											class="input-sm selectivity-single-select-input"
											nextvalue="poliso_id">
									</div>

								</div>
							</div>



							<div class="form-group">
								<label class="col-md-5 control-label">Created Date </label>
								<div class="col-md-7 inputGroupContainer">
									<div class="input-group input-append date"
										id="validCreatedDate">

										<input type="text" class="form-control input-sm   text-left"
											style="background: white" name="validCreated"
											id="validCreated" ng-model="quotation.validCreated"
											placeholder='dd/mm/yyyy' nextvalue="termsofshipment" /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">POL</label>
								<div class="col-md-7">
									<div class="input-group">


										<select ng-model="pol" multiple="multiple" id="pol_id"
											name="pol_id"
											ng-options="option.id as option.text for option in port"
											nextvalue="pod_id">
										</select>

										<!--  <selectivity list="port" property="quotation.pol" id="pol_id" ng-model="quotation.pol" nextvalue="pod_id"></selectivity>
          <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('pol_id','pol')" style="margin-top:-4px" >
            <i class="fa fa-times"></i>
           </button>
          </span> -->
									</div>
								</div>
							</div>
						
							<div class="form-group">
								<label class="col-md-5 control-label">VALID FROM </label>
								<div class="col-md-7 inputGroupContainer">
									<div class="input-group input-append date" id="validFromDate">

										<input type="text" class="form-control input-sm   text-left"
											style="background: white" name="validFrom" id="validFrom"
											ng-model="quotation.validFrom" placeholder='dd/mm/yyyy'
											nextvalue="validToDate" /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">POD</label>
								<div class="col-md-6">
									<div class="input-group">

										<select ng-model="pod" multiple="multiple" id="pod_id"
											name="pod_id"
											ng-options="option.id as option.text for option in port"
											nextvalue="quotationNo">
										</select>

										<!--  <selectivity list="port" property="quotation.pod" id="pod_id" ng-model="quotation.pod"  nextvalue="quotationNo"></selectivity>
          <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('pod_id','pod')" style="margin-top:-4px">
            <i class="fa fa-times"></i>
           </button>
          </span> -->
									</div>
								</div>
							</div>

						
							<div class="form-group">
								<label class="col-md-5 control-label">Valid To </label>
								<div class="col-md-6 inputGroupContainer">
									<div class="input-group input-append date" id="validToDate">
										<input type="text" class="form-control input-sm"
											name="validTo" id="validTo" ng-model="quotation.validTo"
											placeholder='dd/mm/yyyy' nextvalue="validCreated" /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>

							<div class="form-group">

								<label class="col-md-2 control-label"> </label>
								<div class="col-md-7">
									<div class="input-group" id="active">
										<label class="i-checks m-b-none"> <input
											type="checkbox" ng-model="quotation.isactive"> <i></i>
										</label> <label class="control-label">Active </label>
									</div>
								</div>
							</div>
						</fieldset>
					</div>
				</div>
				<div class="row text-center">
					<div class="row">
						<div class="col-md-12 ">
							<security:authorize access="hasRole('${form_code}_${search}')">
								<button class="btn btn-success" id="search" type="button"
									tooltip="Search" ng-click="search(quotation)">
									<i class="fa fa-search"></i>
								</button>
							</security:authorize>

							<security:authorize access="hasRole('${form_code}_${add}')">
								<button class="btn btn-primary" type="button"
									ng-click="addData()" tooltip="Add">
									<i class="fa fa-plus"></i>
								</button>
							</security:authorize>
							<%--  <security:authorize access="hasRole('${form_code}_${upload}')">
        <button class="btn btn-success" type="button" ng-click="openFileModal()" tooltip="File Upload">
         <i class="fa fa-upload"></i> Upload File
        </button>
       </security:authorize> --%>
								<button class="btn btn-sm btn-primary" ng-click="fileUpload()" ng-hide="hideUploadIcon">
      <span class="fa fa-upload"></span>
								</button>
					

							<security:authorize access="hasRole('${form_code}_${export}')">
								<button class="btn btn-success" type="button"
									ng-click="exportTariff(quotation)" tooltip="Export">
									<i class="fa fa-download"></i> Excel Export
								</button>
							</security:authorize>
							
							<security:authorize access="hasRole('${form_code}_${send_mail}')">
								<button class="btn btn-success" type="button"
									ng-click="SendTariff(quotation)" tooltip="Send Mail">
									<i class="fa fa-upload"></i> Send Mail
								</button>
							</security:authorize>

							<button class="btn btn-info" type="reset" tooltip="Reset"
								ng-click="resetData()">
								<i class="fa fa-undo"></i>
							</button>
							<div class="excel"></div>
							<a id="tbPdfExport" style="display: none"
								href="filePath/Sample_Qutoation_Upload_File.xls"
								download="Sample_Qutoation_Upload_File.xls"></a> <a
								id="tbResultExport" style="display: none"
								href="filePath/bulkuploadresult.txt"
								download="bulkuploadresult.txt"></a> <a id="tbResultExportNew"
								style="display: none" href="filePath/bulkuploadresultnew.txt"
								download="bulkuploadresultnew.txt"></a> <a id="tbbulkExport"
								style="display: none" href="filePath/TariffUpload_sample.xls"
								download="TariffUpload_sample.xls"></a> <a id="tbbulkExportNewCRR"
								style="display: none" href="filePath/BulkUpload_Tariff_NEW.xls"
								download="BulkUpload_Tariff_NEW.xls"></a>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb padding-left-0">
				<li><a>MRG List</a></li>
			</ol>
		</div>
		<div class="panel-body" st-table="displayedCollection"
			st-safe-src="rowCollection">
			<div class="table-responsive ">
				<table id="dt_basic"
					class="table table-striped table-bordered table-hover dataTable no-footer"
					width="100%" role="grid" aria-describedby="dt_basic_info">
					<thead class="dataTables-Main-Head">
						<tr role="row">
							<th class="width_1"></th>
							<th class="sorting width_10" st-sort="quotationNo">MRG No</th>
							<!-- 							<th class="sorting width_10" st-sort="quotatondt">Quot Date</th> -->
							<!-- 							<th class="sorting width_12" st-sort="quotatonType">Quotaton -->
							<!-- 								Type</th> -->

							<!-- 							<th class="sorting width_18" st-sort="mloName">Customer</th> -->
							<!-- 							<th class="sorting width_18" st-sort="mloName">Customer -->
							<!-- 								Category</th> -->
							<!-- 							<th class="sorting width_18" st-sort="payername">Payer</th> -->
							<!-- 							<th class="sorting width_5" st-sort="termsofshipment">Shipment</th> -->
							<!-- 							<th class="sorting width_5" st-sort="sector">Service</th> -->
							<!-- 							<th class="sorting width_5" st-sort="sector">Service Hub</th> -->
							<th class="sorting width_10" st-sort="pol">POL</th>
							<th class="sorting width_10" st-sort="pod">POD</th>
							<!-- 							<th class="sorting width_5" st-sort="tendershare">Tender -->
							<!-- 								Share</th> -->
							<!-- 							<th class="sorting width_5" st-sort="containerType">Container -->
							<!-- 								Type</th> -->
							<!-- 							<th class="sorting width_20" st-sort="remarks">Remarks</th> -->
							<th class="sorting width_10" st-sort="validFrom">Valid From</th>
							<th class="sorting width_10" st-sort="validTill">Valid To</th>
							<!-- 							<th class="sorting width_5" st-sort="attachedfile">Attached -->
							<!-- 								File</th> -->


							<th class="width_10">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objTranslationItem in displayedCollection">
							<td class=""><label class="i-checks m-b-none"> <input
									type="checkbox" name="post[]"
									ng-model="objTranslationItem.select"> <i></i>
							</label></td>
							<td><a ng-click="view(objTranslationItem.quotationNo)">

									<!-- 									href="#/quotation/view/{{objTranslationItem.quotationNo}}" -->
									<span class="tool-tip-span">{{objTranslationItem.quotationNo}}</span>
							</a></td>
							<!-- 							<td>{{objTranslationItem.quotatondt}}</td> -->
							<!-- 							<td><span tooltip="{{objTranslationItem.quotationType}}" -->
							<!-- 								class="tool-tip-span">{{objTranslationItem.quotationType}}</span> -->
							<!-- 							</td> -->
							<!-- 							<td><span tooltip="{{objTranslationItem.mloName}}" -->
							<!-- 								class="tool-tip-span">{{objTranslationItem.mloName}}</span></td> -->

							<!-- 							<td><span tooltip="{{objTranslationItem.mloCategory}}" -->
							<!-- 								class="tool-tip-span">{{objTranslationItem.mloCategory}}</span> -->
							<!-- 							</td> -->

							<!-- 							<td><span tooltip="{{objTranslationItem.payername}}" -->
							<!-- 								class="tool-tip-span">{{objTranslationItem.payername}}</span></td> -->
							<!-- 							<td>{{objTranslationItem.termsofshipment}}</td> -->
							<!-- 							<td><span tooltip="{{objTranslationItem.sector}}" -->
							<!-- 								class="tool-tip-span">{{objTranslationItem.sector}}</span></td> -->
							<!-- 							<td><span tooltip="{{objTranslationItem.sector}}" -->
							<!-- 								class="tool-tip-span">{{objTranslationItem.sectorcompany}}</span> -->
							<!-- 							</td> -->
							<td><span tooltip="{{objTranslationItem.pol}}"
								class="tool-tip-span">{{objTranslationItem.pol}}</span></td>
							<td><span tooltip="{{objTranslationItem.pod}}"
								class="tool-tip-span">{{objTranslationItem.pod}}</span></td>
							<!-- 							<td><span tooltip="{{objTranslationItem.tendershare}}" -->
							<!-- 								class="tool-tip-span">{{objTranslationItem.tendershare}}</span> -->
							<!-- 							</td> -->
							<!-- 							<td><span tooltip="{{objTranslationItem.containerType}}" -->
							<!-- 								class="tool-tip-span">{{objTranslationItem.containerType}}</span> -->
							<!-- 							</td> -->
							<!-- 							<td><span tooltip="{{objTranslationItem.remarks}}" -->
							<!-- 								class="tool-tip-span">{{objTranslationItem.remarks}}</span></td> -->
							<td>{{objTranslationItem.validFrom}}</td>
							<td>{{objTranslationItem.validTill}}</td>
							<!-- 							<td>{{objTranslationItem.attachedfile}}</td> -->
							<td class="td-actions text-center"
								ng-if="objTranslationItem.activeportpair=='Y'">
					
									<span data-toggle="tooltip" title="edit" class="text-right"">

										<i class="fa  fa-pencil text-success text"
										data-ng-click="editRowBtn(objTranslationItem.quotationNo)"
										tooltip="Edit"></i>
									</span>

								
								 
									<span data-toggle="tooltip" title="Invalid" class="text-right"
										style="margin-left: 10px;"
										ng-hide="objTranslationItem.loginuserlocation=='C0003' &&  
         objTranslationItem.sectorcompany=='DUBAI'">
										<i class="fa fa-exclamation-circle text-danger-dker text"
										data-ng-click="deleteRow(objTranslationItem.quotationNo,objTranslationItem.qpp_id,$index)"
										tooltip="Delete"></i>
									</span>
								 <security:authorize access="hasRole('${form_code}_${modify}')">
									<!-- 									<span data-toggle="tooltip" title="Save As" class="text-right" -->
									<!-- 										style="margin-left: 10px;"> <i -->
									<!-- 										class="fa fa-floppy-o text-info-dker text" -->
									<!-- 										data-ng-click="copyRow(objTranslationItem.quotationNo)"></i> -->
									<!-- 									</span> -->
								</security:authorize> <security:authorize access="hasRole('${form_code}_${approve}')">
								</security:authorize></td>
						</tr>
					</tbody>
				</table>
			</div>
			<footer class="panel-footer">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
	</div>
</div>
<script type="text/ng-template" id="quotationfileupload">

<div class="modal-header"> File Upload</div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">
   <!--<input type="file"  class="form-control btn-primary" id="file" name="file">-->
   <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadQuotaionFile(this)"  accept=".xls,.xlsx,.xlsm" />
  </div>
 </div> 
</div>
<div class="modal-footer">
<a ng-click="downloadFile()">Download sample file</a>
 <button class="btn btn-info" type="button" ng-click="uploadQuotaionFileUpload()">OK</button>
 <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>
</div>
 </script>
 
 <script type="text/ng-template" id="quotationfileupload">

<div class="modal-header"> File Upload</div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">
   <!--<input type="file"  class="form-control btn-primary" id="file" name="file">-->
   <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadQuotaionFile(this)"  accept=".xls,.xlsx,.xlsm" />
  </div>
 </div> 
</div>
<div class="modal-footer">
<a ng-click="downloadFile()">Download sample file</a>
 <button class="btn btn-info" type="button" ng-click="uploadQuotaionFileUpload()">OK</button>
 <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>
</div>
 </script>





<script type="text/ng-template" id="tariffMailTemplate">

<div class="modal-header">Send Mail</div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">
  <textarea id="trrmailIds" name="trrmailIds" rows="4" cols="50" ng_model="quotation.custEmailId">
</textarea>
  </div>
 </div> 
</div>
<div class="modal-footer">
<span style="color:red">Please reconfirm the search details before sending mail!</span>
 <button class="btn btn-info" type="button" ng-click="SendMailTariffConfirm()">OK</button>
 <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>
</div>
 </script>


<script type="text/ng-template" id="quotationbulkfileupload">

<div class="modal-header">Bulk File Upload</div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">
   <!--<input type="file"  class="form-control btn-primary" id="file" name="file">-->
   <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadbulkQuotaionFile(this)"  accept=".xls,.xlsx,.xlsm" />
  </div>
 </div> 
</div>
<div class="modal-footer">
<a ng-click="downloadbulkFile()">Download sample file</a>
 <button class="btn btn-info" type="button" ng-click="uploadBulkQuotaionFileUpload()">OK</button>
 <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>
</div>
 </script>

<script type="text/ng-template" id="quotationbulkfileuploadNew">

<div class="modal-header">Bulk File Upload</div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">
   <!--<input type="file"  class="form-control btn-primary" id="file" name="file">-->
   <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadbulkQuotaionFile(this)"  accept=".xls,.xlsx,.xlsm" />
  </div>
 </div> 
</div>
<div class="modal-footer">
<a ng-click="downloadbulkFileNew()">Download sample file</a>
 <button class="btn btn-info" type="button" ng-click="uploadBulkQuotaionFileUploadNew()">OK</button>
 <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>
</div>
 </script>


<script type="text/ng-template" id="quotationFileattched">

<div class="modal-header">Attached Files in Quot # {{quotationfileattach}} </div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">  
   <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadAttachQuotaionFile(this)"  accept=".xls,.xlsx,.xlsm" />
  </div>
 </div> 
</div>
<div class="modal-footer">
 <button class="btn btn-info" type="button" ng-click="uploadAttachedFileUpload()">OK</button>
 <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>
</div>
 </script>



<script type="text/ng-template" id="bulkquotationFileattched">

<div class="modal-header">Attached Files</div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">  
   <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadAttachQuotaionFile(this)"  accept=".xls,.xlsx,.xlsm" />
  </div>
 </div> 
</div>
<div class="modal-footer">
 <button class="btn btn-info" type="button" ng-click="uploadbulkAttachedFileUpload()">OK</button>
 <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>
</div>
 </script>
 
 
<script type="text/ng-template" id="tariffinvaild">

<div class="modal-header">CONFIRMATION</div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">
Do you want to  Invaild the  Tariff?
  </div>
 </div> 
</div>
<div class="modal-footer">

 <button class="btn btn-info" type="button" ng-click="deleteconfirm()">YES</button>
 <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>
</div>
 </script>
 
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
  <a href="assets/docs/Mrg_sample_Upload.xls" class="control-label">Download sample excel file</a>
   <button class="btn btn-info" type="button" ng-click="uploadMRG('U')">Upload</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script>
 
 <script type="text/ng-template" id="uploadAlertModal">
<div class="row"> 
 <div class="col-lg-12">
<br><br>
<div><span class="padding-left-30" style="color: green;">File Uploaded Successfully!</span></div><br>
 <div><span class="padding-left-30" style="color: red;">{{errorData}}</span></div>
</div>
</div>
<div class="modal-footer">
 <button class="btn btn-success" ng-click="downloadReport()">
      Download Report
    </button>
    <button class="btn btn-warning" ng-click="closeErrorDialog()">Close</button>
</div>
</script>
<script type="text/ng-template" id="uploadFailAlertModal">
<div class="row"> 
 <div class="col-lg-12">
<br><br>
<div><span class="padding-left-30" style="color: red;"> Failed! {{uploadFailAlertModalMsg}}</span></div><br>
</div>
</div>
<div class="modal-footer">
<button class="btn btn-success" ng-click="downloadReport()">
      Download Report
    </button>
    <button class="btn btn-warning" ng-click="closeErrorDialog()">Close</button>
</div>
</script>
<style>
.deletebtn{
display:block !important;
}
</style>