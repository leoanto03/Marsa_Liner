<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
        <%@include file="/views/layout/panel-header-form.jsp"%>
        <div class="panel-body">
            <form name="documentForm" class="form-horizontal" novalidate>
                <div class="row">
                    <!-- Column 1 -->
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Document Name <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm" ng-model="doc.documentName" 
                                    name="documentName" validation="required" friendly-name="Document Name" />
                            </div>
                        </div>
                        <div class="form-group">
                            <label class="col-md-5 control-label">Document Number</label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm" ng-model="doc.documentNumber" name="documentNumber" />
                            </div>
                        </div>
                        <div class="form-group">
                            <label class="col-md-5 control-label">Issuing Authority</label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm" ng-model="doc.issuingAuthority" name="issuingAuthority" />
                            </div>
                        </div>
                        
                        <div class="form-group">
                            <label class="col-md-5 control-label">Attach Documents <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <div class="input-group">
                                    <input type="file" class="form-control" name="fileInput" onchange="angular.element(this).scope().uploadFile(this)" />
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
                    </div>

                    <!-- Column 2 -->
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Document Type</label>
                            <div class="col-md-7">
                                <selectivity list="docTypeList" property="doc.docType" ng-model="doc.docType" 
                                    name="docType" form-name="documentForm" friendly-name="Document Type"></selectivity>
                            </div>
                        </div>
                        <div class="form-group">
                            <label class="col-md-5 control-label">Does it Expire?</label>
                            <div class="col-md-7">
                                <label class="i-checks" style="margin-top:7px;">
                                    <input type="checkbox" ng-model="doc.hasExpiry" ng-change="onExpiryToggle()" /> <i></i> This document has an expiry date
                                </label>
                            </div>
                        </div>
                        <div class="form-group" ng-show="doc.hasExpiry">
                            <label class="col-md-5 control-label">Expiry Date</label>
                            <div class="col-md-7">
                                <ng-bs3-datepicker data-ng-model="doc.expiryDate" date-format="DD/MM/YYYY" name="expiryDate" ng-change="validateDates()"></ng-bs3-datepicker>
                            </div>
                        </div>
                        <div class="form-group">
                            <label class="col-md-5 control-label">Status</label>
                            <div class="col-md-7">
                                <select class="form-control input-sm" ng-model="doc.status" name="status">
                                    <option value="ACTIVE">Active</option>
                                    <option value="EXPIRED">Expired</option>
                                    <option value="INACTIVE">Inactive</option>
                                </select>
                            </div>
                        </div>
                    </div>

                    <!-- Column 3 -->
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Issue Date <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <ng-bs3-datepicker data-ng-model="doc.issueDate" date-format="DD/MM/YYYY" name="issueDate"
                                    validation="required" friendly-name="Issue Date" ng-change="validateDates()"></ng-bs3-datepicker>
                            </div>
                        </div>
                        <div class="form-group">
                            <label class="col-md-5 control-label">Remarks</label>
                            <div class="col-md-7">
                                <textarea class="form-control" rows="3" ng-model="doc.remarks" name="remarks"></textarea>
                            </div>
                        </div>
                    </div>
                </div>

                <div class="form-actions text-center" style="margin-top:20px">
                    <button class="btn btn-success" type="button" ng-if="!isEdit" ng-click="saveDocument(documentForm)"><i class="fa fa-save"></i> Save</button>
                    <button class="btn btn-success" type="button" ng-if="isEdit" ng-click="update(documentForm)"><i class="fa fa-save"></i> Update</button>
                    <button class="btn btn-info" type="button" ng-click="reset()"><i class="fa fa-undo"></i> Reset</button>
                    <button class="btn btn-danger" type="button" ng-click="cancel()"><i class="fa fa-times"></i> Cancel</button>
                </div>
            </form>
        </div>
    </div>
</div>