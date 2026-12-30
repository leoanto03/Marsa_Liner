<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
        <%@include file="/views/layout/panel-header-form.jsp"%>
        <input type="hidden" value="${form_code}" id="form_code_id">

        <div class="panel-body">
            <form name="documentForm" class="form-horizontal" novalidate>
                <div class="row">

                    <!-- COLUMN 1 -->
                    <div class="col-sm-12 col-md-4 col-lg-4">
                        <fieldset>
                            <div class="form-group">
                                <label class="col-md-5 control-label"> Document Name <span style="color:red">*</span> </label>
                                <div class="col-md-7 inputGroupContainer">
                                    <input type="text" class="form-control input-sm" name="documentName" 
                                           ng-model="doc.documentName" validation="required" friendly-name="Document Name" 
                                           placeholder="Registration Certificate" />
                                </div>
                            </div>

                            <div class="form-group">
                                <label class="col-md-5 control-label">Document Number</label>
                                <div class="col-md-7 inputGroupContainer">
                                    <input type="text" class="form-control input-sm" name="documentNumber" ng-model="doc.documentNumber" />
                                </div>
                            </div>

                            <div class="form-group">
                                <label class="col-md-5 control-label">Issuing Authority</label>
                                <div class="col-md-7 inputGroupContainer">
                                    <input type="text" class="form-control input-sm" name="issuingAuthority" ng-model="doc.issuingAuthority" />
                                </div>
                            </div>
                        </fieldset>
                    </div>

                    <!-- COLUMN 2 -->
                    <div class="col-sm-12 col-md-4 col-lg-4">
                        <fieldset>
                            <div class="form-group">
                                <label class="col-md-5 control-label"> Issue Date <span style="color:red">*</span> </label>
                                <div class="col-md-7 inputGroupContainer">
                                    <input type="date" class="form-control" name="issueDate" ng-model="doc.issueDate" 
                                           validation="required" friendly-name="Issue Date" required />
                                </div>
                            </div>

                            <div class="form-group">
                                <label class="col-md-5 control-label">Expiry Date</label>
                                <div class="col-md-7 inputGroupContainer">
                                    <input type="date" class="form-control" name="expiryDate" ng-model="doc.expiryDate" />
                                </div>
                            </div>

                            <div class="form-group">
                                <label class="col-md-5 control-label">Status</label>
                                <div class="col-md-7">
                                    <select class="form-control input-sm" name="status" ng-model="doc.status">
                                        <option value="">-- Select --</option>
                                        <option value="ACTIVE">Active</option>
                                        <option value="SOLD">Sold</option>
                                    </select>
                                </div>
                            </div>
                        </fieldset>
                    </div>

                    <!-- COLUMN 3 -->
                    <div class="col-sm-12 col-md-4 col-lg-4">
                        <fieldset>
                            <div class="form-group">
                                <label class="col-md-5 control-label">Asset Type</label>
                                <div class="col-md-7">
                                    <select class="form-control input-sm" name="assetType" ng-model="doc.assetType">
                                        <option value="">-- Select --</option>
                                        <option value="Container">Container</option>
                                        <option value="Vehicle">Vehicle</option>
                                        <option value="Others">Others</option>
                                    </select>
                                </div>
                            </div>

                            <div class="form-group">
                                <label class="col-md-5 control-label"> Attach Documents <span style="color:red">*</span> </label>
                                <div class="col-md-7">
                                    <input type="file" class="form-control" name="documents" multiple 
                                           onchange="angular.element(this).scope().onFileSelect(this.files)" />
                                </div>
                            </div>

                            <div class="form-group">
                                <label class="col-md-5 control-label">Remarks</label>
                                <div class="col-md-7">
                                    <textarea class="form-control" rows="2" ng-model="doc.remarks"></textarea>
                                </div>
                            </div>
                        </fieldset>
                    </div>

                </div>

                <div class="form-actions" style="margin-top:20px">
                    <button class="btn btn-success" type="button" ng-if="!isEdit" ng-click="saveDocument(documentForm)">
                        <i class="fa fa-save"></i> Save
                    </button>
                    <button class="btn btn-success" type="button" ng-if="isEdit" ng-click="update(documentForm)">
                        <i class="fa fa-save"></i> Update
                    </button>
                    <button class="btn btn-info" type="button" ng-click="reset()">
                        <i class="fa fa-undo"></i> Reset
                    </button>
                    <button class="btn btn-danger" type="button" ng-click="cancel()">
                        <i class="fa fa-close"></i> Cancel
                    </button>
                </div>
            </form>
        </div>
    </div>
</div>