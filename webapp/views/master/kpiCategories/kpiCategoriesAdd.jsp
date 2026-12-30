<%-- <%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
        <%@include file="/views/layout/panel-header-form.jsp"%>
        <div class="panel-body">
            <form name="kpiForm" class="form-horizontal" novalidate>
                <div class="row">
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">KPI Name <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm" ng-model="kpi.catname" validation="required" friendly-name="KPI Name" />
                            </div>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Short Name <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm" ng-model="kpi.catshortname" validation="required" friendly-name="Short Name" maxlength="4" placeholder="4 Letters Only" />
                            </div>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Status</label>
                            <div class="col-md-7">
                                <div class="checkbox">
                                    <label class="i-checks"><input type="checkbox" ng-model="kpi.status"><i></i> Active</label>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
                <div class="row">
                    <div class="col-md-8">
                        <div class="form-group">
                            <label class="col-md-2 control-label">Description</label>
                            <div class="col-md-10">
                                <textarea class="form-control input-sm" ng-model="kpi.description" rows="2" maxlength="250"></textarea>
                            </div>
                        </div>
                    </div>
                </div>

                <div class="form-actions" style="margin-top:20px">
                    <button class="btn btn-success" type="button" ng-if="!isEdit" ng-click="save(kpiForm)"> <i class="fa fa-save"></i> Save </button>
                    <button class="btn btn-success" type="button" ng-if="isEdit" ng-click="update(kpiForm)"> <i class="fa fa-save"></i> Update </button>
                    <button class="btn btn-info" type="button" ng-click="reset()"> <i class="fa fa-undo"></i> Reset </button>
                    <button class="btn btn-danger" type="button" ng-click="cancel()"> <i class="fa fa-close"></i> Cancel </button>
                </div>
            </form>
        </div>
    </div>
</div> --%>



<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
        <%@include file="/views/layout/panel-header-form.jsp"%>
        <div class="panel-body">
            <form name="kpiForm" class="form-horizontal" novalidate>
                <div class="row">
                    <!-- KPI Name -->
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">KPI Name <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm" 
                                    ng-model="kpi.catname" name="catname" 
                                    validation="required" friendly-name="KPI Name" 
                                    ng-disabled="isView" />
                            </div>
                        </div>
                    </div>
                    
                    <!-- Short Name -->
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Short Name <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm" 
                                    ng-model="kpi.catshortname" name="catshortname" 
                                    validation="required" friendly-name="Short Name" 
                                    maxlength="4" placeholder="4 Letters Only" 
                                    ng-disabled="isView" />
                            </div>
                        </div>
                    </div>

                    <!-- Status -->
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Status</label>
                            <div class="col-md-7">
                                <div class="checkbox">
                                    <label class="i-checks">
                                        <input type="checkbox" ng-model="kpi.status" name="status" ng-disabled="isView">
                                        <i></i> Active
                                    </label>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>

                <div class="row">
                    <!-- Description -->
                    <div class="col-md-8">
                        <div class="form-group">
                            <label class="col-md-2 control-label">Description</label>
                            <div class="col-md-10">
                                <textarea class="form-control input-sm" 
                                    ng-model="kpi.description" name="description" 
                                    rows="2" maxlength="250" 
                                    ng-disabled="isView"></textarea>
                            </div>
                        </div>
                    </div>
                </div>

                <!-- Action Buttons -->
                <div class="form-actions text-center" style="margin-top:20px">
                    <!-- Show Save only in Add mode -->
                    <button class="btn btn-success" type="button" ng-if="!isEdit && !isView" ng-click="save(kpiForm)"> 
                        <i class="fa fa-save"></i> Save 
                    </button>
                    
                    <!-- Show Update only in Edit mode -->
                    <button class="btn btn-success" type="button" ng-if="isEdit && !isView" ng-click="update(kpiForm)"> 
                        <i class="fa fa-save"></i> Update 
                    </button>
                    
                    <!-- Show Reset only if not in View mode -->
                    <button class="btn btn-info" type="button" ng-if="!isView" ng-click="reset()"> 
                        <i class="fa fa-undo"></i> Reset 
                    </button>
                    
                    <!-- Cancel is always visible -->
                    <button class="btn btn-danger" type="button" ng-click="cancel()"> 
                        <i class="fa fa-close"></i> Cancel 
                    </button>
                </div>
            </form>
        </div>
    </div>
</div>