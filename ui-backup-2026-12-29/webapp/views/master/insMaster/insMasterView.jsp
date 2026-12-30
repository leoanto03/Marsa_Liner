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
                                <label class="col-md-5 control-label font-bold">Company :</label>
                                <div class="col-md-7">
                                    <p class="form-control-static">{{doc.company}}</p>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-5 control-label font-bold">Insurance Company :</label>
                                <div class="col-md-7">
                                    <p class="form-control-static">{{doc.insuranceCompany}}</p>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-5 control-label font-bold">Policy Number :</label>
                                <div class="col-md-7">
                                    <p class="form-control-static">{{doc.policyNumber}}</p>
                                </div>
                            </div>
                        </fieldset>
                    </div>

                    <!-- COLUMN 2 -->
                    <div class="col-sm-12 col-md-4 col-lg-4">
                        <fieldset>
                            <div class="form-group">
                                <label class="col-md-5 control-label font-bold">Insurance Type :</label>
                                <div class="col-md-7">
                                    <p class="form-control-static">{{doc.insuranceType}}</p>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-5 control-label font-bold">Policy Start Date :</label>
                                <div class="col-md-7">
                                    <p class="form-control-static">{{doc.policyStartDate | date:'dd-MM-yyyy'}}</p>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-5 control-label font-bold">Policy Expiry Date :</label>
                                <div class="col-md-7">
                                    <p class="form-control-static">{{doc.policyExpiryDate | date:'dd-MM-yyyy'}}</p>
                                </div>
                            </div>
                        </fieldset>
                    </div>

                    <!-- COLUMN 3 -->
                    <div class="col-sm-12 col-md-4 col-lg-4">
                        <fieldset>
                            <div class="form-group">
                                <label class="col-md-5 control-label font-bold">Policy Status :</label>
                                <div class="col-md-7">
                                    <span class="label label-success" ng-if="doc.policyStatus=='ACTIVE'">Active</span>
                                    <span class="label label-warning" ng-if="doc.policyStatus=='EXPIRED'">Expired</span>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-5 control-label font-bold">Attachments :</label>
                                <div class="col-md-7">
                                    <ul class="list-unstyled" style="padding-top: 7px;">
                                        <li ng-repeat="file in attachments"><i class="fa fa-file-pdf-o"></i> {{file.fileName}}</li>
                                        <li ng-if="!attachments.length">No Files attached</li>
                                    </ul>
                                </div>
                            </div>
                        </fieldset>
                    </div>
                </div>

                <!-- Detail Grid (View Mode) -->
                <div class="table-responsive m-t-md">
                    <table class="table table-striped table-bordered">
                        <thead>
                            <tr style="background:linear-gradient(to right, #7266ba 0%, #934288 100%); color:white;">
                                <th class="text-center width_5">S.No</th>
                                <th class="text-center width_20">Risk Type</th>
                                <th class="text-center width_25">Risk Reference</th>
                                <th class="text-center width_15">Deductible (USD)</th>
                                <th class="text-center width_15">Limit (Per Claim)</th>
                                <th class="text-center width_15">Limit (Per Year)</th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr ng-repeat="row in doc.detailList">
                                <td class="text-center">{{$index + 1}}</td>
                                <td>{{row.riskTypeName}}</td>
                                <td>{{row.riskReferenceName}}</td>
                                <td class="text-right">{{row.nilDeductible ? 'NIL' : row.deductibleUsd}}</td>
                                <td class="text-right">{{row.nilLoL ? 'NIL' : row.limitOfLiability}}</td>
                                <td class="text-right">{{row.nilLpY ? 'NIL' : row.limitPerYear}}</td>
                            </tr>
                        </tbody>
                    </table>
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