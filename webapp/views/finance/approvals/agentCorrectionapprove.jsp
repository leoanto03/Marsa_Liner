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
								<label class="col-md-5 control-label">Agent<span
									style="color: red;"> *</span></label>
								<div class="col-md-7">
								<label class="col-md-1 control-label text-nowrap ">{{agentCorrection.agentName}}</label>
									<!-- <selectivity list="agentList" property="agentCorrection.agent"
										id="agent" form-name="agentCorrectionForm"
										validation="required" friendly-name="agent" name="agent"
										ng-model="agentCorrection.agent" disabled="true"></selectivity> -->
								</div>

							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Department<span
									style="color: red;"> *</span></label>
								<div class="col-md-7 ">
									<selectivity list="departmentList1"
										property="agentCorrection.department" id="department"
										validation="required" friendly-name="Department"
										form-name="agentCorrectionForm" name="department"
										ng-model="agentCorrection.department" ></selectivity>
								</div>
							</div>
							
							 <div class="form-group">
								<label class="col-md-5 control-label">Employee Name<span
									style="color: red;"> *</span> </label>
								<div class="col-md-7 ">
								<selectivity list="employeeList" property="agentCorrection.empnamesh"
										id="empnamesh" form-name="agentCorrectionForm"
										validation="required" friendly-name="employee"
										name="empnamesh" ng-model="agentCorrection.empnamesh"></selectivity>
									<!-- <input type="text" class="form-control input-sm "
										id="tcAmount" name="tcAmount"
										ng-model="agentCorrection.empnamesh"
										friendly-name="TC Amount" /> -->
								</div>
								</div>
								
								<div class="form-group">
								<label class="col-md-5 control-label">To be Approved by<span
									style="color: red;"> *</span></label>
								<div class="col-md-7 ">
								<input type="text" class="form-control input-sm text-left"
											id="approvedBy" name="approvedBy"
											form-name="agentCorrectionForm"
											ng-model="agentCorrection.approvedBy" 
											friendly-name="To be Approved By" pattern="[a-z0-9._%+-]+@[a-z0-9.-]+\.[a-z]{2,4}$"/>
									<!-- <selectivity list="mailList1"
										property="agentCorrection.approvedBy" id="mail"
										validation="required" friendly-name="mail"
										form-name="agentCorrectionForm" name="mail"
										ng-model="agentCorrection.approvedBy" ng-change="getEmpAppBy($index)"></selectivity> -->
								</div>
								</div>	



                              <!--   <div class="form-group">
								<label class="col-md-5 control-label">To be Approved by<span
									style="color: red;"> *</span></label>
								<div class="col-md-7 ">
									<selectivity list="mailList1"
										property="agentCorrection.approvedBy" id="mail"
										validation="required" friendly-name="mail"
										form-name="agentCorrectionForm" name="mail"
										ng-model="agentCorrection.approvedBy" ></selectivity>
								</div>
							</div> -->
							
							<!-- <div class="form-group">
								<label class="col-md-5 control-label">Employee Name<span
									style="color: red;"> *</span></label>
								<div class="col-md-7 ">
									<input type="text" class="form-control input-sm "
										id="tcAmount" name="tcAmount"
										ng-model="agentCorrection.empnamesh"
										friendly-name="TC Amount" disabled="true"/>
								</div>
								</div> -->

							<!-- <!-- <div class="form-group">
								<label class="col-md-5 control-label">To be Approved by</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm text-left"
										id="approvedBy" name="approvedBy"
										form-name="agentCorrectionForm"
										ng-model="agentCorrection.approvedBy"
										friendly-name="To be Approved By" />
								</div>
								
								<div class="col-md-7 ">
									<selectivity list="mailList"
										property="agentCorrection.mail" id="mail"
										validation="required" friendly-name="mail"
										form-name="agentCorrectionForm" name="mail"
										ng-model="agentCorrection.mail"></selectivity>
								</div>
							</div> --> 



							<div class="form-group">
								<label class="col-md-5 control-label">Claim Reason<span
									style="color: red;"> *</span></label>
								<div class="col-md-7">
									<textarea class="form-control input-sm text-left"
										ng-model="agentCorrection.claimReason" id="claimReason"
										rows="2" name="claimReason" validation="required"
										form-name="agentCorrectionForm" friendly-name="Claim Reason"
										class="form-control" disabled="true"></textarea>
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-5 control-label">Invoice Number<span
									style="color: red;"> *</span></label>
								<div class="col-md-7">
									<input type="text" cols="5" rows="2"
										class="form-control input-sm" id="invoiceNumber"
										name="invoiceNumber" ng-model="agentCorrection.invoiceNumber"
										form-name="agentCorrectionForm" validation="required"
										friendly-name="Invoice Number" disabled="true"></input>
								</div>
							</div>
							
							
							<div class="form-group">
								<label class="col-md-5 control-label">Invoice Date<span
									style="color: red;"> *</span></label>
								<div class="col-md-7">
									<ng-bs3-datepicker
										data-ng-model="agentCorrection.invoiceDate"
										id="invoice_date" name="Date"
										form-name="agentCorrectionForm"
										data-ng-change="validateInvoiceDate()"
										friendly-name="Invoice Date" validation="required" disabled="true"/>
								</div>
							</div>




						</div>
						<div class="col-sm-4">

							<div class="form-group">
								<label class="col-md-5 control-label">Currency<span
									style="color: red;"> *</span></label>
								<div class="col-md-7">
									<selectivity list="currencyList"
										property="agentCorrection.currencyCode" id="currencyCode"
										name="currencyCode" ng-model="agentCorrection.currencyCode"
										validation="required" friendly-name="Currency"
										form-name="agentCorrectionForm" disabled="true"></selectivity>
								</div>
							</div>


							<div class="form-group">
								<label class="col-md-5 control-label">TC Amount<span
									style="color: red;"> *</span></label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm text-right"
										id="tcAmount" name="tcAmount"
										ng-model="agentCorrection.tcAmount"
										form-name="agentCorrectionForm" disabled="true"
										ng-keyup="tcToBcHdrAmtCalculation(agentCorrection.tcAmount)"
										validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=TC Amount Should be 2 digit|required"
										step="0.01" friendly-name="TC Amount" />
								</div>
							</div>


							<div class="form-group">
								<label class="col-md-5 control-label">Nature of Expenses<span
									style="color: red;"> *</span></label>
								<div class="col-md-7">
									<input type="text" cols="5" rows="2"
										class="form-control input-sm" id="narration"
										name="natureOfExpenses"
										ng-model="agentCorrection.natureOfExpenses"
										form-name="agentCorrectionForm" validation="required"
										friendly-name="Nature of Expenses" disabled="true"></input>
								</div>
							</div>



							<div class="form-group">
								<label class="col-md-5 control-label">Vessel<span
									style="color: red;"> *</span></label>
								<div class="col-md-7">
									<selectivity list="vesselist" friendly-name="Vessel"
										form-name="agentCorrectionForm" validation="required"
										ng-model="agentCorrection.vesselCode"
										property="agentCorrection.vesselCode" id="vesselCode"
										name="vesselCode" disabled="true"> </selectivity>
								</div>
							</div>


						</div>
						<div class="col-sm-4">
							<div class="form-group">
								<label class="col-md-5 control-label">Exchange Rate<span
									style="color: red;"> *</span></label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm text-right"
										id="exgRate" name="exgRate" form-name="agentCorrectionForm" disabled="true"
										ng-blur="calculateExchageRateHdr(agentCorrection.exchangeRate)"
										ng-pattern-restrict="^\d+(?:\.\d{0,4})?$"
										ng-model="agentCorrection.exchangeRate" validation="required"
										friendly-name="Exchange Rate" />
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label">BC Amount <span
									style="color: red;"> *</span>
								</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm text-right"
										id="bcAmount" name="bcAmount"
										ng-model="agentCorrection.bcAmount"
										form-name="agentCorrectionForm" disabled="true"
										ng-blur="bcToTcHdrAmtCalculation(agentCorrection.bcAmount)"
										validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=BC Amount Should be 2 digit|required"
										step="0.01" friendly-name="BC Amount" />
								</div>
							</div>

							<div class="form-group" ng-if="!edit">
								<label class="col-md-5 control-label">File Upload<span
									style="color: red;"> *</span>
								</label>
								<div class="col-md-7">
									<div class="input-group">
										<!-- <input type="file" class="form-control input-sm" validation= "required" friendly-name="File Upload"
												name="excelfile" ng-model="excelfile" form-name="agentCorrectionForm"
												onchange="angular.element(this).scope().uploadFile(this)" /> -->
										<input type="file" class="form-control btn-primary" multiple
											class="form-control input-sm" name="excelfile"
											onchange="angular.element(this).scope().uploadFile(this)"  disabled="true"/>



										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-disabled="agentCorrection.addblock" ng-click="adduploadfiles()" data-toggle="tooltip"
												title="Add File" disabled="true">
												<i class="fa fa-plus"></i>
											</button>
										</span>
									</div>


								</div>
							</div>
							<div class="form-group" ng-if="!edit">
								<label class="col-md-5 control-label">Files </label>
								<div class="col-md-7">
									<div class="form-group">
																			<div class=""
											ng-repeat="link in agentCorrection.files  track by $index">
											<a id="tbnewExport{{$index}}" style="display: none"
												href="{{filePathdata}}/{{link}}" download="{{link}}"></a>
											<div ng-if="filelist.quotation!=''">
												{{$index+1}} ) <a ng-click="downloadNewFile('tbnewExport'+$index)"
													style="color: green">{{link}}</a>
										<!-- <div class="" ng-repeat="(tIndex, filelist) in agentCorrection.files">
											
											<a id="tbnewExport{{tIndex}}" style="display: none"
											href="filePath/{{agentCorrection.agentCorrectionId}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											<div >
												{{$index+1}} ) <a ng-click="downloadNewFile(tIndex) "
													style="color: green">{{filelist.filename}}</a>-->
												<button class="btn btn-default input-sm" type="button"
													ng-click="deleteuploadfiles(link)" data-toggle="tooltip"
													title="Delete file">
													<i class="fa fa-trash"></i>
												</button>
											</div>
										</div>
									</div>
								</div>
							</div>
							
							
							<div class="form-group" ng-if=" edit">
								<label class="col-md-5 control-label">File Upload <span
									style="color: red;"> *</span></label>
								<div class="col-md-7">
									<div class="input-group">
										<!-- <input type="file" class="form-control input-sm" validation= "required" friendly-name="File Upload"
												name="excelfile" ng-model="excelfile" form-name="agentCorrectionForm"
												onchange="angular.element(this).scope().uploadFile(this)" /> -->
										<input type="file" class="form-control btn-primary" multiple
											class="form-control input-sm" name="excelfile"
											onchange="angular.element(this).scope().uploadFile(this)" />



										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-disabled="agentCorrection.addblock" ng-click="adduploadfiles()" data-toggle="tooltip"
												title="Add File">
												<i class="fa fa-plus"></i>
											</button>
										</span>
									</div>


										<!-- <div class=""  ng-if =""
											ng-repeat="link in agentCorrection.files  track by $index">
											<a id="tbnewExport{{$index}}" style="display: none"
												href="filePath/{{filelist.filename}}" download="{{link}}"></a>
											<div ng-if="filelist.quotation!=''">
												{{$index+1}} ) <a ng-click="downloadNewFile($index)"
													style="color: green">{{link}}</a>
										<div class="" ng-repeat="(tIndex, filelist) in agentCorrection.files">
											
											<a id="tbnewExport{{tIndex}}" style="display: none"
											href="filePath/{{agentCorrection.agentCorrectionId}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											<div >
												{{$index+1}} ) <a ng-click="downloadNewFile(tIndex) "
													style="color: green">{{filelist.filename}}</a>
												<button class="btn btn-default input-sm" type="button"
													ng-click="deleteuploadfiles(link)" data-toggle="tooltip"
													title="Delete file">
													<i class="fa fa-trash"></i>
												</button>
											</div>
										</div>
 -->


 									<div class="" ng-if="edit && agentCorrection.agentCorrectionId >= 9844"
 											ng-repeat="(tIndex, filelist) in agentCorrection.files">
 											<a id="tbnewExport1{{tIndex}}" style="display: none"
 												href="filePath/{{agentCorrection.agentCorrectionId}}/{{filelist.filename}}"
 												download="{{ (filelist.filename).substring(0, (filelist.filename).lastIndexOf('_') - 1) + (filelist.filename).substring((filelist.filename).lastIndexOf('.')) }}"></a>
 										
 											{{tIndex+1}} ) <a ng-click="downloadNewFile('tbnewExport1'+tIndex)"
 												style="color: green">{{ (filelist.filename).substring(0, (filelist.filename).lastIndexOf('_') - 1) + (filelist.filename).substring((filelist.filename).lastIndexOf('.')) }}</a>
 										</div>

										<div class="" ng-if="edit && agentCorrection.agentCorrectionId >= 448 && agentCorrection.agentCorrectionId < 9844"
											ng-repeat="(tIndex, filelist) in agentCorrection.files">
											<a id="tbnewExport1{{tIndex}}" style="display: none"
												href="filePath/{{agentCorrection.agentCorrectionId}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a>
										
											{{tIndex+1}} ) <a ng-click="downloadNewFile('tbnewExport1'+tIndex)"
												style="color: green">{{filelist.filename}}</a>
										</div>
										
										<div class="" ng-if="edit && agentCorrection.agentCorrectionId < 448"
											ng-repeat="(tIndex, filelist) in agentCorrection.files">
											<a id="tbnewExport2{{tIndex}}" style="display: none"
												href="filePath/{{filelist.filename}}"
												download="{{filelist.filename}}"></a>
											
												{{tIndex+1}} ) <a ng-click="downloadNewFile('tbnewExport2'+tIndex)"
													style="color: green">{{filelist.filename}}</a>
										</div>

									
									</div>
								</div>
					
							


							<!--<div class="form-group" ng-if="isFiles && edit">
								<label class="col-md-5 control-label">Files </label>
								<div class="col-md-7">
									<div class="form-group">
										<div class=""
											ng-repeat="(tIndex, filelist) in agentCorrection.files">
											<a id="tbnewExport{{tIndex}}" style="display: none"
												href="{{filelist.filepath}}/{{agentCorrection.agentCorrectionId}}{{filelist.filename}}"
												download="{{agentCorrection.agentCorrectionId}}{{filelist.filename}}"></a>
											<div ng-if="filelist.agentCorrection!=''">
												{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
													style="color: green">{{filelist.filename}}</a>
											</div>

											<div ng-if="filelist.agentCorrection==''"
												style="margin-top: 7px;">
												<a style="color: green"
													href="filePath/{{agentCorrection.agentCorrectionId}}{{filelist.filename}}"
													download="">{{filelist.filename}}</a>
											</div>

										</div>
									</div>

								</div>
							</div>


							<div class="form-group" ng-if="!isFiles && !edit">
								<label class="col-md-5 control-label">Files </label>
								<div class="col-md-7">
									<div class="form-group">
										<div class=""
											ng-repeat="(tIndex, filelist) in agentCorrection.files">
											<a id="tbnewExport{{tIndex}}" style="display: none"
												href="{{filelist.filepath}}/{{agentCorrection.agentCorrectionId}}{{filelist.filename}}"
												download="{{agentCorrection.agentCorrectionId}}{{filelist.filename}}"></a>
											<div ng-if="filelist.agentCorrectionId!=''">
												{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
													style="color: green">{{filelist.filename}}</a>
											</div>

											<div ng-if="filelist.agentCorrectionId==''"
												style="margin-top: 7px;">
												<a ng-click="downloadNewFile(tIndex)" style="color: green"
													href="filePath/{{agentCorrection.agentCorrectionId}}{{filelist.filename}}"
													download="{{agentCorrection.agentCorrectionId}}{{filelist.filename}}">{{filelist.filename}}</a>
											</div>

										</div>
									</div>

								</div>
							</div>




							 <div class="form-group" ng-if="isFiles && !edit">
								<label class="col-md-5 control-label">Files </label>
								<div class="col-md-7">
									<div class="form-group">
										<div class=""
											ng-repeat="(tIndex, filelist) in agentCorrection.files">
											<a id="tbnewExport{{tIndex}}" style="display: none"
												href="{{filelist.filepath}}/{{agentCorrection.agentCorrectionId}}{{filelist.filename}}"
												download="{{agentCorrection.agentCorrectionId}}{{filelist.filename}}"></a>
											<div ng-if="filelist.agentCorrectionId!=''">
												{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
													style="color: green">{{filelist.filename}}</a>
											</div>

											<div ng-if="filelist.agentCorrectionId==''"
												style="margin-top: 7px;">
												<a ng-click="downloadNewFile(tIndex)" style="color: green"
													href="filePath/{{agentCorrection.agentCorrectionId}}{{filelist.filename}}"
													download="{{agentCorrection.agentCorrectionId}}{{filelist.filename}}">{{filelist.filename}}</a>
											</div>

										</div>
									</div>

								</div>
							</div> -->




							<div class="form-group">
								<label class="col-md-5 control-label">Voyage<span
									style="color: red;"> *</span></label>
								<div class="col-md-6">
									<selectivity list="voyageList" friendly-name="Voyage"
										form-name="agentCorrectionForm" validation="required"
										ng-model="agentCorrection.voyageCode"
										property="agentCorrection.voyageCode" id="voyageCode"
										name="voyageCode" disabled="true"> </selectivity>


								</div>
							</div>


						</div>

					</div>

					<div class="col-sm-12">
						<br> <label class="col-md-1 control-label"> </label>
						<p style="color: red; float: left; margin-left: -84px">Note:
							To be approved by- Email Id of your counter part at Marsa
							headquarters.</p>
						<br> <br>

					</div>

					<div></div>
					<div></div>
					<div class="col-md-12" style="padding-left: 42%;">
						<!-- <button class="btn btn-success" ng-if="!edit"
							ng-click="finalsave(agentCorrectionForm,agentCorrection,'S')"
							type="button">Save Claim</button> -->

						<!-- <button class="btn btn-success" ng-if="!edit"
							ng-click="finalsave(agentCorrectionForm,agentCorrection,'SS')"
							type="button">Submit Claim</button> -->

					<!-- 	<button class="btn btn-success" ng-if="edit"
							ng-click="finalsave1(agentCorrectionForm,agentCorrection,'U')"
							type="button">Update Claim</button> -->

						<button class="btn btn-success" ng-if="edit"
							ng-click="finalsave1(agentCorrectionForm,agentCorrection,'US')"
							type="button">Update Claim</button> 

						<button class="btn btn-info" class="btn btn-success"
							ng-click="reset()">
							<i class="fa fa-close"></i> Reset
						</button>

						<button class="btn btn-danger" class="btn btn-success"
							ng-click="cancel()">
							<i class="fa fa-close"></i> Cancel
						</button>
					</div>

				</div>

			</div>
		</form>
	</div>
</div>












