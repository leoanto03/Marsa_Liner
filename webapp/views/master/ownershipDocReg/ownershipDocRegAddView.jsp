<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
        <%@include file="/views/layout/panel-header-form.jsp"%>

        <div class="panel-body">
            <form class="form-horizontal">
                <div class="row">
                    <!-- COLUMN 1 -->
                    <div class="col-sm-12 col-md-4 col-lg-4">
                        <fieldset>
                            <div class="form-group">
                                <label class="col-md-5 control-label font-bold">Document ID :</label>
                                <div class="col-md-7">
                                    <p class="form-control-static">{{doc.documentId}}</p>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-5 control-label font-bold">Document Name :</label>
                                <div class="col-md-7">
                                    <p class="form-control-static">{{doc.documentName}}</p>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-5 control-label font-bold">Document Number :</label>
                                <div class="col-md-7">
                                    <p class="form-control-static">{{doc.documentNumber}}</p>
                                </div>
                            </div>
                        </fieldset>
                    </div>

                    <!-- COLUMN 2 -->
                    <div class="col-sm-12 col-md-4 col-lg-4">
                        <fieldset>
                            <div class="form-group">
                                <label class="col-md-5 control-label font-bold">Issuing Authority :</label>
                                <div class="col-md-7">
                                    <p class="form-control-static">{{doc.issuingAuthority}}</p>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-5 control-label font-bold">Issue Date :</label>
                                <div class="col-md-7">
                                    <p class="form-control-static">{{doc.issueDate | date:'dd-MM-yyyy'}}</p>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-5 control-label font-bold">Expiry Date :</label>
                                <div class="col-md-7">
                                    <p class="form-control-static">{{doc.expiryDate | date:'dd-MM-yyyy'}}</p>
                                </div>
                            </div>
                        </fieldset>
                    </div>

                    <!-- COLUMN 3 -->
                    <div class="col-sm-12 col-md-4 col-lg-4">
                        <fieldset>
                            <div class="form-group">
                                <label class="col-md-5 control-label font-bold">Status :</label>
                                <div class="col-md-7">
                                    <span class="label label-success" ng-if="doc.status=='ACTIVE'">Active</span>
                                    <span class="label label-warning" ng-if="doc.status=='SOLD'">Sold</span>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-5 control-label font-bold">Asset Type :</label>
                                <div class="col-md-7">
                                    <p class="form-control-static">{{doc.assetType}}</p>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-5 control-label font-bold">Attachments :</label>
                                <div class="col-md-7">
                                    <ul class="list-unstyled" style="padding-top: 7px;">
                                        <li ng-repeat="file in attachments">
                                            <i class="fa fa-paperclip"></i> {{file.fileName}}
                                        </li>
                                        <li ng-if="!attachments.length">No Files</li>
                                    </ul>
                                </div>
                            </div>
                        </fieldset>
                    </div>
                </div>

                <div class="form-actions text-center" style="margin-top:25px">
                    <button class="btn btn-danger" type="button" ng-click="cancel()">
                        <i class="fa fa-arrow-left"></i> Back to List
                    </button>
                </div>
            </form>
        </div>
    </div>
</div>