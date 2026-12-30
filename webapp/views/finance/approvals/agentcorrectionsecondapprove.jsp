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
									<selectivity list="agentList" property="agentCorrection.agent"
										id="agent" form-name="agentCorrectionForm"
										validation="required" disabled="isView" friendly-name="agent"
										name="agent" ng-model="agentCorrection.agent"></selectivity>
								</div>

							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Department</label>
								<div class="col-md-7 ">
									<selectivity list="departmentList"
										property="agentCorrection.department" id="department"
										validation="required" friendly-name="Department"
										disabled="isView" form-name="agentCorrectionForm"
										name="department" ng-model="agentCorrection.department"></selectivity>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label">To be Approved by</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm text-left"
										id="approvedBy" name="approvedBy"
										form-name="agentCorrectionForm"
										ng-model="agentCorrection.approvedBy" disabled
										friendly-name="To be Approved By" />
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
								<label class="col-md-5 control-label">Currency</label>
								<div class="col-md-7">
									<selectivity list="currencyList"
										property="agentCorrection.currencyCode" id="currencyCode"
										name="currencyCode" ng-model="agentCorrection.currencyCode"
										validation="required" friendly-name="Currency"
										disabled="isView" form-name="agentCorrectionForm"></selectivity>
								</div>
							</div>


							<div class="form-group">
								<label class="col-md-5 control-label">TC Amount</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm text-right"
										id="tcAmount" name="tcAmount"
										ng-model="agentCorrection.tcAmount"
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
								<label class="col-md-5 control-label">Vessel</label>
								<div class="col-md-7">
									<selectivity list="vesselist" friendly-name="Vessel"
										form-name="agentCorrectionForm" validation="required"
										disabled="isView" ng-model="agentCorrection.vesselCode"
										property="agentCorrection.vesselCode" id="vesselCode"
										name="vesselCode"> </selectivity>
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
										ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" disabled
										ng-model="agentCorrection.exchangeRate" validation="required"
										friendly-name="Exchange Rate" />
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label">BC Amount </label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm text-right"
										id="bcAmount" name="bcAmount"
										ng-model="agentCorrection.bcAmount"
										form-name="agentCorrectionForm"
										ng-blur="bcToTcHdrAmtCalculation(agentCorrection.bcAmount)"
										disabled
										validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=BC Amount Should be 2 digit|required"
										step="0.01" friendly-name="BC Amount" />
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
							<div class="form-group">
								<label class="col-md-5 control-label">Remarks</label>
								<div class="col-md-7">
									<textarea class="form-control input-sm text-left"
										ng-model="agentCorrection.approvedRemarksec" id="claimReason"
										rows="2" name="approvedRemarksec" validation="required" 
										form-name="agentCorrectionForm" friendly-name="Claim Reason"
										class="form-control"></textarea>
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-5 control-label">Files </label>
								<div class="col-md-7">
									<div class="form-group">
										<div class=""
											ng-repeat="link in agentCorrection.files  track by $index">
											<a id="tbnewExport{{$index}}" style="display: none"
												href="{{filePathdata}}/{{link}}" download="{{link}}"></a>
											<div ng-if="filelist.quotation!=''">
												{{$index+1}} ) <a ng-click="downloadNewFile($index)"
													style="color: green">{{link}}</a>												
											</div>
										</div>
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

					<div class="col-md-12" style="padding-left: 44%;">
						<br>
						<br>
						<button class="btn btn-success"
							ng-click="secondapprove(agentCorrectionForm,agentCorrection)"
							type="button">Approve</button>

						<button class="btn btn-success"
							ng-click="secondreject(agentCorrectionForm,agentCorrection)"
							type="button">Reject</button>

						<button class="btn btn-danger" ng-click="cancel()">
							<i class="fa fa-close"></i> Cancel
						</button>
						<br>
						<br>
					</div>

				</div>

			</div>
		</form>
	</div>
</div>












