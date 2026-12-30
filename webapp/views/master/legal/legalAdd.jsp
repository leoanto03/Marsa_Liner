<style>
.ui-select-bootstrap .pull-left {
	float: left !important;
}


/* Disabled states */
/* input[disabled],
selectivity[disabled] {
  opacity: 0.6;
  cursor: not-allowed;
} */

/* Responsive layout */
@media (max-width: 768px) {
  .cust-content {
    width: 90%;
    padding: 20px;
  }

  .cust-sub-content {
    flex-direction: column;
    align-items: flex-start;
    padding: 15px;
  }

  .ccc-1, .ccc-2, .ccc-3, .ccc-4 {
    flex: none;
    width: 100%;
  }

  .ccc-3, .ccc-4 {
    margin-top: 8px;
  }
}
.book-widget-row {
	width:75vw;
	margin: auto;
}
.cust-tabs {
	display: flex;
	gap: 10px;
	
}
.cust-tab {
	background-color: #2e6da4;
	border-radius: 10px;
	color: white;
	padding: 10px 15px;
	font-weight: bold;
	display: flex;
	justify-content: space-between;
}

.active-tab {
	background-color: #3a7bd5
}

.cust-button {
	background: #3a7bd5 !important;
	color:white !important;
	padding: 10px 15px;
	border-radius: 10px;
	border: none;
}


</style>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
	<div class="breadcrumb-wrapper ng-scope">
		<div class="panel panel-default panel-default-form ">
			<%@include file="/views/layout/panel-header-form.jsp"%>
			<div class="panel-body">
				<form name="legalAgreementForm" class="form-horizontal" novalidate>
					<div class="row book-widget-row">
						<div class="col-sm-12 col-sm-12 col-sm-12">
							<fieldset>
							<div class="form-group">
								<!-- Point 1: BL No. label removed per change request 2026-05-08 -->
								<label class="col-md-6 control-label text-left">Vessel<span style="color: red">*</span></label>
								<label class="col-md-6 control-label text-left">Voyage<span style="color: red">*</span></label>
							</div>
							</fieldset>
						</div>

						<div class="col-sm-12 col-sm-12 col-sm-12">
							<fieldset>
								<div class="form-group">
									<!-- Point 1: BL No. selectivity removed per change request 2026-05-08.
									     The legal.blNo model is still preserved so URL-driven flows from detention charges keep working. -->

									<div class="col-md-6">
										<selectivity list="vesselList" ng-model="legal.vessel"
											property="legal.vessel" id="vessel" name="vessel" disabled="isEdit"
											form-name="legalAgreementForm" friendly-name="vessel"></selectivity>
									</div>

									<div class="col-md-6">
										<selectivity list="voyageList" ng-model="legal.voyage"
											property="legal.voyage" id="voyage" name="voyage" disabled="isEdit"
											form-name="legalAgreementForm" friendly-name="voyage"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>
						
						
						
						<!-- second row bro kuu kuu coolie alaela bulae la alaela bulae la lae -->
						<div class="col-sm-12 col-sm-12 col-sm-12">
							<fieldset>
							<div class="form-group">
								<label class="col-md-6 control-label text-left">Claim Type<span style="color: red">*</span></label>
								<!-- Point 3: POL renamed to Port; POD label commented out per change request 2026-05-08 -->
								<label class="col-md-6 control-label text-left">Port<span style="color: red">*</span></label>
								<!-- <label class="col-md-4 control-label text-left">POD<span style="color: red">*</span></label> -->
							</div>
							</fieldset>
						</div>


						<div class="col-sm-12 col-sm-12 col-sm-12">
							<fieldset>
								<div class="form-group">
									<div class="col-md-6">
										<selectivity list="claimTypeList" ng-model="legal.claimType"
											property="legal.claimType" id="claimType" name="claimType" disabled="isEdit"
											form-name="legalAgreementForm" friendly-name="claimType">
										</selectivity>
									</div>

									<!-- Point 2: POL/Port made selectable in Add mode (was disabled="true") -->
									<div class="col-md-6">
										<selectivity list="portList" ng-model="legal.pol"
											property="legal.pol" id="pol" name="pol" disabled="isEdit"
											form-name="legalAgreementForm" friendly-name="pol"></selectivity>
									</div>

									<!-- Point 3: POD field commented out per change request 2026-05-08
									<div class="col-md-4">
										<selectivity list="portList" ng-model="legal.pod"
											property="legal.pod" id="pod" name="pod" disabled="true"
											form-name="legalAgreementForm" friendly-name="pod"></selectivity>
									</div>
									-->
								</div>
							</fieldset>
						</div>
						
						
						
						
						<!-- third row bro.. kuu kuu coolie alaela bulae la alaela bulae la lae -->
						<div class="col-sm-12 col-sm-12 col-sm-12">
							<fieldset>
							<div class="form-group">
								<!-- Point 5: Consignee renamed to Customer; Shipper + Booking Party labels commented out per change request 2026-05-08 -->
								<label class="col-md-12 control-label text-left">Customer<span style="color: red">*</span></label>
								<!-- <label class="col-md-4 control-label text-left">Shipper<span style="color: red">*</span></label> -->
								<!-- <label class="col-md-4 control-label text-left">Booking Party<span style="color: red">*</span></label> -->
							</div>
							</fieldset>
						</div>


						<div class="col-sm-12 col-sm-12 col-sm-12">
							<fieldset>
								<div class="form-group">
									<!-- Point 2: Customer (consigneeId) made selectable in Add mode (was disabled="true") -->
									<div class="col-md-12">
										<selectivity list="consigneeList" ng-model="legal.consigneeId"
											property="legal.consigneeId" id="consigneeId" name="consigneeId" disabled="isEdit"
											form-name="legalAgreementForm" friendly-name="consigneeId"></selectivity>
									</div>

									<!-- Point 5: Shipper field commented out per change request 2026-05-08
									<div class="col-md-4">
										<input type="text"
											class="form-control input-sm text-left" name="shipperName"
											property="legal.shipperName" id="shipperName" ng-disabled="true"
											ng-model="legal.shipperName" ng-disabled="true"
											friendly-name="shipperName"/>
									</div>
									-->

									<!-- Point 5: Booking Party field commented out per change request 2026-05-08
									<div class="col-md-4">
										<selectivity list="customerList" ng-model="legal.bookingParty"
											property="legal.bookingParty" id="bookingParty" name="bookingParty"  disabled="true"
											form-name="legalAgreementForm" friendly-name="bookingParty"></selectivity>
									</div>
									-->
								</div>
							</fieldset>
						</div>
						
						
						
						
						
						<!-- third row bro.. kuu kuu coolie alaela bulae la alaela bulae la lae -->
						<div class="col-sm-12 col-sm-12 col-sm-12">
							<fieldset>
							<div class="form-group">
								<label class="col-md-6 control-label text-left">Notify Party</label>
								<!-- Point 6: POL Agent label commented out; POD Agent renamed to Destination Port Agent per change request 2026-05-08 -->
								<!-- <label class="col-md-4 control-label text-left">POL Agent<span style="color: red">*</span></label> -->
								<label class="col-md-6 control-label text-left">Destination Port Agent<span style="color: red">*</span></label>
							</div>
							</fieldset>
						</div>


						<div class="col-sm-12 col-sm-12 col-sm-12">
							<fieldset>
								<div class="form-group">
									<!-- Point 2: Notify Party made selectable in Add mode (was ng-disabled="true") -->
									<div class="col-md-6">
										<input type="text"
											class="form-control input-sm text-left" name="notifyParty"
											property="legal.notifyParty" id="notifyParty"
											ng-model="legal.notifyParty" ng-disabled="isEdit"
											friendly-name="notifyParty"/>
									</div>

									<!-- Point 6: POL Agent field commented out per change request 2026-05-08
									<div class="col-md-4">
										<selectivity list="agentList" ng-model="legal.polAgent"
											property="legal.polAgent" id="polAgent" name="polAgent"  disabled="true"
											form-name="legalAgreementForm" friendly-name="polAgent"></selectivity>
									</div>
									-->

									<!-- Point 2: POD Agent (Destination Port Agent) made selectable in Add mode (was disabled="true") -->
									<div class="col-md-6">
										<selectivity list="agentList" ng-model="legal.podAgent"
											property="legal.podAgent" id="podAgent" name="podAgent" disabled="isEdit"
											form-name="legalAgreementForm" friendly-name="podAgent"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>
						
						
						
						
						<!-- Item 10 (Option A, 2026-05-08): Insurance Policy selector.
						     Picking a policy + a Claim Type pulls the matching deductible from
						     insurance_master_dtl (USD), then × exchange rate gives the LC value. -->
						<div class="col-sm-12 col-sm-12 col-sm-12">
							<fieldset>
								<div class="form-group">
									<label class="col-md-12 control-label text-left">Insurance Policy<span style="color: red">*</span></label>
								</div>
								<div class="form-group">
									<div class="col-md-12">
										<selectivity list="insurancePolicyList" ng-model="legal.insurancePolicyNo"
											property="legal.insurancePolicyNo" id="insurancePolicyNo" name="insurancePolicyNo" disabled="isEdit"
											form-name="legalAgreementForm" friendly-name="insurancePolicyNo"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>

						<!-- fourth row bro.. kuu kuu coolie alaela bulae la alaela bulae la lae -->
						<div class="col-sm-12 col-sm-12 col-sm-12">
							<fieldset>
							<div class="form-group">
								<label class="col-md-3 control-label text-left">Currency<span style="color: red">*</span></label>
								<label class="col-md-3 control-label text-left">Exchange Rate<span style="color: red">*</span></label>
								<label class="col-md-3 control-label text-left">Policy Deductable Amount<span style="color: red">*</span></label>
								<label class="col-md-3 control-label text-left">Policy Deductable Amount (USD)<span style="color: red">*</span></label>
							</div>
							</fieldset>
						</div>
						
						
						<div class="col-sm-12 col-sm-12 col-sm-12">
							<fieldset>
								<div class="form-group">
									<div class="col-md-3">

										<selectivity list="currencyList" ng-model="legal.currency"
											property="legal.currency" id="currency" name="currency" disabled="isEdit"
											form-name="legalAgreementForm" friendly-name="currency"></selectivity>

									</div>

									<div class="col-md-3">

										<input type="number"
											class="form-control input-sm text-left" name="exchangeRate"
											property="legal.exchangeRate" id="exchangeRate" disabled="isEdit"
											ng-model="legal.exchangeRate"
											friendly-name="exchangeRate"/>

									</div>

									<div class="col-md-3">
										<input type="number"
											class="form-control input-sm text-left" name="policyDeductableAmount"
											property="legal.policyDeductableAmount" id="policyDeductableAmount"
											ng-model="legal.policyDeductableAmount"  ng-disabled="true"
											friendly-name="policyDeductableAmount"/>
									</div>

									<div class="col-md-3">
										<input type="number"
											class="form-control input-sm text-left" name="policyDeductableAmountBcAmount"
											property="legal.policyDeductableAmountBcAmount" id="policyDeductableAmountBcAmount"
											ng-model="legal.policyDeductableAmountBcAmount"  ng-disabled="true"
											friendly-name="policyDeductableAmountBcAmount"/>
									</div>
								</div>
							</fieldset>
						</div>
						
						
						<!-- Item 11: "Not Applicable" banner shown when deductible > claim value -->
						<div class="col-sm-12 col-md-12 col-lg-12" ng-if="legal.notApplicable">
							<div class="alert alert-warning" style="margin-top:8px; margin-bottom:8px;">
								<i class="fa fa-exclamation-triangle"></i>
								<strong>Not Applicable:</strong>
								Policy Deductible Amount ({{legal.policyDeductableAmount}}) is greater than Claimed Value ({{legal.claimedAmount}}).
								The insurer will not pay; full cost is borne by the company. Expected Pay Out has been set to 0.
							</div>
						</div>

						<!-- 6th line -->
						<div class="col-sm-12 col-sm-12 col-sm-12">
							<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label text-left">Claimed value<span style="color: red">*</span></label>
								<label class="col-md-4 control-label text-left">Claimed Value (USD)<span style="color: red">*</span></label>
								<label class="col-md-4 control-label text-left">Expected Pay Out<span style="color: red">*</span></label>
							</div>
							</fieldset>
						</div>
						
						<div class="col-sm-12 col-sm-12 col-sm-12">
							<fieldset>
								<div class="form-group">
									
									
									<div class="col-md-4">
										<input type="number"
											class="form-control input-sm text-left" name="claimedAmount"
											property="legal.claimedAmount" id="claimedAmount"
											ng-model="legal.claimedAmount" ng-change="changeUsdAmount()"
											friendly-name="claimedAmount"/>
									</div>
									
									<div class="col-md-4">
										<input type="number"
											class="form-control input-sm text-left" name="claimedAmountUsd"
											property="legal.claimedAmountUsd" id="claimedAmountUsd"
											ng-model="legal.claimedAmountUsd" ng-change="changeLcAmount()"
											friendly-name="claimedAmountUsd"/>
									</div>
									
									<div class="col-md-4">
										<input type="number"
											class="form-control input-sm text-left" name="expectedPayOut"
											property="legal.expectedPayOut" id="expectedPayOut"
											ng-model="legal.expectedPayOut" 
											friendly-name="expectedPayOut"/>
									</div>
								</div>
							</fieldset>
						</div>
						<!-- 6th line -->
						<!-- Describe Damage / Situation removed per change request 2026-05-08 (covered by Proximate Cause) -->



						<!-- fifth row bro.. kuu kuu coolie alaela bulae la alaela bulae la lae -->
						<div class="col-sm-12 col-sm-12 col-sm-12">
							<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label text-left">Incident Date<span style="color: red">*</span></label>
								<label class="col-md-4 control-label text-left">Legal Stage<span style="color: red">*</span></label>
								<label class="col-md-4 control-label text-left"></label>
							</div>
							</fieldset>
						</div>
						
						
						<div class="col-sm-12 col-sm-12 col-sm-12">
							<fieldset>
								<div class="form-group">
									<div class="col-md-4">
										<ng-bs3-datepicker name="incidentDate" 
				                            data-ng-model="legal.incidentDate"  
				                            property="legal.incidentDate"  
				                            date-format="DD/MM/YYYY"  ng-disabled="isEdit"
				                            id="incidentDate">
				                        </ng-bs3-datepicker>
										
										
									</div>
									
									<div class="col-md-4">
										<selectivity list="legalStageList" ng-model="legal.legalStage"
											property="legal.legalStage" id="legalStage" name="legalStage"
											form-name="legalAgreementForm" friendly-name="legalStage"></selectivity>
									</div>

									<div class="col-md-4">

									</div>
								</div>
							</fieldset>
						</div>

						<!-- Item D (2026-05-08): Request to Close workflow.
						     Payout field + receipt-doc reminder + approver dropdown.
						     Visible only when the user picks the "Request to Close" stage. -->
						<div class="col-sm-12 col-sm-12 col-sm-12" ng-show="legal.legalStage == requestToCloseCode">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label text-left">Payout (received) <span style="color: red">*</span></label>
									<label class="col-md-4 control-label text-left">Send for Approval to <span style="color: red">*</span></label>
									<label class="col-md-4 control-label text-left">Receipt Document</label>
								</div>
								<div class="form-group">
									<div class="col-md-4">
										<input type="number"
											class="form-control input-sm text-left" name="payout"
											ng-model="legal.payout"
											friendly-name="payout"/>
									</div>
									<div class="col-md-4">
										<selectivity list="employeeList" ng-model="legal.approverId"
											property="legal.approverId" id="approverId" name="approverId"
											form-name="legalAgreementForm" friendly-name="approverId"></selectivity>
									</div>
									<div class="col-md-4">
										<div class="alert alert-info" style="margin-top:0; margin-bottom:0; padding:8px 12px;">
											<i class="fa fa-info-circle"></i>
											Use the <strong>Documents</strong> tab to upload the transfer slip / credit note before saving.
										</div>
									</div>
								</div>
								<div class="form-group" ng-if="legal.payoutDocPath">
									<label class="col-md-4 control-label text-left">Uploaded Receipt</label>
									<div class="col-md-8">
										<a href="filePath/{{legal.payoutDocPath}}" target="_blank">{{legal.payoutDocPath}}</a>
									</div>
								</div>
							</fieldset>
						</div>

						<!-- Approval status banner (always visible if there is one) -->
						<div class="col-sm-12 col-md-12 col-lg-12" ng-if="legal.approvalStatus">
							<div class="alert" ng-class="{
									'alert-warning':  legal.approvalStatus == 'PENDING',
									'alert-success':  legal.approvalStatus == 'APPROVED',
									'alert-danger':   legal.approvalStatus == 'REJECTED'}"
								style="margin-top:8px; margin-bottom:8px;">
								<strong ng-switch="legal.approvalStatus">
									<span ng-switch-when="PENDING"><i class="fa fa-clock-o"></i> Pending approval</span>
									<span ng-switch-when="APPROVED"><i class="fa fa-check-circle"></i> Approved</span>
									<span ng-switch-when="REJECTED"><i class="fa fa-times-circle"></i> Rejected</span>
								</strong>
								<span ng-if="legal.approverName"> &mdash; assigned to <strong>{{legal.approverName}}</strong></span>
								<span ng-if="legal.approvalDate"> on {{legal.approvalDate}}</span>
								<div ng-if="legal.approvalRemarks" style="margin-top:5px;"><em>Remarks:</em> {{legal.approvalRemarks}}</div>
							</div>
						</div>

						<div class="col-sm-12 col-md-12 col-lg-12" style="margin-top:1 rem">
						<br><br>
						</div>
						
						<!-- tab -->
						
						<div class="col-sm-12 col-md-12 col-lg-12" style="margin-top:1 rem">
							<div class="cust-tabs">
									<div class="col-md-3 cust-tab" ng-click="changeTab(1)" ng-class="{'active-tab': currentTab == 1}">
										<div>Claim Detail</div>
										<div><i class="fa fa-file-text"></i></div>
									</div>
									<div class="col-md-3 cust-tab" ng-click="changeTab(2)" ng-class="{'active-tab': currentTab == 2}" ng-if="legal.claimType == 'Container Claim'">
										<div>Container Details</div>
										<div><i class="fa fa-archive"></i></div>
									</div>
									<div class="col-md-3 cust-tab" ng-click="changeTab(3)" ng-class="{'active-tab': currentTab == 3}">
										<div>Follow-Up</div>
										<div><i class="fa fa-bell"></i></div>
									</div>
									<div class="col-md-3 cust-tab" ng-click="changeTab(4)" ng-class="{'active-tab': currentTab == 4}">
										<div>Documents</div>
										<div><i class="fa fa-folder-open"></i></div>
									</div>
							</div>
							
							
							
							
						</div>
						<!-- tab -->
						
						<div class="col-sm-12 col-md-12 col-lg-12">
							<br>
						</div>
						<div class="col-sm-12 col-md-12 col-lg-12">
								<!-- tab 1 content 1 -->
							    <div class="panel panel-default" style="padding:20px; border-radius:10px; border:1px solid #dcdcdc;"  ng-show="currentTab == 1">
							        
							        <!-- Section Title -->
							        <h4 style="font-weight:600; margin-bottom:20px;">Legal Assessment</h4>
									
									<div class="col-sm-12 col-sm-12 col-sm-12">
										<fieldset>
										<div class="form-group">
											<label class="col-md-6 control-label text-left">Proximate Cause</label>
											<label class="col-md-6 control-label text-left">Party Liable <span style="color: red">*</span></label>
										</div>
										</fieldset>
									</div>
									
									<div class="col-sm-12 col-sm-12 col-sm-12">
										<fieldset>
											<div class="form-group">
												<div class="col-md-6">
													<input type="text" class="form-control"
								                       ng-model="legal.proximateCause"
								                       property="legal.proximateCause" ng-disabled="isEdit"
								                       name="proximateCause"
								                       id="proximateCause"
								                       placeholder="Enter proximate cause" />
												</div>
												
												<div class="col-md-6">
													
								                    <selectivity list="partyLiableList" ng-model="legal.partyLiable"
														property="legal.partyLiable" id="partyLiable" name="partyLiable" disabled="isEdit" 
														form-name="legalAgreementForm" friendly-name="partyLiable"></selectivity>
												</div>
												
											</div>
										</fieldset>
									</div>
									
									
									
									
									<div class="col-sm-12 col-sm-12 col-sm-12">
										<fieldset>
										<div class="form-group">
											<label class="col-md-12 control-label text-left">Description of Claim</label>
										</div>
										</fieldset>
									</div>
									
									<div class="col-sm-12 col-md-12 col-lg-12">
										<fieldset>
											<div class="form-group">
												<!-- <div class="col-md-1"></div> -->
												<div class="col-md-12">
													<textarea class="form-control" type="text" name="descriptionOfClaim" 
														id="descriptionOfClaim" ng-model="legal.descriptionOfClaim" ng-disabled="isEdit"
														placeholder="">
			                            			</textarea>
													
												</div>
											</div>
										</fieldset>
									</div>
									
									
									<!-- <div class="col-sm-12 col-sm-12 col-sm-12">
										<fieldset>
										<div class="form-group">
											<label class="col-md-12 control-label text-left">Brief Summary of Claim</label>
										</div>
										</fieldset>
									</div>
									
							       <div class="col-sm-12 col-md-12 col-lg-12">
										<fieldset>
											<div class="form-group">
												<div class="col-md-12">
													<textarea class="form-control" type="text" name="briefSummaryOfClaim" 
														id="briefSummaryOfClaim" ng-model="legal.briefSummaryOfClaim" ng-disabled="isEdit"
														placeholder="">
			                            			</textarea>
													
												</div>
											</div>
										</fieldset>
									</div>
 -->									
									
									<div class="form-group" style="margin-top:15px;">						            
							        </div>
							
							    </div>
							    
							    
							    <!-- tab 1 content 2 -->
							    <!-- <div class="panel panel-default" style="padding:20px; border-radius:10px; border:1px solid #dcdcdc;"  ng-show="currentTab == 1">
							        
							        Section Title
							        <h4 style="font-weight:600; margin-bottom:20px;">Cost Exposure Snapshot (Auto-Calculated)</h4>
									
									<div class="col-sm-12 col-sm-12 col-sm-12">
										<fieldset>
										<div class="form-group">
											<label class="col-md-4 control-label text-left">Storage Start Date</label>
											<label class="col-md-4 control-label text-left">Free Days Allowed</label>
											<label class="col-md-4 control-label text-left">Daily Rate / Container</label>
										</div>
										</fieldset>
									</div>
									
									<div class="col-sm-12 col-sm-12 col-sm-12">
										<fieldset>
											<div class="form-group">
												<label class="col-md-4 control-label text-left">{{legal.storageStartDate}}</label>
												<label class="col-md-4 control-label text-left">{{legal.freeDaysAllowed}}</label>
												<label class="col-md-4 control-label text-left">{{legal.dailyRatePerCntr}}</label>
												
											</div>
										</fieldset>
									</div>
									
									
									
									
									<div class="col-sm-12 col-sm-12 col-sm-12">
										<fieldset>
										<div class="form-group">
											<label class="col-md-4 control-label text-left">Date Accured</label>
											<label class="col-md-4 control-label text-left">Total Containers in Claim</label>
											<label class="col-md-4 control-label text-left">Responsible Party for cost</label>
										</div>
										</fieldset>
									</div>
									
									<div class="col-sm-12 col-sm-12 col-sm-12">
										<fieldset>
											<div class="form-group">
												<label class="col-md-4 control-label text-left">{{legal.dateAccured}}</label>
												<label class="col-md-4 control-label text-left">{{legal.totalContainersInClaim}}</label>
												<label class="col-md-4 control-label text-left">{{legal.responsiblePartyForClaim}}</label>
												
											</div>
										</fieldset>
									</div>
									
									
									
									
									<div class="form-group" style="margin-top:15px;">						            
							        </div>
							
							    </div> -->
							    
							    
							    
							    <!-- tab 2 Container details -->
							    <div class="panel panel-default" style="padding:20px; border-radius:10px; border:1px solid #dcdcdc;overflow: hidden"  ng-show="currentTab == 2 && legal.claimType == 'Container Claim'">

							        <!-- Section Title -->
							        <h4 style="font-weight:600; margin-bottom:20px;">Containers for Claim</h4>
									
										<div style="overflow-x: auto; width: 100%;">
    <table class="table table-striped b-t b-light" style="min-width: 3950px;">
        <thead>
            <tr>
                <th style="width:100px">Select</th>
                <th style="width:250px">Container No</th>
                <th style="width:250px">Container Type</th>
                <th style="width:250px">Cargo</th>
                <th style="width:250px">Slot Operator</th>
                 <th style="width:250px">Container Current Status</th> <!-- New Field -->
                <th style="width:200px">Cost</th> <!-- Renamed from Accrued Cost -->
                <th style="width:200px">Cost (USD)</th> <!-- Renamed from Accrued Cost (USD) -->
                <!-- 
                <th style="width:250px">Sent to Consignee</th>
                <th style="width:250px">Return from Consignee</th>
                <th style="width:250px">Type of Claim</th>
                <th style="width:250px">Storage Start Date</th>
                <th style="width:250px">Valid Till</th>
                <th style="width:250px">Total Days</th>
                <th style="width:250px">Total Free Days</th>
                <th style="width:250px">Daily Cost</th>
                <th style="width:250px">Currency</th>
                <th style="width:250px">Exchange Rate</th>
                <th style="width:250px">Accrued Cost</th>
                <th style="width:250px">Accrued Cost (USD)</th> -->
            </tr>
        </thead>

        <tbody>
            <tr ng-repeat="(trIndex,row) in legal.containerList track by trIndex" ng-controller="legalContainerDetailsTableCtrl">

                <td>
                    <label class="i-checks m-b-none">
                        <input type="checkbox" ng-model="row.select">
                        <i></i>
                    </label>
                </td>

                <td>
                    <input type="text" class="form-control input-sm"
                           ng-model="row.containerNo"
                           ng-blur="lookupContainer(trIndex)"
                           name="containerNo{{trIndex}}">
                </td>

                <td>
                    <input type="text" class="form-control input-sm"
                           ng-model="row.containerType"
                           name="containerType{{trIndex}}">
                </td>

                <td>
                    <input type="text" class="form-control input-sm"
                           ng-model="row.cargoDescription"
                           name="cargoDescription{{trIndex}}">
                </td>

                <td>
                    <selectivity list="slotList"
                    		property="row.slotOperator" id="slotOperator{{trIndex}}"
                            ng-model="row.slotOperator"
                            id="slotOperator{{trIndex}}" >
                    </selectivity>
                </td>

				  <td><input type="text" class="form-control input-sm" ng-model="row.currentStatus" placeholder="Enter Status"></td>

                <!-- COST FIELDS (Manual Input - No ng-disabled) -->
                <td>
                    <input type="number" class="form-control input-sm" ng-model="row.accruedCost" placeholder="0.00">
                </td>
                <td>
                    <input type="number" class="form-control input-sm" ng-model="row.accruedCostbc" placeholder="0.00">
                </td>
               <!--  <td class="text-left">{{row.stcDate}}</td>

                <td class="text-left">{{row.rvcDate}}</td>

                <td>
                    <selectivity list="claimTypeList"
                                 ng-model="row.claimType"
                                 id="claimType{{trIndex}}"
                                 property="row.claimType" id="claimType{{trIndex}}">
                    </selectivity>
                </td>

                <td>
                    <div class="input-group input-append date">
                        <ng-bs3-datepicker name="storageStartDate{{trIndex}}" 
                            data-ng-model="row.storageStartDate"  
                            property="row.storageStartDate"  
                            date-format="DD/MM/YYYY" 
                            id="storageStartDate{{trIndex}}">
                        </ng-bs3-datepicker>
                    </div>
                </td>
                
                <td>
                    <div class="input-group input-append date">
                        <ng-bs3-datepicker  name="validTill{{trIndex}}" 
                            data-ng-model="row.validTill"  
                            property="row.validTill"  
                            date-format="DD/MM/YYYY" 
                            id="validTill{{trIndex}}">
                        </ng-bs3-datepicker>
                    </div>
                </td>
                
                <td class="text-left">
                    {{row.totalDays}}
                </td>
                
                <td class="text-left">
                    {{row.freeDays}}
                </td>

                <td>
                    <input type="number" class="form-control input-sm"
                           ng-model="row.dailyCost" ng-disabled="true"
                           name="dailyCost{{trIndex}}"
                           property="row.dailyCost" 
                           id="dailyCost{{trIndex}}">
                </td>
				
				<td>
                    <selectivity list="currencyList" ng-model="row.currency" disabled="true" property="row.currency" id="currency{{trIndex}}" name="currency{{trIndex}}"></selectivity>
                </td>
                
                <td>
                    <input type="number" class="form-control input-sm"
                           ng-model="row.exchangeRate" ng-disabled="true"
                           name="exchangeRate{{trIndex}}"
                           property="row.exchangeRate" 
                           id="exchangeRate{{trIndex}}">
                </td>
			
                <td>
                    <input type="number" class="form-control input-sm"
                           ng-model="row.accruedCost" ng-disabled="true"
                           property="row.accruedCost" 
                           name="accruedCost{{trIndex}}"
                           id="accruedCost{{trIndex}}">
                </td>
                
                <td>
                    <input type="number" class="form-control input-sm"
                           ng-model="row.accruedCostbc" ng-disabled="true"
                           property="row.accruedCostbc" 
                           name="accruedCostbc{{trIndex}}"
                           id="accruedCostbc{{trIndex}}">
                </td> -->

            </tr>
        </tbody>
    </table>
    
    
    
		
</div>

	<div class="col-sm-12 col-sm-12 col-sm-12">
		<fieldset>
			<div class="form-group text-right">
				<button ng-click="addContainerRow()" class="btn btn-sm btn-success cust-button"
					type="button" tooltip="Add Container">
					<i class="fa fa-plus"></i> Add Container
				</button>
				<button ng-click="removeContainerRow()" class="btn btn-sm btn-danger"
					type="button" tooltip="Delete">
					<i class="fa fa-trash-o"></i>
				</button>
			</div>
		</fieldset>
	</div>
									
									
									
									
									
									<div class="form-group" style="margin-top:15px;">						            
							        </div>
							
							    </div>
							    
							    
							    
							    
							    
							    
							    
							    
							    
							    
							     <!-- tab 2 Container details -->
							    <div class="panel panel-default" style="padding:20px; border-radius:10px; border:1px solid #dcdcdc;overflow: hidden"  ng-show="currentTab == 3">
							        
							        <!-- Section Title -->
							        <h4 style="font-weight:600; margin-bottom:20px;">Follow-Up Register (Auditable)</h4>
									
										<div style="overflow-x: auto; width: 100%;">
										    <table class="table table-striped b-t b-light" style="min-width: 1750px;">
										        <thead>
										            <tr>
										                <th style="width:250px">Date & Time</th>
										                <th style="width:500px">Remarks</th>
										                <th style="width:250px">Followed By</th>
										                <th style="width:500px">Next Action</th>
										                <th style="width:250px">Exposure at Follow-Up (AED)</th>
										                
										            </tr>
										        </thead>
										
										        <tbody>
										            <tr ng-repeat="(trIndex,row) in legal.followUpList track by trIndex">
										
										                <td>
										                    <div class="input-group input-append date">
										                        <ng-bs3-datepicker  name="followUpDate{{trIndex}}" 
										                            data-ng-model="row.followUpDate"  
										                            property="row.followUpDate"  
										                            date-format="DD/MM/YYYY hh:mm" 
										                            id="followUpDate{{trIndex}}">
										                        </ng-bs3-datepicker>
										                    </div>
										                </td>
										
										                <td>
										                    <textarea type="text" class="form-control input-sm" style="height: 38px;" 
										                           ng-model="row.remarks"
										                           name="remarks{{trIndex}}"></textarea>
										                </td>
										
										                <td>
										                    <selectivity list="userList"
										                    		property="row.followedBy" id="followedBy{{trIndex}}"
										                            ng-model="row.followedBy"
										                            id="followedBy{{trIndex}}" >
										                    </selectivity>
										                </td>
										                
										                <td>
										                    <textarea type="text" class="form-control input-sm" style="height: 38px;" 
										                           ng-model="row.nextAction"
										                           name="nextAction{{trIndex}}"></textarea>
										                </td>
										                
										                <td>
										                    <input type="number" class="form-control input-sm"
										                           ng-model="row.exposureAmount"
										                           name="exposureAmount{{trIndex}}"
										                           property="row.exposureAmount" 
										                           id="exposureAmount{{trIndex}}">
										                </td>
														
														
										            </tr>
										        </tbody>
										    </table>
										</div>
										
										<div class="col-sm-12 col-sm-12 col-sm-12">
											<fieldset>
												<div class="form-group text-left">
													<button class="btn btn-success cust-button" type="button" ng-click="addFollowUp()" ng-if="isEdit">
														<i class="fa fa-plus"></i> Add Follow Up Detail
													</button>
												</div>
											</fieldset>
								        </div>

									<div class="form-group" style="margin-top:15px;">						            
							        </div>
							
							    </div>
							    
							    
							    
							    
							    
							    
							    
							    
							    
							    
							    
							    
							    
							    
							    
							    
							    
							    
							    
							    
							    
							    
							    
							    
							    
							    
							    
							    
							    
							    
							    
							    
							    <div class="panel panel-default" style="padding:20px; border-radius:10px; border:1px solid #dcdcdc;overflow: hidden"  ng-show="currentTab == 4">
							    <div ng-if="!tab4FileUpload">  
							        <!-- Section Title -->
							        <h4 style="font-weight:600; margin-bottom:20px;">Documents or Evidence</h4>
									
										<div style="width: 100%;">
    <table class="table table-striped b-t b-light" style="min-width: 900px;">
        <thead>
            <tr>
                <th style="width:150px">Document Type</th>
                <th style="width:250px">File Name</th>
                <th style="width:150px">Uploaded By</th>
                <th style="width:150px">Date</th>
                <th style="width:150px">Verified By</th>
                <th style="width:250px">Notes</th>
            </tr>
        </thead>

        <tbody>
            <tr ng-repeat="(trIndex,row) in legal.documentList track by trIndex">

                <td class="text-left">
                    {{row.documentType}}
                </td>
                
                <td class="text-left">
                	<div ng-if="row.isNew">{{row.uploadFileName}}</div>
                	<div ng-if="!row.isNew">
	                	<a href="filePath/{{row.filePath}}" download="{{filelist.filename}}">
	                    {{row.uploadFileName}}
	                    </a>
                    </div>
                </td>
                
                <td class="text-left">
                    {{row.uploadedBy}}
                </td>
                
                <td class="text-left">
                    {{row.uploadedDate}}
                </td>
                
                <td class="text-left">
                    {{row.verifiedBy}}
                </td>
                
                <td class="text-left">
                    {{row.notes}}
                </td>
                

            </tr>
        </tbody>
    </table>
</div>
<div class="col-sm-12 col-sm-12 col-sm-12"><br></div>

<div class="col-sm-12 col-sm-12 col-sm-12">
	<fieldset>
		<div class="form-group text-center">
			<button class=" control-label text-center cust-button" type="button" ng-click="addNewDocument()">Upload New Document</button>
			<button class=" control-label text-center cust-button" type="button" ng-click="downloadBundle()" ng-if="isEdit">Download Bundle</button>
			<a id="ExportZipFile" stype="display:none" href="filePath/{{currentLegalClaimId}}.zip" download="{{currentLegalClaimId}}.zip"></a>
		</div>
	</fieldset>
</div>
									
									
									
									
									
									
									<div class="form-group" style="margin-top:15px;">						            
							        </div>
							        </div>  
							        
							        
							        
							        
							        
							        
							        
							        
							        
							        
							        
							        <div ng-if="tab4FileUpload">
							        
							        <div class="col-sm-12 col-sm-12 col-sm-12">
										<fieldset>
										<div class="form-group">
											<label class="col-md-2 control-label text-left"></label>
											<label class="col-md-4 control-label text-left">Document Type<span style="color: red">*</span></label>
											<label class="col-md-4 control-label text-left">Upload File<span style="color: red">*</span></label>
										</div>
										</fieldset>
									</div>
									
									<div class="col-sm-12 col-sm-12 col-sm-12">
										<fieldset>
											<div class="form-group">
												<div class="col-md-2"></div>
												<div class="col-md-4">
													<selectivity list="documentTypeList" ng-model="tempUpload.documentType"
														property="tempUpload.documentType" id="documentType" name="documentType" 
														form-name="legalAgreementForm" friendly-name="documentType"></selectivity>
												</div>
												<div class="col-md-4">
													
													<input type="file"
												       class="form-control"
												       id="uploadFile"
												       name="uploadFile"
												       multiple
												       onchange="angular.element(this).scope().uploadFile(this.files)">
												</div>
												
											</div>
										</fieldset>
									</div>
									
									
									
									
									<div class="col-sm-12 col-sm-12 col-sm-12">
										<fieldset>
										<div class="form-group">
											<label class="col-md-2 control-label text-left"></label>
											<label class="col-md-8 control-label text-left">Notes<span style="color: red">*</span></label>
											
										</div>
										</fieldset>
									</div>
									<div class="col-sm-12 col-sm-12 col-sm-12">
										<div class="col-sm-2 col-sm-2 col-sm-2"></div>
										<div class="col-sm-8 col-sm-8 col-sm-8">
											<fieldset>
												<div class="form-group">
													<textarea class="form-control" type="text" name="notes" 
														id="notes" ng-model="tempUpload.notes"
														placeholder="">
			                            			</textarea>
												</div>
											</fieldset>
										</div> 
							        </div>
							        
							        
							        <!-- <div class="col-sm-12 col-sm-12 col-sm-12">
										<div class="col-sm-2 col-sm-2 col-sm-2"></div>
										<div class="col-sm-8 col-sm-8 col-sm-8">
											<fieldset>
												<div class="form-group">
													<input type="file"
												       class="form-control"
												       id="uploadFile"
												       name="uploadFile"
												       multiple
												       onchange="angular.element(this).scope().uploadFile(this.files)">
												</div>
											</fieldset>
										</div> 
							        </div> -->
							        
							        <div class="col-sm-12 col-sm-12 col-sm-12">
										<fieldset>
											<div class="form-group text-center">
												<button class="btn btn-success" type="button" ng-click="addDocument()">
													<i class="fa fa-plus"></i> Add Document
												</button>
												
												<button class="btn btn-danger" type="button" ng-click="cancelDocument()">
													<i class="fa fa-wrong"></i> Cancel
												</button>
											</div>
										</fieldset>
							        </div>
							        
							        </div>
							
							    </div>
							    
							    
							    
							    
							    
							    
							    
							    
							    
							    
							    
							    
							    
							    
							    
							    
							    
							    
							</div>
						
						
					</div>
					
					
					
					
					
					
					
	                 	
	
					<!-- buttons -->
	
					<div class="row">
						<div class="col-sm-12 col-md-12 col-lg-12">
							<div class="content">
								<div class="form-actions">
									<div class="row">
										<div class="col-md-12">
										
											<button class="btn btn-success" type="button" ng-click="save()" ng-if="!isEdit">
												<i class="fa fa-save"></i> Save
											</button>

											<button class="btn btn-success" type="button" ng-click="update()" ng-if="isEdit">
												<i class="fa fa-save"></i> Update
											</button>

											<!-- Manager approval: visible only when this claim is pending approval
											     AND the logged-in user is the assigned approver. -->
											<button class="btn btn-success" type="button"
												ng-click="approveClaim()"
												ng-if="isEdit && canApproveClaim()">
												<i class="fa fa-check"></i> Approve & Close
											</button>
											<button class="btn btn-warning" type="button"
												ng-click="rejectClaim()"
												ng-if="isEdit && canApproveClaim()">
												<i class="fa fa-times"></i> Reject
											</button>

											<!-- Item D: Generate Receipt button shown only:
											       (a) after the claim is Closed (which only happens via the manager's
											           Approve & Close action — so "Closed" implies "approved by the manager"),
											       AND
											       (b) the logged-in user is the claim creator (User A — the originator),
											           since processing the receipt is User A's operational task.
											     Routes to Cash Bank Receipt (insurer paying us) or Cash Bank Payment
											     (when deductible > claim and the company is paying out). -->
											<button class="btn btn-primary" type="button"
												ng-click="generateReceipt()"
												ng-if="isEdit && legal.legalStage == closedCode && legal.createdBy === currentUserId">
												<i class="fa fa-money"></i> Generate Receipt
											</button>

											<button class="btn btn-danger" ng-click="cancel()"
												type="button">
												<i class="fa fa-close"></i> Back
											</button>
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
