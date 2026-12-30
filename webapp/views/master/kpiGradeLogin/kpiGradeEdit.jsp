
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
        <!-- MARSALINER Standard Header -->
        <%@include file="/views/layout/panel-header-form.jsp"%>
        <input type="hidden" value="${form_code}" id="form_code_id">

        <div class="panel-body">
            <form name="kpiForm" class="form-horizontal" novalidate>
                <div class="row">
                    <!-- COLUMN 1 -->
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Score From <span style="color:red">*</span></label>
                            <div class="col-md-7 inputGroupContainer">
                                <input type="text" class="form-control input-sm" 
                                       ng-model="kpi.scoreFrom" validation="required" 
                                       friendly-name="Score From" />
                            </div>
                        </div>
                        <div class="form-group">
                            <label class="col-md-5 control-label">Interpretation <span style="color:red">*</span></label>
                            <div class="col-md-7 inputGroupContainer">
                                <input type="text" class="form-control input-sm" 
                                       ng-model="kpi.interpretation" validation="required" 
                                       friendly-name="Interpretation" />
                            </div>
                        </div>
                    </div>

                    <!-- COLUMN 2 -->
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Score To <span style="color:red">*</span></label>
                            <div class="col-md-7 inputGroupContainer">
                                <input type="text" class="form-control input-sm" 
                                       ng-model="kpi.scoreTo" validation="required" 
                                       friendly-name="Score To" />
                            </div>
                        </div>
                        <div class="form-group">
                            <label class="col-md-5 control-label">Action Required <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <selectivity list="kpiList" property="kpi.actionRequired" 
                                             ng-model="kpi.actionRequired" validation="required" 
                                             friendly-name="Action Required" form-name="kpiForm">
                                </selectivity>
                            </div>
                        </div>
                    </div>

                    <!-- COLUMN 3 -->
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Cycle <span style="color:red">*</span></label>
                            <div class="col-md-7 inputGroupContainer">
                                <input type="text" class="form-control input-sm" 
                                       ng-model="kpi.cycle" validation="required" 
                                       friendly-name="Cycle" />
                            </div>
                        </div>
                        <div class="form-group">
                            <label class="col-md-5 control-label">Status</label>
                            <div class="col-md-7">
                                <div class="checkbox">
                                    <label class="i-checks">
                                        <input type="checkbox" ng-model="kpi.status">
                                        <i></i> Active
                                    </label>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>

                <!-- Footer Buttons -->
                <div class="form-actions" style="margin-top:20px">
                    <div class="row">
                        <div class="col-md-12 text-center">
                            <button class="btn btn-success" type="button" ng-click="update(kpiForm)">
                                <i class="fa fa-save"></i> Update
                            </button>
                            <button class="btn btn-info" type="button" ng-click="reset()">
                                <i class="fa fa-undo"></i> Reset
                            </button>
                            <button class="btn btn-danger" type="button" ng-click="cancel()">
                                <i class="fa fa-close"></i> Cancel
                            </button>
                        </div>
                    </div>
                </div>
            </form>
        </div>
    </div>
</div>