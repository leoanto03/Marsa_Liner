<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
        <%@include file="/views/layout/panel-header-form.jsp"%>
        <div class="panel-body">
            <form class="form-horizontal">
                <div class="row">
                    <div class="col-md-6">
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Quarter :</label><div class="col-md-7"><p class="form-control-static">{{qr.quarterCode}}</p></div></div>
                        <div class="form-group"><label class="col-md-5 control-label font-bold">SR Number :</label><div class="col-md-7"><p class="form-control-static">{{qr.srNumber}}</p></div></div>
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Date :</label><div class="col-md-7"><p class="form-control-static">{{qr.reportDate}}</p></div></div>
                    </div>
                    <div class="col-md-6">
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Open :</label><div class="col-md-7"><p class="form-control-static">{{qr.openDate}}</p></div></div>
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Close :</label><div class="col-md-7"><p class="form-control-static">{{qr.closeDate}}</p></div></div>
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Status :</label><div class="col-md-7"><p class="form-control-static">{{qr.status ? 'Active' : 'InActive'}}</p></div></div>
                    </div>
                </div>
                <div class="row">
                    <div class="col-md-12">
                        <div class="form-group"><label class="col-md-2 control-label font-bold">Remarks :</label><div class="col-md-10"><p class="form-control-static">{{qr.remarks}}</p></div></div>
                    </div>
                </div>
                <div class="form-actions text-center m-t-lg">
                    <button class="btn btn-danger" type="button" ng-click="cancel()"><i class="fa fa-arrow-left"></i> Back</button>
                </div>
            </form>
        </div>
    </div>
</div>
