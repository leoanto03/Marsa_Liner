<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style>
	.d-flex { display: flex; align-items: center; }
</style>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
        <%@include file="/views/layout/panel-header-form.jsp"%>
        
        <div class="panel-body">
            <form name="insuranceForm" class="form-horizontal" novalidate>
                <div class="row book-widget-row">
                    <!-- ================= COLUMN 1 ================= -->
                    <div class="col-sm-12 col-md-4 col-lg-4">
                        <fieldset>
                            <div class="form-group">
                                <label class="col-md-5 control-label">Company <span style="color:red">*</span></label>
                                <div class="col-md-7">
                                    <ui-select multiple class="form-control input-sm" ng-model="doc.company" theme="bootstrap" close-on-select="false">
                                        <ui-select-match placeholder="Select">{{$item}}</ui-select-match>
                                        <ui-select-choices repeat="c in ['SFS','MARSALINER','AGENT']">{{c}}</ui-select-choices>
                                    </ui-select>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-5 control-label">Policy Number <span style="color:red">*</span></label>
                                <div class="col-md-7">
                                    <input type="text" class="form-control input-sm" ng-model="doc.policyNumber" />
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-5 control-label">Insurance Type <span style="color:red">*</span></label>
                                <div class="col-md-7">
                                    <select class="form-control input-sm" ng-model="doc.insuranceType">
                                        <option value="">-- Select --</option>
                                        <option value="CONTAINER">Container</option>
                                        <option value="P & I">P & I</option>
                                        <option value="H & M">H & M</option>
                                    </select>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-5 control-label">Policy Status</label>
                                <div class="col-md-7">
                                    <select class="form-control input-sm" ng-model="doc.policyStatus">
                                        <option value="ACTIVE">Active</option>
                                        <option value="INACTIVE">Inactive</option>
                                        <option value="EXPIRED">Expired</option>
                                    </select>
                                </div>
                            </div>
                        </fieldset>
                    </div>

                    <!-- ================= COLUMN 2 ================= -->
                    <div class="col-sm-12 col-md-4 col-lg-4">
                        <fieldset>
                            <div class="form-group">
                                <label class="col-md-5 control-label">Ins Company <span style="color:red">*</span></label>
                                <div class="col-md-7">
                                    <input type="text" class="form-control input-sm" ng-model="doc.insuranceCompany" placeholder="LIC, ICICI, etc" />
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-5 control-label">Start Date <span style="color:red">*</span></label>
                                <div class="col-md-7">
                                    <input type="date" class="form-control input-sm" ng-model="doc.policyStartDate" />
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-5 control-label">Expiry Date <span style="color:red">*</span></label>
                                <div class="col-md-7">
                                    <input type="date" class="form-control input-sm" ng-model="doc.policyExpiryDate" />
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-5 control-label">Attachment <span style="color:red">*</span></label>
                                <div class="col-md-7">
                                    <input type="file" class="form-control input-sm" onchange="angular.element(this).scope().onFileSelect(this.files)" multiple />
                                    <div ng-repeat="file in attachments" style="font-size: 11px; margin-top: 5px;">
                                        <i class="fa fa-file"></i> {{file.fileName || file.files.name}}
                                    </div>
                                </div>
                            </div>
                        </fieldset>
                    </div>

                    <!-- ================= COLUMN 3 ================= -->
                    <div class="col-sm-12 col-md-4 col-lg-4">
                        <fieldset>
                            <div class="form-group">
                                <label class="col-md-5 control-label">Coverage Amt</label>
                                <div class="col-md-7">
                                    <input type="number" class="form-control input-sm" ng-model="doc.coverageAmount" />
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-5 control-label">Premium Amt</label>
                                <div class="col-md-7">
                                    <input type="number" class="form-control input-sm" ng-model="doc.premiumAmount" />
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-5 control-label">Payment Interval</label>
                                <div class="col-md-7">
                                    <select class="form-control input-sm" ng-model="doc.paymentInterval">
                                        <option value="">-- Select --</option>
                                        <option value="ANNUAL">Annual</option>
                                        <option value="QUARTERLY">Quarterly</option>
                                    </select>
                                </div>
                            </div>
                        </fieldset>
                    </div>
                </div>

                <!-- ================= DETAIL GRID ================= -->
                <div class="col-md-12 m-t-md">
                    <div class="panel panel-default" style="padding:15px; border-radius:5px; border:1px solid #dcdcdc;">
                        <!-- Item 10 (Option A, 2026-05-08): added Claim Type column.
                             The Legal Claim form picks (policy, claim_type) and the
                             matching Deductible (USD) flows back into the claim. -->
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
                                <div class="d-flex">
                                    <input type="number" class="form-control input-sm" ng-disabled="row.nilDeductible" ng-model="row.deductibleUsd">
                                    <input type="checkbox" ng-model="row.nilDeductible" style="margin-left:5px;" title="NIL">
                                </div>
                            </div>
                            <div class="col-md-2">
                                <div class="d-flex">
                                    <input type="number" class="form-control input-sm" ng-disabled="row.nilLoL" ng-model="row.limitOfLiability">
                                    <input type="checkbox" ng-model="row.nilLoL" style="margin-left:5px;" title="NIL">
                                </div>
                            </div>
                            <div class="col-md-1">
                                <div class="d-flex">
                                    <input type="number" class="form-control input-sm" ng-disabled="row.nilLpY" ng-model="row.limitPerYear">
                                    <input type="checkbox" ng-model="row.nilLpY" style="margin-left:5px;" title="NIL">
                                </div>
                            </div>
                        </div>

                        <div class="row">
                            <div class="col-md-12 text-right">
                                <button ng-click="addRow()" class="btn btn-sm btn-info" type="button"><i class="fa fa-plus"></i></button>
                                <button ng-click="removeRow()" class="btn btn-sm btn-danger" type="button"><i class="fa fa-trash-o"></i></button>
                            </div>
                        </div>
                    </div>
                </div>

                <!-- ================= ACTIONS ================= -->
                <div class="form-actions text-center" style="margin-top:20px; clear:both;">
                    <button class="btn btn-success" type="button" ng-if="!isEdit" ng-click="saveInsurance()"> <i class="fa fa-save"></i> Save </button>
                    <button class="btn btn-success" type="button" ng-if="isEdit" ng-click="updateInsurance()"> <i class="fa fa-save"></i> Update </button>
                    <button class="btn btn-info" type="button" ng-click="reset()"> <i class="fa fa-undo"></i> Reset </button>
                    <button class="btn btn-danger" type="button" ng-click="cancel()"> <i class="fa fa-close"></i> Cancel </button>
                </div>
            </form>
        </div>
    </div>
</div>