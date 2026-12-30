<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
        <%@include file="/views/layout/panel-header-form.jsp"%>
        <div class="panel-body">
            <form name="agentMasterForm" class="form-horizontal" novalidate>
                
                <!-- 2-COLUMN LAYOUT LIKE SFS -->
                <div class="row">
                    <div class="col-md-6">
                        <div class="form-group">
                            <label class="col-md-4 control-label">Agent <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <selectivity list="agentList" property="portagent.agentCode" 
                                    ng-model="portagent.agentCode" name="agentCode"
                                    validation="required" friendly-name="Agent" 
                                    form-name="agentMasterForm" ng-disabled="isEdit"></selectivity>
                            </div>
                        </div>
                        <div class="form-group">
                            <label class="col-md-4 control-label">Evaluation Frequency</label>
                            <div class="col-md-7 inputGroupContainer">
                                <!-- Readonly field populated automatically -->
                                <input type="text" class="form-control input-sm" 
                                       ng-model="portagent.evalFreq" readonly />
                            </div>
                        </div>
                    </div>
                    <div class="col-md-6">
                        <div class="form-group">
                            <label class="col-md-4 control-label">Scheme <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <selectivity list="SchemeList" property="portagent.schemeCode" 
                                    ng-model="portagent.schemeCode" name="schemeCode"
                                    validation="required" friendly-name="Scheme" 
                                    form-name="agentMasterForm" ng-disabled="isEdit"></selectivity>
                            </div>
                        </div>
                        <div class="form-group">
                            <label class="col-md-4 control-label">Frequency <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <selectivity list="frequencyList" property="portagent.frequency" 
                                    ng-model="portagent.frequency" name="frequency"
                                    validation="required" friendly-name="Frequency" 
                                    form-name="agentMasterForm"></selectivity>
                            </div>
                        </div>
                    </div>
                </div>

                <!-- KPI GRID -->
                <div class="table-responsive m-t-md">
                    <table class="table table-striped table-bordered">
                        <thead class="bg-light-blue" style="background:linear-gradient(to right, #7266ba 0%, #934288 100%); color:white;">
                            <tr>
                                <th class="text-center width_40">KPI Category</th>
                                <th class="text-center width_15">Weight(%)</th>
                                <th class="text-center width_15">Score (1-5) <span style="color:red">*</span></th>
                                <th class="text-center width_30">Remarks</th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr ng-repeat="row in portagent.kpiRows">
                                <td><p class="form-control-static">{{row.kpiCategoryName}}</p></td>
                                <td class="text-center">{{row.weight}}</td>
                                <td>
                                    <!-- ng-change added for automatic score calculation -->
                                    <select class="form-control input-sm" 
                                        ng-model="row.score" name="{{'score' + $index}}"
                                        ng-options="s.id as s.text for s in scoreList"
                                        ng-change="calculateFinalScore()"
                                        validation="required" friendly-name="{{'Score for row ' + ($index + 1)}}">
                                        <option value="">--Select--</option>
                                    </select>
                                </td>
                                <td>
                                    <input type="text" class="form-control input-sm" 
                                        ng-model="row.remark" name="{{'remark' + $index}}"
                                        placeholder="Remarks..." />
                                </td>
                            </tr>
                        </tbody>
                        <!-- FOOTER FOR FINAL SCORE -->
                        <tfoot ng-if="portagent.kpiRows.length > 0">
                            <tr class="font-bold">
                                <td colspan="2" class="text-right">Final Calculated Score:</td>
                                <td class="text-center text-success" style="font-size:16px;">{{portagent.finalScore}}</td>
                                <td></td>
                            </tr>
                        </tfoot>
                    </table>
                </div>

                <div class="form-actions text-center" style="margin-top:20px">
                    <button class="btn btn-success" type="button" ng-if="!isEdit" ng-click="save(agentMasterForm)"> 
                        <i class="fa fa-save"></i> Save 
                    </button>
                    <button class="btn btn-success" type="button" ng-if="isEdit" ng-click="update(agentMasterForm)"> 
                        <i class="fa fa-save"></i> Update 
                    </button>
                    <button class="btn btn-danger" type="button" ng-click="cancel()"> 
                        <i class="fa fa-close"></i> Cancel 
                    </button>
                </div>
            </form>
        </div>
    </div>
</div>