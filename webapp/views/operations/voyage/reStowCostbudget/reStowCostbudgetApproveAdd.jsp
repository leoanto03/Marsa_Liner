<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel panel-default">
			<div class="panel-body">
				<form class="form-horizontal" name="reStowCostbudgetApproveAddForm"
					role="form" novalidate>
					<div class="row">
						<div class="col-sm-12 col-md-12 col-lg-9 col-lg-offset-1">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label"> Vessel <span
										style="color: red;"> *</span>
									</label>
									<div class="col-md-5">
										<selectivity list="vesselList"
											property="reStowCostbudgetApprove.vesselCode"
											id="vessel_code" name="vessel_code"
											ng-model="reStowCostbudgetApprove.vesselCode"
											validation="required" friendly-name="Vessel Code"
											object="vesselCode"
											form-name="reStowCostbudgetApproveAddForm"></selectivity>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Voyage <span
										style="color: red;"> *</span>
									</label>
									<div class="col-md-5">
										<selectivity list="voyageList"
											property="reStowCostbudgetApprove.voyageCode"
											id="voyage_code" name="voyage_code"
											ng-model="reStowCostbudgetApprove.voyageCode"
											validation="required" friendly-name="Voyage Code"
											object="voyageCode"
											form-name="reStowCostbudgetApproveAddForm"></selectivity>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Port Code <span
										style="color: red;"> *</span>
									</label>
									<div class="col-md-5">
										<selectivity list="portList"
											property="reStowCostbudgetApprove.portCode" id="port_code"
											name="port_code" ng-model="reStowCostbudgetApprove.portCode"
											validation="required" friendly-name="Port Code"
											object="portCode" form-name="reStowCostbudgetApproveAddForm"></selectivity>
									</div>
								</div>
							<!-- 	 <div class="form-group">
									<label class="col-md-4 control-label"> Expense Type <span
										style="color: red;"> *</span>
									</label>
									<div class="col-md-5">
										<selectivity list="expenseList"
											property="reStowCostbudgetApprove.expenseCode"
											id="expense_code" name="expense_code"
											ng-model="reStowCostbudgetApprove.expenseCode"
											validation="required" friendly-name="Expense Type"
											object="expenseCode"
											form-name="reStowCostbudgetApproveAddForm"></selectivity>
									</div>
								</div>  -->
								
								<div class="form-group">  <!-- ng-show="reStowCostbudgetApprove.expenseCode == 'Re-Stow Cost'" -->
									<label class="col-md-4 control-label">Re-Stow Charges Type</label>
									<div class="col-md-5">
										<select ng-model="reStowCostbudgetApprove.chargeType"
											multiple="multiple" id="chargeTypeDropdown"
											name="changesLevel"
											ng-options="option.id as option.text for option in chargeTypeList"
											ng-disabled="!reStowCostbudgetApprove.portcodevalid">
										</select>
									</div>
								</div>
								
								<div class="col-sm-12 col-md-12 col-lg-12" ng-if="reStowCostbudgetApprove.chargeType.length > 0">
									<div class="col-sm-4 col-md-4 col-lg-4">
										<div class="form-group">
											<label class="col-md-6 control-label"> </label>
										</div>
									</div>
									<div class="col-sm-6 col-md-6 col-lg-6">
										<div class="form-group">
											<label class="col-md-4 control-label"><b>Expense Amount(USD)</b></label> 
											 <label class="col-md-4 control-label"><b>Rate</b></label>
										</div>
									</div>
								</div>

								<div class="col-sm-12 col-md-12 col-lg-12" ng-if="!reStowCostbudgetApprove.portvalidLnEn">

									<!-- RESTOW CHARGES (Via Quay) Start  -->

									<div class="col-sm-4 col-md-4 col-lg-4" ng-if="reStowCostbudgetApprove.chargeType.includes('Via Quay')">
										<div class="form-group">
											<label class="col-md-12 control-label"><b>RESTOW
													CHARGES (Via Quay) 20's</b></label>
										</div>
									</div>
									<div class="col-sm-6 col-md-6 col-lg-6" ng-if="reStowCostbudgetApprove.chargeType.includes('Via Quay')">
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
											<!-- <span style="font-weight: bold; padding: 0 10px;">X</span> -->
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES (Via Quay rate)"
													ng-model="reStowCostbudgetApprove.viaQuay20rate"
													validator="required" id="viaQuay20rateTxt"
													ng-blur="onChangeDecimal('viaQuay20rateTxt',reStowCostbudgetApprove.viaQuay20rate)"
													min="0" step="0.01" valid-method="submit"
													message-id="viaQuay20rate" placeholder="Enter Rate" ng-disabled="reStowCostbudgetApprove.istarifflistflag">
											</div>
										</div>
									</div>

									<div class="col-sm-4 col-md-4 col-lg-4" ng-if="reStowCostbudgetApprove.chargeType.includes('Via Quay')">
										<div class="form-group">
											<label class="col-md-12 control-label"><b>RESTOW
													CHARGES (Via Quay) 40's</b></label>
										</div>
									</div>

									<div class="col-sm-6 col-md-6 col-lg-6" ng-if="reStowCostbudgetApprove.chargeType.includes('Via Quay')">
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
											<!-- <span style="font-weight: bold; padding: 0 10px;">X</span> -->
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES (Via Quay rate)"
													ng-model="reStowCostbudgetApprove.viaQuay40rate"
													validator="required" id="viaQuay40rateTxt"
													ng-blur="onChangeDecimal('viaQuay40rateTxt',reStowCostbudgetApprove.viaQuay40rate)"
													min="0" step="0.01" valid-method="submit"
													message-id="viaQuay40rate" placeholder="Enter Rate" ng-disabled="reStowCostbudgetApprove.istarifflistflag">
											</div>
										</div>
									</div>

									<div class="col-sm-4 col-md-4 col-lg-4" ng-if="reStowCostbudgetApprove.chargeType.includes('Via Quay')">
										<div class="form-group">
											<label class="col-md-12 control-label"><b>RESTOW
													CHARGES (Via Quay) 45's</b></label>
										</div>
									</div>

									<div class="col-sm-6 col-md-6 col-lg-6" ng-if="reStowCostbudgetApprove.chargeType.includes('Via Quay')">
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
											<!-- <span style="font-weight: bold; padding: 0 10px;">X</span> -->
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES (Via Quay rate)"
													ng-model="reStowCostbudgetApprove.viaQuay45rate"
													validator="required" id="viaQuay45rateTxt"
													ng-blur="onChangeDecimal('viaQuay45rateTxt',reStowCostbudgetApprove.viaQuay45rate)"
													min="0" step="0.01" valid-method="submit"
													message-id="viaQuay45rate" placeholder="Enter Rate" ng-disabled="reStowCostbudgetApprove.istarifflistflag">
											</div>
										</div>
									</div>

									<!-- RESTOW CHARGES (Via Quay) End  -->

									<!-- RESTOW CHARGES (OOG) Start  -->

									<div class="col-sm-4 col-md-4 col-lg-4" ng-if="reStowCostbudgetApprove.chargeType.includes('OOG')">
										<div class="form-group">
											<label class="col-md-12 control-label"><b>RESTOW
													CHARGES (OOG) 20's</b></label>
										</div>
									</div>
									<div class="col-sm-6 col-md-6 col-lg-6" ng-if="reStowCostbudgetApprove.chargeType.includes('OOG')">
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
											<!-- <span style="font-weight: bold; padding: 0 10px;">X</span> -->
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES OOG rate)"
													ng-model="reStowCostbudgetApprove.oog20rate"
													validator="required" id="oog20rateTxt"
													ng-blur="onChangeDecimal('oog20rateTxt',reStowCostbudgetApprove.oog20rate)"
													min="0" step="0.01" valid-method="submit"
													message-id="oog20rate" placeholder="Enter Rate" ng-disabled="reStowCostbudgetApprove.istarifflistflag">
											</div>
										</div>
									</div>

									<div class="col-sm-4 col-md-4 col-lg-4" ng-if="reStowCostbudgetApprove.chargeType.includes('OOG')">
										<div class="form-group">
											<label class="col-md-12 control-label"><b>RESTOW
													CHARGES (OOG) 40's</b></label>
										</div>
									</div>

									<div class="col-sm-6 col-md-6 col-lg-6" ng-if="reStowCostbudgetApprove.chargeType.includes('OOG')">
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
											<!-- <span style="font-weight: bold; padding: 0 10px;">X</span> -->
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES OOG rate)"
													ng-model="reStowCostbudgetApprove.oog40rate"
													validator="required" id="oog40rateTxt"
													ng-blur="onChangeDecimal('oog40rateTxt',reStowCostbudgetApprove.oog40rate)"
													min="0" step="0.01" valid-method="submit"
													message-id="oog40rate" placeholder="Enter Rate" ng-disabled="reStowCostbudgetApprove.istarifflistflag">
											</div>
										</div>
									</div>

									<div class="col-sm-4 col-md-4 col-lg-4" ng-if="reStowCostbudgetApprove.chargeType.includes('OOG')">
										<div class="form-group">
											<label class="col-md-12 control-label"><b>RESTOW
													CHARGES (OOG) 45's</b></label>
										</div>
									</div>

									<div class="col-sm-6 col-md-6 col-lg-6" ng-if="reStowCostbudgetApprove.chargeType.includes('OOG')">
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
											<!-- <span style="font-weight: bold; padding: 0 10px;">X</span> -->
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES OOG rate)"
													ng-model="reStowCostbudgetApprove.oog45rate"
													validator="required" id="oog45rateTxt"
													ng-blur="onChangeDecimal('oog45rateTxt',reStowCostbudgetApprove.oog45rate)"
													min="0" step="0.01" valid-method="submit"
													message-id="oog45rate" placeholder="Enter Rate" ng-disabled="reStowCostbudgetApprove.istarifflistflag">
											</div>
										</div>
									</div>

									<!-- RESTOW CHARGES (OOG) End  -->

									<!-- RESTOW CHARGES (On-Board) Start  -->

									<div class="col-sm-4 col-md-4 col-lg-4"  ng-if="reStowCostbudgetApprove.chargeType.includes('On-Board')">
										<div class="form-group">
											<label class="col-md-12 control-label"><b>RESTOW
													CHARGES (On-Board) 20's</b></label>
										</div>
									</div>
									<div class="col-sm-6 col-md-6 col-lg-6" ng-if="reStowCostbudgetApprove.chargeType.includes('On-Board')">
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
											<!-- <span style="font-weight: bold; padding: 0 10px;">X</span> -->
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES On-Board rate)"
													ng-model="reStowCostbudgetApprove.onBoard20rate"
													validator="required" id="onBoard20rateTxt"
													ng-blur="onChangeDecimal('onBoard20rateTxt',reStowCostbudgetApprove.onBoard20rate)"
													min="0" step="0.01" valid-method="submit"
													message-id="onBoard20rate" placeholder="Enter Rate" ng-disabled="reStowCostbudgetApprove.istarifflistflag">
											</div>
										</div>
									</div>

									<div class="col-sm-4 col-md-4 col-lg-4" ng-if="reStowCostbudgetApprove.chargeType.includes('On-Board')">
										<div class="form-group">
											<label class="col-md-12 control-label"><b>RESTOW
													CHARGES (On-Board) 40's</b></label>
										</div>
									</div>

									<div class="col-sm-6 col-md-6 col-lg-6" ng-if="reStowCostbudgetApprove.chargeType.includes('On-Board')">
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
											<!-- <span style="font-weight: bold; padding: 0 10px;">X</span> -->
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES On-Board rate)"
													ng-model="reStowCostbudgetApprove.onBoard40rate"
													validator="required" id="onBoard40rateTxt"
													ng-blur="onChangeDecimal('onBoard40rateTxt',reStowCostbudgetApprove.onBoard40rate)"
													min="0" step="0.01" valid-method="submit"
													message-id="onBoard40rate" placeholder="Enter Rate" ng-disabled="reStowCostbudgetApprove.istarifflistflag">
											</div>
										</div>
									</div>

									<div class="col-sm-4 col-md-4 col-lg-4" ng-if="reStowCostbudgetApprove.chargeType.includes('On-Board')">
										<div class="form-group">
											<label class="col-md-12 control-label"><b>RESTOW
													CHARGES (On-Board) 45's</b></label>
										</div>
									</div>

									<div class="col-sm-6 col-md-6 col-lg-6" ng-if="reStowCostbudgetApprove.chargeType.includes('On-Board')">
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
											<!-- <span style="font-weight: bold; padding: 0 10px;">X</span> -->
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES On-Board rate)"
													ng-model="reStowCostbudgetApprove.onBoard45rate"
													validator="required" id="onBoard45rateTxt"
													ng-blur="onChangeDecimal('onBoard45rateTxt',reStowCostbudgetApprove.onBoard45rate)"
													min="0" step="0.01" valid-method="submit"
													message-id="onBoard45rate" placeholder="Enter Rate" ng-disabled="reStowCostbudgetApprove.istarifflistflag">
											</div>
										</div>
									</div>

									<!-- RESTOW CHARGES (On-Board) End  -->
									
									<div class="col-sm-4 col-md-4 col-lg-4" ng-if="reStowCostbudgetApprove.chargeType.includes('Reefer Plug in charges')">
										<div class="form-group">
											<label class="col-md-12 control-label"><b>Reefer Plug in charges</b></label>
										</div>
									</div>

									<div class="col-sm-6 col-md-6 col-lg-6" ng-if="reStowCostbudgetApprove.chargeType.includes('Reefer Plug in charges')">
										<div class="form-group">
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES (On-Board Expense Amount)"
													ng-model="reStowCostbudgetApprove.reeferPluginExamount"
													validator="required" id="reeferPluginExamountTxt"
													ng-blur="onChangeDecimal('reeferPluginExamountTxt',reStowCostbudgetApprove.reeferPluginExamount)"
													min="0" step="0.01" valid-method="submit"
													message-id="reeferPluginExamount" placeholder="Enter Amount">
											</div>
											<!-- <span style="font-weight: bold; padding: 0 10px;">X</span> -->
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES On-Board rate)"
													ng-model="reStowCostbudgetApprove.reeferPluginrate"
													validator="required" id="reeferPluginrateTxt"
													ng-blur="onChangeDecimal('reeferPluginrateTxt',reStowCostbudgetApprove.reeferPluginrate)"
													min="0" step="0.01" valid-method="submit"
													message-id="reeferPluginrate" placeholder="Enter Rate">
											</div>
										</div>
									</div>

								</div>
								
								<!-- ==================================Port Code Laden/Empty Design==================================- -->
								
								<div class="col-sm-12 col-md-12 col-lg-12" ng-if="reStowCostbudgetApprove.portvalidLnEn">

									<!-- RESTOW CHARGES (Via Quay) Start  -->

									<div class="col-sm-4 col-md-4 col-lg-4" ng-if="reStowCostbudgetApprove.chargeType.includes('Via Quay')">
										<div class="form-group">
											<label class="col-md-12 control-label"><b>RESTOW
													CHARGES (Via Quay - Laden) 20's</b></label>
										</div>
									</div>
									<div class="col-sm-6 col-md-6 col-lg-6" ng-if="reStowCostbudgetApprove.chargeType.includes('Via Quay')">
										<div class="form-group">
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES (Via Quay Expense Amount)"
													ng-model="reStowCostbudgetApprove.viaQuay20ExamountLaden"
													validator="required" id="viaQuay20ExamountLadenTxt"
													ng-blur="onChangeDecimal('viaQuay20ExamountLadenTxt',reStowCostbudgetApprove.viaQuay20ExamountLaden)"
													min="0" step="0.01" valid-method="submit"
													message-id="viaQuay20ExamountLaden" placeholder="Enter Amount">
											</div>
											<!-- <span style="font-weight: bold; padding: 0 10px;">X</span> -->
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES (Via Quay rate)"
													ng-model="reStowCostbudgetApprove.viaQuay20rateLaden"
													validator="required" id="viaQuay20rateLadenTxt"
													ng-blur="onChangeDecimal('viaQuay20rateLadenTxt',reStowCostbudgetApprove.viaQuay20rateLaden)"
													min="0" step="0.01" valid-method="submit"
													message-id="viaQuay20rateLaden" placeholder="Enter Rate" ng-disabled="reStowCostbudgetApprove.istarifflistflag">
											</div>
										</div>
									</div>
									
									<div class="col-sm-4 col-md-4 col-lg-4" ng-if="reStowCostbudgetApprove.chargeType.includes('Via Quay')">
										<div class="form-group">
											<label class="col-md-12 control-label"><b>RESTOW
													CHARGES (Via Quay - Empty) 20's</b></label>
										</div>
									</div>
									<div class="col-sm-6 col-md-6 col-lg-6" ng-if="reStowCostbudgetApprove.chargeType.includes('Via Quay')">
										<div class="form-group">
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES (Via Quay Expense Amount)"
													ng-model="reStowCostbudgetApprove.viaQuay20ExamountEmpty"
													validator="required" id="viaQuay20ExamountEmptyTxt"
													ng-blur="onChangeDecimal('viaQuay20ExamountEmptyTxt',reStowCostbudgetApprove.viaQuay20ExamountEmpty)"
													min="0" step="0.01" valid-method="submit"
													message-id="viaQuay20ExamountEmpty" placeholder="Enter Amount">
											</div>
											<!-- <span style="font-weight: bold; padding: 0 10px;">X</span> -->
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES (Via Quay rate)"
													ng-model="reStowCostbudgetApprove.viaQuay20rateEmpty"
													validator="required" id="viaQuay20rateEmptyTxt"
													ng-blur="onChangeDecimal('viaQuay20rateEmptyTxt',reStowCostbudgetApprove.viaQuay20rateEmpty)"
													min="0" step="0.01" valid-method="submit"
													message-id="viaQuay20rateEmpty" placeholder="Enter Rate" ng-disabled="reStowCostbudgetApprove.istarifflistflag">
											</div>
										</div>
									</div>

									<div class="col-sm-4 col-md-4 col-lg-4" ng-if="reStowCostbudgetApprove.chargeType.includes('Via Quay')">
										<div class="form-group">
											<label class="col-md-12 control-label"><b>RESTOW
													CHARGES (Via Quay - Laden) 40's</b></label>
										</div>
									</div>

									<div class="col-sm-6 col-md-6 col-lg-6" ng-if="reStowCostbudgetApprove.chargeType.includes('Via Quay')">
										<div class="form-group">
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES (Via Quay Expense Amount)"
													ng-model="reStowCostbudgetApprove.viaQuay40ExamountLaden"
													validator="required" id="viaQuay40ExamountLadenTxt"
													ng-blur="onChangeDecimal('viaQuay40ExamountLadenTxt',reStowCostbudgetApprove.viaQuay40ExamountLaden)"
													min="0" step="0.01" valid-method="submit"
													message-id="viaQuay40ExamountLaden" placeholder="Enter Amount">
											</div>
											<!-- <span style="font-weight: bold; padding: 0 10px;">X</span> -->
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES (Via Quay rate)"
													ng-model="reStowCostbudgetApprove.viaQuay40rateLaden"
													validator="required" id="viaQuay40rateLadenTxt"
													ng-blur="onChangeDecimal('viaQuay40rateLadenTxt',reStowCostbudgetApprove.viaQuay40rateLaden)"
													min="0" step="0.01" valid-method="submit"
													message-id="viaQuay40rateLaden" placeholder="Enter Rate" ng-disabled="reStowCostbudgetApprove.istarifflistflag">
											</div>
										</div>
									</div>
									
									<div class="col-sm-4 col-md-4 col-lg-4" ng-if="reStowCostbudgetApprove.chargeType.includes('Via Quay')">
										<div class="form-group">
											<label class="col-md-12 control-label"><b>RESTOW
													CHARGES (Via Quay - Empty) 40's</b></label>
										</div>
									</div>

									<div class="col-sm-6 col-md-6 col-lg-6" ng-if="reStowCostbudgetApprove.chargeType.includes('Via Quay')">
										<div class="form-group">
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES (Via Quay Expense Amount)"
													ng-model="reStowCostbudgetApprove.viaQuay40ExamountEmpty"
													validator="required" id="viaQuay40ExamountEmptyTxt"
													ng-blur="onChangeDecimal('viaQuay40ExamountEmptyTxt',reStowCostbudgetApprove.viaQuay40ExamountEmpty)"
													min="0" step="0.01" valid-method="submit"
													message-id="viaQuay40ExamountEmpty" placeholder="Enter Amount">
											</div>
											<!-- <span style="font-weight: bold; padding: 0 10px;">X</span> -->
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES (Via Quay rate)"
													ng-model="reStowCostbudgetApprove.viaQuay40rateEmpty"
													validator="required" id="viaQuay40rateEmptyTxt"
													ng-blur="onChangeDecimal('viaQuay40rateEmptyTxt',reStowCostbudgetApprove.viaQuay40rateEmpty)"
													min="0" step="0.01" valid-method="submit"
													message-id="viaQuay40rateEmpty" placeholder="Enter Rate" ng-disabled="reStowCostbudgetApprove.istarifflistflag">
											</div>
										</div>
									</div>

									<div class="col-sm-4 col-md-4 col-lg-4" ng-if="reStowCostbudgetApprove.chargeType.includes('Via Quay')">
										<div class="form-group">
											<label class="col-md-12 control-label"><b>RESTOW
													CHARGES (Via Quay - Laden) 45's</b></label>
										</div>
									</div>

									<div class="col-sm-6 col-md-6 col-lg-6" ng-if="reStowCostbudgetApprove.chargeType.includes('Via Quay')">
										<div class="form-group">
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES (Via Quay Expense Amount)"
													ng-model="reStowCostbudgetApprove.viaQuay45ExamountLaden"
													validator="required" id="viaQuay45ExamountLadenTxt"
													ng-blur="onChangeDecimal('viaQuay45ExamountLadenTxt',reStowCostbudgetApprove.viaQuay45ExamountLaden)"
													min="0" step="0.01" valid-method="submit"
													message-id="viaQuay45ExamountLaden" placeholder="Enter Amount">
											</div>
											<!-- <span style="font-weight: bold; padding: 0 10px;">X</span> -->
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES (Via Quay rate)"
													ng-model="reStowCostbudgetApprove.viaQuay45rateLaden"
													validator="required" id="viaQuay45rateLadenTxt"
													ng-blur="onChangeDecimal('viaQuay45rateLadenTxt',reStowCostbudgetApprove.viaQuay45rateLaden)"
													min="0" step="0.01" valid-method="submit"
													message-id="viaQuay45rateLaden" placeholder="Enter Rate" ng-disabled="reStowCostbudgetApprove.istarifflistflag">
											</div>
										</div>
									</div>
									
									<div class="col-sm-4 col-md-4 col-lg-4" ng-if="reStowCostbudgetApprove.chargeType.includes('Via Quay')">
										<div class="form-group">
											<label class="col-md-12 control-label"><b>RESTOW
													CHARGES (Via Quay - Empty) 45's</b></label>
										</div>
									</div>

									<div class="col-sm-6 col-md-6 col-lg-6" ng-if="reStowCostbudgetApprove.chargeType.includes('Via Quay')">
										<div class="form-group">
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES (Via Quay Expense Amount)"
													ng-model="reStowCostbudgetApprove.viaQuay45ExamountEmpty"
													validator="required" id="viaQuay45ExamountEmptyTxt"
													ng-blur="onChangeDecimal('viaQuay45ExamountEmptyTxt',reStowCostbudgetApprove.viaQuay45ExamountEmpty)"
													min="0" step="0.01" valid-method="submit"
													message-id="viaQuay45ExamountEmpty" placeholder="Enter Amount">
											</div>
											<!-- <span style="font-weight: bold; padding: 0 10px;">X</span> -->
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES (Via Quay rate)"
													ng-model="reStowCostbudgetApprove.viaQuay45rateEmpty"
													validator="required" id="viaQuay45rateEmptyTxt"
													ng-blur="onChangeDecimal('viaQuay45rateEmptyTxt',reStowCostbudgetApprove.viaQuay45rateEmpty)"
													min="0" step="0.01" valid-method="submit"
													message-id="viaQuay45rateEmpty" placeholder="Enter Rate" ng-disabled="reStowCostbudgetApprove.istarifflistflag">
											</div>
										</div>
									</div>

									<!-- RESTOW CHARGES (Via Quay) End  -->

									<!-- RESTOW CHARGES (OOG) Start  -->

									<div class="col-sm-4 col-md-4 col-lg-4" ng-if="reStowCostbudgetApprove.chargeType.includes('OOG')">
										<div class="form-group">
											<label class="col-md-12 control-label"><b>RESTOW CHARGES (OOG - Laden) 20's</b></label>
										</div>
									</div>
									<div class="col-sm-6 col-md-6 col-lg-6" ng-if="reStowCostbudgetApprove.chargeType.includes('OOG')">
										<div class="form-group">
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES (OOG Expense Amount)"
													ng-model="reStowCostbudgetApprove.oog20ExamountLaden"
													validator="required" id="oog20ExamountLadenTxt"
													ng-blur="onChangeDecimal('oog20ExamountLadenTxt',reStowCostbudgetApprove.oog20ExamountLaden)"
													min="0" step="0.01" valid-method="submit"
													message-id="oog20ExamountLaden" placeholder="Enter Amount">
											</div>
											<!-- <span style="font-weight: bold; padding: 0 10px;">X</span> -->
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES OOG rate)"
													ng-model="reStowCostbudgetApprove.oog20rateLaden"
													validator="required" id="oog20rateLadenTxt"
													ng-blur="onChangeDecimal('oog20rateLadenTxt',reStowCostbudgetApprove.oog20rateLaden)"
													min="0" step="0.01" valid-method="submit"
													message-id="oog20rateLaden" placeholder="Enter Rate" ng-disabled="reStowCostbudgetApprove.istarifflistflag">
											</div>
										</div>
									</div>
									
									<div class="col-sm-4 col-md-4 col-lg-4" ng-if="reStowCostbudgetApprove.chargeType.includes('OOG')">
										<div class="form-group">
											<label class="col-md-12 control-label"><b>RESTOW CHARGES (OOG - Empty) 20's</b></label>
										</div>
									</div>
									<div class="col-sm-6 col-md-6 col-lg-6" ng-if="reStowCostbudgetApprove.chargeType.includes('OOG')">
										<div class="form-group">
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES (OOG Expense Amount)"
													ng-model="reStowCostbudgetApprove.oog20ExamountEmpty"
													validator="required" id="oog20ExamountEmptyTxt"
													ng-blur="onChangeDecimal('oog20ExamountEmptyTxt',reStowCostbudgetApprove.oog20ExamountEmpty)"
													min="0" step="0.01" valid-method="submit"
													message-id="oog20ExamountEmpty" placeholder="Enter Amount">
											</div>
											<!-- <span style="font-weight: bold; padding: 0 10px;">X</span> -->
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES OOG rate)"
													ng-model="reStowCostbudgetApprove.oog20rateEmpty"
													validator="required" id="oog20rateEmptyTxt"
													ng-blur="onChangeDecimal('oog20rateEmptyTxt',reStowCostbudgetApprove.oog20rateEmpty)"
													min="0" step="0.01" valid-method="submit"
													message-id="oog20rateEmpty" placeholder="Enter Rate" ng-disabled="reStowCostbudgetApprove.istarifflistflag">
											</div>
										</div>
									</div>

									<div class="col-sm-4 col-md-4 col-lg-4" ng-if="reStowCostbudgetApprove.chargeType.includes('OOG')">
										<div class="form-group">
											<label class="col-md-12 control-label"><b>RESTOW CHARGES (OOG - Laden) 40's</b></label>
										</div>
									</div>

									<div class="col-sm-6 col-md-6 col-lg-6" ng-if="reStowCostbudgetApprove.chargeType.includes('OOG')">
										<div class="form-group">
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES (OOG Expense Amount)"
													ng-model="reStowCostbudgetApprove.oog40ExamountLaden"
													validator="required" id="oog40ExamountLadenTxt"
													ng-blur="onChangeDecimal('oog40ExamountLadenTxt',reStowCostbudgetApprove.oog40ExamountLaden)"
													min="0" step="0.01" valid-method="submit"
													message-id="oog40ExamountLaden" placeholder="Enter Amount">
											</div>
											<!-- <span style="font-weight: bold; padding: 0 10px;">X</span> -->
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES OOG rate)"
													ng-model="reStowCostbudgetApprove.oog40rateLaden"
													validator="required" id="oog40rateLadenTxt"
													ng-blur="onChangeDecimal('oog40rateLadenTxt',reStowCostbudgetApprove.oog40rateLaden)"
													min="0" step="0.01" valid-method="submit"
													message-id="oog40rateLaden" placeholder="Enter Rate" ng-disabled="reStowCostbudgetApprove.istarifflistflag">
											</div>
										</div>
									</div>
									
									<div class="col-sm-4 col-md-4 col-lg-4" ng-if="reStowCostbudgetApprove.chargeType.includes('OOG')">
										<div class="form-group">
											<label class="col-md-12 control-label"><b>RESTOW CHARGES (OOG - Empty) 40's</b></label>
										</div>
									</div>

									<div class="col-sm-6 col-md-6 col-lg-6" ng-if="reStowCostbudgetApprove.chargeType.includes('OOG')">
										<div class="form-group">
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES (OOG Expense Amount)"
													ng-model="reStowCostbudgetApprove.oog40ExamountEmpty"
													validator="required" id="oog40ExamountEmptyTxt"
													ng-blur="onChangeDecimal('oog40ExamountEmptyTxt',reStowCostbudgetApprove.oog40ExamountEmpty)"
													min="0" step="0.01" valid-method="submit"
													message-id="oog40ExamountEmpty" placeholder="Enter Amount">
											</div>
											<!-- <span style="font-weight: bold; padding: 0 10px;">X</span> -->
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES OOG rate)"
													ng-model="reStowCostbudgetApprove.oog40rateEmpty"
													validator="required" id="oog40rateEmptyTxt"
													ng-blur="onChangeDecimal('oog40rateEmptyTxt',reStowCostbudgetApprove.oog40rateEmpty)"
													min="0" step="0.01" valid-method="submit"
													message-id="oog40rateEmpty" placeholder="Enter Rate" ng-disabled="reStowCostbudgetApprove.istarifflistflag">
											</div>
										</div>
									</div>

									<div class="col-sm-4 col-md-4 col-lg-4" ng-if="reStowCostbudgetApprove.chargeType.includes('OOG')">
										<div class="form-group">
											<label class="col-md-12 control-label"><b>RESTOW CHARGES (OOG - Laden) 45's</b></label>
										</div>
									</div>

									<div class="col-sm-6 col-md-6 col-lg-6" ng-if="reStowCostbudgetApprove.chargeType.includes('OOG')">
										<div class="form-group">
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES (OOG Expense Amount)"
													ng-model="reStowCostbudgetApprove.oog45ExamountLaden"
													validator="required" id="oog45ExamountLadenTxt"
													ng-blur="onChangeDecimal('oog45ExamountLadenTxt',reStowCostbudgetApprove.oog45ExamountLaden)"
													min="0" step="0.01" valid-method="submit"
													message-id="oog45ExamountLaden" placeholder="Enter Amount">
											</div>
											<!-- <span style="font-weight: bold; padding: 0 10px;">X</span> -->
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES OOG rate)"
													ng-model="reStowCostbudgetApprove.oog45rateLaden"
													validator="required" id="oog45rateLadenTxt"
													ng-blur="onChangeDecimal('oog45rateLadenTxt',reStowCostbudgetApprove.oog45rateLaden)"
													min="0" step="0.01" valid-method="submit"
													message-id="oog45rateLaden" placeholder="Enter Rate" ng-disabled="reStowCostbudgetApprove.istarifflistflag">
											</div>
										</div>
									</div>
									
									<div class="col-sm-4 col-md-4 col-lg-4" ng-if="reStowCostbudgetApprove.chargeType.includes('OOG')">
										<div class="form-group">
											<label class="col-md-12 control-label"><b>RESTOW CHARGES (OOG - Empty) 45's</b></label>
										</div>
									</div>

									<div class="col-sm-6 col-md-6 col-lg-6" ng-if="reStowCostbudgetApprove.chargeType.includes('OOG')">
										<div class="form-group">
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES (OOG Expense Amount)"
													ng-model="reStowCostbudgetApprove.oog45ExamountEmpty"
													validator="required" id="oog45ExamountEmptyTxt"
													ng-blur="onChangeDecimal('oog45ExamountEmptyTxt',reStowCostbudgetApprove.oog45ExamountEmpty)"
													min="0" step="0.01" valid-method="submit"
													message-id="oog45ExamountEmpty" placeholder="Enter Amount">
											</div>
											<!-- <span style="font-weight: bold; padding: 0 10px;">X</span> -->
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES OOG rate)"
													ng-model="reStowCostbudgetApprove.oog45rateEmpty"
													validator="required" id="oog45rateEmptyTxt"
													ng-blur="onChangeDecimal('oog45rateEmptyTxt',reStowCostbudgetApprove.oog45rateEmpty)"
													min="0" step="0.01" valid-method="submit"
													message-id="oog45rateEmpty" placeholder="Enter Rate" ng-disabled="reStowCostbudgetApprove.istarifflistflag">
											</div>
										</div>
									</div>

									<!-- RESTOW CHARGES (OOG) End  -->

									<!-- RESTOW CHARGES (On-Board) Start  -->

									<div class="col-sm-4 col-md-4 col-lg-4"  ng-if="reStowCostbudgetApprove.chargeType.includes('On-Board')">
										<div class="form-group">
											<label class="col-md-12 control-label"><b>RESTOW CHARGES (On-Board - Laden) 20's</b></label>
										</div>
									</div>
									<div class="col-sm-6 col-md-6 col-lg-6" ng-if="reStowCostbudgetApprove.chargeType.includes('On-Board')">
										<div class="form-group">
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES (On-Board Expense Amount)"
													ng-model="reStowCostbudgetApprove.onBoard20ExamountLaden"
													validator="required" id="onBoard20ExamountLadenTxt"
													ng-blur="onChangeDecimal('onBoard20ExamountLadenTxt',reStowCostbudgetApprove.onBoard20ExamountLaden)"
													min="0" step="0.01" valid-method="submit"
													message-id="onBoard20ExamountLaden" placeholder="Enter Amount">
											</div>
											<!-- <span style="font-weight: bold; padding: 0 10px;">X</span> -->
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES On-Board rate)"
													ng-model="reStowCostbudgetApprove.onBoard20rateLaden"
													validator="required" id="onBoard20rateLadenTxt"
													ng-blur="onChangeDecimal('onBoard20rateLadenTxt',reStowCostbudgetApprove.onBoard20rateLaden)"
													min="0" step="0.01" valid-method="submit"
													message-id="onBoard20rateLaden" placeholder="Enter Rate" ng-disabled="reStowCostbudgetApprove.istarifflistflag">
											</div>
										</div>
									</div>
									
									<div class="col-sm-4 col-md-4 col-lg-4"  ng-if="reStowCostbudgetApprove.chargeType.includes('On-Board')">
										<div class="form-group">
											<label class="col-md-12 control-label"><b>RESTOW CHARGES (On-Board - Empty) 20's</b></label>
										</div>
									</div>
									<div class="col-sm-6 col-md-6 col-lg-6" ng-if="reStowCostbudgetApprove.chargeType.includes('On-Board')">
										<div class="form-group">
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES (On-Board Expense Amount)"
													ng-model="reStowCostbudgetApprove.onBoard20ExamountEmpty"
													validator="required" id="onBoard20ExamountEmptyTxt"
													ng-blur="onChangeDecimal('onBoard20ExamountEmptyTxt',reStowCostbudgetApprove.onBoard20ExamountEmpty)"
													min="0" step="0.01" valid-method="submit"
													message-id="onBoard20ExamountEmpty" placeholder="Enter Amount">
											</div>
											<!-- <span style="font-weight: bold; padding: 0 10px;">X</span> -->
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES On-Board rate)"
													ng-model="reStowCostbudgetApprove.onBoard20rateEmpty"
													validator="required" id="onBoard20rateEmptyTxt"
													ng-blur="onChangeDecimal('onBoard20rateEmptyTxt',reStowCostbudgetApprove.onBoard20rateEmpty)"
													min="0" step="0.01" valid-method="submit"
													message-id="onBoard20rateEmpty" placeholder="Enter Rate" ng-disabled="reStowCostbudgetApprove.istarifflistflag">
											</div>
										</div>
									</div>

									<div class="col-sm-4 col-md-4 col-lg-4" ng-if="reStowCostbudgetApprove.chargeType.includes('On-Board')">
										<div class="form-group">
											<label class="col-md-12 control-label"><b>RESTOW CHARGES (On-Board - Laden) 40's</b></label>
										</div>
									</div>

									<div class="col-sm-6 col-md-6 col-lg-6" ng-if="reStowCostbudgetApprove.chargeType.includes('On-Board')">
										<div class="form-group">
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES (On-Board Expense Amount)"
													ng-model="reStowCostbudgetApprove.onBoard40ExamountLaden"
													validator="required" id="onBoard40ExamountLadenTxt"
													ng-blur="onChangeDecimal('onBoard40ExamountLadenTxt',reStowCostbudgetApprove.onBoard40ExamountLaden)"
													min="0" step="0.01" valid-method="submit"
													message-id="onBoard40ExamountLaden" placeholder="Enter Amount">
											</div>
											<!-- <span style="font-weight: bold; padding: 0 10px;">X</span> -->
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES On-Board rate)"
													ng-model="reStowCostbudgetApprove.onBoard40rateLaden"
													validator="required" id="onBoard40rateLadenTxt"
													ng-blur="onChangeDecimal('onBoard40rateLadenTxt',reStowCostbudgetApprove.onBoard40rateLaden)"
													min="0" step="0.01" valid-method="submit"
													message-id="onBoard40rateLaden" placeholder="Enter Rate" ng-disabled="reStowCostbudgetApprove.istarifflistflag">
											</div>
										</div>
									</div>
									
									<div class="col-sm-4 col-md-4 col-lg-4" ng-if="reStowCostbudgetApprove.chargeType.includes('On-Board')">
										<div class="form-group">
											<label class="col-md-12 control-label"><b>RESTOW CHARGES (On-Board - Empty) 40's</b></label>
										</div>
									</div>

									<div class="col-sm-6 col-md-6 col-lg-6" ng-if="reStowCostbudgetApprove.chargeType.includes('On-Board')">
										<div class="form-group">
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES (On-Board Expense Amount)"
													ng-model="reStowCostbudgetApprove.onBoard40ExamountEmpty"
													validator="required" id="onBoard40ExamountEmptyTxt"
													ng-blur="onChangeDecimal('onBoard40ExamountEmptyTxt',reStowCostbudgetApprove.onBoard40ExamountEmpty)"
													min="0" step="0.01" valid-method="submit"
													message-id="onBoard40ExamountEmpty" placeholder="Enter Amount">
											</div>
											<!-- <span style="font-weight: bold; padding: 0 10px;">X</span> -->
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES On-Board rate)"
													ng-model="reStowCostbudgetApprove.onBoard40rateEmpty"
													validator="required" id="onBoard40rateEmptyTxt"
													ng-blur="onChangeDecimal('onBoard40rateEmptyTxt',reStowCostbudgetApprove.onBoard40rateEmpty)"
													min="0" step="0.01" valid-method="submit"
													message-id="onBoard40rateEmpty" placeholder="Enter Rate" ng-disabled="reStowCostbudgetApprove.istarifflistflag">
											</div>
										</div>
									</div>

									<div class="col-sm-4 col-md-4 col-lg-4" ng-if="reStowCostbudgetApprove.chargeType.includes('On-Board')">
										<div class="form-group">
											<label class="col-md-12 control-label"><b>RESTOW CHARGES (On-Board - Laden) 45's</b></label>
										</div>
									</div>

									<div class="col-sm-6 col-md-6 col-lg-6" ng-if="reStowCostbudgetApprove.chargeType.includes('On-Board')">
										<div class="form-group">
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES (On-Board Expense Amount)"
													ng-model="reStowCostbudgetApprove.onBoard45ExamountLaden"
													validator="required" id="onBoard45ExamountTxt"
													ng-blur="onChangeDecimal('onBoard45ExamountTxt',reStowCostbudgetApprove.onBoard45ExamountLaden)"
													min="0" step="0.01" valid-method="submit"
													message-id="onBoard45ExamountLaden" placeholder="Enter Amount">
											</div>
											<!-- <span style="font-weight: bold; padding: 0 10px;">X</span> -->
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES On-Board rate)"
													ng-model="reStowCostbudgetApprove.onBoard45rateLaden"
													validator="required" id="onBoard45rateLadenTxt"
													ng-blur="onChangeDecimal('onBoard45rateLadenTxt',reStowCostbudgetApprove.onBoard45rateLaden)"
													min="0" step="0.01" valid-method="submit"
													message-id="onBoard45rateLaden" placeholder="Enter Rate" ng-disabled="reStowCostbudgetApprove.istarifflistflag">
											</div>
										</div>
									</div>
									
									<div class="col-sm-4 col-md-4 col-lg-4" ng-if="reStowCostbudgetApprove.chargeType.includes('On-Board')">
										<div class="form-group">
											<label class="col-md-12 control-label"><b>RESTOW CHARGES (On-Board - Empty) 45's</b></label>
										</div>
									</div>

									<div class="col-sm-6 col-md-6 col-lg-6" ng-if="reStowCostbudgetApprove.chargeType.includes('On-Board')">
										<div class="form-group">
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES (On-Board Expense Amount)"
													ng-model="reStowCostbudgetApprove.onBoard45ExamountEmpty"
													validator="required" id="onBoard45ExamountEmptyTxt"
													ng-blur="onChangeDecimal('onBoard45ExamountEmptyTxt',reStowCostbudgetApprove.onBoard45ExamountEmpty)"
													min="0" step="0.01" valid-method="submit"
													message-id="onBoard45ExamountEmpty" placeholder="Enter Amount">
											</div>
											<!-- <span style="font-weight: bold; padding: 0 10px;">X</span> -->
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES On-Board rate)"
													ng-model="reStowCostbudgetApprove.onBoard45rateEmpty"
													validator="required" id="onBoard45rateEmptyTxt"
													ng-blur="onChangeDecimal('onBoard45rateEmptyTxt',reStowCostbudgetApprove.onBoard45rateEmpty)"
													min="0" step="0.01" valid-method="submit"
													message-id="onBoard45rateEmpty" placeholder="Enter Rate" ng-disabled="reStowCostbudgetApprove.istarifflistflag">
											</div>
										</div>
									</div>

									<!-- RESTOW CHARGES (On-Board) End  -->
									
									<div class="col-sm-4 col-md-4 col-lg-4" ng-if="reStowCostbudgetApprove.chargeType.includes('Reefer Plug in charges')">
										<div class="form-group">
											<label class="col-md-12 control-label"><b>Reefer Plug in charges</b></label>
										</div>
									</div>

									<div class="col-sm-6 col-md-6 col-lg-6" ng-if="reStowCostbudgetApprove.chargeType.includes('Reefer Plug in charges')">
										<div class="form-group">
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES (On-Board Expense Amount)"
													ng-model="reStowCostbudgetApprove.reeferPluginExamount"
													validator="required" id="reeferPluginExamountTxt"
													ng-blur="onChangeDecimal('reeferPluginExamountTxt',reStowCostbudgetApprove.reeferPluginExamount)"
													min="0" step="0.01" valid-method="submit"
													message-id="reeferPluginExamount" placeholder="Enter Amount">
											</div>
											<!-- <span style="font-weight: bold; padding: 0 10px;">X</span> -->
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES On-Board rate)"
													ng-model="reStowCostbudgetApprove.reeferPluginrate"
													validator="required" id="reeferPluginrateTxt"
													ng-blur="onChangeDecimal('reeferPluginrateTxt',reStowCostbudgetApprove.reeferPluginrate)"
													min="0" step="0.01" valid-method="submit"
													message-id="reeferPluginrate" placeholder="Enter Rate">
											</div>
										</div>
									</div>

								</div>
								
								<div class="form-group" ng-if="reStowCostbudgetApprove.chargeType.length > 0 && reStowCostbudgetApprove.gstcheckflag">
									<label class="col-md-4 control-label">Expense Amount (USD) <span style="color: red;"> *</span>
									</label>
									<div class="col-md-5">
										<input type="text" class="form-control input-sm text-right"
											id="bcAmountEx" name="bcAmountEx"
											ng-model="reStowCostbudgetApprove.bcAmountEx"
											form-name="reStowCostbudgetApproveAddForm"
											ng-blur="bcToTcHdrAmtCalculation(reStowCostbudgetApprove.bcAmountEx)"
											validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=BC Amount Should be 2 digit|required"
											step="0.01" friendly-name="BC Amount EX" ng-disabled="true"/>
									</div>
								</div>
								
								<div class="col-sm-12 col-md-12 col-lg-12" ng-if="reStowCostbudgetApprove.chargeType.length > 0">
									<div class="col-sm-4 col-md-4 col-lg-4">
										<div class="form-group">
											<label class="col-md-12 control-label"><input type="checkbox"
												ng-model="reStowCostbudgetApprove.gstcheckflag" ng-click="onChangeremoveGST(reStowCostbudgetApprove.gstPercentageExamount)" ><b> GST</b></label>
										</div>
									</div>
									<div class="col-sm-6 col-md-6 col-lg-6" >
										<div class="form-group" ng-if="reStowCostbudgetApprove.gstcheckflag">
											<label class="col-md-4 control-label"><b>GST Percentage(eg., 10%)</b></label> 
											 <label class="col-md-4 control-label"><b>GST Amount</b></label>
										</div>
									</div>
								</div>
								
								<div class="col-sm-12 col-md-12 col-lg-12">
									<div class="col-sm-4 col-md-4 col-lg-4">
										<div class="form-group">
											<label class="col-md-12 control-label"></label>
										</div>
									</div>
										<div class="col-sm-6 col-md-6 col-lg-6"  ng-if="reStowCostbudgetApprove.gstcheckflag">
										<div class="form-group">
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES (On-Board Expense Amount)"
													ng-model="reStowCostbudgetApprove.gstPercentage"
													validator="required" id="gstPercentageTxt"
													ng-blur="onChangeDecimal('reeferPluginExamountTxt',reStowCostbudgetApprove.gstPercentage)"
													min="0" step="0.01" valid-method="submit"
													message-id="gstPercentage" placeholder="Enter GST Percentage">
											</div>
											<!-- <span style="font-weight: bold; padding: 0 10px;">X</span> -->
											<div class="col-md-5 control-label">
												<input type="number" class="form-control input-sm"
													name="RESTOW CHARGES On-Board rate)"
													ng-model="reStowCostbudgetApprove.gstPercentageExamount"
													validator="required" id="gstPercentageExamountTxt"
													ng-blur="onChangeDecimal('gstPercentageExamountTxt',reStowCostbudgetApprove.gstPercentageExamount)"
													min="0" step="0.01" valid-method="submit"
													message-id="gstPercentageExamount" placeholder="Enter Rate" ng-disabled="true">
											</div>
										</div>
									</div>
								</div>
								
								
								<div class="form-group" ng-if="reStowCostbudgetApprove.chargeType.length > 0">
									<label class="col-md-4 control-label" ng-if="reStowCostbudgetApprove.gstcheckflag">Total (Expense Amount (USD) + GST Amount)<span style="color: red;"> *</span></label>
									<label class="col-md-4 control-label" ng-if="!reStowCostbudgetApprove.gstcheckflag">Total Expense Amount (USD)<span style="color: red;"> *</span></label>
									<div class="col-md-5">
										<input type="text" class="form-control input-sm text-right"
											id="bcAmount" name="bcAmount"
											ng-model="reStowCostbudgetApprove.bcAmount"
											form-name="reStowCostbudgetApproveAddForm"
											ng-blur="bcToTcHdrAmtCalculation(reStowCostbudgetApprove.bcAmount)"
											validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=BC Amount Should be 2 digit|required"
											step="0.01" friendly-name="BC Amount" ng-disabled="true"/>
									</div>
								</div>
								
							<!-- 	<div class="form-group" ng-if="reStowCostbudgetApprove.chargeType.includes('Reefer Plug in charges')">
									<label class="col-md-4 control-label">Expense Amount (USD) <span style="color: red;"> *</span>
									</label>
									<div class="col-md-5">
										<input type="text" class="form-control input-sm text-right"
											id="bcAmount" name="bcAmount"
											ng-model="reStowCostbudgetApprove.bcAmount"
											form-name="reStowCostbudgetApproveAddForm"
											ng-blur="bcToTcHdrAmtCalculation(reStowCostbudgetApprove.bcAmount)"
											validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=BC Amount Should be 2 digit|required"
											step="0.01" friendly-name="BC Amount"/>
									</div>

								</div> -->
								
								<div class="col-sm-12 col-md-12 col-lg-12">
									<div class="col-sm-4 col-md-4 col-lg-4" style="margin-left: 120px;">
										<div class="form-group">
											<label class="col-md-12 control-label"><input type="checkbox" ng-model="reStowCostbudgetApprove.comOptcheckflag" ng-change="onlyOneSelected('comOptcheckflag')" ng-disabled="isAnySelected && !reStowCostbudgetApprove.comOptcheckflag" ><b> Commercial Optimization </b></label>
										</div>
									</div>
									<div class="col-sm-4 col-md-4 col-lg-4" style="margin-right: -210px;">
										<div class="form-group">
											<label class="col-md-6 control-label"><input type="checkbox" ng-model="reStowCostbudgetApprove.stabReqcheckflag" ng-change="onlyOneSelected('stabReqcheckflag')" ng-disabled="isAnySelected && !reStowCostbudgetApprove.stabReqcheckflag"><b> Stability requirement </b></label>
										</div>
									</div>
									
									<div class="col-sm-4 col-md-4 col-lg-4">
										<div class="form-group">
											<label class="col-md-6 control-label"><input type="checkbox" ng-model="reStowCostbudgetApprove.planMischeckflag" ng-change="onlyOneSelected('planMischeckflag')" ng-disabled="isAnySelected && !reStowCostbudgetApprove.planMischeckflag"><b> Planner mistake / Others </b></label>
										</div>
									</div>
								</div>

								<div class="form-group" ng-if="reStowCostbudgetApprove.comOptcheckflag">
									<label class="control-label col-md-4">Commercial Optimization Remarks <span style="color: red;">*</span>
									</label>
									<div class="col-md-7">
										<textarea data-ng-model="reStowCostbudgetApprove.comOptremarks"
											id="comOptremarks" name="comOptremarks" validation="required"
											class="form-control custom-scroll width_70 textareath"
											rows="4" maxlength="800" friendly-name="ComOptremarks">
			           					 </textarea>
									</div>
								</div>
								
								<div class="form-group" ng-if="reStowCostbudgetApprove.stabReqcheckflag">
									<label class="control-label col-md-4">Stability requirement Remarks <span style="color: red;">*</span>
									</label>
									<div class="col-md-7">
										<textarea data-ng-model="reStowCostbudgetApprove.stabReqremarks"
											id="stabReqremarks" name="stabReqremarks" validation="required"
											class="form-control custom-scroll width_70 textareath"
											rows="4" maxlength="800" friendly-name="stabReqremarks">
			           					 </textarea>
									</div>
								</div>
								
								<div class="form-group" ng-if="reStowCostbudgetApprove.planMischeckflag">
									<label class="control-label col-md-4">Planner mistake / Others Remarks <span style="color: red;">*</span>
									</label>
									<div class="col-md-7">
										<textarea data-ng-model="reStowCostbudgetApprove.planMisremarks"
											id="planMisremarks" name="planMisremarks" validation="required"
											class="form-control custom-scroll width_70 textareath"
											rows="4" maxlength="800" friendly-name="planMisremarks">
			           					 </textarea>
									</div>
								</div>

								<div class="form-group">
									<label class="col-md-4 control-label"> File Upload <span
										style="color: red;"> *</span>
									</label>
									<div class="col-md-5">
										<div class="input-group">
											<input type="file" class="form-control btn-primary"
												name="excelfile" ng-model="excelfile"
												onchange="angular.element(this).scope().uploadFile(this)" />
											<span class="input-group-btn ">
												<button class="btn btn-info input-sm" type="button"
													ng-disabled="reStowCostbudgetApprove.addblock"
													ng-click="adduploadfiles()" data-toggle="tooltip"
													title="Add File">
													<i class="fa fa-plus"></i>
												</button>
											</span>
										</div>
									</div>
								</div>
								<div class="form-group">
								<label class="col-md-4 control-label"> </label>
									<div class="col-md-5">
										<div class=""
											ng-repeat="(tIndex, filelist) in reStowCostbudgetApprove.files">
											<a id="tbnewExport{{tIndex}}" style="display: none"
												href="{{filelist.filepath}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a>
											<div ng-if="filelist.invoiceno!=''"
												style="padding-left: 368px;">
												{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
													style="color: green">{{filelist.filename}}</a>
											</div>

											<div
												style="padding-left: 6px;">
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
							</fieldset>
						</div>
					</div>
					<br>
					<div class="form-actions">
						<div class="row">
							<div class="col-md-12">
								<button class="btn btn-success" type="submit"
									data-ng-click="validate(reStowCostbudgetApproveAddForm, reStowCostbudgetApprove, miscellaneousApproveValidateData)">
									<i class="fa fa-save"></i> Save
								</button>
								<button class="btn btn-danger" ng-click="cancel()" type="button">
									<i class="fa fa-close"></i> Cancel
								</button>
								<button class="btn btn-info" type="button" ng-click="reset()">
									<i class="fa fa-undo"></i> Reset
								</button>
							</div>
						</div>
					</div>
				</form>
			</div>
		</div>
	</div>
</div>