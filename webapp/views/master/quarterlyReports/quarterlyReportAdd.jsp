<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
        <%@include file="/views/layout/panel-header-form.jsp"%>
        <div class="panel-body">
            <form name="qrForm" class="form-horizontal" novalidate>
                <div class="row">
                    <!-- Left column -->
                    <div class="col-md-6">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Quarter <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <select class="form-control input-sm" ng-model="qr.quarter" name="quarter"
                                        ng-change="onQuarterChange()" validation="required" friendly-name="Quarter" form-name="qrForm">
                                    <option value="">-- Select --</option>
                                    <option ng-repeat="q in quarters" value="{{q.id}}">{{q.text}}</option>
                                </select>
                            </div>
                        </div>
                        <div class="form-group">
                            <label class="col-md-5 control-label">Year <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <input type="number" class="form-control input-sm" ng-model="qr.year" name="year"
                                       ng-change="onQuarterChange()" validation="required" friendly-name="Year" form-name="qrForm" placeholder="e.g. 2026" />
                            </div>
                        </div>
                        <div class="form-group">
                            <label class="col-md-5 control-label">Quarter Code</label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm" ng-model="qr.quarterCode" name="quarterCode" readonly title="Auto = Q{quarter}_{year}" />
                            </div>
                        </div>
                        <div class="form-group">
                            <label class="col-md-5 control-label">SR Number <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm" ng-model="qr.srNumber" name="srNumber"
                                       validation="required" friendly-name="SR Number" form-name="qrForm" />
                            </div>
                        </div>
                    </div>

                    <!-- Right column -->
                    <div class="col-md-6">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Date</label>
                            <div class="col-md-7">
                                <ng-bs3-datepicker data-ng-model="qr.reportDate" date-format="DD/MM/YYYY" friendly-name="Date"></ng-bs3-datepicker>
                            </div>
                        </div>
                        <div class="form-group">
                            <label class="col-md-5 control-label">Open <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <ng-bs3-datepicker data-ng-model="qr.openDate" date-format="DD/MM/YYYY" friendly-name="Open"></ng-bs3-datepicker>
                            </div>
                        </div>
                        <div class="form-group">
                            <label class="col-md-5 control-label">Close <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <ng-bs3-datepicker data-ng-model="qr.closeDate" date-format="DD/MM/YYYY" friendly-name="Close"></ng-bs3-datepicker>
                            </div>
                        </div>
                        <div class="form-group">
                            <label class="col-md-5 control-label">Status</label>
                            <div class="col-md-7">
                                <div class="checkbox">
                                    <label class="i-checks"><input type="checkbox" ng-model="qr.status" /><i></i></label>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>

                <div class="row">
                    <div class="col-md-12">
                        <div class="form-group">
                            <label class="col-md-2 control-label">Remarks</label>
                            <div class="col-md-10">
                                <textarea class="form-control" rows="2" ng-model="qr.remarks" name="remarks"></textarea>
                            </div>
                        </div>
                    </div>
                </div>

                <div class="form-actions text-center" style="margin-top:15px;">
                    <button class="btn btn-success" type="button" ng-if="!isEdit" ng-click="save(qrForm)"><i class="fa fa-save"></i> Save</button>
                    <button class="btn btn-success" type="button" ng-if="isEdit" ng-click="update(qrForm)"><i class="fa fa-save"></i> Update</button>
                    <button class="btn btn-info" type="button" ng-click="reset()"><i class="fa fa-undo"></i> Reset</button>
                    <button class="btn btn-danger" type="button" ng-click="cancel()"><i class="fa fa-close"></i> Cancel</button>
                </div>
            </form>
        </div>
    </div>
</div>
