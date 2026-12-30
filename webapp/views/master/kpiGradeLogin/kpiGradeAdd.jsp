
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
        <%@include file="/views/layout/panel-header-form.jsp"%>
        <div class="panel-body">
            <form name="kpiForm" class="form-horizontal" novalidate>
                <div class="row">
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Score From <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm" ng-model="kpi.scoreFrom" 
                                    name="scoreFrom" validation="required" friendly-name="Score From" 
                                    ng-disabled="isView" />
                            </div>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Score To <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm" ng-model="kpi.scoreTo" 
                                    name="scoreTo" validation="required" friendly-name="Score To" 
                                    ng-disabled="isView" />
                            </div>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Cycle <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm" ng-model="kpi.cycle" 
                                    name="cycle" validation="required" friendly-name="Cycle" 
                                    ng-disabled="isView" />
                            </div>
                        </div>
                    </div>
                </div>
                <div class="row">
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Interpretation <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm" ng-model="kpi.interpretation" 
                                    name="interpretation" validation="required" friendly-name="Interpretation" 
                                    ng-disabled="isView" />
                            </div>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Action Required <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <selectivity list="kpiList" property="kpi.actionRequired" ng-model="kpi.actionRequired" 
                                    name="actionRequired" validation="required" friendly-name="Action Required" 
                                    form-name="kpiForm" ng-disabled="isView"></selectivity>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Status</label>
                            <div class="col-md-7">
                                <div class="checkbox">
                                    <label class="i-checks" style="margin-top: 5px;">
									    <input type="checkbox" ng-model="kpi.status" name="status">
									    <i></i> Active
									</label>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>

                <div class="form-actions text-center" style="margin-top:20px">
                    <button class="btn btn-success" type="button" ng-if="!isEdit && !isView" ng-click="save(kpiForm)"> 
                        <i class="fa fa-save"></i> Save 
                    </button>
                    <button class="btn btn-success" type="button" ng-if="isEdit && !isView" ng-click="update(kpiForm)"> 
					    <i class="fa fa-save"></i> Update 
					</button>
                    <button class="btn btn-info" type="button" ng-if="!isView" ng-click="reset()"> 
                        <i class="fa fa-undo"></i> Reset 
                    </button>
                    <button class="btn btn-danger" type="button" ng-click="cancel()"> 
                        <i class="fa fa-close"></i> Cancel 
                    </button>
                </div>
            </form>
        </div>
    </div>
</div>