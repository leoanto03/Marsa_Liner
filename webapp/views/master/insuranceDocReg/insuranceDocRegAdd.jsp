<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
        <%@include file="/views/layout/panel-header-form.jsp"%>
        <div class="panel-body">
            <form name="insuranceForm" class="form-horizontal" novalidate>
                <div class="row">
                    <!-- Column 1 -->
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Policy Number <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm" ng-model="doc.policyNumber" 
                                    name="policyNumber" validation="required" friendly-name="Policy Number" />
                            </div>
                        </div>
                        <div class="form-group">
                            <label class="col-md-5 control-label">Insurance Type <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <selectivity list="insuranceTypeList" property="doc.insuranceType"
                                    ng-model="doc.insuranceType" name="insuranceType" form-name="insuranceForm"
                                    validation="required" friendly-name="Insurance Type"></selectivity>
                            </div>
                        </div>
                        <div class="form-group">
                            <label class="col-md-5 control-label">Policy Status</label>
                            <div class="col-md-7">
                                <select class="form-control input-sm" ng-model="doc.policyStatus" name="policyStatus">
                                    <option value="ACTIVE">Active</option>
                                    <option value="EXPIRED">Expired</option>
                                </select>
                            </div>
                        </div>
                    </div>

                    <!-- Column 2 -->
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Insurance Company <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm" ng-model="doc.insuranceCompany" 
                                    name="insuranceCompany" validation="required" friendly-name="Insurance Company" />
                            </div>
                        </div>
                        <div class="form-group">
                            <label class="col-md-5 control-label">Start Date <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <ng-bs3-datepicker data-ng-model="doc.policyStartDate" date-format="DD/MM/YYYY"
                                    name="policyStartDate" validation="required" friendly-name="Start Date"></ng-bs3-datepicker>
                            </div>
                        </div>
                        <div class="form-group">
                            <label class="col-md-5 control-label">Expiry Date <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <ng-bs3-datepicker data-ng-model="doc.policyExpiryDate" date-format="DD/MM/YYYY"
                                    name="policyExpiryDate" validation="required" friendly-name="Expiry Date"></ng-bs3-datepicker>
                            </div>
                        </div>
                        <div class="form-group">
                            <label class="col-md-5 control-label">Attachment</label>
                            <div class="col-md-7">
                                <input type="file" class="form-control" name="fileInput"
                                    onchange="angular.element(this).scope().onFileSelect(this.files)" />
                            </div>
                        </div>
                    </div>

                    <!-- Column 3 -->
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Coverage Amount</label>
                            <div class="col-md-7">
                                <input type="number" class="form-control input-sm" ng-model="doc.coverageAmount" name="coverageAmount" />
                            </div>
                        </div>
                        <div class="form-group">
                            <label class="col-md-5 control-label">Premium Amount</label>
                            <div class="col-md-7">
                                <input type="number" class="form-control input-sm" ng-model="doc.premiumAmount" name="premiumAmount" />
                            </div>
                        </div>
                        <div class="form-group">
                            <label class="col-md-5 control-label">Payment Interval</label>
                            <div class="col-md-7">
                                <select class="form-control input-sm" ng-model="doc.paymentInterval" name="paymentInterval">
                                    <option value="">-- Select --</option>
                                    <option value="ANNUAL">Annual</option>
                                    <option value="QUARTERLY">Quarterly</option>
                                </select>
                            </div>
                        </div>
                    </div>
                </div>

                <!-- 2026-05-22 (UAT review): Insurance Master was merged into this screen.
                     Deductible-detail grid lets each policy carry per-claim-type deductibles,
                     which Legal Claim auto-fills from on (policy, claim_type). -->
                <div class="col-md-12 m-t-md">
                    <div class="panel panel-default" style="padding:15px; border-radius:5px; border:1px solid #dcdcdc;">
                        <div class="row" style="background:linear-gradient(to right, #0f766e 0%, #934288 100%); color:white; padding:10px 0; font-size:12px; font-weight:bold;">
                            <div class="col-md-1 text-center">Select</div>
                            <div class="col-md-2 text-center">Claim Type</div>
                            <div class="col-md-2 text-center">Risk Type</div>
                            <div class="col-md-2 text-center">Risk Reference</div>
                            <div class="col-md-2 text-center">Deductible (USD)</div>
                            <div class="col-md-2 text-center">Limit of Liability</div>
                            <div class="col-md-1 text-center">Limit (Yr)</div>
                        </div>

                        <div class="row m-t-sm" ng-repeat="(trIndex,row) in doc.detailList track by trIndex" style="margin-bottom:10px; align-items: center; display: flex;">
                            <div class="col-md-1 text-center">
                                <input type="checkbox" ng-model="row.select">
                            </div>
                            <div class="col-md-2">
                                <selectivity list="claimTypeList" ng-model="row.claimType" property="row.claimType"></selectivity>
                            </div>
                            <div class="col-md-2">
                                <selectivity list="riskTypeList" ng-model="row.riskType" property="row.riskType"></selectivity>
                            </div>
                            <div class="col-md-2">
                                <selectivity list="riskReferenceList" ng-model="row.riskReference" property="row.riskReference"></selectivity>
                            </div>
                            <div class="col-md-2">
                                <div style="display:flex; align-items:center;">
                                    <input type="number" class="form-control input-sm" ng-disabled="row.nilDeductible" ng-model="row.deductibleUsd">
                                    <input type="checkbox" ng-model="row.nilDeductible" style="margin-left:5px;" title="NIL">
                                </div>
                            </div>
                            <div class="col-md-2">
                                <div style="display:flex; align-items:center;">
                                    <input type="number" class="form-control input-sm" ng-disabled="row.nilLoL" ng-model="row.limitOfLiability">
                                    <input type="checkbox" ng-model="row.nilLoL" style="margin-left:5px;" title="NIL">
                                </div>
                            </div>
                            <div class="col-md-1">
                                <div style="display:flex; align-items:center;">
                                    <input type="number" class="form-control input-sm" ng-disabled="row.nilLpY" ng-model="row.limitPerYear">
                                    <input type="checkbox" ng-model="row.nilLpY" style="margin-left:5px;" title="NIL">
                                </div>
                            </div>
                        </div>

                        <div class="row">
                            <div class="col-md-12 text-right">
                                <button ng-click="addRow()" class="btn btn-sm btn-info" type="button"><i class="fa fa-plus"></i> Add</button>
                                <button ng-click="removeRow()" class="btn btn-sm btn-danger" type="button"><i class="fa fa-trash-o"></i> Remove</button>
                            </div>
                        </div>
                    </div>
                </div>

                <div class="form-actions text-center m-t-lg">
                    <button class="btn btn-success" type="button" ng-if="!isEdit" ng-click="saveInsurance(insuranceForm)">
                        <i class="fa fa-save"></i> Save
                    </button>
                    <button class="btn btn-success" type="button" ng-if="isEdit" ng-click="updateInsurance(insuranceForm)">
                        <i class="fa fa-save"></i> Update
                    </button>
                    <button class="btn btn-danger" type="button" ng-click="cancel()">
                        <i class="fa fa-times"></i> Cancel
                    </button>
                </div>
            </form>
        </div>
    </div>
</div>
