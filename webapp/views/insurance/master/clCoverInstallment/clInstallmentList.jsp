<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style>
.tempColor>th {
	padding: 0px 14px 0px 14px !important;
	font-size: 15px !important;
	background: #42a5f5 !important;
	vertical-align: bottom !important;
}
</style>
<div class="wrapper-md">
<div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="lohApprovedDetailList">
<%@include file="/views/layout/panel-header.jsp"%>
							<a id="tbPdfExport" stype="display:none"
								href="assets/docs/CL_SAMPLE.xlsx" download="CL_SAMPLE.xlsx"></a>
  <div class="panel-body padding-0">
			<div class="form-body form-horizontal">
				<div class="row m-t-sm">
					<div class="col-sm-10 col-md-10 col-lg-10">
									<div class="col-md-3">
										<select class="form-control input-sm"
											data-ng-model="clApproval.year"
											ng-options="y for y in yearsListDrop"></select>
									</div>
									<div class="col-md-5">
										<select class="form-control input-sm"
											data-ng-model="clApproval.vessel"
											ng-options="y.id as y.text for y in clVesselList"></select>
									</div>
									<div class="col-md-2">
										<button class="btn btn-success" ng-click="getClList()"
											type="button">
											<i class="fa fa-save"></i> Submit
										</button>
										<button class="btn btn-primary" type="button"
											ng-click="resetData()" tooltip="Reset">
											<i class="fa fa-undo"></i>
										</button>
									</div>
									<div class="col-md-2">
							<button class="btn btn-primary pull-right" type="button"
							data-ng-click="approvedList()" style="margin-left: 16px;">Approved List</button>
									</div>
					</div>
				</div>
			</div>
   <div class="table-responsive ">						
    <table class="table table-striped b-t b-light table-hover dataTable no-footer" style="border:0px solid Red; width:100%; margin-left:auto; margin-right:auto;">
					<thead class="dataTables-Main-Head">
						<tr>
							<th colspan=4 class="sorting" st-sort="vesselName">Vessel Name</th>
							<th colspan=3 class="sorting" st-sort="year">Year</th>
							<th colspan=1 >Action</th>
						</tr>
					</thead>
					<tbody data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayedCollection">
						<tr>
							<td colspan=4 class="width_10">
							<span>{{objItem.vesselName}}<i
								data-ng-if="objItem.subList.length > 0"
								data-ng-class="!objItem.subListStatus ? 'glyphicon glyphicon-plus' : 'glyphicon glyphicon-minus' "
								data-ng-click="loadSubList($index)" style="color: red; margin-left:10px"></i>
							</span>
							</td>
							<td colspan=3 class="width_10">{{objItem.year}}</td>
							<td colspan=1 class="td-actions text-center width_2 text-nowrap">
								<span style="display: inline-block; margin: 2px;">
									<i class="fa fa-expand text-success text input-sm"
									data-ng-click="popInfo(objItem)" title="Info"></i>
								</span>
							</td>
						</tr>
						<tr class="tempColor"
							data-ng-if="objItem.subList.length > 0 && objItem.subListStatus">
							<th class="sorting text-center" st-sort="vesselName">Vessel Name</th>
							<th class="sorting text-center" st-sort="lohDate">Date</th>
							<th class="sorting text-center" st-sort="quarter">Type</th>
							<th class="sorting text-center" st-sort="instalment">Instalment</th>
							<th class="sorting text-center" st-sort="invoiceNo">Invoice No</th>
							<th class="sorting text-center" st-sort="amount">Actual Amount</th>
							<th class="sorting text-center" >Files</th>
							<th class="text-center">Action</th>
						</tr>
						<tr data-ng-repeat="(trIndex, objSub) in objItem.subList"
							data-ng-if="objItem.subList.length > 0 && objItem.subListStatus">
							<td class="width_10">{{objSub.vesselName}}</td>
							<td class="width_10"><ng-bs3-datepicker
									data-ng-model="objSub.lohDate" date-format="DD/MM/YYYY"
									name="date" friendly-name="Date" validation="required" /></td>
							<td class="width_10">{{objSub.quarter}}</td>
							<td class="width_10">{{objSub.instalment}}</td>
							<td class="width_10"><input type="text" ng-model="objSub.invoiceNo"
								class="form-control"></td>
							<td class="width_10"><input type="text" ng-model="objSub.amount"
								class="form-control" ng-pattern-restrict="^\d+(?:\.\d{0,2})?$">
							</td>
		                    <td class="width_10">
		                    	<div ng-repeat="(tIndex, filelist) in objSub.files">
								<a id="tbnewExport{{tIndex}}" style="display: none"
											href="{{filelist.filepath}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											<div ng-if="filelist.insDtlId!=''">
											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex,filelist.filepath,filelist.filename)" style="color:green">{{filelist.filename}}</a>
											</div>
								</div>
							</td>
							<td class="td-actions text-center width_2 text-nowrap">
							<span style="display: inline-block; margin: 2px;"> <i
									class="fa  fa-save text-primary text input-sm"
									data-ng-click="updateRow(objSub)" title="Update"></i>
							</span>
							<span style="display: inline-block; margin: 2px;"> <i
									class="fa fa-upload text input-sm"
									data-ng-click="fileUpload(objSub)" title="Upload File"></i>
							</span>
							<span style="display: inline-block; margin: 2px;"> <i
									class="fa fa-trash-o text-danger-dker text input-sm"
									data-ng-click="deleteRow(objSub)" title="Delete"></i>
							</span>
							</td>
						</tr>
						<tr x-ng-show="showEmptyLabel">
							<td >No Records Found</td>
						</tr>
					</tbody>
				</table>
   </div>
   
   
   
   
   <!-- <div class="table-responsive ">						
    <table class="table table-striped b-t b-light table-hover dataTable no-footer" style="border:0px solid Red">
     <thead class="dataTables-Main-Head">
						<tr>
							<th class="sorting" st-sort="vesselName">Vessel Name</th>
							<th class="sorting" st-sort="lohDate">Date</th>
							<th class="sorting" st-sort="quarter">Type</th>
							<th class="sorting" st-sort="instalment">Instalment</th>
							<th class="sorting" st-sort="invoiceNo">Invoice No</th>
							<th class="sorting" st-sort="amount">Actual Amount</th>
							<th class="sorting" st-sort="remarks">Remarks</th>
							<th>Action</th>
						</tr>
					</thead>
     <tbody>
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayedCollection" class="bunker_type_cls">
							<td class="width_10">{{objItem.vesselName}}</td>
							<td class="width_10"><ng-bs3-datepicker
									data-ng-model="objItem.lohDate" date-format="DD/MM/YYYY"
									name="date" friendly-name="Date" validation="required" /></td>
							<td class="width_10">{{objItem.quarter}}</td>
							<td class="width_10">{{objItem.instalment}}</td>
							<td class="width_10"><input type="text" ng-model="objItem.invoiceNo"
								class="form-control"></td>
							<td class="width_10"><input type="text" ng-model="objItem.amount"
								class="form-control" ng-pattern-restrict="^\d+(?:\.\d{0,2})?$">
							</td>
							<td class="width_10"><textarea class="form-control input-sm"
									data-ng-model="objItem.remarks"></textarea></td>
							<td class="td-actions text-center width_2 text-nowrap">
							<span style="display: inline-block; margin: 2px;"> <i
									class="fa fa-info-circle text-success text input-sm"
									data-ng-click="popInfo(objItem)" title="Info"></i>
							</span>
							<span style="display: inline-block; margin: 2px;"> <i
									class="fa  fa-save text-primary text input-sm"
									data-ng-click="updateRow(objItem)" title="Update"></i>
							</span>
							<span style="display: inline-block; margin: 2px;"> <i
									class="fa fa-trash-o text-danger-dker text input-sm"
									data-ng-click="deleteRow(objItem)" title="Delete"></i>
							</span>
							<span title="Approve" class="edit-button  padding-right-5 ng-scope"
								data-ng-click="AprrovePi(objItem)"> <i
									class="fa  fa-check-circle text-dark text"></i>
							</span>
							<span title="send Mail"
								class="tool-tip-span font-blue padding-right-5 ng-scope"
								data-ng-click="sendMail(objItem)"> <i
									class="fa  fa-inbox text-dark text"></i>
							</span>
							</td>
      </tr>
      <tr x-ng-show="showEmptyLabel">
       <td colspan="6">No Records Found</td>
      </tr>
     </tbody>
    </table>
   </div> -->
   
   
   
   <footer class="panel-footer" style="border:0px solid Red; width:100%; margin-left:auto; margin-right:auto;">
     <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>					
  </div>
 </div>
</div>


 <script type="text/ng-template" id="fileUpload">
 <div class="modal-header"> File Upload</div>
  <div class="row">
   <div class="col-lg-12">
    <div class="col-lg-12">
     <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFile(this)"  accept=".xls,.xlsx,.xlsm" />
    </div>
   </div> 
  </div>
  <div class="modal-footer">
<a ng-click="downloadFile()">Download sample file </a>
   <button class="btn btn-info" type="button" ng-click="fileupload()">Upload</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script>
<script type="text/ng-template" id="clfileUpload">

<div class="modal-header"> File Upload</div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">
   <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFile(this)"   />
  </div>
 </div> 
</div>
<div class="modal-footer">
 <button class="btn btn-info" type="button" ng-click="uploadCLFile()">OK</button>
 <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>
</div>
 </script>