<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
        <%@include file="/views/layout/panel-header-form.jsp"%>
        <div class="panel-body">
            <form class="form-horizontal">
                <div class="row">
                    <div class="col-md-4">
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Document ID:</label><div class="col-md-7"><p class="form-control-static">{{doc.documentId}}</p></div></div>
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Document Name:</label><div class="col-md-7"><p class="form-control-static">{{doc.documentName}}</p></div></div>
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Document No:</label><div class="col-md-7"><p class="form-control-static">{{doc.documentNumber}}</p></div></div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Authority:</label><div class="col-md-7"><p class="form-control-static">{{doc.issuingAuthority || '-'}}</p></div></div>
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Issue Date:</label><div class="col-md-7"><p class="form-control-static">{{doc.issueDate | date:'dd-MM-yyyy'}}</p></div></div>
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Expiry Date:</label><div class="col-md-7"><p class="form-control-static">{{doc.expiryDate | date:'dd-MM-yyyy'}}</p></div></div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group"><label class="col-md-5 control-label font-bold">Status:</label>
                            <div class="col-md-7">
                                <span class="label" ng-class="doc.status=='ACTIVE'?'label-success':(doc.status=='EXPIRED'?'label-warning':'label-default')">{{doc.status}}</span>
                            </div>
                        </div>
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