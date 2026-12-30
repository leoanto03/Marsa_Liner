<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-list">
        <%@include file="/views/layout/panel-header-form.jsp"%>
        <input type="hidden" value="${form_code}" id="form_code_id">

        <form name="legalform" class="form-horizontal" novalidate>
            <div class="panel-body">
                <div class="row">
                    <!-- First Row : Legal Name -->
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">
                                Legal Name<span style="color: red;">*</span>
                            </label>
                            <div class="col-md-7 inputGroupContainer">
                                <input type="text" class="form-control input-sm"
                                       validation="required" form-name="legalform"
                                       friendly-name="Legal Name"
                                       ng-model="legal.legalName" name="legalName" />
                            </div>
                        </div>
                    </div>

                    <!-- FLOW ORDER NUMBER -->
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">
                                Flow Order Number<span style="color: red;">*</span>
                            </label>
                            <div class="col-md-7 inputGroupContainer">
                                <input type="number" class="form-control input-sm"
                                       validation="required" form-name="legalform"
                                       data-ng-model="legal.flowOrderNo"
                                       name="flowOrderNo"
                                       friendly-name="Flow Order Number" />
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
                                        <input type="checkbox" id="status" class="checkbox style-0"
                                               name="status" ng-model="legal.status" />
                                        <i></i>
                                    </label>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
            
            <!-- Buttons -->
            <div class="form-actions">
                <div class="row">
                    <div class="col-md-12 text-center" style="margin-bottom:15px;">
                        <button class="btn btn-success" ng-if="!isEdit" ng-click="save(legalform)">
                            <i class="fa fa-save"></i> Save
                        </button>

                        <button class="btn btn-success" ng-if="isEdit" ng-click="update(legalform)">
                            <i class="fa fa-save"></i> Update
                        </button>

                        <button class="btn btn-info" type="button" ng-click="reset()">
                            <i class="fa fa-undo"></i> Reset
                        </button>

                        <button class="btn btn-danger" ng-click="cancel()" type="button">
                            <i class="fa fa-close"></i> Cancel
                        </button>
                    </div>
                </div>
            </div>
        </form>
    </div>
</div>