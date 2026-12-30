



<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
        <%@include file="/views/layout/panel-header-form.jsp"%>
        <div class="panel-body">
            <form name="deadFreightForm" class="form-horizontal" novalidate>
                <div class="row">
                    <!-- Row 1 -->
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Party Involved <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <selectivity list="freightPartiesList" property="freight.feederOperator" 
                                    ng-model="freight.feederOperator" validation="required" 
                                    friendly-name="Party Involved" name="feederOperator" form-name="deadFreightForm"></selectivity>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Service <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <selectivity list="serviceList" property="freight.service" 
                                    ng-model="freight.service" validation="required" 
                                    friendly-name="Service" name="service" form-name="deadFreightForm"
                                    ng-change="onServiceChange()"></selectivity>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Vessel <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <selectivity list="vesselList" property="freight.vessel" 
                                    ng-model="freight.vessel" validation="required" 
                                    friendly-name="Vessel" name="vessel" form-name="deadFreightForm"></selectivity>
                            </div>
                        </div>
                    </div>
                </div>

                <div class="row">
                    <!-- Row 2 -->
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Valid From <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <ng-bs3-datepicker data-ng-model="freight.validFrom" name="validFrom" 
                                    validation="required" friendly-name="Valid From" form-name="deadFreightForm" 
                                    data-date-format="DD/MM/YYYY" placeholder="dd/mm/yyyy" />
                            </div>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Valid Till <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <ng-bs3-datepicker data-ng-model="freight.validTill" name="validTill" 
                                    validation="required" friendly-name="Valid Till" form-name="deadFreightForm" 
                                    data-date-format="DD/MM/YYYY" placeholder="dd/mm/yyyy" />
                            </div>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Remarks <span style="color:red">*</span></label>
                            <div class="col-md-7">
                                <textarea class="form-control input-sm" ng-model="freight.remarks" 
                                    name="remarks" rows="2" validation="required" 
                                    friendly-name="Remarks"></textarea>
                            </div>
                        </div>
                    </div>
                </div>

                <!-- File Upload Section -->
                <div class="row m-t-sm">
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">File Upload</label>
                            <div class="col-md-7">
                                <div class="input-group">
                                    <input type="file" class="form-control btn-primary" name="fileInput"
                                        onchange="angular.element(this).scope().uploadFile(this)" />
                                    <span class="input-group-btn">
                                        <button class="btn btn-info" type="button" ng-click="adduploadfiles()">
                                            <i class="fa fa-plus"></i>
                                        </button>
                                    </span>
                                </div>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-8">
                        <div ng-repeat="file in freight.files" class="m-b-xs" style="display:inline-block; margin-right:10px;">
                            <span class="label label-info">{{$index + 1}}. {{file.fileName}}</span>
                            <button class="btn btn-xs btn-danger" type="button" ng-click="deleteuploadfiles(file.fileName)">
                                <i class="fa fa-trash"></i>
                            </button>
                        </div>
                    </div>
                </div>

                <!-- Detail Table -->
                <div class="table-responsive m-t-md">
                    <table class="table table-striped table-bordered">
                        <thead>
                            <tr class="bg-light-blue">
                                <th class="text-center width_5">Select</th>
                                <th class="text-center width_35">Terminal</th>
                                <th class="text-center width_35">Port</th>
                                <th class="text-center width_25">Amount (USD)</th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr ng-repeat="(trIndex, row) in freight.freightdtlList">
                                <td class="text-center">
                                    <label class="i-checks m-b-none">
                                        <input type="checkbox" ng-model="row.select"><i></i>
                                    </label>
                                </td>
                                <td>
								    <selectivity list="termlist" property="row.polterminal" ng-model="row.polterminal"
								        name="{{'terminal' + trIndex}}" validation="required" 
								        friendly-name="{{'Terminal at row ' + ($index+1)}}"
								        ng-change="onTerminalChange(row)"></selectivity>
								</td>
                                <td>
                                    <p class="form-control-static" style="font-weight: bold; padding-left: 10px;">{{row.pol}}</p>
                                </td>
                                <td>
                                    <input type="number" class="form-control input-sm text-right" ng-model="row.amountUsd"
                                        name="{{'amountUsd' + trIndex}}" />
                                </td>
                            </tr>
                        </tbody>
                    </table>
                </div>

                <div class="padding-10">
                    <button class="btn btn-sm btn-info" type="button" ng-click="addFollowUpRow()">
                        <i class="fa fa-plus"></i> Add Row
                    </button>
                    <button class="btn btn-sm btn-danger" type="button" ng-click="removeFollowUpRow()">
                        <i class="fa fa-trash"></i> Delete Row
                    </button>
                </div>

                <div class="form-actions text-center" style="margin-top:20px">
                    <button class="btn btn-success" type="button" ng-if="!isEdit" ng-click="save(deadFreightForm)"> 
                        <i class="fa fa-save"></i> Save 
                    </button>
                    <button class="btn btn-success" type="button" ng-if="isEdit" ng-click="update(deadFreightForm)"> 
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