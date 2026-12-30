<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
        <%@include file="/views/layout/panel-header-form.jsp"%>
        <div class="panel-body">
            <form class="form-horizontal">
                <div class="row">
                    <div class="col-md-6">
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Active Agent :</label><div class="col-md-7"><p class="form-control-static">{{handOverRequest.activeAgentId}}</p></div></div>
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Port :</label><div class="col-md-7"><p class="form-control-static">{{handOverRequest.activePort}}</p></div></div>
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Country :</label><div class="col-md-7"><p class="form-control-static">{{handOverRequest.activeCountry}}</p></div></div>
                    </div>
                    <div class="col-md-6">
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Pre-Active Agent :</label><div class="col-md-7"><p class="form-control-static">{{handOverRequest.preActiveAgentId}}</p></div></div>
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Port :</label><div class="col-md-7"><p class="form-control-static">{{handOverRequest.preActivePort}}</p></div></div>
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Country :</label><div class="col-md-7"><p class="form-control-static">{{handOverRequest.preActiveCountry}}</p></div></div>
                    </div>
                </div>
                <div class="row m-t-md">
                    <div class="col-md-10 col-md-offset-1">
                        <label class="font-bold">Attached Files :</label>
                        <ul class="list-unstyled"><li ng-repeat="file in handOverRequest.files"><i class="fa fa-file"></i> {{file.filename}}</li><li ng-if="!handOverRequest.files.length">No files</li></ul>
                        <label class="font-bold m-t-sm">Remarks :</label>
                        <p class="form-control-static b-a bg-light p-xs">{{handOverRequest.remarks}}</p>
                    </div>
                </div>
                <div class="form-actions text-center m-t-lg">
                    <button class="btn btn-success" type="button" ng-click="approve()"><i class="fa fa-check"></i> Approve</button>
                    <button class="btn btn-warning" type="button" ng-click="openRejectDialog()"><i class="fa fa-times"></i> Reject</button>
                    <button class="btn btn-danger" type="button" ng-click="cancel()"><i class="fa fa-arrow-left"></i> Back</button>
                </div>
            </form>
        </div>
    </div>
</div>

<!-- REJECT POPUP -->
<script type="text/ng-template" id="rejectPopup">
    <div class="modal-header bg-warning text-white font-bold text-center">Rejection Confirmation</div>
    <div class="modal-body"><textarea class="form-control" ng-model="rej.remarks" rows="4" placeholder="Enter reason for rejection..."></textarea></div>
    <div class="modal-footer text-center">
        <button class="btn btn-info" ng-click="submitReject()">Submit</button>
        <button class="btn btn-danger" ng-click="closeReject()">Cancel</button>
    </div>
</script>