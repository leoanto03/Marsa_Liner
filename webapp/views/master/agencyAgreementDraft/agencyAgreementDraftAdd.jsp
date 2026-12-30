<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
        <%@include file="/views/layout/panel-header-form.jsp"%>
<div class="panel-body">
    <form name="agentAgreementForm" class="form-horizontal" novalidate>
        <!-- SECTION 1: BASIC INFO -->
        <div class="row">
            <div class="col-md-4">
              <!--   <div class="form-group">
                    <label class="col-md-5 control-label">Agent <span style="color:red">*</span></label>
                    <div class="col-md-7">
                        <selectivity list="agentList" property="translo.agent" id="agent_id" ng-model="translo.agent" name="agent_id" validation="required" friendly-name="Agent" form-name="agentAgreementForm"></selectivity>
                    </div>
                </div> -->
                
                <div class="form-group">
    <label class="col-md-5 control-label">Agent <span style="color:red">*</span></label>
    <div class="col-md-7">
        <selectivity list="agentList" 
                     property="translo.agent" 
                     id="agent_id" 
                     ng-model="translo.agent" 
                     name="agent_id" 
                     validation="required" 
                     friendly-name="Agent" 
                     form-name="agentAgreementForm">
        </selectivity>
    </div>
</div>
                <div class="form-group">
                    <label class="col-md-5 control-label">Registered Office</label>
                    <div class="col-md-7"><input type="text" class="form-control input-sm" ng-model="translo.regOffice" /></div>
                </div>
                <div class="form-group">
                    <label class="col-md-5 control-label">Agent Activities</label>
                    <div class="col-md-7"><input type="text" class="form-control input-sm" ng-model="translo.agentActivities" /></div>
                </div>
            </div>
            <div class="col-md-4">
                <div class="form-group">
                    <label class="col-md-5 control-label">Agreement Date <span style="color:red">*</span></label>
                    <div class="col-md-7"><input type="date" name="agreementDate" class="form-control input-sm" ng-model="translo.disDate" required /></div>
                </div>
                <div class="form-group">
                    <label class="col-md-5 control-label">Incorporated In</label>
                    <div class="col-md-7"><input type="text" class="form-control input-sm" ng-model="translo.incorporatedIn" /></div>
                </div>
                <div class="form-group">
                    <label class="col-md-5 control-label">Local Currency</label>
                    <div class="col-md-7"><input type="text" class="form-control input-sm" ng-model="translo.localCurrency" /></div>
                </div>
            </div>
            <div class="col-md-4">
                <div class="form-group">
                    <label class="col-md-5 control-label">Principal Activities</label>
                    <div class="col-md-7"><input type="text" class="form-control input-sm" ng-model="translo.principalActivities" /></div>
                </div>
                <!-- <div class="form-group">
                    <label class="col-md-5 control-label">Container Damage</label>
                    <div class="col-md-7"><input type="text" class="form-control input-sm" ng-model="translo.containerDamage" /></div>
                </div> -->
                <div class="form-group">
                    <label class="col-md-5 control-label">Inland Ports</label>
                    <div class="col-md-7"><input type="text" class="form-control input-sm" ng-model="translo.inlandPorts" /></div>
                </div>
            </div>
        </div>

        <!-- SECTION 2: COMMISSIONS (Same as Old Project) -->
        <div class="row" style="margin-top:20px; border-top:1px solid #eee; padding-top:15px;">
            <div class="col-md-4">
                <div class="form-group">
                    <label class="col-md-5 control-label">Import Commission</label>
                    <div class="col-md-7"><input type="text" class="form-control input-sm" ng-model="translo.importCommission" /></div>
                </div>
                <div class="form-group">
                    <label class="col-md-5 control-label">Export Commission</label>
                    <div class="col-md-7"><input type="text" class="form-control input-sm" ng-model="translo.exportCommission" /></div>
                </div>
            </div>
            <div class="col-md-4">
                <div class="form-group">
                    <label class="col-md-5 control-label">Cross Trade</label>
                    <div class="col-md-7"><input type="text" class="form-control input-sm" ng-model="translo.crossTrade" /></div>
                </div>
                <div class="form-group">
                    <label class="col-md-5 control-label">Transshipment</label>
                    <div class="col-md-7"><input type="text" class="form-control input-sm" ng-model="translo.transshipment" /></div>
                </div>
            </div>
            <div class="col-md-4">
                <div class="form-group">
                    <label class="col-md-5 control-label">Demurrage</label>
                    <div class="col-md-7"><input type="text" class="form-control input-sm" ng-model="translo.demurrageCommission" /></div>
                </div>
                <div class="form-group">
                    <label class="col-md-5 control-label">Reduced Detention</label>
                    <div class="col-md-7"><input type="text" class="form-control input-sm" ng-model="translo.reducedDetentionCommission" /></div>
                </div>
            </div>
        </div>

        <!-- SECTION 3: REMUNERATION SCHEDULE (matches the agreement template fee block) -->
        <div class="row" style="margin-top:20px; border-top:1px solid #eee; padding-top:15px;">
            <div class="col-md-4">
                <div class="form-group">
                    <label class="col-md-5 control-label">Agency Fee (USD/port call)</label>
                    <div class="col-md-7"><input type="text" class="form-control input-sm" ng-model="translo.agencyFee" /></div>
                </div>
                <div class="form-group">
                    <label class="col-md-5 control-label">Laden Exports (USD/box)</label>
                    <div class="col-md-7"><input type="text" class="form-control input-sm" ng-model="translo.ladenExports" /></div>
                </div>
                <div class="form-group">
                    <label class="col-md-5 control-label">Laden Imports (USD/box)</label>
                    <div class="col-md-7"><input type="text" class="form-control input-sm" ng-model="translo.ladenImports" /></div>
                </div>
            </div>
            <div class="col-md-4">
                <div class="form-group">
                    <label class="col-md-5 control-label">Empty Exports (USD/box)</label>
                    <div class="col-md-7"><input type="text" class="form-control input-sm" ng-model="translo.emptyExports" /></div>
                </div>
                <div class="form-group">
                    <label class="col-md-5 control-label">Empty Imports (USD/box)</label>
                    <div class="col-md-7"><input type="text" class="form-control input-sm" ng-model="translo.emptyImports" /></div>
                </div>
                <div class="form-group">
                    <label class="col-md-5 control-label">Agency Communication (USD/vessel)</label>
                    <div class="col-md-7"><input type="text" class="form-control input-sm" ng-model="translo.agencyCommunication" /></div>
                </div>
            </div>
            <div class="col-md-4">
                <div class="form-group">
                    <label class="col-md-5 control-label">Conveyance (USD/call)</label>
                    <div class="col-md-7"><input type="text" class="form-control input-sm" ng-model="translo.conveyance" /></div>
                </div>
                <div class="form-group">
                    <label class="col-md-5 control-label">Service Charge (USD/person)</label>
                    <div class="col-md-7"><input type="text" class="form-control input-sm" ng-model="translo.serviceCharge" /></div>
                </div>
            </div>
        </div>
         <!-- CONTACT DETAILS SECTION -->
<div class="row" style="margin-top:15px; border-top:1px solid #ddd; padding-top:15px; background-color: #f9f9f9; padding-bottom: 10px;">
   
    <div class="col-md-4">
        <div class="form-group">
            <label class="col-md-5 control-label">Contact Person</label>
            <div class="col-md-7">
                <input type="text" class="form-control input-sm" ng-model="translo.contactPerson" friendly-name="Contact Person" />
            </div>
        </div>
        <div class="form-group">
            <label class="col-md-5 control-label">Designation</label>
            <div class="col-md-7">
                <input type="text" class="form-control input-sm" ng-model="translo.designation" friendly-name="Designation" />
            </div>
        </div>
    </div>

    <div class="col-md-4">
        <div class="form-group">
            <label class="col-md-5 control-label">Email</label>
            <div class="col-md-7">
                <input type="email" class="form-control input-sm" ng-model="translo.email" friendly-name="Email" />
            </div>
        </div>
        <div class="form-group">
            <label class="col-md-5 control-label">Phone</label>
            <div class="col-md-7">
                <input type="text" class="form-control input-sm" ng-model="translo.phone" friendly-name="Phone" />
            </div>
        </div>
    </div>

    <div class="col-md-4">
        <div class="form-group">
            <label class="col-md-5 control-label">Address</label>
            <div class="col-md-7">
                <textarea class="form-control input-sm" ng-model="translo.address" rows="3" friendly-name="Address"></textarea>
            </div>
        </div>
    </div>
</div>
        <!-- ACTIONS -->
        <div class="form-actions">
            <button class="btn btn-success" type="button" ng-if="!isEdit" ng-click="agencyAgreementSave()"> <i class="fa fa-save"></i> Save </button>
            <button class="btn btn-success" type="button" ng-if="isEdit" ng-click="update()"> <i class="fa fa-save"></i> Update </button>
            <button class="btn btn-info" type="button" ng-click="reset()"> <i class="fa fa-undo"></i> Reset </button>
            <button class="btn btn-danger" type="button" ng-click="cancel()"> <i class="fa fa-times"></i> Cancel </button>
        </div>
    </form>
</div>
    </div>
</div>



 