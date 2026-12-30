<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
        <%@include file="/views/layout/panel-header-form.jsp"%>
        <div class="panel-body">
            <form name="creditForm" class="form-horizontal" novalidate>
                <div class="row">
                    <!-- Column 1 -->
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Customer <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <selectivity list="payerList" property="doc.payerCode" ng-model="doc.payerCode"
                                    name="payerCode" form-name="creditForm" friendly-name="Customer" validation="required"></selectivity>
                            </div>
                        </div>
                        <div class="form-group">
                            <label class="col-md-5 control-label">Agreement Date <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <ng-bs3-datepicker data-ng-model="doc.agreementDate" date-format="DD/MM/YYYY" name="agreementDate"
                                    validation="required" friendly-name="Agreement Date" ng-change="validateDates()"></ng-bs3-datepicker>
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

                    <!-- Column 2 -->
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Currency <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <selectivity list="currencyList" property="doc.currencyCode" ng-model="doc.currencyCode"
                                    name="currencyCode" form-name="creditForm" friendly-name="Currency" validation="required"></selectivity>
                            </div>
                        </div>
                        <div class="form-group">
                            <label class="col-md-5 control-label">Credit Limit <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm text-right" ng-model="doc.creditLimit"
                                    name="creditLimit" validation="required|numeric" friendly-name="Credit Limit" />
                            </div>
                        </div>
                        <div class="form-group">
                            <label class="col-md-5 control-label">Credit Days <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm text-right" ng-model="doc.creditDays"
                                    name="creditDays" validation="required|integer" friendly-name="Credit Days" />
                            </div>
                        </div>
                    </div>

                    <!-- Column 3 -->
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Attach Documents</label>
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
                        <div class="form-group">
                            <label class="col-md-5 control-label">Remarks</label>
                            <div class="col-md-7">
                                <textarea class="form-control" rows="3" ng-model="doc.remarks" name="remarks"></textarea>
                            </div>
                        </div>
                    </div>
                </div>

                <div class="form-actions text-center" style="margin-top:20px">
                    <button class="btn btn-success" type="button" ng-if="!isEdit" ng-click="saveDocument(creditForm)"><i class="fa fa-save"></i> Save</button>
                    <button class="btn btn-success" type="button" ng-if="isEdit" ng-click="update(creditForm)"><i class="fa fa-save"></i> Update</button>
                    <button class="btn btn-info" type="button" ng-click="reset()"><i class="fa fa-undo"></i> Reset</button>
                    <button class="btn btn-danger" type="button" ng-click="cancel()"><i class="fa fa-times"></i> Cancel</button>
                </div>
            </form>
        </div>
    </div>
</div>
