<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
        <%@include file="/views/layout/panel-header-form.jsp"%>
        <input type="hidden" value="${form_code}" id="form_code_id">

        <div class="panel-body">
            <form name="insuranceTypeForm" class="form-horizontal" novalidate>
                <div class="row">

                    <!-- COLUMN 1 -->
                    <div class="col-sm-12 col-md-4 col-lg-4">
                        <fieldset>
                            <!-- Ins Type Code (Only for Edit) -->
                            <div class="form-group" ng-if="isEdit">
                                <label class="col-md-5 control-label">Ins Type Code</label>
                                <div class="col-md-7 inputGroupContainer">
                                    <input type="text" class="form-control input-sm" ng-model="insuranceType.insTypeCode" readonly />
                                </div>
                            </div>

                            <div class="form-group">
                                <label class="col-md-5 control-label"> Short Name <span style="color:red">*</span> </label>
                                <div class="col-md-7 inputGroupContainer">
                                    <input type="text" class="form-control input-sm" name="insTypeShortName" 
                                           ng-model="insuranceType.insTypeShortName" validation="required" 
                                           friendly-name="Short Name" placeholder="e.g., CONT" maxlength="50" />
                                </div>
                            </div>

                            <div class="form-group">
                                <label class="col-md-5 control-label"> Ins Type Name <span style="color:red">*</span> </label>
                                <div class="col-md-7 inputGroupContainer">
                                    <input type="text" class="form-control input-sm" name="insTypeName" 
                                           ng-model="insuranceType.insTypeName" validation="required" 
                                           friendly-name="Ins Type Name" placeholder="e.g., Container Insurance" maxlength="100" />
                                </div>
                            </div>
                        </fieldset>
                    </div>

                    <!-- COLUMN 2 -->
                    <div class="col-sm-12 col-md-4 col-lg-4">
                        <fieldset>
                            <div class="form-group">
                                <label class="col-md-5 control-label"> Ins Category <span style="color:red">*</span> </label>
                                <div class="col-md-7">
                                    <select class="form-control input-sm" name="insCategory" 
                                            ng-model="insuranceType.insCategory" validation="required" 
                                            friendly-name="Category" ng-change="onCategoryChange(insuranceType.insCategory)">
                                        <option value="">-- Select --</option>
                                        <option value="Container">Container</option>
                                        <option value="Employee">Employee</option>
                                        <option value="Others">Others</option>
                                    </select>
                                </div>
                            </div>

                            <!-- Visible only if Category is "Others" -->
                            <div class="form-group" ng-if="othersFlag">
                                <label class="col-md-5 control-label"> Other Category <span style="color:red">*</span> </label>
                                <div class="col-md-7 inputGroupContainer">
                                    <input type="text" class="form-control input-sm" name="otherCategory" 
                                           ng-model="insuranceType.otherCategory" friendly-name="Other Category" />
                                </div>
                            </div>

                            <div class="form-group">
								    <label class="col-md-5 control-label">Status</label>
								    <div class="col-md-7" style="margin-top: 7px;"> <!-- Added margin-top to align with label -->
								        <label class="i-checks m-b-none" style="display: inline-block; margin-bottom: 0;">
								            <input type="checkbox" ng-model="insuranceType.active">
								            <i></i> 
								        </label>
								        <span class="label label-success" ng-if="insuranceType.active" style="margin-left: 10px; vertical-align: super;">Active</span>
								        <span class="label label-danger" ng-if="!insuranceType.active" style="margin-left: 10px; vertical-align: super;">Inactive</span>
								    </div>
								</div>
                        </fieldset>
                    </div>

                    <!-- COLUMN 3 -->
                    <div class="col-sm-12 col-md-4 col-lg-4">
                        <fieldset>
                            <div class="form-group">
                                <label class="col-md-5 control-label">Description</label>
                                <div class="col-md-7">
                                    <textarea class="form-control" rows="4" ng-model="insuranceType.description" placeholder="Description..."></textarea>
                                </div>
                            </div>
                        </fieldset>
                    </div>

                </div>

                <div class="form-actions" style="margin-top:20px">
                    <button class="btn btn-success" type="button" ng-if="!isEdit" ng-click="saveInsuranceType(insuranceTypeForm)">
                        <i class="fa fa-save"></i> Save
                    </button>
                    <button class="btn btn-success" type="button" ng-if="isEdit" ng-click="updateInsuranceType(insuranceTypeForm)">
                        <i class="fa fa-save"></i> Update
                    </button>
                    <button class="btn btn-info" type="button" ng-click="reset()">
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