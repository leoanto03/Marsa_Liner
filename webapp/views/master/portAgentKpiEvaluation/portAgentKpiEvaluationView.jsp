<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default">
        <div class="panel-heading font-bold" style="background:#0f766e; color:white;">
            KPI Evaluation Details - {{doc.portcode}}
            <button type="button" class="close" ng-click="closePopup()" style="color:white; opacity:1;">&times;</button>
        </div>
        <div class="panel-body">
            <form class="form-horizontal">
                <div class="row">
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label font-bold">Agent :</label>
                            <div class="col-md-7"><p class="form-control-static">{{doc.agentName}}</p></div>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label font-bold">Scheme :</label>
                            <div class="col-md-7"><p class="form-control-static">{{doc.schemeName}}</p></div>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label font-bold">Frequency :</label>
                            <div class="col-md-7"><p class="form-control-static">{{doc.frequencyText}}</p></div>
                        </div>
                    </div>
                </div>

                <div class="table-responsive m-t-md">
                    <table class="table table-bordered table-condensed bg-white">
                        <thead>
                            <tr style="background:#eee;">
                                <th>KPI Category</th>
                                <th class="text-center">Weight(%)</th>
                                <th class="text-center">Score</th>
                                <th>Remarks</th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr ng-repeat="row in doc.kpiRows">
                                <td>{{row.kpiCategoryName}}</td>
                                <td class="text-center">{{row.weight}}%</td>
                                <td class="text-center font-bold text-success">{{row.score}}</td>
                                <td>{{row.remark || '-'}}</td>
                            </tr>
                        </tbody>
                        <tfoot style="background:#f9f9f9;">
                            <tr class="font-bold">
                                <td colspan="2" class="text-right">Total Weighted Score:</td>
                                <td class="text-center text-primary" style="font-size:15px;">{{doc.finalScore}}</td>
                                <td>
                                    <span class="label label-info">{{doc.interpretation}}</span>
                                </td>
                            </tr>
                        </tfoot>
                    </table>
                </div>

                <div class="form-actions text-center m-t-md">
                    <button class="btn btn-danger btn-sm" type="button" ng-click="closePopup()">
                        <i class="fa fa-close"></i> Close
                    </button>
                </div>
            </form>
        </div>
    </div>
</div>