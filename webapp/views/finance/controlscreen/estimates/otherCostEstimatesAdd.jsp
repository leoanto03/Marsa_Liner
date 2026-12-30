<style>
.toggleBlock-currsor {
	cursor: pointer;
}

#otherBlock table>tbody>tr>td {
	padding: 2px !important;
}

.ngdialog-overlay {
	
}

.ngdialog.ngdialog-theme-plain .ngdialog-content {
	max-width: 100%;
	width: 75%;
	position: absolute;
	top: 20%;
	left: 7%;
	margin: 0 auto;
}

.bootstrap-datetimepicker-widget {
	z-index: 10000 !important;
}

.list-unstyled {
	max-height: 15em;
	overflow-y: auto;
	overflow-x: hidden;
	background: rgb(255, 255, 255);
	border-radius: 4px;
	box-shadow: rgba(0, 0, 0, 0.15) 0px 1px 5px 1px, rgba(0, 0, 0, 0.2) 0px
		10px 16px 0px;
	position: absolute;
	white-space: nowrap;
	z-index: 1000000;
}

.important-message {
	font-weight: bold;
}

.table-container, tr, tbody {
  overflow: visible !important;
}

.selectivity-dropdown {
  z-index: 9999 !important;
}

</style>

<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb padding-left-0">
				<li><a> Finance </a></li>
				<li><a> Control Screen </a></li>
				<li><a> Other Cost Estimates Add </a></li>
			</ol>
		</div>
		<br> <br> <input type="hidden" value="${form_code}"
			id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" novalidate>
				<div class="row book-widget-row" ng-if="!isEdit">
					<div class="center-alien">
						<div class="col-sm-12 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label">Vessel</label>
									<div class="col-md-7">
										<selectivity list="vesselList" property="vessel"
											id="vessel_id" object="otherCostHdr.vessel"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-12 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label">Voyage</label>
									<div class="col-md-7">
										<selectivity list="voyageList" property="voyage"
											id="voyage_id" object="otherCostHdr.voyage"></selectivity>
									</div>
								</div>

							</fieldset>
						</div>
						
						 <div class="col-sm-12 col-md-4 col-lg-4" ng-if="isEdit">
							<fieldset>
								<div class="form-group">
										<label class="col-md-5 control-label">Attachment</label>
										<div class="col-md-4">
											<input type="file" class="form-control" name="requestFileUpload"
												id="requestFileUpload" ng-model="selectedFile"
												onchange="angular.element(this).scope().uploadFile(this)" multiple />
											Move #attachments inside this div to display below the input
											<div id="requestAttachments" class="" ng-repeat="(tIndex1, file) in otherCostHdr.files"
												style="margin-top: 2.5px;">
												<a id="tbnewExport1{{tIndex1}}" style="display: none"
													href="/MARSALINER{{file.filePath}}/{{file.fileName}}" download="{{file.fileName}}"></a>
												{{tIndex1+1}} )
												<a ng-click="downloadNewFile('tbnewExport1'+tIndex1)" style="color: green">
													{{file.fileName}}
												</a>
												<span>&nbsp;&nbsp;&nbsp;</span>
												<button class="btn btn-default input-sm" type="button"
													ng-click="deleteuploadfiles(tIndex1)" data-toggle="tooltip"
													title="Delete file">
													&nbsp;
													<i class="fa fa-trash"></i>
												</button>
											</div>
										</div>
										<div class="col-md-2">
											<button class="btn btn-primary" type="button"
												style="position: relative; left: -25px"
												ng-click="addSelectedFile()">Add</button>
										</div>
									</div>

							</fieldset>
						</div> 
						
					</div>
					<!-- 	<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Port Code</label>
								<div class="col-md-6 inputGroupContainer">
									<selectivity list="portList" property="port" id="port_id"
										object="otherCostHdr.port"></selectivity>
								</div>
							</div>
						</fieldset>
					</div> -->
				</div>

				<div class="row book-widget-row" ng-if="isEdit">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Vessel</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm" id="vessel"
										ng-model="otherCostHdr.vessel" name="vessel" property="vessel"
										ng-disabled='true'>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Voyage</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm" id="voyage_id"
										ng-model="otherCostHdr.voyage" name="voyage" property="voyage"
										ng-disabled='true'>
								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Port Code</label>
								<div class="col-md-6 inputGroupContainer">
									<input type="text" class="form-control input-sm" id="port_id"
										ng-model="otherCostHdr.port" name="port" property="port"
										ng-disabled='true'>
								</div>
							</div>
						</fieldset>
					</div>
				</div>
				<br> <br>
				<div class="table-responsive" class="table-scroll-wrapper" style="overflow: visible;"> <!-- style="overflow-x:scroll;overflow-y:hidden"  -->
					<table class="table table-striped b-t b-light" style="width:100%;max-width: 200%;margin-bottom: 20xp;">
						<thead>
							<tr>
								<th colspan=1 class="width_1 text-center">SELECT</th>
								<th colspan=1 class="width_1 text-center">Dr.Account<span
									style="color: red;">*</span></th>
								<th colspan=1 class="width_1 text-center">Dr.Sub Account<span
									style="color: red;">*</span>
								</th>
								<th colspan=1 class="width_1 text-center">Cr.Account<span
									style="color: red;">*</span>
								</th>
								<th colspan=1 class="width_1 text-center">Cr.Sub Account<span
									style="color: red;">*</span>
								</th>
								<th colspan=1 class="width_1 text-center">Port<span
									style="color: red;">*</span>
								</th>
								<th colspan=1 class="width_1 text-center">Other Cost Total
									({{otherCostTotal | number:3}})</th>
								<th colspan=1 class="width_1 text-center">Other Remarks<span
									style="color: red;">*</span>
								</th>
								<th colspan=1 class="width_1 text-center" ng-if="isEdit">Approved Date<span
									style="color: red;">*</span>
								</th>
								<th colspan=1 class="width_12 text-center">Upload</th>
								<th colspan=1 class="width_7 text-center">Uploaded Files</th>	
							</tr>
						</thead>
						<tbody ng-repeat="(trIndex, row) in otherCostHdr.otherCostDlt"
							ng-controller="tableCtrl">
							<tr>
								<td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.select" id="section{{trIndex}}"><i></i></label></td>

								</td>

								<td class="width_10">
									<div class="row">
										<div class="col-xs-12">
											<selectivity list="accountList"
												property="row.accountHeadCode"
												id="accountHeadCode{{trIndex}}" object="account"
												ng-model="row.accountHeadCode"
												name="accountHeadCode{{trIndex}}" validation="required"
												friendly-name="{{ 'Row' + $index + '(Dr Account Head)'}}"
												form-name="estimatesForm"></selectivity>
										</div>
									</div>
								</td>

								<td class="width_10">
									<div class="row">
										<!-- ADDED BY Mohamed -->
										<div class="col-xs-12" ng-if="!row.drIsSubAccountCode">
											<selectivity list="row.drSubAccountCodeList"
												property="row.drSubAccountCode"
												id="drSubAccountCode{{trIndex}}"
												ng-model="row.drSubAccountCode"
												name="drSubAccountCode{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(Dr.Sub Account Code)'}}"
												form-name="estimatesForm" disabled="!row.drIsSubAccountCode">
											</selectivity>
										</div>
										<div class="col-xs-12" ng-if="row.drIsSubAccountCode">
											<selectivity list="row.drSubAccountCodeList"
												property="row.drSubAccountCode"
												id="drSubAccountCode{{trIndex}}"
												ng-model="row.drSubAccountCode" validation="required"
												name="drSubAccountCode{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(Dr.Sub Account Code)'}}"
												form-name="estimatesForm"> </selectivity>
										</div>
									</div>
								</td>

								<td class="width_10">
									<div class="row">
										<div class="col-md-12">
											<selectivity list="accountList"
												property="row.crAccountHeadCode"
												id="crAccountHeadCode{{trIndex}}" object="account"
												ng-model="row.crAccountHeadCode"
												name="crAccountHeadCode{{trIndex}}" validation="required"
												friendly-name="{{ 'Row' + $index + '(Cr Account Head)'}}"
												form-name="estimatesForm"></selectivity>
										</div>
									</div>
								</td>

								<td class="width_10">
									<div class="row">
										<div class="col-xs-12" ng-if="!row.crIsSubAccountCode">
											<selectivity list="row.crSubAccountCodeList"
												property="row.crSubAccountCode"
												id="crSubAccountCode{{trIndex}}"
												ng-model="row.crSubAccountCode"
												name="crSubAccountCode{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(Cr. Sub Account Code)'}}"
												form-name="estimatesForm" disabled="!row.crIsSubAccountCode">
											</selectivity>
										</div>
										<div class="col-xs-12" ng-if="row.crIsSubAccountCode">
											<selectivity list="row.crSubAccountCodeList"
												property="row.crSubAccountCode"
												id="crSubAccountCode{{trIndex}}"
												ng-model="row.crSubAccountCode" validation="required"
												name="crSubAccountCode{{trIndex}}"
												friendly-name="{{ 'Row' + $index + '(Cr.Sub Account Code)'}}"
												form-name="estimatesForm"> </selectivity>
										</div>
									</div>
								</td>


								<td class="width_10" ng-if="!isEdit">
									<div class="row" style="position: relative; overflow: visible;">
										<div class="col-md-12">
											<selectivity list="portList" ng-model="row.port"
												property="row.port" id="port{{trIndex}}"
												validation="required"
												friendly-name="{{ 'Row' + $index + '(port)'}}"
												name="{{ 'Row' + $index + '(port)'}}"
												form-name="estimatesForm"></selectivity>
										</div>
									</div>
								</td>

								<td class="width_10" ng-if="isEdit">
									<div class="row">
										<div class="col-md-12">
											<input type="text" class="form-control input-sm"
												id="port{{trIndex}}" ng-model="row.port"
												name="port{{trIndex}}" ng-disabled="true">
										</div>
									</div>
								</td>

								<td class="width_10">
									<div class="row">
										<div class="col-md-12">
											<input type="text" class="form-control input-sm"
												id="bcAmount{{trIndex}}" ng-model="row.bcAmount"
												name="bcAmount{{trIndex}}" validation="numeric|required"
												ng-pattern="/^[0-9]+(\.[0-9]{1,2})?$/" step="0.01"
												ng-keyup="totalCal('other','all')"
												friendly-name="{{ 'Row' + $index + '(BC Amount)'}}" format-number>
										</div>
									</div>
								</td>

								<td class="width_10">
									<div class="row">
										<div class="col-md-12">
											<textarea class="form-control input-sm"
												id="otherRemarks{trIndex}" ng-model="row.otherRemarks"
												name="otherRemarks{trIndex}">
    										</textarea>

										</div>
									</div>
								</td>

								<td class="width_10" ng-if="isEdit">
									<div class="row">
										<div class="col-md-12">
											<input type="text" class="form-control input-sm"
												id="approvedDt{{trIndex}}" ng-model="row.approvedDt"
												name="approvedDt{{trIndex}}" ng-disabled="true">
										</div>
									</div>
								</td>

								<td class="width_12">
									<div class="form-group">
										<div class="col-md-9" style="border: 0px solid red">
											<input type="file" class="form-control btn-primary"
												class="form-control input-sm" name="excelfile"
												onchange="angular.element(this).scope().uploadFile_dlt(this.files)" />
										</div>
										<div class="col-md-1" style="margin-left: -30px;">
											<button class="btn btn-primary" type="button"
												ng-click="addFile(trIndex)">Add</button>
										</div>
									</div>
								</td>
								<td>
									<div ng-repeat="(tIndex, filelist) in row.files_Dlt">
										<a id="tbnewExport{{tIndex}}" style="display: block"
											href="/MARSALINER{{filelist.filePath}}/{{filelist.fileName}}"
											download="{{filelist.fileName}}"></a> {{tIndex+1}} ) <a
											ng-click="downloadNewFile_Dlt(tIndex)" style="color: green">
											{{filelist.fileName}}</a>
										<button class="btn btn-default input-sm" type="button"
											ng-click="deleteuploadfiles_Dlt(row.files,filelist.fileName,tIndex,trIndex)"
											data-toggle="tooltip" title="Delete " ng-if="!filelist.file_flag"> <!-- ng-if="filelist.fileName==null && filelist.fileName==''" -->
											<i class="fa fa-trash"></i>
										</button>
									</div>
								</td>

							</tr>
						</tbody>
					</table>
					<div class="padding-right-5" id="AddOrRmvebtn" ng-if="!isEdit">
						<button ng-click="addCredRow(otherCostHdr.otherCostDlt)"
							class="btn btn-sm btn-info" tooltip="Add Row" type="button">
							<i class="fa fa-plus"></i>
						</button>
						<button ng-click="removeCredRow(otherCostHdr.otherCostDlt)"
							class="btn btn-sm btn-danger" type="button" tooltip="Delete">
							<i class="fa  fa-trash-o"></i>
						</button>
					</div>
					<!-- /padding-right-5 - /AddOrRmvebtn -->
				</div>


				<div class="form-actions">
					<div class="row">
						<div class="col-md-12 text-center">

							<button ng-model="approve" class="btn btn-success"
								id="approvebutton" class="btn btn-success"
								ng-click="openDatePopup('Approve','saveapprove')">
								<i class="fa fa-save"></i> Approve
							</button>
							<button ng-model="add" class="btn btn-success" ng-if="!isEdit"
								class="btn btn-success" ng-click="openDatePopup('','save')">
								<i class="fa fa-save"></i> Save
							</button>
							<button class="btn btn-success" type="button" ng-if="isEdit"
								ng-click="openDatePopup('','save')">
								<i class="fa fa-save"></i> Update
							</button>
							<button class="btn btn-danger" type="reset"
								class="btn btn-success" ng-click="cancel()">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>

<script type="text/ng-template" id="estimateacctposting">  
 
<div class="wrapper-md">
  <div class="panel-body float-left padding-0">
    <div class="row">
    <div class="col-sm-12 col-md-12 col-lg-12 ">
     <fieldset>
      <legend>JV Date </legend>
      <div class="form-group">
             <label class="col-md-2 control-label line-height-30">JV Date<span style="color:red;"> *</span></label>
             <div class="col-md-3">
                <div class="input-group input-append date" id="estimate_approve_Date">
                 <input type="text" class="form-control input-sm" name="approvedDt" id="approvedDt"
                 ng-model="otherCostHdr.jvDate" placeholder='dd/mm/yyyy' />
                 <span class="input-group-addon add-on">
                   <span class="glyphicon glyphicon-calendar"></span>
                 </span>
              </div>
             </div>
          </div>
        
     </fieldset>
    </div>
   </div>
   <div class="row">
        <div class="col-sm-12 col-md-12 col-lg-12">        
          <div class="form-actions m-b-none">          
            <button class="btn btn-info" type="button" ng-click="confirm()">OK</button>
      <button class="btn btn-danger" ng-click="closePopup()">Cancel</button>           
          </div>
        </div>
       </div>
  </div>
 </div>
  </script>