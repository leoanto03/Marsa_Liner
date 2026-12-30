<style type="text/css">
.textareath {
	resize: vertical;
	max-height: 124px;
}

.ngdialog-content {
	width: 70% !important;
	bottom: 60px !important;
	margin: 2 auto !important;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
	</div>
	<div class="panel-body">
		<form class="form-horizontal" method="POST" name="reStowCostbudgetApproveBeanForm"
			novalidate>
			<div class="row">
				<div class="col-sm-12 col-md-12 col-lg-12">
					<fieldset>
						<div class="form-group">
							<label class="col-md-4 control-label">Vessel</span>
							</label>
							<div class="col-md-7">
								<textarea ng-model="reStowCostbudgetApprove.vesselCode"
									id="vesselCode" name="vesselCode"
									class="form-control custom-scroll width_100 textareath"
									rows="1" maxlength="800" friendly-name="vesselCode"
									validation="required"
									ng-disabled="reStowCostbudgetApprove.vesselCode != '' ">
			            		</textarea>
							</div>
						</div>

						<div class="form-group">
							<label class="col-md-4 control-label">Voyage</label>
							<div class="col-md-7">
								<textarea ng-model="reStowCostbudgetApprove.voyageCode"
									id="voyageCode" name="voyageCode"
									class="form-control custom-scroll width_100 textareath"
									rows="1" maxlength="800" friendly-name="Voyage"
									validation="required"
									ng-disabled="reStowCostbudgetApprove.voyageCode != '' ">
			            </textarea>
							</div>
						</div>

						<div class="form-group">
							<label class="control-label col-md-4">Port Code</label>
							<div class="col-md-7">
								<textarea ng-model="reStowCostbudgetApprove.portCode" id="portCode"
									name="portCode"
									class="form-control custom-scroll width_100 textareath"
									rows="1" maxlength="800" friendly-name="Port Code"
									validation="required"
									ng-disabled="reStowCostbudgetApprove.vesselCode != '' ">
			            </textarea>
							</div>
						</div>

						<div class="form-group">
							<label class="control-label col-md-4">Expense Type</label>
							<div class="col-md-7">
								<textarea ng-model="reStowCostbudgetApprove.expenseCode"
									id="expenseCode" name="expenseCode"
									class="form-control custom-scroll width_100 textareath"
									rows="1" maxlength="800" friendly-name="Expense Type"
									validation="required"
									ng-disabled="reStowCostbudgetApprove.vesselCode != '' ">
			            </textarea>
							</div>
						</div>

						<!-- <div class="form-group"
							ng-show="reStowCostbudgetApprove.expenseCode == 'Re-Stow Cost'">
							<label class="col-md-4 control-label">Re-Stow Charges
								Type</label>
							<div class="col-md-5">
								<select ng-model="reStowCostbudgetApprove.chargeType"
									multiple="multiple" id="chargeTypeDropdown" name="changesLevel"
									ng-options="option.id as option.text for option in chargeTypeList">
								</select>
							</div>
						</div>

						<div class="col-sm-12 col-md-12 col-lg-12"
							ng-if="reStowCostbudgetApprove.chargeType.length > 0 && reStowCostbudgetApprove.expenseCode == 'Re-Stow Cost'">
							<div class="col-sm-4 col-md-4 col-lg-4">
								<div class="form-group">
									<label class="col-md-6 control-label"> </label>
								</div>
							</div>
							<div class="col-sm-6 col-md-6 col-lg-6">
								<div class="form-group">
									<label class="col-md-3 control-label">Expense
										Amount(USD)</label> <label class="col-md-5 control-label">Rate</label>
								</div>
							</div>
						</div>

						<div class="col-sm-12 col-md-12 col-lg-12"
							ng-if="reStowCostbudgetApprove.expenseCode == 'Re-Stow Cost'">

							RESTOW CHARGES (Via Quay) Start 

							<div class="col-sm-4 col-md-4 col-lg-4"
								ng-if="reStowCostbudgetApprove.chargeType.includes('Via Quay')">
								<div class="form-group">
									<label class="col-md-12 control-label"><b>RESTOW
											CHARGES (Via Quay) 20's</b></label>
								</div>
							</div>
							<div class="col-sm-6 col-md-6 col-lg-6"
								ng-if="reStowCostbudgetApprove.chargeType.includes('Via Quay')">
								<div class="form-group">
									<div class="col-md-5 control-label">
										<input type="number" class="form-control input-sm"
											name="RESTOW CHARGES (Via Quay Expense Amount)"
											ng-model="reStowCostbudgetApprove.viaQuay20Examount"
											validator="required" id="viaQuay20ExamountTxt"
											ng-blur="onChangeDecimal('viaQuay20ExamountTxt',reStowCostbudgetApprove.viaQuay20Examount)"
											min="0" step="0.01" valid-method="submit"
											message-id="viaQuay20Examount" placeholder="Enter Amount">
									</div>
									<span style="font-weight: bold; padding: 0 10px;">X</span>
									<div class="col-md-5 control-label">
										<input type="number" class="form-control input-sm"
											name="RESTOW CHARGES (Via Quay rate)"
											ng-model="reStowCostbudgetApprove.viaQuay20rate"
											validator="required" id="viaQuay20rateTxt"
											ng-blur="onChangeDecimal('viaQuay20rateTxt',reStowCostbudgetApprove.viaQuay20rate)"
											min="0" step="0.01" valid-method="submit"
											message-id="viaQuay20rate" placeholder="Enter Rate"
											ng-disabled="true">
									</div>
								</div>
							</div>

							<div class="col-sm-4 col-md-4 col-lg-4"
								ng-if="reStowCostbudgetApprove.chargeType.includes('Via Quay')">
								<div class="form-group">
									<label class="col-md-12 control-label"><b>RESTOW
											CHARGES (Via Quay) 40's</b></label>
								</div>
							</div>

							<div class="col-sm-6 col-md-6 col-lg-6"
								ng-if="reStowCostbudgetApprove.chargeType.includes('Via Quay')">
								<div class="form-group">
									<div class="col-md-5 control-label">
										<input type="number" class="form-control input-sm"
											name="RESTOW CHARGES (Via Quay Expense Amount)"
											ng-model="reStowCostbudgetApprove.viaQuay40Examount"
											validator="required" id="viaQuay40ExamountTxt"
											ng-blur="onChangeDecimal('viaQuay40ExamountTxt',reStowCostbudgetApprove.viaQuay40Examount)"
											min="0" step="0.01" valid-method="submit"
											message-id="viaQuay40Examount" placeholder="Enter Amount">
									</div>
									<span style="font-weight: bold; padding: 0 10px;">X</span>
									<div class="col-md-5 control-label">
										<input type="number" class="form-control input-sm"
											name="RESTOW CHARGES (Via Quay rate)"
											ng-model="reStowCostbudgetApprove.viaQuay40rate"
											validator="required" id="viaQuay40rateTxt"
											ng-blur="onChangeDecimal('viaQuay40rateTxt',reStowCostbudgetApprove.viaQuay40rate)"
											min="0" step="0.01" valid-method="submit"
											message-id="viaQuay40rate" placeholder="Enter Rate"
											ng-disabled="true">
									</div>
								</div>
							</div>

							<div class="col-sm-4 col-md-4 col-lg-4"
								ng-if="reStowCostbudgetApprove.chargeType.includes('Via Quay')">
								<div class="form-group">
									<label class="col-md-12 control-label"><b>RESTOW
											CHARGES (Via Quay) 45's</b></label>
								</div>
							</div>

							<div class="col-sm-6 col-md-6 col-lg-6"
								ng-if="reStowCostbudgetApprove.chargeType.includes('Via Quay')">
								<div class="form-group">
									<div class="col-md-5 control-label">
										<input type="number" class="form-control input-sm"
											name="RESTOW CHARGES (Via Quay Expense Amount)"
											ng-model="reStowCostbudgetApprove.viaQuay45Examount"
											validator="required" id="viaQuay45ExamountTxt"
											ng-blur="onChangeDecimal('viaQuay45ExamountTxt',reStowCostbudgetApprove.viaQuay45Examount)"
											min="0" step="0.01" valid-method="submit"
											message-id="viaQuay45Examount" placeholder="Enter Amount">
									</div>
									<span style="font-weight: bold; padding: 0 10px;">X</span>
									<div class="col-md-5 control-label">
										<input type="number" class="form-control input-sm"
											name="RESTOW CHARGES (Via Quay rate)"
											ng-model="reStowCostbudgetApprove.viaQuay45rate"
											validator="required" id="viaQuay45rateTxt"
											ng-blur="onChangeDecimal('viaQuay45rateTxt',reStowCostbudgetApprove.viaQuay45rate)"
											min="0" step="0.01" valid-method="submit"
											message-id="viaQuay45rate" placeholder="Enter Rate"
											ng-disabled="true">
									</div>
								</div>
							</div>

							RESTOW CHARGES (Via Quay) End 

							RESTOW CHARGES (OOG) Start 

							<div class="col-sm-4 col-md-4 col-lg-4"
								ng-if="reStowCostbudgetApprove.chargeType.includes('OOG')">
								<div class="form-group">
									<label class="col-md-12 control-label"><b>RESTOW
											CHARGES (OOG) 20's</b></label>
								</div>
							</div>
							<div class="col-sm-6 col-md-6 col-lg-6"
								ng-if="reStowCostbudgetApprove.chargeType.includes('OOG')">
								<div class="form-group">
									<div class="col-md-5 control-label">
										<input type="number" class="form-control input-sm"
											name="RESTOW CHARGES (OOG Expense Amount)"
											ng-model="reStowCostbudgetApprove.oog20Examount"
											validator="required" id="oog20ExamountTxt"
											ng-blur="onChangeDecimal('oog20ExamountTxt',reStowCostbudgetApprove.oog20Examount)"
											min="0" step="0.01" valid-method="submit"
											message-id="oog20Examount" placeholder="Enter Amount">
									</div>
									<span style="font-weight: bold; padding: 0 10px;">X</span>
									<div class="col-md-5 control-label">
										<input type="number" class="form-control input-sm"
											name="RESTOW CHARGES OOG rate)"
											ng-model="reStowCostbudgetApprove.oog20rate"
											validator="required" id="oog20rateTxt"
											ng-blur="onChangeDecimal('oog20rateTxt',reStowCostbudgetApprove.oog20rate)"
											min="0" step="0.01" valid-method="submit"
											message-id="oog20rate" placeholder="Enter Rate"
											ng-disabled="true">
									</div>
								</div>
							</div>

							<div class="col-sm-4 col-md-4 col-lg-4"
								ng-if="reStowCostbudgetApprove.chargeType.includes('OOG')">
								<div class="form-group">
									<label class="col-md-12 control-label"><b>RESTOW
											CHARGES (OOG) 40's</b></label>
								</div>
							</div>

							<div class="col-sm-6 col-md-6 col-lg-6"
								ng-if="reStowCostbudgetApprove.chargeType.includes('OOG')">
								<div class="form-group">
									<div class="col-md-5 control-label">
										<input type="number" class="form-control input-sm"
											name="RESTOW CHARGES (OOG Expense Amount)"
											ng-model="reStowCostbudgetApprove.oog40Examount"
											validator="required" id="oog40ExamountTxt"
											ng-blur="onChangeDecimal('oog40ExamountTxt',reStowCostbudgetApprove.oog40Examount)"
											min="0" step="0.01" valid-method="submit"
											message-id="oog40Examount" placeholder="Enter Amount">
									</div>
									<span style="font-weight: bold; padding: 0 10px;">X</span>
									<div class="col-md-5 control-label">
										<input type="number" class="form-control input-sm"
											name="RESTOW CHARGES OOG rate)"
											ng-model="reStowCostbudgetApprove.oog40rate"
											validator="required" id="oog40rateTxt"
											ng-blur="onChangeDecimal('oog40rateTxt',reStowCostbudgetApprove.oog40rate)"
											min="0" step="0.01" valid-method="submit"
											message-id="oog40rate" placeholder="Enter Rate"
											ng-disabled="true">
									</div>
								</div>
							</div>

							<div class="col-sm-4 col-md-4 col-lg-4"
								ng-if="reStowCostbudgetApprove.chargeType.includes('OOG')">
								<div class="form-group">
									<label class="col-md-12 control-label"><b>RESTOW
											CHARGES (OOG) 45's</b></label>
								</div>
							</div>

							<div class="col-sm-6 col-md-6 col-lg-6"
								ng-if="reStowCostbudgetApprove.chargeType.includes('OOG')">
								<div class="form-group">
									<div class="col-md-5 control-label">
										<input type="number" class="form-control input-sm"
											name="RESTOW CHARGES (OOG Expense Amount)"
											ng-model="reStowCostbudgetApprove.oog45Examount"
											validator="required" id="oog45ExamountTxt"
											ng-blur="onChangeDecimal('oog45ExamountTxt',reStowCostbudgetApprove.oog45Examount)"
											min="0" step="0.01" valid-method="submit"
											message-id="oog45Examount" placeholder="Enter Amount">
									</div>
									<span style="font-weight: bold; padding: 0 10px;">X</span>
									<div class="col-md-5 control-label">
										<input type="number" class="form-control input-sm"
											name="RESTOW CHARGES OOG rate)"
											ng-model="reStowCostbudgetApprove.oog45rate"
											validator="required" id="oog45rateTxt"
											ng-blur="onChangeDecimal('oog45rateTxt',reStowCostbudgetApprove.oog45rate)"
											min="0" step="0.01" valid-method="submit"
											message-id="oog45rate" placeholder="Enter Rate"
											ng-disabled="true">
									</div>
								</div>
							</div>

							RESTOW CHARGES (OOG) End 

							RESTOW CHARGES (On-Board) Start 

							<div class="col-sm-4 col-md-4 col-lg-4"
								ng-if="reStowCostbudgetApprove.chargeType.includes('On-Board')">
								<div class="form-group">
									<label class="col-md-12 control-label"><b>RESTOW
											CHARGES (On-Board) 20's</b></label>
								</div>
							</div>
							<div class="col-sm-6 col-md-6 col-lg-6"
								ng-if="reStowCostbudgetApprove.chargeType.includes('On-Board')">
								<div class="form-group">
									<div class="col-md-5 control-label">
										<input type="number" class="form-control input-sm"
											name="RESTOW CHARGES (On-Board Expense Amount)"
											ng-model="reStowCostbudgetApprove.onBoard20Examount"
											validator="required" id="onBoard20ExamountTxt"
											ng-blur="onChangeDecimal('onBoard20ExamountTxt',reStowCostbudgetApprove.onBoard20Examount)"
											min="0" step="0.01" valid-method="submit"
											message-id="onBoard20Examount" placeholder="Enter Amount">
									</div>
									<span style="font-weight: bold; padding: 0 10px;">X</span>
									<div class="col-md-5 control-label">
										<input type="number" class="form-control input-sm"
											name="RESTOW CHARGES On-Board rate)"
											ng-model="reStowCostbudgetApprove.onBoard20rate"
											validator="required" id="onBoard20rateTxt"
											ng-blur="onChangeDecimal('onBoard20rateTxt',reStowCostbudgetApprove.onBoard20rate)"
											min="0" step="0.01" valid-method="submit"
											message-id="onBoard20rate" placeholder="Enter Rate"
											ng-disabled="true">
									</div>
								</div>
							</div>

							<div class="col-sm-4 col-md-4 col-lg-4"
								ng-if="reStowCostbudgetApprove.chargeType.includes('On-Board')">
								<div class="form-group">
									<label class="col-md-12 control-label"><b>RESTOW
											CHARGES (On-Board) 40's</b></label>
								</div>
							</div>

							<div class="col-sm-6 col-md-6 col-lg-6"
								ng-if="reStowCostbudgetApprove.chargeType.includes('On-Board')">
								<div class="form-group">
									<div class="col-md-5 control-label">
										<input type="number" class="form-control input-sm"
											name="RESTOW CHARGES (On-Board Expense Amount)"
											ng-model="reStowCostbudgetApprove.onBoard40Examount"
											validator="required" id="onBoard40ExamountTxt"
											ng-blur="onChangeDecimal('onBoard40ExamountTxt',reStowCostbudgetApprove.onBoard40Examount)"
											min="0" step="0.01" valid-method="submit"
											message-id="onBoard40Examount" placeholder="Enter Amount">
									</div>
									<span style="font-weight: bold; padding: 0 10px;">X</span>
									<div class="col-md-5 control-label">
										<input type="number" class="form-control input-sm"
											name="RESTOW CHARGES On-Board rate)"
											ng-model="reStowCostbudgetApprove.onBoard40rate"
											validator="required" id="onBoard40rateTxt"
											ng-blur="onChangeDecimal('onBoard40rateTxt',reStowCostbudgetApprove.onBoard40rate)"
											min="0" step="0.01" valid-method="submit"
											message-id="onBoard40rate" placeholder="Enter Rate"
											ng-disabled="true">
									</div>
								</div>
							</div>

							<div class="col-sm-4 col-md-4 col-lg-4"
								ng-if="reStowCostbudgetApprove.chargeType.includes('On-Board')">
								<div class="form-group">
									<label class="col-md-12 control-label"><b>RESTOW
											CHARGES (On-Board) 45's</b></label>
								</div>
							</div>

							<div class="col-sm-6 col-md-6 col-lg-6"
								ng-if="reStowCostbudgetApprove.chargeType.includes('On-Board')">
								<div class="form-group">
									<div class="col-md-5 control-label">
										<input type="number" class="form-control input-sm"
											name="RESTOW CHARGES (On-Board Expense Amount)"
											ng-model="reStowCostbudgetApprove.onBoard45Examount"
											validator="required" id="onBoard45ExamountTxt"
											ng-blur="onChangeDecimal('onBoard45ExamountTxt',reStowCostbudgetApprove.onBoard45Examount)"
											min="0" step="0.01" valid-method="submit"
											message-id="onBoard45Examount" placeholder="Enter Amount">
									</div>
									<span style="font-weight: bold; padding: 0 10px;">X</span>
									<div class="col-md-5 control-label">
										<input type="number" class="form-control input-sm"
											name="RESTOW CHARGES On-Board rate)"
											ng-model="reStowCostbudgetApprove.onBoard45rate"
											validator="required" id="onBoard45rateTxt"
											ng-blur="onChangeDecimal('onBoard45rateTxt',reStowCostbudgetApprove.onBoard45rate)"
											min="0" step="0.01" valid-method="submit"
											message-id="onBoard45rate" placeholder="Enter Rate"
											ng-disabled="true">
									</div>
								</div>
							</div>

							RESTOW CHARGES (On-Board) End 

						</div> -->



						<!-- <div class="form-group"
							ng-if="reStowCostbudgetApprove.expenseCode == 'Re-Stow Cost'">
							<label class="col-md-4 control-label">Total Expense
								Amount (USD) <span style="color: red;"> *</span>
							</label>
							<div class="col-md-5">
								<input type="text" class="form-control input-sm text-right"
									id="bcAmount" name="bcAmount"
									ng-model="reStowCostbudgetApprove.bcAmount"
									form-name="reStowCostbudgetApproveAddForm"
									ng-blur="bcToTcHdrAmtCalculation(reStowCostbudgetApprove.bcAmount)"
									validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=BC Amount Should be 2 digit|required"
									step="0.01" friendly-name="BC Amount" ng-disabled="true" />
							</div>
						</div>  ng-if="reStowCostbudgetApprove.expenseCode == 'Reefer Plug in charges'"-->

						<div class="form-group">
							<label class="col-md-4 control-label">Expense Amount
								(USD) <span style="color: red;"> *</span>
							</label>
							<div class="col-md-7">
								<textarea ng-model="reStowCostbudgetApprove.bcAmount"
									id="bcAmount" name="bcAmount"
									class="form-control custom-scroll width_100 textareath"
									rows="1" maxlength="800" friendly-name="Expense Type"
									validation="required"
									form-name="reStowCostbudgetApproveAddForm"
									ng-disabled="reStowCostbudgetApprove.vesselCode != '' ">
			            </textarea>
							</div>
						</div>

						<div class="form-group">
							<label class="control-label col-md-4">Remarks (HOD)<span style="color: red;">*</span>
							</label>
							<div class="col-md-7">
								<textarea data-ng-model="reStowCostbudgetApprove.review"
									id="review" name="review"
									class="form-control custom-scroll width_100 textareath"
									rows="4" maxlength="800" friendly-name="Review">
			            </textarea>
							</div>
						</div>

					</fieldset>
				</div>

			</div>

			<div class="form-actions">
				<div class="row">
					<div class="col-md-12">
					<security:authorize access="hasRole('${form_code}_${approve}')">
									
						<button type="button" class="btn btn-success btn-m"
							ng-click="approveFirstLevel(reStowCostbudgetApprove)"
							style="background-color: blue; border-color: blue;">
							<i class="fa fa-save"></i> HOD Approve
						</button>

						<button type="button" class="btn btn-danger btn-m"
							ng-click="rejectFirstLevel(reStowCostbudgetApprove)"
							style="background-color: grey; border-color: blue;">
							<i class="fa fa-close"></i> HOD Reject
						</button>
						
					</security:authorize>
						<button class="btn btn-danger" type="reset"
							class="btn btn-success" ng-click="cancelDialog()">
							<i class="fa fa-close"></i> Close
						</button>
					</div>
				</div>
			</div>
		</form>

	</div>
</div>

