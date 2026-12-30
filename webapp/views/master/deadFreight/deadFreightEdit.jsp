<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
        <%@include file="/views/layout/panel-header-form.jsp"%>
        <div class="panel-body">
            <form name="deadFreightForm" class="form-horizontal" novalidate>
                <div class="row">
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Party Involved <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <selectivity list="freightPartiesList" property="freight.feederOperator" ng-model="freight.feederOperator" validation="required" friendly-name="Party" form-name="deadFreightForm"></selectivity>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Service <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <selectivity list="serviceList" property="freight.service" ng-model="freight.service" validation="required" friendly-name="Service" form-name="deadFreightForm"></selectivity>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Vessel <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <selectivity list="vesselList" property="freight.vessel" ng-model="freight.vessel" validation="required" friendly-name="Vessel" form-name="deadFreightForm"></selectivity>
                            </div>
                        </div>
                    </div>
                </div>

                <div class="row m-t-sm">
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Valid From</label>
                            <div class="col-md-7"><ng-bs3-datepicker data-ng-model="freight.validFrom" /></div>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Valid Till</label>
                            <div class="col-md-7"><ng-bs3-datepicker data-ng-model="freight.validTill" /></div>
                        </div>
                    </div>
                </div>

                <div class="table-responsive m-t-md">
                    <table class="table table-striped table-bordered">
                        <thead><tr class="dataTables-Main-Head"><th class="width_5">Select</th><th class="width_45">Terminal</th><th class="width_50">Port</th></tr></thead>
                        <tbody>
                            <tr ng-repeat="(trIndex, row) in freight.freightdtlList">
                                <td class="text-center"><input type="checkbox" ng-model="row.select"></td>
                                <td><selectivity list="termlist" property="row.polterminal" ng-model="row.polterminal"></selectivity></td>
                                <td><p class="form-control-static">{{row.pol}}</p></td>
                            </tr>
                        </tbody>
                    </table>
                </div>

                <div class="form-actions">
                    <button class="btn btn-success" type="button" ng-click="update(deadFreightForm)"><i class="fa fa-save"></i> Update</button>
                    <button class="btn btn-danger" type="button" ng-click="cancel()"><i class="fa fa-close"></i> Cancel</button>
                </div>
            </form>
        </div>
    </div>
</div>