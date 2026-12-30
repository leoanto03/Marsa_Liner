<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>

<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<%@include file="/views/layout/panel-header-form.jsp"%>
			<input type="hidden" value="${form_code}" id="form_code_id">
		</div>
	</div>
</div>
<%-- 
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<form class="form-horizontal" name="agentCorrectionForm" novalidate
			method="POST">

			<div class="form-body form-horizontal">
				<div class="row m-t-sm">

					<div class="col-sm-12">
						<div class="col-sm-4">

							<div class="form-group ">
								<label class="col-md-5 control-label">Agent</label>
								<div class="col-md-7">
									<selectivity list="agentList"
										property="agentCorrection.agent" id="agent"
										form-name="agentCorrectionForm" validation="required" disabled="isView"
										friendly-name="agent" name="agent"
										ng-model="agentCorrection.agent"></selectivity>
								</div>

							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Department</label>
								<div class="col-md-7 ">
									<selectivity list="departmentList"
										property="agentCorrection.department" id="department"
										validation="required" friendly-name="Department" disabled="isView"
										form-name="agentCorrectionForm" name="department"
										ng-model="agentCorrection.department"></selectivity>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label">To be Approved by</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm text-left"
										id="approvedBy" name="approvedBy" form-name="agentCorrectionForm"
										ng-model="agentCorrection.approvedBy" disabled
										friendly-name="To be Approved By" 
										 />
								</div>
							</div>



							<div class="form-group">
								<label class="col-md-5 control-label">Claim Reason</label>
								<div class="col-md-7">
									<textarea class="form-control input-sm text-left"
										ng-model="agentCorrection.claimReason" id="claimReason"
										rows="2" name="claimReason" validation="required"  disabled
										form-name="agentCorrectionForm"  friendly-name="Claim Reason"
										class="form-control"></textarea>
								</div>
							</div>




						</div>
						<div class="col-sm-4">

							<div class="form-group">
								<label class="col-md-5 control-label">Currency</label>
								<div class="col-md-7">
									<selectivity list="currencyList"
										property="agentCorrection.currencyCode" id="currencyCode"
										name="currencyCode" ng-model="agentCorrection.currencyCode"
										validation="required" friendly-name="Currency" disabled="isView"
										 form-name="agentCorrectionForm"></selectivity>
								</div>
							</div>


							<div class="form-group">
								<label class="col-md-5 control-label">TC Amount</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm text-right"
										id="tcAmount" name="tcAmount"
										ng-model="agentCorrection.tcAmount | number:3" form-name="agentCorrectionForm"
										ng-keyup="tcToBcHdrAmtCalculation(agentCorrection.tcAmount)" disabled
										validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=TC Amount Should be 2 digit|required"
										step="0.01" friendly-name="TC Amount" />
								</div>
							</div>


							<div class="form-group">
								<label class="col-md-5 control-label">Nature of Expenses</label>
								<div class="col-md-7">
									<input type="text" cols="5" rows="2"
										class="form-control input-sm" id="narration" name="natureOfExpenses" disabled
										ng-model="agentCorrection.natureOfExpenses" form-name="agentCorrectionForm"
										validation="required" friendly-name="Nature of Expenses"></input>
								</div>
							</div>
							
							
							<div class="form-group">
											<label class="col-md-5 control-label">Vessel</label>
											<div class="col-md-7">
												<selectivity list="vesselist" friendly-name="Vessel"  form-name="agentCorrectionForm" validation="required" disabled="isView"
													ng-model="agentCorrection.vesselCode" property="agentCorrection.vesselCode" id="vesselCode"  name="vesselCode">
												</selectivity>
											</div>
						    </div>

						</div>
						<div class="col-sm-4">
							<div class="form-group">
								<label class="col-md-5 control-label">Exchange Rate</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm text-right"
										id="exgRate" name="exgRate" form-name="agentCorrectionForm"
										ng-blur="calculateExchageRateHdr(agentCorrection.exchangeRate)"
										ng-pattern-restrict="^\d+(?:\.\d{0,3})?$" disabled
										ng-model="agentCorrection.exchangeRate"
										validation="required" friendly-name="Exchange Rate" />
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label">BC Amount
									
								</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm text-right"
										id="bcAmount" name="bcAmount"
										ng-model="agentCorrection.bcAmount | number:3" form-name="agentCorrectionForm"
										ng-blur="bcToTcHdrAmtCalculation(agentCorrection.bcAmount)" disabled
										validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=BC Amount Should be 2 digit|required"
										step="0.01" friendly-name="BC Amount" />
								</div>
							</div>
							
							<div class="form-group">
											<label class="col-md-5 control-label">Voyage</label>
											<div class="col-md-7">
												<selectivity list="voyageList" friendly-name="Voyage"  form-name="agentCorrectionForm" validation="required" disabled="isView"
													ng-model="agentCorrection.voyageCode" property="agentCorrection.voyageCode" id="voyageCode" name="voyageCode">
												</selectivity>


											</div>
						  </div>
						  
						  <div class="form-group" ng-if="agentCorrection.level1Approval != 'Pending' && agentCorrection.level2Approval == 'Pending'">
								<label class="col-md-5 control-label">Remarks</label>
								<div class="col-md-7">
									<textarea class="form-control input-sm text-left"
										ng-model="agentCorrection.approvedRemarks" id="claimReason"
										rows="2" name="approvedRemarks" 
										form-name="agentCorrectionForm"  disabled
										class="form-control"></textarea>
								</div>
							</div>
							  <div class="form-group" ng-if="agentCorrection.level2Approval != 'Pending'">
								<label class="col-md-5 control-label">Remarks</label>
								<div class="col-md-7">
									<textarea class="form-control input-sm text-left"
										ng-model="agentCorrection.approvedRemarksec" id="claimReason"
										rows="2" name="approvedRemarksec" 
										form-name="agentCorrectionForm" disabled
										class="form-control"></textarea>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Files </label>
								<div class="col-md-7">
									<div class="form-group">
									
									<div ng-if = "agentCorrection.agentCorrectionId >= 9844" class="col-md-6" ng-repeat="(tIndex, filelist) in agentCorrection.files">
											<a id="tbnewExport{{tIndex}}" style="display: none"
											href="filePath/{{agentCorrection.agentCorrectionId}}/{{filelist.filename}}"
											download="{{ (filelist.filename).substring(0, (filelist.filename).lastIndexOf('_') - 1) + (filelist.filename).substring((filelist.filename).lastIndexOf('.')) }}"></a>

											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)" style="color:green">{{ (filelist.filename).substring(0, (filelist.filename).lastIndexOf('_') - 1) + (filelist.filename).substring((filelist.filename).lastIndexOf('.')) }}</a>
											<br>
							
									</div> 
										
									<div ng-if = "agentCorrection.agentCorrectionId >= 448 && agentCorrection.agentCorrectionId < 9844" class="col-md-6" ng-repeat="(tIndex, filelist) in agentCorrection.files">
											<a id="tbnewExport{{tIndex}}" style="display: none"
											href="filePath/{{agentCorrection.agentCorrectionId}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>

											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)" style="color:green">{{filelist.filename}}</a>
											<br>
							
									</div> 
									<div ng-if = "agentCorrection.agentCorrectionId < 448" class="col-md-6" ng-repeat="(tIndex, filelist) in agentCorrection.files">
											<a id="tbnewExport{{tIndex}}" style="display: none"
											href="filePath/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>

											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)" style="color:green">{{filelist.filename}}</a>
											<br>
							
									</div> 
								<!-- 	<div class=""  
											ng-repeat="link in agentCorrection.files  track by $index">
											<a id="tbnewExport{{$index}}" style="display: none"
												href="{{agentCorrection.filePath}}/{{link}}" download="{{link}}"></a>
											<div ng-if="filelist.quotation!=''">
												{{$index+1}} ) <a ng-click="downloadNewFile($index)"
													style="color: green">{{link}}</a>												
											</div>
										</div>  -->
									</div>
								</div>
							</div>

							<!-- <div class="form-group" ng-if="isFiles">
								<label class="col-md-5 control-label">Files
								</label>
								<div class="col-md-7">
									<div class="form-group">
								<div class=""ng-repeat="(tIndex, filelist) in agentCorrection.files">
									<a id="tbnewExport{{tIndex}}" style="display: none"
										href="{{filelist.filepath}}/{{agentCorrection.agentCorrectionId}}{{filelist.filename}}"
										download="{{agentCorrection.agentCorrectionId}}{{filelist.filename}}"></a>
									<div ng-if="filelist.agentCorrection!=''">
										{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
											style="color: green">{{filelist.filename}}</a>
									</div>

									<div ng-if="filelist.agentCorrection==''" style="margin-top: 7px;">
										<a style="color: green" href="filePath/{{agentCorrection.agentCorrectionId}}{{filelist.filename}}"  download="">{{filelist.filename}}</a>
									</div>

								</div>
							</div>

								</div>
							</div> -->
							
							
							
<!-- 						<div class="form-group"> -->
<!-- 								<label class="col-md-5 control-label">Files -->
<!-- 								</label> -->
								
<!-- 								<div class="col-md-7"> -->
<!-- 							<div class="form-group"> -->
<!-- 								<div class="" -->
<!-- 									ng-repeat="(tIndex, filelist) in agentCorrection.files"> -->
<!-- 									<a id="tbnewExport{{tIndex}}" style="display: none" -->
<!-- 										href="{{filelist.filepath}}/{{filelist.filename}}" -->
<!-- 										download="{{filelist.filename}}"></a> -->
<!-- 									<div ng-if="filelist.agentCorrection!=''"> -->
<!-- 										{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)" -->
<!-- 											style="color: green">{{filelist.filename}}</a> -->
<!-- 									</div> -->

<!-- 									<div ng-if="filelist.agentCorrection==''"> -->
<!-- 										{{tIndex+1}} ) <a style="color: green" href="{{filelist.filepath}}"  >{{filelist.filename}}</a> -->
<!-- 										<button class="btn btn-default input-sm" type="button" -->
<!-- 											ng-click="deleteuploadfiles(filelist.filename)" -->
<!-- 											data-toggle="tooltip" title="Delete file"> -->
<!-- 											<i class="fa fa-trash"></i> -->
<!-- 										</button> -->
<!-- 									</div> -->

<!-- 								</div> -->
<!-- 							</div> -->
<!-- 							</div></div> -->


						</div>
					</div>

					<div></div>
					<div></div>
					<div class="col-md-12" style="padding-left: 48%;">
						
						<button class="btn btn-danger" 
							class="btn btn-success" ng-click="cancel()">
							<i class="fa fa-close"></i> Cancel
						</button>
					</div>

				</div>

			</div>
		</form>
	</div>
</div>





 --%>
































<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<form class="form-horizontal" name="agentCorrectionForm" novalidate
			method="POST">

			<div class="form-body form-horizontal">
				<div class="row m-t-sm">

					<div class="col-sm-12">
						<div class="col-sm-4">
						
						
						<div class="form-group">
								<label class="col-md-5 control-label">Company<span
									style="color: red;"> *</span></label>
								<div class="col-md-7">
								 <selectivity list="companyList"
										property="agentCorrection.companyCode"
										ng-model="agentCorrection.companyCode" id="companyCode" validation="required"
										name="companyCode" disabled="isView"
										friendly-name="Company" form-name="agentCorrectionForm"></selectivity> 
								<!--  <selectivity list="agentPort"
										property="agentCorrection.pol" name="pol"></selectivity>  -->
								</div>

							</div>

							<div class="form-group ">
								<label class="col-md-5 control-label">Agent</label>
								<div class="col-md-7">
								 <label class="col-md-1 control-label text-nowrap ">{{agentCorrection.agentName}}</label>
									<!-- <selectivity list="agentList" property="agentCorrection.agent"
										id="agent" form-name="agentCorrectionForm"
										validation="required" disabled="isView" friendly-name="agent"
										name="agent" ng-model="agentCorrection.agent"></selectivity> -->
								</div>

							</div>

							
							<div class="form-group">
								<label class="col-md-5 control-label">Vessel</label>
								<div class="col-md-7">
									<selectivity list="vesselist" friendly-name="Vessel"
										form-name="agentCorrectionForm" validation="required"
										disabled="isView" ng-model="agentCorrection.vesselCode"
										property="agentCorrection.vesselCode" id="vesselCode"
										name="vesselCode"> </selectivity>
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-5 control-label">Voyage</label>
								<div class="col-md-7">
									<selectivity list="voyageList" friendly-name="Voyage"
										form-name="agentCorrectionForm" validation="required"
										disabled="isView" ng-model="agentCorrection.voyageCode"
										property="agentCorrection.voyageCode" id="voyageCode"
										name="voyageCode"> </selectivity>


								</div>
							</div>

							<div class="form-group" ng-if="agentCorrection.agent == 'V00936' || agentCorrection.agent == 'V00900'">
								<label class="col-md-5 control-label">Auto Entry</label>
								<div class="col-md-7">
								<input type="text"  class="form-control input-sm" id="autoFlag" name="autoFlag" 
										disabled="isView" ng-model="agentCorrection.autoFlag" /> 
								</div>
							</div>
						</div>
						<div class="col-sm-4">

							<div class="form-group">
								<label class="col-md-5 control-label">Currency</label>
								<div class="col-md-7">
									<selectivity list="currencyList"
										property="agentCorrection.currencyCode" id="currencyCode"
										name="currencyCode" ng-model="agentCorrection.currencyCode"
										validation="required" friendly-name="Currency"
										disabled="isView" form-name="agentCorrectionF							
										orm"></selectivity>
								</div>
							</div>


							<div class="form-group">
								<label class="col-md-5 control-label">TC Amount</label>
								<div class="col-md-7">
										<input type="text" class="form-control input-sm text-right"
										id="tcAmount" name="tcAmount"
										ng-model="agentCorrection.tcAmount | number:3"
										form-name="agentCorrectionForm"
										ng-keyup="tcToBcHdrAmtCalculation(agentCorrection.tcAmount)"
										disabled
										validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=TC Amount Should be 2 digit|required"
										step="0.01" friendly-name="TC Amount" />
								</div>
							</div>


							<div class="form-group">
								<label class="col-md-5 control-label">Nature of Expenses</label>
								<div class="col-md-7">
									<input type="text" cols="5" rows="2"
										class="form-control input-sm" id="narration"
										name="natureOfExpenses" disabled
										ng-model="agentCorrection.natureOfExpenses"
										form-name="agentCorrectionForm" validation="required"
										friendly-name="Nature of Expenses"></input>
								</div>
							</div>
							
							
							<div class="form-group">
								<label class="col-md-5 control-label">Claim Reason</label>
								<div class="col-md-7">
									<textarea class="form-control input-sm text-left"
										ng-model="agentCorrection.claimReason" id="claimReason"
										rows="2" name="claimReason" validation="required" disabled
										form-name="agentCorrectionForm" friendly-name="Claim Reason"
										class="form-control"></textarea>
									</div>
							</div>


							

						

						</div>
						<div class="col-sm-4">
							<div class="form-group">
								<label class="col-md-5 control-label">Exchange Rate</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm text-right"
										id="exgRate" name="exgRate" form-name="agentCorrectionForm"
										ng-blur="calculateExchageRateHdr(agentCorrection.exchangeRate)"
										ng-pattern-restrict="^\d+(?:\.\d{0,3})?$" disabled
										ng-model="agentCorrection.exchangeRate" validation="required"
										friendly-name="Exchange Rate" />
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label">BC Amount </label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm text-right"
										id="bcAmount" name="bcAmount"
										ng-model="agentCorrection.bcAmount | number:3"
										form-name="agentCorrectionForm"
										ng-blur="bcToTcHdrAmtCalculation(agentCorrection.bcAmount)"
										disabled
										validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=BC Amount Should be 2 digit|required"
										step="0.01" friendly-name="BC Amount" />
								</div>
							</div>

							
						<!-- 	<div class="form-group">
								<label class="col-md-5 control-label">Agent Remarks</label>
								<div class="col-md-7">
									<textarea class="form-control input-sm text-left"
										ng-model="agentCorrection.approvedRemarksec" id="claimReason"
										rows="2" name="approvedRemarksec" validation="required" 
										form-name="agentCorrectionForm" friendly-name="Claim Reason"
										class="form-control"></textarea>
								</div>
							</div> -->
							
							<div class="form-group">
								<label class="col-md-5 control-label">Files </label>
								<div class="col-md-7">
									<div class="form-group">
										
										<div class="" ng-if="agentCorrection.agentCorrectionId >= 9750"
											ng-repeat="(tIndex, filelist) in agentCorrection.files">
											<a id="tbnewExport2{{tIndex}}" style="display: none"
												href="filePath/{{agentCorrection.agentCorrectionId}}/{{filelist.filename}}"
												download="{{ (filelist.filename).substring(0, (filelist.filename).lastIndexOf('_') - 1) + (filelist.filename).substring((filelist.filename).lastIndexOf('.')) }}"></a>
										
											{{tIndex+1}} ) <a ng-click="downloadNewFile('tbnewExport2'+tIndex)"
												style="color: green">{{ (filelist.filename).substring(0, (filelist.filename).lastIndexOf('_') - 1) + (filelist.filename).substring((filelist.filename).lastIndexOf('.')) }}</a>
										</div>
										
										<div class="" ng-if="agentCorrection.agentCorrectionId >= 448 && agentCorrection.agentCorrectionId < 9750"
											ng-repeat="(tIndex, filelist) in agentCorrection.files">
											<a id="tbnewExport2{{tIndex}}" style="display: none"
												href="filePath/{{agentCorrection.agentCorrectionId}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a>
										
											{{tIndex+1}} ) <a ng-click="downloadNewFile('tbnewExport2'+tIndex)"
												style="color: green">{{filelist.filename}}</a>
										</div>
										
										<div class="" ng-if="agentCorrection.agentCorrectionId < 448"
											ng-repeat="(tIndex, filelist) in agentCorrection.files">
											<a id="tbnewExport3{{tIndex}}" style="display: none"
												href="filePath/{{filelist.filename}}"
												download="{{filelist.filename}}"></a>
											
												{{tIndex+1}} ) <a ng-click="downloadNewFile('tbnewExport3'+tIndex)"
													style="color: green">{{filelist.filename}}</a>
										</div>
									</div>
								</div>
							</div>
							
							
							<div class="form-group">
								<label class="col-md-5 control-label">Port</label>
								<div class="col-md-7">
								 <selectivity list="agentPort"
										property="agentCorrection.portCode"
										ng-model="agentCorrection.portCode" id="portCode"
										name="portCode"
										friendly-name="Port" form-name="agentCorrectionForm" disabled ="isView"></selectivity> 
								<!--  <selectivity list="agentPort"
										property="agentCorrection.pol" name="pol"></selectivity>  -->
								</div>

							</div>
							
							<%-- <div class="form-group">
								<label class="col-md-5 control-label">Files </label>
								<div class="col-md-7">
									<div class="form-group">
										<div class="" ng-if="agentCorrection.agentCorrectionId >= 448"
											ng-repeat="(tIndex, filelist) in agentCorrection.files">
											<a id="tbnewExport{{tIndex}}" style="display: none"
												href="filePath/{{agentCorrection.agentCorrectionId}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a>
										
											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
												style="color: green">{{filelist.filename}}</a>
										</div>
										
										<div class="" ng-if="agentCorrection.agentCorrectionId < 448"
											ng-repeat="(tIndex, filelist) in agentCorrection.files">
											<a id="tbnewExport{{tIndex}}" style="display: none"
												href="filePath/{{filelist.filename}}"
												download="{{filelist.filename}}"></a>
											
												{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
													style="color: green">{{filelist.filename}}</a>
										</div>
									</div>
								</div>
							</div> --%>

						</div>
					</div>

					<div></div>
					<div></div>

					 
							<!-- <div ng-if="!claimEmp.includes(userId)">
							<div class="col-md-12" style="padding-left: 44%;">
									<button class="btn btn-danger" ng-click="cancel()">
														<i class="fa fa-close"></i> Cancel
													</button>
							</div>
							</div> -->
				</div>

			</div>
		</form>

		
	</div>
</div>

<br>

<div ng-if="isAgent" class="panel-heading panel-heading-form font-bold">Level 1 Approval</div>
<div ng-if="isAgent" class="wrapper-md">
		<div class="panel panel-default panel-default-form">
		<form class="form-horizontal" name="agentCorrectionLevelOneForm" novalidate
			method="POST">

			<div class="form-body form-horizontal">
				<div class="row m-t-sm">

					<div class="col-sm-12">
						<div class="col-sm-4">
												
							<div class="form-group ">
								<label class="col-md-5 control-label">Department<span
									style="color: red;"> *</span></label>
								<div class="col-md-7" >
										<selectivity list="departmentList"
											property="agentCorrection.department" id="department"
											validation="required" friendly-name="Department"
											disabled="isView" form-name="agentCorrectionForm"
											name="department" ng-model="agentCorrection.department" disabled="true"></selectivity>
								</div>
							</div>
													
							<div class="form-group ">
								<label class="col-md-5 control-label">Employee Name<span
									style="color: red;"> *</span></label>
								<div class="col-md-7" >
									<selectivity list="employeeList" property="agentCorrection.empLevel1"
										id="empLevel1" form-name="agentCorrectionLevelOneForm"
										validation="required" friendly-name="employee"
										name="empLevel1" ng-model="agentCorrection.empLevel1" disabled="true"></selectivity>
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-5 control-label">To be Approved by <span
									style="color: red;"> *</span></label>
								<div class="col-md-7 ">
								
											<input type="text" class="form-control input-sm text-left"
											id="approvedBy" name="approvedBy"
											form-name="agentCorrectionLevelOneForm"
											ng-model="agentCorrection.approvedBy" 
											friendly-name="To be Approved By" pattern="[a-z0-9._%+-]+@[a-z0-9.-]+\.[a-z]{2,4}$"  disabled="true"/>

								</div>
							</div>
						<!-- <div ng-if = "(agentCorrection.level1Approval != 'Level One Approved') && (agentCorrection.loginEmail==approveByL1)">
							<div class="form-group ">
								<label class="col-md-5 control-label">Level 2 Approver Name<span
									style="color: red;"> *</span></label>
								<div class="col-md-7">
									<selectivity list="employeeList" property="agentCorrection.empLevel2"
										id="empLevel2" form-name="agentCorrectionLeveltwoForm"
										validation="required" friendly-name="employee2"
										name="empLevel2" ng-model="agentCorrection.empLevel2"  disabled="true"></selectivity>
								</div>
							</div>
							
							
							<div class="form-group">
								<label class="col-md-5 control-label">Level 2 Approved by<span
									style="color: red;"> *</span></label>Approver Mail-Id
								<div class="col-md-7 ">
									<input type="text" class="form-control input-sm text-left"
											id="approvedBy2" name="approvedBy2"
											form-name="agentCorrectionLeveltwoForm"
											ng-model="agentCorrection.approvedBy2" 
											friendly-name="To be Approved By"  pattern="[a-z0-9._%+-]+@[a-z0-9.-]+\.[a-z]{2,4}$"  disabled="true"/>
								</div>
							</div>
						</div> -->
							
							
						</div>
						
						<div class="col-sm-4">
							<div class="form-group">
								<label class="col-md-5 control-label">Cost to<!-- <span
									style="color: red;"> *</span> --></label>
								<div class="col-md-7">
										<selectivity list="costtoList"
										property="agentCorrection.costto" id="costto"
										validation="required" friendly-name="costto"
										form-name="agentCorrectionLevelOneForm"
										name="costto" ng-model="agentCorrection.costto" disabled="true"></selectivity><!-- disabled="isView" -->
								</div>
							</div>							

							<div class="form-group">
								<label class="col-md-5 control-label">Comment/Remarks<!-- <span
									style="color: red;"> *</span> --></label>
								<div class="col-md-7">
											<textarea class="form-control input-sm text-left"
											ng-model="agentCorrection.appr1remarks" id="appr1remarks"
											rows="3" name="appr1remarks" validation="required"
											form-name="agentCorrectionLevelOneForm" friendly-name="appr1remarks"
											class="form-control" disabled="true"></textarea>
								</div>
							</div>	
							
							<div class="form-group">
								<label class="col-md-5 control-label">Files</label>
								<div class="col-md-7">
									<div class="form-group">
										<div class="" ng-if="agentCorrection.agentCorrectionId >= 448"
											ng-repeat="(tIndex1, filelist) in agentCorrection.filesl1">
											<a id="tbnewExport1{{tIndex1}}" style="display: none"
												href="filePath/{{agentCorrection.agentCorrectionId}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a>
										
											{{tIndex1+1}} ) <a ng-click="downloadNewFile('tbnewExport1'+tIndex1)"
												style="color: green">{{filelist.filename}}</a>
												
												<!-- <button class="btn btn-default input-sm" type="button"
													ng-click="deleteuploadfilesl1(filelist.filename)" data-toggle="tooltip"
													title="Delete file" ng-if = "(agentCorrection.level1Approval != 'Level One Approved') && (agentCorrection.level1Approval != 'Level One Rejected')">
													<i class="fa fa-trash"></i>
												</button> -->
												
										</div>
										
										<div class="" ng-if="agentCorrection.agentCorrectionId < 448"
											ng-repeat="(tIndex, filelist) in agentCorrection.filesl1">
											<a id="tbnewExport{{tIndex}}" style="display: none"
												href="filePath/{{filelist.filename}}"
												download="{{filelist.filename}}"></a>
												
												{{tIndex+1}} ) <a ng-click="downloadNewFile('tbnewExport'+tIndex)"
													style="color: green">{{filelist.filename}}</a>
													
												<!-- <button class="btn btn-default input-sm" type="button"
													ng-click="deleteuploadfilesl1(filelist.filename)" data-toggle="tooltip"
													title="Delete file" ng-if = "(agentCorrection.level1Approval != 'Level One Approved') && (agentCorrection.level1Approval != 'Level One Rejected')">
													<i class="fa fa-trash"></i>
												</button> -->
												
										</div>
									</div>
								</div>
							</div>
													
						</div>
						
						
						
						<div class="col-sm-4">
							<label class="col-md-12 control-label text-left ">Update History</label><br>
							<div class="col-md-12 control-label text-left divsize" style="height:150px;overflow-y: scroll;">
							<div ng-repeat="(Index, id) in updatehistls1 track by $index" style="padding:4px;">
								<div>{{Index+1}}.&nbsp;&nbsp;{{mySplit(id,0)}}</div><div>{{mySplit(id,1)}}</div>
								<div>{{mySplit(id,2)}}</div><div>{{mySplit(id,3)}}</div><div>{{mySplit(id,4)}}</div>
								<br>
							</div>
							</div>
						</div>
							
						</div>
						
						<div class="col-md-12" style="padding-left: 44%;">
						<br> <br>
												
<!-- 						<div ng-if = "agentCorrection.level1Approval != 'Level One Approved'">
						<button class="btn btn-primary"
							ng-click="updatelevelone(agentCorrectionLevelOneForm,agentCorrection)"
							type="button" >Update</button>
							
						<button class="btn btn-success"
							ng-click="approve(agentCorrectionLevelOneForm,agentCorrection)"
							type="button" ng-if="(agentCorrection.loginEmail==approveByL1)">Approve</button>ng-if="useremail==agentCorrection.approvedBy"
							
							<span ng-if="(agentCorrection.loginEmail!=approveByL1)">
								<span ng-if="(agentCorrection.loginid==approveByEmpL1)">
									<button class="btn btn-success"
									ng-click="approve(agentCorrectionLevelOneForm,agentCorrection)"
									type="button" ">Approve</button>
								</span>
							</span>

						<button class="btn btn-success"
							ng-click="reject(agentCorrectionLevelOneForm,agentCorrection)"
							type="button" ng-if="(agentCorrection.loginEmail==approveByL1)">Reject</button>
							
							<span ng-if="(agentCorrection.loginEmail!=approveByL1)">
								<span ng-if="(agentCorrection.loginid==approveByEmpL1)">
											<button class="btn btn-success"
									ng-click="reject(agentCorrectionLevelOneForm,agentCorrection)"
									type="button">Reject</button>
								</span>
							</span>

						<button class="btn btn-danger" ng-click="cancel()">
							<i class="fa fa-close"></i> Cancel
						</button>
						</div> -->
						<br> <br>
					</div>
					</div>				
				</div>
				</form>
			</div>	
		
		</div>
		<div ng-if="(!isAgent) && (agentCorrection.level1Approval == 'Level One Rejected' || agentCorrection.level2Approval == 'Level Two Rejected')" class="panel-heading panel-heading-form font-bold">Level 1 Approval</div>
		<div ng-if="(!isAgent) && (agentCorrection.level1Approval == 'Level One Rejected' || agentCorrection.level2Approval == 'Level Two Rejected')" class="wrapper-md">
		<div class="panel panel-default panel-default-form">
		<form class="form-horizontal" name="agentCorrectionLevelOneForm" novalidate
			method="POST">

			<div class="form-body form-horizontal">
				<div class="row m-t-sm">

					<div class="col-sm-12">
						
						
						<div class="col-sm-4">
													

							<div class="form-group">
								<label class="col-md-5 control-label">Comment/Remarks<!-- <span
									style="color: red;"> *</span> --></label>
								<div class="col-md-7">
											<textarea class="form-control input-sm text-left"
											ng-model="agentCorrection.appr1remarks" id="appr1remarks"
											rows="3" name="appr1remarks" validation="required"
											form-name="agentCorrectionLevelOneForm" friendly-name="appr1remarks"
											class="form-control" disabled="true"></textarea>
								</div>
							</div>							
						</div>
						<div class="col-sm-4">
						<div class="form-group">
								<label class="col-md-5 control-label">Files</label>
								<div class="col-md-7">
									<div class="form-group">
										<div class="" ng-if="agentCorrection.agentCorrectionId >= 448"
											ng-repeat="(tIndex1, filelist) in agentCorrection.filesl1">
											<a id="tbnewExport1{{tIndex1}}" style="display: none"
												href="filePath/{{agentCorrection.agentCorrectionId}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a>
										
											{{tIndex1+1}} ) <a ng-click="downloadNewFile('tbnewExport1'+tIndex1)"
												style="color: green">{{filelist.filename}}</a>
												
												<!-- <button class="btn btn-default input-sm" type="button"
													ng-click="deleteuploadfilesl1(filelist.filename)" data-toggle="tooltip"
													title="Delete file" ng-if = "(agentCorrection.level1Approval != 'Level One Approved') && (agentCorrection.level1Approval != 'Level One Rejected')">
													<i class="fa fa-trash"></i>
												</button> -->
												
										</div>
										
										<div class="" ng-if="agentCorrection.agentCorrectionId < 448"
											ng-repeat="(tIndex, filelist) in agentCorrection.filesl1">
											<a id="tbnewExport{{tIndex}}" style="display: none"
												href="filePath/{{filelist.filename}}"
												download="{{filelist.filename}}"></a>
												
												{{tIndex+1}} ) <a ng-click="downloadNewFile('tbnewExport'+tIndex)"
													style="color: green">{{filelist.filename}}</a>
													
												<!-- <button class="btn btn-default input-sm" type="button"
													ng-click="deleteuploadfilesl1(filelist.filename)" data-toggle="tooltip"
													title="Delete file" ng-if = "(agentCorrection.level1Approval != 'Level One Approved') && (agentCorrection.level1Approval != 'Level One Rejected')">
													<i class="fa fa-trash"></i>
												</button> -->
												
										</div>
									</div>
								</div>
							</div>
						</div>
						
							
						</div>
						
						<div class="col-md-12" style="padding-left: 44%;">
						<br> <br>
												
<!-- 						<div ng-if = "agentCorrection.level1Approval != 'Level One Approved'">
						<button class="btn btn-primary"
							ng-click="updatelevelone(agentCorrectionLevelOneForm,agentCorrection)"
							type="button" >Update</button>
							
						<button class="btn btn-success"
							ng-click="approve(agentCorrectionLevelOneForm,agentCorrection)"
							type="button" ng-if="(agentCorrection.loginEmail==approveByL1)">Approve</button>ng-if="useremail==agentCorrection.approvedBy"
							
							<span ng-if="(agentCorrection.loginEmail!=approveByL1)">
								<span ng-if="(agentCorrection.loginid==approveByEmpL1)">
									<button class="btn btn-success"
									ng-click="approve(agentCorrectionLevelOneForm,agentCorrection)"
									type="button" ">Approve</button>
								</span>
							</span>

						<button class="btn btn-success"
							ng-click="reject(agentCorrectionLevelOneForm,agentCorrection)"
							type="button" ng-if="(agentCorrection.loginEmail==approveByL1)">Reject</button>
							
							<span ng-if="(agentCorrection.loginEmail!=approveByL1)">
								<span ng-if="(agentCorrection.loginid==approveByEmpL1)">
											<button class="btn btn-success"
									ng-click="reject(agentCorrectionLevelOneForm,agentCorrection)"
									type="button">Reject</button>
								</span>
							</span>

						<button class="btn btn-danger" ng-click="cancel()">
							<i class="fa fa-close"></i> Cancel
						</button>
						</div> -->
						<br> <br>
					</div>
					</div>				
				</div>
				</form>
			</div>	
		</div>





<div ng-if = "(agentCorrection.level1Approval == 'Level One Approved') && (isAgent)">
<div class="panel-heading panel-heading-form font-bold">Level 2 Approval</div>
<div class="wrapper-md">
		<div class="panel panel-default panel-default-form">
		<form class="form-horizontal" name="agentCorrectionLeveltwoForm" novalidate	method="POST">

			<div class="form-body form-horizontal">
				<div class="row m-t-sm">

					<div class="col-sm-12">
						<div class="col-sm-4">													
							<!-- <div class="form-group ">
								<label class="col-md-5 control-label">Employee Name<span
									style="color: red;"> *</span></label>
								<div class="col-md-7">
									<selectivity list="employeeList" property="agentCorrection.empLevel2"
										id="empLevel2" form-name="agentCorrectionLeveltwoForm"
										validation="required" friendly-name="employee2"
										name="empLevel2" ng-model="agentCorrection.empLevel2"  disabled="true"></selectivity>
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-5 control-label">To be Approved by<span
									style="color: red;"> *</span></label>Approver Mail-Id
								<div class="col-md-7 ">
									<input type="text" class="form-control input-sm text-left"
											id="approvedBy2" name="approvedBy2"
											form-name="agentCorrectionLeveltwoForm"
											ng-model="agentCorrection.approvedBy2" 
											friendly-name="To be Approved By"  pattern="[a-z0-9._%+-]+@[a-z0-9.-]+\.[a-z]{2,4}$"  disabled="true"/>
								</div>
							</div> -->
						</div>
						
						<div class="col-sm-4">
							<div class="form-group">
								<label class="col-md-5 control-label">Comment/Remarks<!-- <span
									style="color: red;"> *</span> --></label>
								<div class="col-md-7">							
									<textarea class="form-control input-sm text-left"
										ng-model="agentCorrection.appr2remarks" id="appr2remarks"
										rows="3" name="appr2remarks" validation="required"
										form-name="agentCorrectionLeveltwoForm" friendly-name="appr2remarks"
										class="form-control"  disabled="true"></textarea>
								</div>
							</div>
						</div>
						
						<div class="col-sm-4">
							<label class="col-md-12 control-label text-left ">Update History</label><br>
							<div class="col-md-12 control-label text-left divsize" style="height:150px;overflow-y: scroll;">
							<div ng-repeat="(Index, id) in updatehistls2 track by $index" style="padding:4px;">
								<!-- {{Index+1}}. {{id}} -->
								<div>{{Index+1}}.&nbsp;&nbsp;{{mySplit(id,0)}}</div><div>{{mySplit(id,1)}}</div>
								<div>{{mySplit(id,2)}}</div><div>{{mySplit(id,3)}}</div><div>{{mySplit(id,4)}}</div>
							</div>
							</div>
						</div>
							
						</div>	

						<div class="col-md-12" style="padding-left: 44%;">
						<br> <br>
						<!-- <div ng-if = "(agentCorrection.level2Approval == 'Level Two Approved') || (agentCorrection.level2Approval == 'Level Two Rejected)">

						<button class="btn btn-danger" ng-click="cancel()">
							<i class="fa fa-close"></i> Cancel
						</button>
						</div>
						<div ng-if = "(agentCorrection.level2Approval != 'Level Two Approved') && agentCorrection.level2Approval != 'Level Two Rejected'">
						<button class="btn btn-primary"
							ng-click="updateleveltwo(agentCorrectionLevelOneForm,agentCorrection)"
							type="button">Update</button>
							
						<button class="btn btn-success"
							ng-click="secondapprove(agentCorrectionLevelOneForm,agentCorrection)"
							type="button" ng-if="(agentCorrection.loginEmail==approveByL2)">Approve</button>
							
							
							<span ng-if="(agentCorrection.loginEmail!=approveByL2)">
								<span ng-if="(agentCorrection.loginid==approveByEmpL2)">
									<button class="btn btn-success"
									ng-click="secondapprove(agentCorrectionLevelOneForm,agentCorrection)"
									type="button" ">Approve</button>
								</span>
							</span>

						<button class="btn btn-success"
							ng-click="secondreject(agentCorrectionLevelOneForm,agentCorrection)"
							type="button" ng-if="(agentCorrection.loginEmail==approveByL2)">Reject</button>
							
							<span ng-if="(agentCorrection.loginEmail!=approveByL2)">
								<span ng-if="(agentCorrection.loginid==approveByEmpL2)">
											<button class="btn btn-success"
												ng-click="secondreject(agentCorrectionLevelOneForm,agentCorrection)"
												type="button" >Reject</button>
								</span>
							</span>

						<button class="btn btn-danger" ng-click="cancel()">
							<i class="fa fa-close"></i> Cancel
						</button>
						</div> -->
						<br> <br>
						<!-- <button class="btn btn-danger" ng-click="cancel()">
							<i class="fa fa-close"></i> Cancel
						</button> -->
					</div>
						
						
						
					</div>
				
				</div>
				</form>
			</div>	
		
		</div>


</div>
<div ng-if = "(agentCorrection.level1Approval == 'Level One Rejected' || agentCorrection.level2Approval == 'Level Two Rejected') && (!isAgent)">
<div class="panel-heading panel-heading-form font-bold">Level 2 Approval</div>
<div class="wrapper-md">
		<div class="panel panel-default panel-default-form">
		<form class="form-horizontal" name="agentCorrectionLeveltwoForm" novalidate	method="POST">

			<div class="form-body form-horizontal">
				<div class="row m-t-sm">

					<div class="col-sm-12">
						<div class="col-sm-4">
						 
							 
							<div class="form-group">
								<label class="col-md-5 control-label">Account Head <span
									style="color: red;"> *</span></label>
								<div class="col-md-7">							
								<div >	
							             <selectivity list="accountList"
												property="agentCorrection.accountHeadCode"
													ng-disabled="true"
												id="accountHeadCode" object="account"
												ng-model="agentCorrection.accountHeadCode"
												name="accountHeadCode"
												form-name="agentCorrectionLeveltwoForm"></selectivity>
								</div>
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-5 control-label">Sub Account Head<!-- <span
									style="color: red;"> *</span> --></label>
								<div class="col-md-7">						
								<div >	
							             <selectivity list="subAccountCodeList"
												property="agentCorrection.subAccountCode"
												
												id="subAccountCode" object="account"
												ng-model="agentCorrection.subAccountCode"
												name="subAccountCode"
												form-name="agentCorrectionLeveltwoForm"
													ng-disabled="true"
												
												></selectivity>
								</div>
							 
								</div>
							</div>
							
							
							<div class="form-group">
								<label class="col-md-5 control-label">Vessel</label>
							<!-- 	<div class="col-md-7"  ng-if="agentCorrection.loginid == 'E108' || agentCorrection.loginid == 'E578'">
									<selectivity list="vesselist" friendly-name="Vessel"
										form-name="agentCorrectionForm" validation="required"
										ng-model="agentCorrection.vesselCode"
										property="agentCorrection.vesselCode" id="vesselCode"
										name="vesselCode"> </selectivity>
								</div> -->
								
								<div class="col-md-7">
									<selectivity list="vesselist" friendly-name="Vessel1"
										form-name="agentCorrectionForm" validation="required"
											ng-disabled="true"
									    ng-model="agentCorrection.vesselCode1"
										property="agentCorrection.vesselCode1" id="vesselCode1"
										name="vesselCode1"> </selectivity>
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-5 control-label">Voyage<span
									style="color: red;"> *</span></label>
			
								
								<div class="col-md-7" >
									<selectivity list="voyageList1" friendly-name="Voyage1"
									
										ng-disabled="true"
										form-name="agentCorrectionForm" validation="required"
										ng-model="agentCorrection.voyageCode1"  
										property="agentCorrection.voyageCode1" id="voyageCode1"
										name="voyageCode1"> </selectivity>


								</div>
							</div>
							
					   
						</div>
						
						
				 		
				         	<div class="col-md-4">
				         	
				         <div class="form-group">
								<label class="col-md-5 control-label">Comment/Remarks<!-- <span
									style="color: red;"> *</span> --></label>
								<div class="col-md-7">							
								<div ng-if = "agentCorrection.level2Approval == 'Level Two Approved'">		
									<textarea class="form-control input-sm text-left"
										ng-model="agentCorrection.appr2remarks" id="appr2remarks"
										rows="3" name="appr2remarks"  	ng-disabled="true"
										form-name="agentCorrectionLeveltwoForm" friendly-name="appr2remarks"
										class="form-control"  disabled="true"></textarea>
								</div>
								<div ng-if = "agentCorrection.level2Approval != 'Level Two Approved'">		
									<textarea class="form-control input-sm text-left"
										ng-model="agentCorrection.appr2remarks" id="appr2remarks"
										rows="3" name="appr2remarks"   	ng-disabled="true"
										form-name="agentCorrectionLeveltwoForm" friendly-name="appr2remarks"
										class="form-control"></textarea>
								</div>
								</div>
							</div>
								<div class="form-group">
									<label for="inputPassword" class="control-label col-md-5">Approve
										Date <span style="color: red;">*</span> 
									</label>
									<div class="col-md-7">
										<ng-bs3-datepicker data-ng-model="agentCorrection.approveDate"
										ng-disabled="true"
											id="approveDate" name="approveDate"
											form-name="agentCorrectionLeveltwoForm"
											friendly-name="approveDate" validation="required" />
									</div>
								</div>
							</div>			
   
						
						<div class="col-md-4">
							<label class="col-md-12 control-label text-left ">Update History</label><br>
							<div class="col-md-12 control-label text-left divsize" style="height:150px;overflow-y: scroll;">
							<div ng-repeat="(Index, id) in updatehistls2 track by $index" style="padding:4px;">
								<!-- {{Index+1}}. {{id}} -->
								<div>{{Index+1}}.&nbsp;&nbsp;{{mySplit(id,0)}}</div><div>{{mySplit(id,1)}}</div>
								<div>{{mySplit(id,2)}}</div><div>{{mySplit(id,3)}}</div><div>{{mySplit(id,4)}}</div>
							</div>
							</div>
						</div>
							
						</div>
						</div>
				
				</div>
				</form>
			</div>	
		
		</div>


</div>



					<div class="col-md-12" style="padding-left: 44%;">
						<br> <br>
						
						<br> <br>
						<button class="btn btn-danger" ng-click="cancel()">
							<i class="fa fa-close"></i> Cancel
						</button>
					</div>

<div ng-if="claimEmp.includes(userId)">
</div>

