<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
        <%@include file="/views/layout/panel-header-form.jsp"%>
        <div class="panel-body">
            <form class="form-horizontal">
                <div class="row">
                    <div class="col-md-4">
                        <label class="col-md-5 control-label font-bold">Party Involved:</label>
                        <div class="col-md-7"><p class="form-control-static">{{freight.feederOperator}}</p></div>
                    </div>
                    <div class="col-md-4">
                        <label class="col-md-5 control-label font-bold">Service:</label>
                        <div class="col-md-7"><p class="form-control-static">{{freight.service}}</p></div>
                    </div>
                    <div class="col-md-4">
                        <label class="col-md-5 control-label font-bold">Vessel:</label>
                        <div class="col-md-7"><p class="form-control-static">{{freight.vessel}}</p></div>
                    </div>
                </div>

                <div class="table-responsive m-t-md">
                    <table class="table table-bordered">
                        <thead><tr><th>Terminal</th><th>Port</th><th class="text-right">Amount (USD)</th></tr></thead>
                        <tbody>
                            <tr ng-repeat="row in freight.freightdtlList">
                                <td>{{row.polterminal}}</td>
                                <td>{{row.pol}}</td>
                                <td class="text-right">{{row.amountUsd | number:2}}</td>
                            </tr>
                        </tbody>
                    </table>
                </div>

                <div class="form-actions text-center">
                    <button class="btn btn-danger" type="button" ng-click="cancel()"><i class="fa fa-arrow-left"></i> Back</button>
                </div>
            </form>
        </div>
    </div>
</div>