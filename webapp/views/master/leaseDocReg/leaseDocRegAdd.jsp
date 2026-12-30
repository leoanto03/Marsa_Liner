<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
        <%@include file="/views/layout/panel-header-form.jsp"%>
        <div class="panel-body">
            <form name="documentForm" class="form-horizontal" novalidate>
                <div class="row">
                    <!-- COLUMN 1 -->
                    <div class="col-sm-12 col-md-4">
                        <fieldset>
                            <div class="form-group">
                                <label class="col-md-5 control-label">Document Name<span style="color:red">*</span></label>
                                <div class="col-md-7">
                                    <input type="text" class="form-control input-sm" name="documentName" ng-model="doc.documentName" validation="required" friendly-name="Document Name" placeholder="Lease Agreement" />
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-5 control-label">Document Number<span style="color:red">*</span></label>
                                <div class="col-md-7">
                                    <input type="text" class="form-control input-sm" name="documentNumber" ng-model="doc.documentNumber" validation="required" friendly-name="Document Number" />
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-5 control-label">Issuing Authority</label>
                                <div class="col-md-7">
                                    <input type="text" class="form-control input-sm" ng-model="doc.issuingAuthority" />
                                </div>
                            </div>
                        </fieldset>
                    </div>

                    <!-- COLUMN 2 -->
                    <div class="col-sm-12 col-md-4">
                        <fieldset>
                            <div class="form-group">
                                <label class="col-md-5 control-label">Issue Date<span style="color:red">*</span></label>
                                <div class="col-md-7">
                                    <input type="date" class="form-control" name="issueDate" ng-model="doc.issueDate" ng-change="validateDates()" required />
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-5 control-label">Expiry Date</label>
                                <div class="col-md-7">
                                    <input type="date" class="form-control" ng-model="doc.expiryDate" ng-change="validateDates()" />
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-5 control-label">Status</label>
                                <div class="col-md-7">
                                    <select class="form-control input-sm" ng-model="doc.status">
                                        <option value="">-- Select --</option>
                                        <option value="ACTIVE">Active</option>
                                        <option value="EXPIRED">Expired</option>
                                        <option value="INACTIVE">Inactive</option>
                                    </select>
                                </div>
                            </div>
                        </fieldset>
                    </div>

                    <!-- COLUMN 3 -->
                    <div class="col-sm-12 col-md-4">
                        <fieldset>
                            <div class="form-group">
                                <label class="col-md-5 control-label">Attach Documents<span style="color:red">*</span></label>
                                <div class="col-md-7">
                                    <div class="input-group">
                                        <input type="file" class="form-control" onchange="angular.element(this).scope().uploadFile(this)" />
                                        <span class="input-group-btn">
                                            <button class="btn btn-info" type="button" ng-click="adduploadfilesTax()"><i class="fa fa-plus"></i></button>
                                        </span>
                                    </div>
                                    <ul class="list-unstyled m-t-sm">
                                        <li ng-repeat="file in doc.filestax">
                                            <i class="fa fa-paperclip"></i> <a ng-click="downloadFile(file.filepath)" class="text-info">{{file.filename}}</a>
                                            <i class="fa fa-trash text-danger" style="cursor:pointer; margin-left:10px" ng-click="deleteuploadfilestax(file.filename)"></i>
                                        </li>
                                    </ul>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-5 control-label">Remarks</label>
                                <div class="col-md-7">
                                    <textarea class="form-control" rows="3" ng-model="doc.remarks"></textarea>
                                </div>
                            </div>
                        </fieldset>
                    </div>
                </div>

                <div class="form-actions text-center m-t-lg">
                    <button class="btn btn-success" type="button" ng-if="!isEdit" ng-click="saveDocument(documentForm)"><i class="fa fa-save"></i> Save</button>
                    <button class="btn btn-success" type="button" ng-if="isEdit" ng-click="update(documentForm)"><i class="fa fa-save"></i> Update</button>
                    <button class="btn btn-info" type="button" ng-click="reset()"><i class="fa fa-undo"></i> Reset</button>
                    <button class="btn btn-danger" type="button" ng-click="cancel()"><i class="fa fa-times"></i> Cancel</button>
                </div>
            </form>
        </div>
    </div>
</div>