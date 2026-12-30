<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
        <%@include file="/views/layout/panel-header-form.jsp"%>
        <div class="panel-body">
            <form name="handOverRequestForm" class="form-horizontal" novalidate>
                <div class="row">
                    <!-- LEFT COLUMN -->
                    <div class="col-md-6">
                        <fieldset>
                            <div class="form-group">
                                <label class="col-md-4 control-label">Active Agent <span style="color:red">*</span></label>
                                <div class="col-md-7">
                                    <selectivity list="activeAgentList" property="handOverRequest.activeAgentId" 
                                        ng-model="handOverRequest.activeAgentId" name="activeAgentId"
                                        validation="required" friendly-name="Active Agent" 
                                        form-name="handOverRequestForm"></selectivity>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-4 control-label">Port</label>
                                <div class="col-md-7"><p class="form-control-static b-a bg-light p-xs">{{handOverRequest.activePort || '-'}}</p></div>
                            </div>
                            <!-- <div class="form-group">
                                <label class="col-md-4 control-label">Country</label>
                                <div class="col-md-7"><p class="form-control-static b-a bg-light p-xs">{{handOverRequest.activeCountry || '-'}}</p></div>
                            </div> -->
                            <div class="form-group">
    <label class="col-md-4 control-label">Country</label>
    <div class="col-md-7">
        
        <selectivity list="countryList" property="handOverRequest.activeCountryId" 
            ng-model="handOverRequest.activeCountryId" name="activeCountryId"
            friendly-name="Country" form-name="handOverRequestForm"></selectivity>
    </div>
</div>
                            <div class="form-group">
                                <label class="col-md-4 control-label">Reason for Change</label>
                                <div class="col-md-7">
                                    <textarea class="form-control input-sm" rows="2"
                                        ng-model="handOverRequest.reasonChange" name="reasonChange"
                                        friendly-name="Reason for Change"></textarea>
                                </div>
                            </div>
                        </fieldset>
                    </div>

                    <!-- RIGHT COLUMN -->
                    <div class="col-md-6">
                        <fieldset>
                            <div class="form-group">
                                <label class="col-md-4 control-label">Pre-Active Agent <span style="color:red">*</span></label>
                                <div class="col-md-7">
                                    <selectivity list="preActiveAgentList" property="handOverRequest.preActiveAgentId" 
                                        ng-model="handOverRequest.preActiveAgentId" name="preActiveAgentId"
                                        validation="required" friendly-name="Pre-Active Agent" 
                                        form-name="handOverRequestForm"></selectivity>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-4 control-label">Port</label>
                                <div class="col-md-7"><p class="form-control-static b-a bg-light p-xs">{{handOverRequest.preActivePort || '-'}}</p></div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-4 control-label">Country</label>
                                <div class="col-md-7"><p class="form-control-static b-a bg-light p-xs">{{handOverRequest.preActiveCountry || '-'}}</p></div>
                            </div>

                            <!-- FILE UPLOAD -->
                            <div class="form-group">
                                <label class="control-label col-md-4">File Attachment</label>
                                <div class="col-md-7">
                                    <div class="input-group">
                                        <input type="file" class="form-control" name="fileInput"
                                            onchange="angular.element(this).scope().uploadFile(this)" />
                                        <span class="input-group-btn">
                                            <button class="btn btn-info" type="button" ng-click="adduploadfiles()">
                                                <i class="fa fa-plus"></i>
                                            </button>
                                        </span>
                                    </div>
                                    <ul class="list-unstyled m-t-sm">
                                        <li ng-repeat="file in handOverRequest.files">
                                            <i class="fa fa-paperclip"></i> {{file.filename}}
                                            <i class="fa fa-trash text-danger" style="cursor:pointer; margin-left:10px" 
                                                ng-click="deleteuploadfiles(file.filename)"></i>
                                        </li>
                                    </ul>
                                </div>
                            </div>
                        </fieldset>
                    </div>
                </div>

                <div class="row m-t-md">
                    <div class="col-md-10 col-md-offset-1">
                        <label class="font-bold">Remarks <span style="color:red">*</span></label>
                        <textarea class="form-control" name="remarks" ng-model="handOverRequest.remarks" 
                            rows="3" validation="required" friendly-name="Remarks"></textarea>
                    </div>
                </div>

                <div class="form-actions text-center" style="margin-top:30px">
                    <button class="btn btn-success" type="button" ng-if="!isEdit" ng-click="save(handOverRequestForm)">
                        <i class="fa fa-save"></i> Save
                    </button>
                    <button class="btn btn-primary" type="button" ng-if="!isEdit" ng-click="saveDraft(handOverRequestForm)">
                        <i class="fa fa-file-text-o"></i> Save as Draft
                    </button>
                    <button class="btn btn-success" type="button" ng-if="isEdit" ng-click="update(handOverRequestForm)">
                        <i class="fa fa-save"></i> Update
                    </button>
                    <button class="btn btn-info" type="button" ng-if="isEdit" ng-click="submit(handOverRequestForm)">
                        <i class="fa fa-paper-plane"></i> Submit
                    </button>
                    <button class="btn btn-danger" type="button" ng-click="cancel()">
                        <i class="fa fa-times"></i> Cancel
                    </button>
                </div>
            </form>
        </div>
    </div>
</div>