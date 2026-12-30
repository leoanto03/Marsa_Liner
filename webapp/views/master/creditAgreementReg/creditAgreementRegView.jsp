<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
        <%@include file="/views/layout/panel-header-form.jsp"%>
        <div class="panel-body">
            <form class="form-horizontal">
                <div class="row">
                    <div class="col-md-4">
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Credit ID:</label><div class="col-md-7"><p class="form-control-static">{{doc.creditId}}</p></div></div>
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Customer:</label><div class="col-md-7"><p class="form-control-static">{{doc.payerName}}</p></div></div>
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Agreement Date:</label><div class="col-md-7"><p class="form-control-static">{{doc.agreementDate}}</p></div></div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Currency:</label><div class="col-md-7"><p class="form-control-static">{{doc.currencyCode}}</p></div></div>
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Credit Limit:</label><div class="col-md-7"><p class="form-control-static text-right">{{doc.creditLimit}}</p></div></div>
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Credit Days:</label><div class="col-md-7"><p class="form-control-static text-right">{{doc.creditDays}}</p></div></div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Status:</label><div class="col-md-7"><span class="label label-info m-t-sm inline">{{doc.status}}</span></div></div>
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Remarks:</label><div class="col-md-7"><p class="form-control-static">{{doc.remarks || '-'}}</p></div></div>
                        <div class="form-group">
                            <label class="col-md-5 control-label font-bold">Attachments:</label>
                            <div class="col-md-7">
                                <ul class="list-unstyled m-t-xs">
                                    <li ng-repeat="file in doc.attachments"><i class="fa fa-paperclip"></i> <a ng-click="downloadFile(file.filePath)" class="text-info">{{file.fileName}}</a></li>
                                    <li ng-if="!doc.attachments.length">-</li>
                                </ul>
                            </div>
                        </div>
                    </div>
                </div>
                <div class="form-actions text-center m-t-lg">
                    <button class="btn btn-danger" type="button" ng-click="cancel()"><i class="fa fa-arrow-left"></i> Back</button>
                </div>
            </form>
        </div>
    </div>
</div>
