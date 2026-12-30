<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<!-- <div class="panel-heading panel-heading-form font-bold"> -->
		<div class="panel panel-default panel-default-form ">
			<%@include file="/views/layout/panel-header-form.jsp"%>
			<!-- <ol class="breadcrumb inline-block padding-left-0">
				<li><a>Finance</a></li>
				<li><a x-ui-sref="app.master.controlscreen">Control Screen</a>
				</li>
				<li><a x-ui-sref="app.finance.controlscreen.subgroupaccount">Account
						Head</a></li>
				<li><a
					x-ui-sref="app.finance.controlscreen.subgroupaccountform">Add</a></li>
			</ol> -->
		</div>
		<div class="panel-body">
			<form class="form-horizontal" name="SubGroupAccountForm" novalidate
				method="POST">
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>

								<div class="form-group" ng-if="objsoa.edit">
									<label class="col-md-4 control-label ">Transaction No<span
										style="color: red;"></span></label> <label
										class="col-md-1 control-label text-left" ng-if="objsoa.edit">{{objsoa.transactionNo}}</label>
									<!-- <!-- <div class="col-md-5">
										<input type="text" class="form-control input-sm"
											name="subGroupAcctCode"
											ng-model="objsoa.transactionNo"
											ng-if="objsoa.edit">
									</div> -->
								</div>

								<div class="form-group" ng-if="objsoa.edit">
									<label class="col-md-4 control-label ">Transaction Date<span
										style="color: red;"></span></label> <label
										class="col-md-4 control-label text-left" ng-if="objsoa.edit">{{objsoa.transactionDate}}</label>
									<!-- <!-- <div class="col-md-5">
										<input type="text" class="form-control input-sm"
											name="subGroupAcctCode"
											ng-model="objsoa.transactionNo"
											ng-if="objsoa.edit">
									</div> -->
								</div>


								<!-- && objsoa.department =='DP013' &&(objsoa.invoiceType =='SI'|| objsoa.invoiceType =='GI')"
 -->

								<div class="form-group" ng-if="objsoa.status=='P'">
									<label class="col-md-4 control-label"> Status<span
										style="color: red;"> *</span>
									</label>
									<div class="col-md-5">
										<selectivity list="statusList" property="objsoa.status"
											id="status" name="status" ng-model="objsoa.status"
											validation="required"></selectivity>
									</div>
								</div>

								<div class="form-group" ng-if=" objsoa.status=='C'">
									<label class="col-md-4 control-label"> Status<span
										style="color: red;"> *</span>
									</label>
									<div class="col-md-5">
										<selectivity list="statusList" property="objsoa.status"
											disabled="true" id="status" name="status"
											ng-model="objsoa.status" validation="required"></selectivity>
									</div>
								</div>
								
							<!-- 	<div class="col-sm-12 col-md-3 col-lg-3 ">
						<fieldset>
 -->
							<div class="form-group">
								<label class="col-md-4 control-label">File Upload</label>
								<div class="col-md-5">
									<div class="input-group">
											<input type="file" class="form-control btn-primary"
												name="excelfile" ng-model="excelfile"
												onchange="angular.element(this).scope().uploadFile(this)" />

											<span class="input-group-btn ">
												<button class="btn btn-info input-sm" type="button"
													ng-click="adduploadfiles()" data-toggle="tooltip"
													title="Add File">
													<i class="fa fa-plus"></i>
												</button>
											</span>
										</div>
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-4 control-label"></label>
							<div class="col-md-5 ">
									<div class="" ng-repeat="(tIndex, filelist) in objsoa.files">
										<a id="tbnewExport{{tIndex}}" style="display: none"
										href ="filePath/{{objsoa.disputeId}}/{{filelist.filename}}"
											
											download="{{filelist.filename}}"></a>
										<div ng-if="filelist.disputeCode!=''">
											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
												style="color: green">{{filelist.filename}}</a>
										</div>

										<div ng-if="filelist.disputeCode==''">
											{{tIndex+1}} ) <a style="color: green">{{filelist.filename}}</a>
											<button class="btn btn-default input-sm" type="button"
												ng-click="deleteuploadfiles(filelist.filename)"
												data-toggle="tooltip" title="Delete file">
												<i class="fa fa-trash"></i>
											</button>
										</div>

									</div>
								</div>
								</div>
							

						<!-- </fieldset>

					</div> -->


								<div></div>
								<div class="form-group"
									ng-if=" objsoa.status=='P' && (objsoa.department =='PRICING'||objsoa.department =='BILLING') && (objsoa.invoiceType =='SI'|| objsoa.invoiceType =='GI')"
									style="padding-left: 86px; padding-top: 26px;">
									<label class="col-md-4 control-label"> </label>
									<button class="btn btn-info" ng-click="creditNote()"
										ng-if="objsoa.edit" type="submit">
										<i class="fa fa-plus"></i> Credit Note Request
									</button>
								</div>



								<div class="form-group"
									ng-if=" objsoa.status=='P' && (objsoa.department =='OPERATION'|| objsoa.department =='Customer Service') && (objsoa.invoiceType =='SI')"
									style="padding-left: 86px; padding-top: 26px;">
									<label class="col-md-4 control-label"> </label>
									<button class="btn btn-info" ng-click="correctionApprove()"
										ng-if="objsoa.edit" type="submit">
										<i class="fa fa-plus"></i> Correction Approve Request
									</button>
								</div>







								<div class="form-group"
									ng-if="objsoa.creditNoteNo != null &&  objsoa.status=='C' && objsoa.department =='PRICING' && (objsoa.invoiceType =='SI'|| objsoa.invoiceType =='GI')"
									style="padding-left: 86px; padding-top: 26px;">
									<label class="col-md-4 control-label"> Credit Note
										Number : </label> <label class="col-md-1 control-label text-left"
										ng-if="objsoa.edit">{{objsoa.creditNoteNo}} </label>
									<!-- <label
										class="col-md-4 control-label" ng-if=" objsoa.creditNoteNo != '' && objsoa.department =='DP013' &&(objsoa.invoiceType =='SI'|| objsoa.invoiceType =='GI')"> Status: </label> <label
										style="margin-top: -26px; margin-left: 234px;"
										class="col-md-6 control-label text-right" ng-if="objsoa.edit">{{objsoa.approveStatus}}</label> -->
								</div>




							</fieldset>
						</div>
						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>



								<div class="form-group" ng-if="objsoa.edit">
									<label class="col-md-4 control-label ">Total Amount<span
										style="color: red;"></span></label> <label
										class="col-md-4 control-label text-left" ng-if="objsoa.edit">{{objsoa.bcAmount}}</label>
									<!-- <!-- <div class="col-md-5">
										<input type="text" class="form-control input-sm"
											name="subGroupAcctCode"
											ng-model="objsoa.transactionNo"
											ng-if="objsoa.edit">
									</div> -->
								</div>
								<!-- <div class="form-group" ng-if=" objsoa.status=='P'">
									<label for="inputPassword" class="control-label col-md-4">Department
										<span style="color: red;">*</span>
									</label>
									<div class="col-md-5">
										<selectivity list="departmentList"
											property="objsoa.department" id="department"
											name="department" ng-model="objsoa.department"
											validation="required"></selectivity>

									</div>
								</div>


								<div class="form-group" ng-if=" objsoa.status=='C'">
									<label for="inputPassword" class="control-label col-md-4">Department
										<span style="color: red;">*</span>
									</label>
									<div class="col-md-5">
										<selectivity list="departmentList" disabled="true"
											property="objsoa.department" id="department"
											name="department" ng-model="objsoa.department"
											validation="required"></selectivity>

									</div>
								</div> -->




								<div class="form-group" ng-if="objsoa.edit">
									<label class="col-md-4 control-label ">Department<span
										style="color: red;"></span></label>
									<!-- <label
										class="col-md-1 control-label text-left" ng-if="objsoa.edit">{{objsoa.department}}</label> -->
									<div class="col-md-5">
										<selectivity list="departmentList" ng-model="objsoa.departmentId" name="departmentId"
											property="objsoa.departmentId" id="departmentId"
											object="departmentId" ng-if="objsoa.edit"
											></selectivity>
									</div>
								</div>





								<!-- 	
									<div class="form-group" ng-if="objsoa.edit">
									<label class="col-md-4 control-label ">Vessel<span
										style="color: red;"></span></label> <label
										class="col-md-4 control-label text-left" ng-if="objsoa.edit">{{objsoa.vessel}}</label>
									<!-- <div class="col-md-5">
										<input type="text" class="form-control input-sm"
											name="subGroupAcctCode"
											ng-model="objsoa.transactionNo"
											ng-if="objsoa.edit">
									</div> 
								</div>  -->
								<!-- 	</div>
									<div class="form-group" ng-if="objsoa.edit">
									<label class="col-md-4 control-label ">Pod<span
										style="color: red;"></span></label> <label
										class="col-md-4 control-label text-left" ng-if="objsoa.edit">{{objsoa.pod}}</label>
									<!-- <div class="col-md-5">
										<input type="text" class="form-control input-sm"
											name="subGroupAcctCode"
											ng-model="objsoa.transactionNo"
											ng-if="objsoa.edit">
									</div> 
								</div> 
								
								<div class="form-group" ng-if="objsoa.edit">
									<label class="col-md-4 control-label ">Pol<span
										style="color: red;"></span></label> <label
										class="col-md-4 control-label text-left" ng-if="objsoa.edit">{{objsoa.pol}}</label>
									<!-- <div class="col-md-5">
										<input type="text" class="form-control input-sm"
											name="subGroupAcctCode"
											ng-model="objsoa.transactionNo"
											ng-if="objsoa.edit">
									</div> 
								</div>  -->

								<div class="form-group">
									<label for="inputPassword" class="control-label col-md-4">Remarks</label>
									<div class="col-md-5">
										<textarea ng-model="objsoa.remarks" name="remarks"
											class="custom-scroll width_100 resize-none" rows="2">
		          						</textarea>
									</div>
								</div>
								<div class="form-group" ng-if="objsoa.deptChangeLog.length > 0">
									<label class="col-md-3 control-label " ></label>
									<div class="col-md-5">
									<div class="" ng-repeat="(tIndex, bean) in objsoa.deptChangeLog">
										<label style="font-weight: bold;color: #8cd023;">{{tIndex + 1}}) User ID : </label> <label> {{bean.modifiedBy}}</label> <br>
										<label style="font-weight: bold;color: #8cd023;"> Modified Date : </label> <label> {{bean.transactionDate}}</label> <br>
										<label style="font-weight: bold;color: #8cd023;"> Switched Dept : from </label> <label> {{bean.oldDept}}</label> <label  style="font-weight: bold;color: #8cd023;"> to </label> <label> {{bean.department}}</label> <br>
										<label style="font-weight: bold;color: #8cd023;"> Remarks : </label> <label> {{bean.remarks}}</label> <br>
									</div>
								</div>
								</div>


							</fieldset>
						</div>
					</div>

					<div class="col-sm-12">
						<br>
						<div class="col-sm-2"></div>
						<div class="col-sm-9" id="checkboxDiv">
							<div class="form-group">
								<div class="form-group">
									<label id="checkboxLabel" ng-repeat="obj in attributeList"
										class="col-sm-3"> <input type="checkbox"
										checklist-model="accountHeadData.lAttributes"
										checklist-value="obj.attributeName">
										{{obj.attributeName}}
									</label><br>
								</div>
							</div>
						</div>
					</div>
				</div>
				<!-- /row -->
				<br>

				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">

							<button class="btn btn-success" ng-click="update(objsoa)"
								ng-if="objsoa.edit" type="submit">
								<i class="fa fa-save"></i> Update
							</button>

							<button class="btn btn-danger" type="Back"
								class="btn btn-success" ng-click="Back()">
								<i class="fa fa-close"></i> Cancel
							</button>


						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>

