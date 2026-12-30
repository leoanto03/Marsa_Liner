<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
        <%@include file="/views/layout/panel-header-form.jsp"%>
        <div class="panel-body">
            <form class="form-horizontal">
                <div class="row">
                    <div class="col-md-4">
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Score From:</label><div class="col-md-7"><p class="form-control-static">{{kpi.scoreFrom}}</p></div></div>
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Interpretation:</label><div class="col-md-7"><p class="form-control-static">{{kpi.interpretation}}</p></div></div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Score To:</label><div class="col-md-7"><p class="form-control-static">{{kpi.scoreTo}}</p></div></div>
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Action Required:</label><div class="col-md-7"><p class="form-control-static">{{kpi.actionRequired}}</p></div></div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Cycle:</label><div class="col-md-7"><p class="form-control-static">{{kpi.cycle}}</p></div></div>
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Status:</label><div class="col-md-7"><span class="label" ng-class="kpi.status?'label-success':'label-danger'">{{kpi.status?'Active':'Inactive'}}</span></div></div>
                    </div>
                </div>
                <div class="form-actions text-center" style="margin-top:25px">
                    <button class="btn btn-danger" type="button" ng-click="cancel()"> <i class="fa fa-arrow-left"></i> Back </button>
                </div>
            </form>
        </div>
    </div>
</div>