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
                                <label class="col-md-5 control-label font-bold">Ins Type Code :</label>
                                <div class="col-md-7">
                                    <p class="form-control-static">{{insuranceType.insTypeCode}}</p>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-5 control-label font-bold">Short Name :</label>
                                <div class="col-md-7">
                                    <p class="form-control-static">{{insuranceType.insTypeShortName}}</p>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-5 control-label font-bold">Ins Type Name :</label>
                                <div class="col-md-7">
                                    <p class="form-control-static">{{insuranceType.insTypeName}}</p>
                                </div>
                            </div>
                        </fieldset>
                    </div>

                    <!-- COLUMN 2 -->
                    <div class="col-sm-12 col-md-4 col-lg-4">
                        <fieldset>
                            <div class="form-group">
                                <label class="col-md-5 control-label font-bold">Ins Category :</label>
                                <div class="col-md-7">
                                    <span class="label label-primary">{{insuranceType.insCategory}}</span>
                                </div>
                            </div>
                            <div class="form-group" ng-if="othersFlag">
                                <label class="col-md-5 control-label font-bold">Other Category :</label>
                                <div class="col-md-7">
                                    <p class="form-control-static">{{insuranceType.otherCategory}}</p>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-5 control-label font-bold">Status :</label>
                                <div class="col-md-7">
                                    <span class="label label-success" ng-if="insuranceType.active">Active</span>
                                    <span class="label label-danger" ng-if="!insuranceType.active">Inactive</span>
                                </div>
                            </div>
                        </fieldset>
                    </div>

                    <!-- COLUMN 3 -->
                    <div class="col-sm-12 col-md-4 col-lg-4">
                        <fieldset>
                            <div class="form-group">
                                <label class="col-md-5 control-label font-bold">Created By :</label>
                                <div class="col-md-7">
                                    <p class="form-control-static">{{insuranceType.createdBy}}</p>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-5 control-label font-bold">Created Date :</label>
                                <div class="col-md-7">
                                    <p class="form-control-static">{{insuranceType.createdDate | date:'dd-MM-yyyy'}}</p>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-5 control-label font-bold">Description :</label>
                                <div class="col-md-7">
                                    <p class="form-control-static">{{insuranceType.description || '-'}}</p>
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