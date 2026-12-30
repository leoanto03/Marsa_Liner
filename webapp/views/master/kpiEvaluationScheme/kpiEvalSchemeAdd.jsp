<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
        <%@include file="/views/layout/panel-header-form.jsp"%>
        <input type="hidden" value="${form_code}" id="form_code_id">

        <div class="panel-body">
            <form name="entityEvaluationSchemeForm" class="form-horizontal" novalidate>
                <div class="row">
                    <!-- COLUMN 1 -->
                    <div class="col-sm-12 col-md-6">
                        <fieldset>
                            <div class="form-group" ng-if="isEdit">
                                <label class="col-md-4 control-label">ES Code</label>
                                <div class="col-md-7">
                                    <input type="text" class="form-control input-sm" ng-model="kpiEvalScheme.esCode" readonly />
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-4 control-label">Entity <span style="color:red">*</span></label>
                                <div class="col-md-7">
                                    <selectivity list="entityList" property="kpiEvalScheme.entity" 
                                                 ng-model="kpiEvalScheme.entity" name="entity" 
                                                 validation="required" friendly-name="Entity" 
                                                 form-name="entityEvaluationSchemeForm"></selectivity>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-4 control-label">Scheme Name <span style="color:red">*</span></label>
                                <div class="col-md-7 inputGroupContainer">
                                    <input type="text" class="form-control input-sm" ng-model="kpiEvalScheme.schemeName" 
                                           name="schemeName" validation="required" friendly-name="Scheme Name" />
                                </div>
                            </div>
                        </fieldset>
                    </div>

                    <!-- COLUMN 2 -->
                    <div class="col-sm-12 col-md-6">
                        <fieldset>
                            <div class="form-group">
                                <label class="col-md-4 control-label">Evaluation Frequency <span style="color:red">*</span></label>
                                <div class="col-md-7">
                                    <selectivity list="eFreqList" property="kpiEvalScheme.efreq" 
                                                 ng-model="kpiEvalScheme.efreq" name="efreq" 
                                                 validation="required" friendly-name="Frequency" 
                                                 form-name="entityEvaluationSchemeForm"></selectivity>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-4 control-label">Valid From <span style="color:red">*</span></label>
                                <div class="col-md-7">
                                    <ng-bs3-datepicker data-ng-model="kpiEvalScheme.validFrom" name="validFrom" 
                                                       validation="required" friendly-name="Valid From" />
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-4 control-label">Valid Till <span style="color:red">*</span></label>
                                <div class="col-md-7">
                                    <ng-bs3-datepicker data-ng-model="kpiEvalScheme.validTill" name="validTill" 
                                                       validation="required" friendly-name="Valid Till" />
                                </div>
                            </div>
                        </fieldset>
                    </div>
                </div>

                <!-- DETAIL GRID -->
                <div class="table-responsive m-t-md">
                    <table class="table table-striped table-bordered">
                        <thead>
                            <tr style="background:linear-gradient(to right, #0f766e 0%, #934288 100%); color:white;">
                                <th class="text-center width_5">Select</th>
                                <th class="text-center width_60">KPI Category <span style="color:red">*</span></th>
                                <th class="text-center width_35">Percentage (%) <span style="color:red">*</span></th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr ng-repeat="(trIndex,row) in kpiEvalScheme.kpiCatDtl">
                                <td class="text-center"><input type="checkbox" ng-model="row.select"></td>
                                <td>
                                    <selectivity list="kpiCategoriesList" property="row.kpiCategories" 
                                                 ng-model="row.kpiCategories" id="kpiCategories{{trIndex}}"
                                                 ng-change="checkDuplicateInRows(row, trIndex)"></selectivity>
                                </td>
                                <td>
                                    <input type="number" class="form-control input-sm text-right" 
                                           ng-model="row.percentage" min="0" max="100" />
                                </td>
                            </tr>
                        </tbody>
                    </table>
                </div>

                <div class="padding-10">
                    <button ng-click="removeCredRow()" class="btn btn-sm btn-danger" type="button"><i class="fa fa-trash-o"></i></button>
                </div>

                <div class="form-actions" style="margin-top:20px">
                    <button class="btn btn-success" type="button" ng-if="!isEdit" ng-click="save(entityEvaluationSchemeForm)">
                        <i class="fa fa-save"></i> Save
                    </button>
                    <button class="btn btn-success" type="button" ng-if="isEdit" ng-click="update(entityEvaluationSchemeForm)">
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