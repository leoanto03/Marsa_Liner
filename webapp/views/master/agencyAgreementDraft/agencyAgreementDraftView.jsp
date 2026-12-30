<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
        <%@include file="/views/layout/panel-header-form.jsp"%>
        <div class="panel-body">
            <form name="agentAgreementForm" class="form-horizontal" novalidate>
                
                <!-- ROW 1 -->
                <div class="row">
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Agent</label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm" ng-model="translo.agentName" ng-disabled="true" />
                            </div>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Agreement Date</label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm" ng-model="translo.disDateNew" ng-disabled="true" />
                            </div>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Principal Activities</label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm" ng-model="translo.principalActivities" ng-disabled="true" />
                            </div>
                        </div>
                    </div>
                </div>

                <!-- ROW 2 -->
                <div class="row">
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Registered Office</label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm" ng-model="translo.regOffice" ng-disabled="true" />
                            </div>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Incorporated In</label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm" ng-model="translo.incorporatedIn" ng-disabled="true" />
                            </div>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Container Damage Repaired</label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm" ng-model="translo.containerDamage" ng-disabled="true" />
                            </div>
                        </div>
                    </div>
                </div>

                <!-- ROW 3 -->
                <div class="row">
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Agent Activities</label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm" ng-model="translo.agentActivities" ng-disabled="true" />
                            </div>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Local Currency</label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm" ng-model="translo.localCurrency" ng-disabled="true" />
                            </div>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Inland Ports</label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm" ng-model="translo.inlandPorts" ng-disabled="true" />
                            </div>
                        </div>
                    </div>
                </div>

                <!-- ROW 4 & 5 (Contact Info + Address Textarea) -->
                <div class="row">
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Contact Person</label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm" ng-model="translo.contactPerson" ng-disabled="true" />
                            </div>
                        </div>
                        <div class="form-group">
                            <label class="col-md-5 control-label">Designation</label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm" ng-model="translo.designation" ng-disabled="true" />
                            </div>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Email</label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm" ng-model="translo.email" ng-disabled="true" />
                            </div>
                        </div>
                        <div class="form-group">
                            <label class="col-md-5 control-label">Phone</label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm" ng-model="translo.phone" ng-disabled="true" />
                            </div>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Address</label>
                            <div class="col-md-7">
                                <textarea class="form-control input-sm" ng-model="translo.address" rows="4" ng-disabled="true" style="resize:none"></textarea>
                            </div>
                        </div>
                    </div>
                </div>

                <!-- ROW 6: COMMISSIONS -->
                <div class="row" style="margin-top:10px">
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Import Commission</label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm" ng-model="translo.importCommission" ng-disabled="true" />
                            </div>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Cross Trade / Nomination</label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm" ng-model="translo.crossTrade" ng-disabled="true" />
                            </div>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Demurrage & Detention</label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm" ng-model="translo.demurrageCommission" ng-disabled="true" />
                            </div>
                        </div>
                    </div>
                </div>

                <!-- ROW 7: COMMISSIONS CONTINUED -->
                <div class="row">
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Export Commission</label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm" ng-model="translo.exportCommission" ng-disabled="true" />
                            </div>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Transshipment</label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm" ng-model="translo.transshipment" ng-disabled="true" />
                            </div>
                        </div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group">
                            <label class="col-md-5 control-label">Reduced Detention</label>
                            <div class="col-md-7">
                                <input type="text" class="form-control input-sm" ng-model="translo.reducedDetentionCommission" ng-disabled="true" />
                            </div>
                        </div>
                    </div>
                </div>

                <!-- ROW 8: REMUNERATION SCHEDULE -->
                <div class="row" style="margin-top:10px; border-top:1px solid #eee; padding-top:10px;">
                    <div class="col-md-4">
                        <div class="form-group"><label class="col-md-5 control-label">Agency Fee</label><div class="col-md-7"><input type="text" class="form-control input-sm" ng-model="translo.agencyFee" ng-disabled="true" /></div></div>
                        <div class="form-group"><label class="col-md-5 control-label">Laden Exports</label><div class="col-md-7"><input type="text" class="form-control input-sm" ng-model="translo.ladenExports" ng-disabled="true" /></div></div>
                        <div class="form-group"><label class="col-md-5 control-label">Laden Imports</label><div class="col-md-7"><input type="text" class="form-control input-sm" ng-model="translo.ladenImports" ng-disabled="true" /></div></div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group"><label class="col-md-5 control-label">Empty Exports</label><div class="col-md-7"><input type="text" class="form-control input-sm" ng-model="translo.emptyExports" ng-disabled="true" /></div></div>
                        <div class="form-group"><label class="col-md-5 control-label">Empty Imports</label><div class="col-md-7"><input type="text" class="form-control input-sm" ng-model="translo.emptyImports" ng-disabled="true" /></div></div>
                        <div class="form-group"><label class="col-md-5 control-label">Agency Communication</label><div class="col-md-7"><input type="text" class="form-control input-sm" ng-model="translo.agencyCommunication" ng-disabled="true" /></div></div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group"><label class="col-md-5 control-label">Conveyance</label><div class="col-md-7"><input type="text" class="form-control input-sm" ng-model="translo.conveyance" ng-disabled="true" /></div></div>
                        <div class="form-group"><label class="col-md-5 control-label">Service Charge</label><div class="col-md-7"><input type="text" class="form-control input-sm" ng-model="translo.serviceCharge" ng-disabled="true" /></div></div>
                    </div>
                </div>

                <!-- ROW 9: TERRITORY / SIGNATORY / BANK (from Excel import) -->
                <div class="row" style="margin-top:10px; border-top:1px solid #eee; padding-top:10px;">
                    <div class="col-md-4">
                        <div class="form-group"><label class="col-md-5 control-label">Territory</label><div class="col-md-7"><input type="text" class="form-control input-sm" ng-model="translo.territory" ng-disabled="true" /></div></div>
                        <div class="form-group"><label class="col-md-5 control-label">Signatory Name</label><div class="col-md-7"><input type="text" class="form-control input-sm" ng-model="translo.signatoryName" ng-disabled="true" /></div></div>
                        <div class="form-group"><label class="col-md-5 control-label">CTM</label><div class="col-md-7"><input type="text" class="form-control input-sm" ng-model="translo.ctm" ng-disabled="true" /></div></div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group"><label class="col-md-5 control-label">Bank Name</label><div class="col-md-7"><input type="text" class="form-control input-sm" ng-model="translo.bankName" ng-disabled="true" /></div></div>
                        <div class="form-group"><label class="col-md-5 control-label">Account No</label><div class="col-md-7"><input type="text" class="form-control input-sm" ng-model="translo.accountNo" ng-disabled="true" /></div></div>
                        <div class="form-group"><label class="col-md-5 control-label">SWIFT</label><div class="col-md-7"><input type="text" class="form-control input-sm" ng-model="translo.swiftCode" ng-disabled="true" /></div></div>
                    </div>
                    <div class="col-md-4">
                        <div class="form-group"><label class="col-md-5 control-label">Bank Address</label><div class="col-md-7"><textarea class="form-control input-sm" ng-model="translo.bankAddress" rows="4" ng-disabled="true" style="resize:none"></textarea></div></div>
                    </div>
                </div>

                <!-- ACTION BUTTONS -->
                <div class="form-actions" style="text-align: center; margin-top: 20px;">
                    <button class="btn btn-danger" type="button" ng-click="cancel()">
                        <i class="fa fa-reply"></i> Back
                    </button>
                </div>
                
            </form>
        </div>
    </div>
</div>