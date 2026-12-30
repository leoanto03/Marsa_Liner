<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
        <%@include file="/views/layout/panel-header-form.jsp"%>
        <div class="panel-body">
            <form class="form-horizontal">
                <div class="row">
                    <div class="col-md-6">
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Request Code :</label><div class="col-md-7"><p class="form-control-static text-primary font-bold">{{handOverRequest.horCode}}</p></div></div>
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Old Agent :</label><div class="col-md-7"><p class="form-control-static">{{handOverRequest.activeAgentId}}</p></div></div>
                    </div>
                    <div class="col-md-6">
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Status :</label><div class="col-md-7"><span class="label label-success">{{handOverRequest.status}}</span></div></div>
                        <div class="form-group"><label class="col-md-5 control-label font-bold">New Agent :</label><div class="col-md-7"><p class="form-control-static">{{handOverRequest.preActiveAgentId}}</p></div></div>
                    </div>
                </div>
                <div class="row m-t-md">
                    <div class="col-md-10 col-md-offset-1">
                        <label class="font-bold">Reason for Change :</label><p class="form-control-static">{{handOverRequest.reasonChange || '-'}}</p>
                        <label class="font-bold m-t-sm">Remarks :</label><p class="form-control-static b-a bg-light p-xs">{{handOverRequest.remarks}}</p>
                    </div>
                </div>
                <div class="form-actions text-center m-t-lg">
                    <button class="btn btn-danger" type="button" ng-click="cancel()"><i class="fa fa-arrow-left"></i> Back</button>
                </div>
            </form>
        </div>
    </div>
</div>