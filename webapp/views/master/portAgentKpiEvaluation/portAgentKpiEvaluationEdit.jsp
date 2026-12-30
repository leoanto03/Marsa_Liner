<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
        <%@include file="/views/layout/panel-header-form.jsp"%>
        <div class="panel-body">
            <form name="agentMasterForm" class="form-horizontal" novalidate>
                <div class="row">
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Agent</label>
                            <div class="col-md-7">
                                <p class="form-control-static font-bold">{{portagent.agentName}}</p>
                                <input type="hidden" ng-model="portagent.agentCode" />
                            </div>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Scheme</label>
                            <div class="col-md-7">
                                <p class="form-control-static font-bold">{{portagent.schemeName}}</p>
                                <input type="hidden" ng-model="portagent.schemeCode" />
                            </div>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Frequency <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <selectivity list="frequencyList" property="portagent.frequency" 
                                             ng-model="portagent.frequency" validation="required" 
                                             friendly-name="Frequency" form-name="agentMasterForm"></selectivity>
                            </div>
                        </div>
                    </div>
                </div>

                <!-- KPI SCORING GRID -->
                <div class="table-responsive m-t-md">
                    <table class="table table-striped table-bordered">
                        <thead>
                            <tr style="background:linear-gradient(to right, #0f766e 0%, #934288 100%); color:white;">
                                <th class="text-center width_40">KPI Category</th>
                                <th class="text-center width_15">Weight(%)</th>
                                <th class="text-center width_15">Score (1-5)</th>
                                <th class="text-center width_30">Remarks</th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr ng-repeat="row in portagent.kpiRows">
                                <td>{{row.kpiCategoryName}}</td>
                                <td class="text-center">{{row.weight}}</td>
                                <td>
                                    <select class="form-control input-sm" ng-model="row.score" 
                                            ng-options="s.id as s.text for s in scoreList" 
                                            ng-change="calculateFinalScore()"></select>
                                </td>
                                <td><input type="text" class="form-control input-sm" ng-model="row.remark" /></td>
                            </tr>
                        </tbody>
                        <tfoot>
                            <tr class="font-bold">
                                <td colspan="2" class="text-right">Final Calculated Score:</td>
                                <td class="text-center text-primary" style="font-size:16px;">{{portagent.finalScore}}</td>
                                <td></td>
                            </tr>
                        </tfoot>
                    </table>
                </div>

                <div class="form-actions" style="margin-top:20px">
                    <button class="btn btn-success" type="button" ng-click="update(agentMasterForm)">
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