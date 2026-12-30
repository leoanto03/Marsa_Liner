<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
        <%@include file="/views/layout/panel-header-form.jsp"%>
        <input type="hidden" value="${form_code}" id="form_code_id">

        <div class="panel-body">
            <form class="form-horizontal">
                <div class="row">

                    <!-- COLUMN 1 -->
                    <div class="col-sm-12 col-md-4 col-lg-4">
                        <fieldset>
                            <div class="form-group">
                                <label class="col-md-5 control-label font-bold">KPI Code :</label>
                                <div class="col-md-7">
                                    <p class="form-control-static">{{kpi.catcode}}</p>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-5 control-label font-bold">KPI Name :</label>
                                <div class="col-md-7">
                                    <p class="form-control-static">{{kpi.catname}}</p>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-5 control-label font-bold">Created By :</label>
                                <div class="col-md-7">
                                    <p class="form-control-static">{{kpi.createdby}}</p>
                                </div>
                            </div>
                        </fieldset>
                    </div>

                    <!-- COLUMN 2 -->
                    <div class="col-sm-12 col-md-4 col-lg-4">
                        <fieldset>
                            <div class="form-group">
                                <label class="col-md-5 control-label font-bold">KPI Short Name :</label>
                                <div class="col-md-7">
                                    <p class="form-control-static">{{kpi.catshortname}}</p>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-5 control-label font-bold">Status :</label>
                                <div class="col-md-7">
                                    <p class="form-control-static">
                                        <span class="label label-success" ng-if="kpi.status">Active</span>
                                        <span class="label label-danger" ng-if="!kpi.status">Inactive</span>
                                    </p>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-5 control-label font-bold">Created Date :</label>
                                <div class="col-md-7">
                                    <p class="form-control-static">{{kpi.createddate}}</p>
                                </div>
                            </div>
                        </fieldset>
                    </div>

                    <!-- COLUMN 3 -->
                    <div class="col-sm-12 col-md-4 col-lg-4">
                        <fieldset>
                            <div class="form-group">
                                <label class="col-md-5 control-label font-bold">Description :</label>
                                <div class="col-md-7">
                                    <p class="form-control-static">{{kpi.description || '-'}}</p>
                                </div>
                            </div>
                            <div class="form-group" ng-if="kpi.modifiedby">
                                <label class="col-md-5 control-label font-bold">Modified By :</label>
                                <div class="col-md-7">
                                    <p class="form-control-static">{{kpi.modifiedby}}</p>
                                </div>
                            </div>
                            <div class="form-group" ng-if="kpi.modifieddate">
                                <label class="col-md-5 control-label font-bold">Modified Date :</label>
                                <div class="col-md-7">
                                    <p class="form-control-static">{{kpi.modifieddate}}</p>
                                </div>
                            </div>
                        </fieldset>
                    </div>

                </div>

                <!-- Footer Action Buttons -->
                <div class="form-actions text-center" style="margin-top:25px">
                    <button class="btn btn-danger" type="button" ng-click="cancel()">
                        <i class="fa fa-arrow-left"></i> Back to List
                    </button>
                </div>
            </form>
        </div>
    </div>
</div>