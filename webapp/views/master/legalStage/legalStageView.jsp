<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-list">
        <%@include file="/views/layout/panel-header-form.jsp"%>

        <form name="legalform" class="form-horizontal">
            <div class="panel-body">
                <div class="row form-section">

                    <!-- Left column -->
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label text-right">Legal Name</label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm"
                                    data-ng-model="legal.legalName" disabled="true"/>
                            </div>
                        </div>
                        <div class="form-group">
                            <label class="col-md-5 control-label text-right">Created By</label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm"
                                    data-ng-model="legal.createdby" disabled="true"/>
                            </div>
                        </div>
                        <div class="form-group">
                            <label class="col-md-5 control-label text-right">Modified By</label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm"
                                    data-ng-model="legal.modifiedby" disabled="true"/>
                            </div>
                        </div>
                    </div>

                    <!-- Middle column -->
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label text-right">Flow Order No</label>
                            <div class="col-md-7">
                                <input type="number" class="form-control input-sm"
                                    data-ng-model="legal.flowOrderNo" disabled="true"/>
                            </div>
                        </div>
                        <div class="form-group">
                            <label class="col-md-5 control-label text-right">Created Date</label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm"
                                    data-ng-model="legal.createddate" disabled="true"/>
                            </div>
                        </div>
                        <div class="form-group">
                            <label class="col-md-5 control-label text-right">Modified Date</label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm"
                                    data-ng-model="legal.modifieddate" disabled="true"/>
                            </div>
                        </div>
                    </div>

                    <!-- Right column -->
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label text-right">Status</label>
                            <div class="col-md-7">
                                <div class="checkbox">
                                    <label class="i-checks">
                                        <input type="checkbox" ng-model="legal.status" disabled/> <i></i>
                                    </label>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>

                <!-- Buttons -->
                <div class="form-actions text-center" style="margin-top: 25px; margin-bottom: 15px;">
                    <button class="btn btn-danger" ng-click="cancel()" type="button">
                        <i class="fa fa-close"></i> Back
                    </button>
                </div>
            </div>
        </form>
    </div>
</div>