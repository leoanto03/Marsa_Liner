<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Quotation</label>
								<div class="col-md-7">

									<div id="quotationNo"
										class="selectivity-input example-input selectivity-slot vessel_sel"
										nextvalue="vendor_id"></div>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label">Valid From </label>
								<div class="col-md-7 inputGroupContainer">

									<div class="input-group input-append date" id="validFromDate">
										<input type="text" class="form-control input-sm"
											name="validFrom" id="validFrom"
											ng-model="quotation.validFrom" nextvalue="validTo"
											placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label">Customer</label>
								<div class="col-md-7">

									<selectivity list="mloList" property="quotation.customer"
										nextvalue="search" id="mlo_id" ng-model="quotation.customer"
										name="customer_id" validation="required"
										friendly-name="CUSTOMER" form-name="quotationForm"></selectivity>



								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group ">
								<label class="col-md-5 control-label">Vendor</label>
								<div class="col-md-7">
									<selectivity list="vendorList" property="quotation.vendor"
										id="vendor_id" ng-model="quotation.vendor" name="vendor_id"
										validation="required" friendly-name="VENDOR"
										form-name="quotationForm" nextvalue="pol_id"></selectivity>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label">Valid To </label>
								<div class="col-md-7 inputGroupContainer">
									<div class="input-group input-append date" id="validToDate">
										<input type="text" class="form-control input-sm"
											name="validTo" id="validTo" ng-model="quotation.validTo"
											placeholder='dd/mm/yyyy' nextvalue="pod_id" /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Pol Iso Code</label>
								<div class="col-md-7">
									<div class="input-group">

										<selectivity list="portiso" property="quotation.poliso"
											id="poliso_id" ng-model="quotation.poliso"
											nextvalue="podiso_id"></selectivity>
										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-click="clearData('poliso_id','poliso')"
												style="margin-top: -4px">
												<i class="fa fa-times"></i>
											</button>
										</span>
									</div>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Shipment</label>
								<div class="col-md-7">

									<div class="input-group">
										<selectivity list="termsofshipmentList"
											property="quotation.termsofshipment" id="termsofshipment"
											ng-model="quotation.termsofshipment" nextvalue="Verified_id">
										</selectivity>
										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-click="clearData('termsofshipment','termsofshipment')"
												style="margin-top: -4px">
												<i class="fa fa-times"></i>
											</button>
										</span>
									</div>

								</div>
							</div>

							<div class="form-group">

								<label class="col-md-2 control-label"> </label>
								<div class="col-md-7">
									<div class="input-group">
										<label class="i-checks m-b-none"> <input
											type="checkbox" ng-model="quotation.isactive">
											<i></i>
										</label> <label class="control-label">Active </label>
									</div>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">POL</label>
								<div class="col-md-6">
									<selectivity list="port" id="pol_id" property="quotation.pol"
										ng-model="quotation.pol" nextvalue="validFrom"></selectivity>

								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">POD</label>
								<div class="col-md-6">
									<selectivity list="port" id="pod_id" property="quotation.pod"
										ng-model="quotation.pod" nextvalue="mlo_id"></selectivity>

								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Pod Iso Code</label>
								<div class="col-md-6">
									<div class="input-group">
										<!-- <selectivity list="port" property="pod" id="pod_id" object="quotation.pod"></selectivity> -->
										<selectivity list="portiso" property="quotation.podiso"
											id="podiso_id" ng-model="quotation.podiso"
											nextvalue="payer_id"></selectivity>
										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-click="clearData('podiso_id','podiso')"
												style="margin-top: -4px">
												<i class="fa fa-times"></i>
											</button>
										</span>
									</div>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Sector</label>
								<div class="col-md-7">
									<div class="input-group">
										<select ng-model="quotation.sector" multiple="multiple"
											id="sector_id" name="sector_id"
											ng-options="option.id as option.text for option in sectorList"
											nextvalue="sector_id">
										</select>


										<!--   <selectivity list="sectorList" property="quotation.sector" id="sector_id" ng-model="quotation.sector"  nextvalue="sector_id"></selectivity>
          <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('sector_id','sector')" style="margin-top:-4px">
            <i class="fa fa-times"></i>
           </button>
          </span> -->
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
								<button class="btn btn-success" type="submit" tooltip="Search"
									ng-click="search(quotation)" id="search">
									<i class="fa fa-search"></i>
								</button>
							</security:authorize>
							<button class="btn btn-info" type="button" tooltip="Reset"
								ng-click="reset()">
								<i class="fa fa-undo"></i>
							</button>
							<security:authorize access="hasRole('${form_code}_${add}')">
								<button class="btn btn-success" type="button"
									ng-click="addData()" tooltip="Add">
									<i class="fa fa-plus"></i>
								</button>
							</security:authorize>
							<security:authorize access="hasRole('${form_code}_${add}')">
								<button class="btn btn-info" type="button"
									ng-click="openBulkFileModal()" tooltip="File Upload">
									<i class="fa fa-upload"></i> Bulk Upload
								</button>
							</security:authorize>
							<security:authorize access="hasRole('${form_code}_${add}')">
								<button class="btn btn-waring" type="button"
									ng-click="excelexport()" tooltip="bulkModification">
									<i class="fa fa-export"></i> Excel Export
								</button>
							</security:authorize>
							<div class="excel"></div>
							<a id="tbPdfExport" style="display: none"
								href="filePath/Sample_Qutoation_Upload_File.xls"
								download="Sample_Qutoation_Upload_File.xls"></a> <a
								id="tbResultExport" style="display: none"
								href="filePath/purchaseuploadresult.txt"
								download="purchaseuploadresult.txt"></a> <a id="tbbulkExport"
								style="display: none" href="filePath/BulkUpload_PurQUOT.xls"
								download="BulkUpload_PurQUOT.xls"></a>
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
				<li><a>Purchase Quote List</a></li>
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
							<th class="sorting width_10" st-sort="quotationNo">Quotation
								No</th>
							<th class="sorting width_10" st-sort="quotatondt">Quotation
								Date</th>
							<th class="sorting width_20" st-sort="mloName">Vendor</th>
							<th class="sorting width_10" st-sort="sector">Sector</th>
							<th class="sorting width_15" st-sort="customer">Cust #</th>
							<th class="sorting width_5" st-sort="pol">POL</th>
							<th class="sorting width_5" st-sort="pod">POD</th>
							<th class="sorting width_28" st-sort="remarks">Remarks</th>
							<th class="sorting width_10" st-sort="validFrom">Valid From</th>
							<th class="sorting width_10" st-sort="validTill">Valid To</th>
							<th class="sorting width_5" st-sort="termsofshipment">Shipment</th>
							<th>Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objTranslationItem in displayedCollection">
							<td class=""><label class="i-checks m-b-none"> <input
									type="checkbox" name="post[]"> <i></i>
							</label></td>
							<td><a href ng-click="view(objTranslationItem.quotationNo)">
									<span tooltip="{{objTranslationItem.mloName}}"
									class="tool-tip-span">{{objTranslationItem.quotationNo}}</span>
							</a></td>
							<td>{{objTranslationItem.quotatondt}}</td>
							<td><span tooltip="{{objTranslationItem.mloName}}"
								class="tool-tip-span">{{objTranslationItem.mloName}}</span></td>
							<td><span tooltip="{{objTranslationItem.sector}}"
								class="tool-tip-span">{{objTranslationItem.sector}}</span></td>
							<td><span tooltip="{{objTranslationItem.mloName}}"
								class="tool-tip-span">{{objTranslationItem.customer}}</span></td>
							<td><span tooltip="{{objTranslationItem.pol}}"
								class="tool-tip-span">{{objTranslationItem.pol}}</span></td>
							<td><span tooltip="{{objTranslationItem.pod}}"
								class="tool-tip-span">{{objTranslationItem.pod}}</span></td>
							<td><span tooltip="{{objTranslationItem.remarks}}"
								class="tool-tip-span">{{objTranslationItem.remarks}}</span></td>
							<td>{{objTranslationItem.validFrom}}</td>
							<td>{{objTranslationItem.validTill}}</td>
							<td><span tooltip="{{objTranslationItem.termsofshipment}}"
								class="tool-tip-span">{{objTranslationItem.termsofshipment}}</span>
							</td>
							<td class="td-actions text-center"
								ng-if="objTranslationItem.active=='Y'"><security:authorize
									access="hasRole('${form_code}_${modify}')">
									<span> <i class="fa  fa-pencil text-success text"
										data-ng-click="editRowBtn(objTranslationItem.quotationNo)"
										tooltip="Edit"></i>
									</span>
								</security:authorize> <security:authorize access="hasRole('${form_code}_${delete}')">
									<span> <i class="fa fa-trash-o text-danger-dker text"
										ng-if="objTranslationItem.isEditable==true"
										data-ng-click="deleteRow(objTranslationItem.quotationNo,$index)"
										tooltip="Delete"></i>
									</span>
								</security:authorize> <security:authorize access="hasRole('${form_code}_${approve}')">
									<span
										ng-if="objTranslationItem.editQuotationApproval =='Pending' || objTranslationItem.editQuotationApproval =='Rejected' || objTranslationItem.editQuotationApproval =='Approved'">
										<i class="fa fa-check text-success text"
										data-ng-click="approveRow(objTranslationItem.quotationNo)"
										title="Approve For Edit"></i>
									</span>
								</security:authorize> <!--  <span data-toggle="tooltip" title="Mail" class="text-right" style="margin-left: 10px;">
        <i class="icon-envelope red" data-ng-click="sendMail(objTranslationItem.quotationNo)" style="cursor: pointer; color: gray;"></i>
        </span> --></td>
							<td class="td-actions text-center"
								ng-if="objTranslationItem.active=='N'"></td>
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

<script type="text/ng-template" id="purquotbulkfileupload">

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