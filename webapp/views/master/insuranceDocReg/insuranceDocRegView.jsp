<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
        <%@include file="/views/layout/panel-header-form.jsp"%>
        <div class="panel-body">
            <form class="form-horizontal">
                <div class="row">
                    <div class="col-md-4">
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Insurance Company :</label><div class="col-md-7"><p class="form-control-static">{{doc.insuranceCompany}}</p></div></div>
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Policy Number :</label><div class="col-md-7"><p class="form-control-static">{{doc.policyNumber}}</p></div></div>
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Policy Status :</label>
                            <div class="col-md-7"><span class="label" ng-class="doc.policyStatus=='ACTIVE'?'label-success':'label-warning'">{{doc.policyStatus}}</span></div>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Insurance Type :</label><div class="col-md-7"><p class="form-control-static">{{doc.insuranceType}}</p></div></div>
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Start Date :</label><div class="col-md-7"><p class="form-control-static">{{doc.policyStartDate}}</p></div></div>
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Expiry Date :</label><div class="col-md-7"><p class="form-control-static">{{doc.policyExpiryDate}}</p></div></div>
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Attachments :</label>
                            <div class="col-md-7">
                                <ul class="list-unstyled m-t-xs">
                                    <li ng-repeat="file in attachments"><i class="fa fa-paperclip"></i> <a ng-click="downloadFile(file.filePath)" class="text-info" style="cursor:pointer">{{file.fileName}}</a></li>
                                    <li ng-if="!attachments.length">-</li>
                                </ul>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Coverage Amount:</label><div class="col-md-7"><p class="form-control-static">{{doc.coverageAmount}}</p></div></div>
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Premium Amount:</label><div class="col-md-7"><p class="form-control-static">{{doc.premiumAmount}}</p></div></div>
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Interval :</label><div class="col-md-7"><p class="form-control-static">{{doc.paymentInterval}}</p></div></div>
                    </div>
                </div>
                <div class="form-actions text-center m-t-lg">
                    <button class="btn btn-danger" type="button" ng-click="cancel()"><i class="fa fa-arrow-left"></i> Back</button>
                </div>
            </form>
        </div>
    </div>
</div>